package com.airbnb.epoxy;

import com.airbnb.epoxy.AbstractC10449r;
import java.util.List;

/* JADX INFO: renamed from: com.airbnb.epoxy.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10426i<T extends AbstractC10449r> {
    public abstract void resetAutoModels();

    public void setControllerToStageTo(AbstractC10469w<?> abstractC10469w, T t9) {
        abstractC10469w.f38184d = t9;
    }

    public void validateModelHashCodesHaveNotChanged(T t9) {
        List<? extends AbstractC10469w<?>> list = t9.getAdapter().f38122j.f38067f;
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.get(i10).m14986B(i10, "Model has changed since it was added to the controller.");
        }
    }
}
