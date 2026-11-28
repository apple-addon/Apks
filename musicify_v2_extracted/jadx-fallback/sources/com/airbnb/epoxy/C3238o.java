package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3238o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> f37509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> f37510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.recyclerview.widget.m.d f37511c;

    public C3238o(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r1, java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r2, androidx.recyclerview.widget.m.d r3) {
            r0 = this;
            r0.<init>()
            r0.f37509a = r1
            r0.f37510b = r2
            r0.f37511c = r3
            return
    }

    public final void a(p073d5.b r4) {
            r3 = this;
            androidx.recyclerview.widget.m$d r0 = r3.f37511c
            if (r0 == 0) goto L8
            r0.b(r4)
            return
        L8:
            java.util.List<? extends com.airbnb.epoxy.w<?>> r0 = r3.f37510b
            boolean r1 = r0.isEmpty()
            r2 = 0
            java.util.List<? extends com.airbnb.epoxy.w<?>> r3 = r3.f37509a
            if (r1 == 0) goto L21
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L21
            int r3 = r3.size()
            r4.b(r2, r3)
            return
        L21:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L34
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L34
            int r3 = r0.size()
            r4.a(r2, r3)
        L34:
            return
    }
}
