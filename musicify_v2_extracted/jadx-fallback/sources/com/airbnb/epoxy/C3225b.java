package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3225b {
    public static final boolean a(android.content.Context r2) {
            r0 = 1
            if (r2 != 0) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof android.app.Activity
            if (r1 != 0) goto L1f
            boolean r0 = r2 instanceof android.content.ContextWrapper
            if (r0 == 0) goto Lf
            android.content.ContextWrapper r2 = (android.content.ContextWrapper) r2
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r2 == 0) goto L1d
            android.content.Context r2 = r2.getBaseContext()
            if (r2 == 0) goto L1d
            boolean r2 = a(r2)
            return r2
        L1d:
            r2 = 0
            return r2
        L1f:
            android.app.Activity r2 = (android.app.Activity) r2
            boolean r1 = r2.isFinishing()
            if (r1 == 0) goto L28
            return r0
        L28:
            boolean r2 = r2.isDestroyed()
            return r2
    }
}
