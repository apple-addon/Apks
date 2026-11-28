package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements rf.A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f75131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f75132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f75133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomappbar.BottomAppBar.c f75134d;

    public z(boolean r1, boolean r2, boolean r3, com.google.android.material.bottomappbar.BottomAppBar.c r4) {
            r0 = this;
            r0.<init>()
            r0.f75131a = r1
            r0.f75132b = r2
            r0.f75133c = r3
            r0.f75134d = r4
            return
    }

    @Override // rf.A.b
    public final p468x2.V b(android.view.View r5, p468x2.V r6, rf.A.c r7) {
            r4 = this;
            boolean r0 = r4.f75131a
            if (r0 == 0) goto Ld
            int r0 = r7.f74954d
            int r1 = r6.a()
            int r1 = r1 + r0
            r7.f74954d = r1
        Ld:
            boolean r0 = p365rf.A.d(r5)
            boolean r1 = r4.f75132b
            if (r1 == 0) goto L2a
            if (r0 == 0) goto L21
            int r1 = r7.f74953c
            int r2 = r6.b()
            int r2 = r2 + r1
            r7.f74953c = r2
            goto L2a
        L21:
            int r1 = r7.f74951a
            int r2 = r6.b()
            int r2 = r2 + r1
            r7.f74951a = r2
        L2a:
            boolean r1 = r4.f75133c
            if (r1 == 0) goto L43
            if (r0 == 0) goto L3a
            int r0 = r7.f74951a
            int r1 = r6.c()
            int r1 = r1 + r0
            r7.f74951a = r1
            goto L43
        L3a:
            int r0 = r7.f74953c
            int r1 = r6.c()
            int r1 = r1 + r0
            r7.f74953c = r1
        L43:
            int r0 = r7.f74951a
            int r1 = r7.f74953c
            int r2 = r7.f74954d
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            int r3 = r7.f74952b
            r5.setPaddingRelative(r0, r3, r1, r2)
            com.google.android.material.bottomappbar.BottomAppBar$c r4 = r4.f75134d
            r4.b(r5, r6, r7)
            return r6
    }
}
