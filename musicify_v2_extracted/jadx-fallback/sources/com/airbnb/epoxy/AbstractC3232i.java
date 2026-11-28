package com.airbnb.epoxy;

import com.airbnb.epoxy.r;

/* JADX INFO: renamed from: com.airbnb.epoxy.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3232i<T extends com.airbnb.epoxy.r> {
    public AbstractC3232i() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void resetAutoModels();

    public void setControllerToStageTo(com.airbnb.epoxy.AbstractC3245w<?> r1, T r2) {
            r0 = this;
            r1.f37595d = r2
            return
    }

    public void validateModelHashCodesHaveNotChanged(T r3) {
            r2 = this;
            com.airbnb.epoxy.s r2 = r3.getAdapter()
            com.airbnb.epoxy.e r2 = r2.f37534j
            java.util.List<? extends com.airbnb.epoxy.w<?>> r2 = r2.f37479f
            r3 = 0
        L9:
            int r0 = r2.size()
            if (r3 >= r0) goto L1d
            java.lang.Object r0 = r2.get(r3)
            com.airbnb.epoxy.w r0 = (com.airbnb.epoxy.AbstractC3245w) r0
            java.lang.String r1 = "Model has changed since it was added to the controller."
            r0.B(r3, r1)
            int r3 = r3 + 1
            goto L9
        L1d:
            return
    }
}
