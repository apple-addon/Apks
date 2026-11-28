package p057cb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U.L f36840b;

    public /* synthetic */ Y(U.L r1, int r2) {
            r0 = this;
            r0.f36839a = r2
            r0.f36840b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f36839a
            switch(r0) {
                case 0: goto L3d;
                default: goto L5;
            }
        L5:
            U.L r2 = r2.f36840b
            U.w r2 = r2.j()
            java.util.List r2 = r2.h()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L1f
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1f
            goto L37
        L1f:
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r2.next()
            U.l r0 = (U.InterfaceC2412l) r0
            int r0 = r0.getIndex()
            r1 = 1
            if (r0 != r1) goto L23
            goto L38
        L37:
            r1 = 0
        L38:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            return r2
        L3d:
            U.L r2 = r2.f36840b
            int r0 = r2.h()
            if (r0 > 0) goto L4e
            int r2 = r2.i()
            if (r2 <= 0) goto L4c
            goto L4e
        L4c:
            r2 = 0
            goto L4f
        L4e:
            r2 = 1
        L4f:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
