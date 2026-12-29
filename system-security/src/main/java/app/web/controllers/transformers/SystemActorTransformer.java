package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.SystemActor;
import app.web.controllers.models.SystemActorReadModel;
import lib.web.controllers.transformers.WebTransformer;

@Component
public class SystemActorTransformer extends WebTransformer<SystemActor, SystemActorReadModel> {

}
