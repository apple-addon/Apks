package R5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16930c;

    public /* synthetic */ a(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f16928a = r2
            r0.f16929b = r1
            r0.f16930c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f16928a
            switch(r0) {
                case 0: goto L2b;
                case 1: goto L13;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f16929b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r3 = r3.f16930c
            j8.C r3 = (p200j8.C) r3
            r0.invoke(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L13:
            int r0 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f43384e
            java.lang.Object r0 = r3.f16929b
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r0 = (com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment) r0
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r1 = r0.x1()
            com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r0.t1()
            java.lang.Object r3 = r3.f16930c
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r3 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b) r3
            r1.performAction(r0, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2b:
            java.lang.Object r0 = r3.f16929b
            R5.c r0 = (R5.c) r0
            java.lang.Object r3 = r3.f16930c
            R5.b$a r3 = (R5.b.a) r3
            S5.i<T> r0 = r0.f16936a
            r0.getClass()
            java.lang.Object r1 = r0.f19130c
            monitor-enter(r1)
            java.util.LinkedHashSet<Q5.a<T>> r2 = r0.f19131d     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r2.remove(r3)     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L51
            java.util.LinkedHashSet<Q5.a<T>> r3 = r0.f19131d     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L51
            r0.d()     // Catch: java.lang.Throwable -> L4f
            goto L51
        L4f:
            r3 = move-exception
            goto L55
        L51:
            monitor-exit(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L55:
            monitor-exit(r1)
            throw r3
    }
}
