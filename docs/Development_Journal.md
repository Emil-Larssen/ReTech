01.12.26  
* While sparring with AI, the github project was customized and the inital planning for artifacts to include in the project was made.
* Repository established and linked to project.
* Overall academic requirements added as issues to the project

03.12.26  
Resale is left out of the scope as it would operate as an almost separate domain which operates like a sales system.
By simply having ReTech as its own internal customer on a repair case, the unit is returned to ReTech upon completion
after which they can create a product entity in their sale system separately from the repair case.

In-house repairs should simply have a button in the frontend that preselects ReTech as the customer and sets the repair quote to zero.  
This being the case since there's no operational differences between in-house and customer repairs, therefore no domain complexity should be added.

The repair item will NOT be introduced as a separate entity but merely be included in the fields of the repair case.
The employee creating the repair case would have to type in the repair item details regardless, so the added complexity would only buy
a hypothetical extensibility that would reuse the item, which at present is not anticipated (application of YAGNI).


State machine diagram has been established provisionally including triggers and actors for the core repair flow of the business.

07.12.26  
Entity relationship diagram established and further explored in conjunction with the domain model.  
Scope is constrained to manual sparepart entry and restocking. However consuming a spare part for a case automatically decrements the sparepart stock.
Changes in repaircasesparepart will be recorded as a JSONB field withing the repaircaseevent.

11.12.26
Provisionally using the aggregate root pattern from DDD for the repaircase and repaircaseevent with repaircase as the root.
This is sensible due to repaircase events always belonging to a single repaircase and cannot exist independently.


15.12.26  
After the completion of UC-002 the decision is being made to relax a bit on testing and using smaller domain tests.  
This decision is made due to the consideration of speed of development and the looming deadline.

16.12.26
Deferring implementation of spare part management entirely for the first sprint.