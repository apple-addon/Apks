package Fi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f4442b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4441a = r2
            r0.f4442b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f4441a
            switch(r0) {
                case 0: goto L23;
                default: goto L5;
            }
        L5:
            P9.a r2 = (P9.a) r2
            if (r2 != 0) goto Lc
            kotlin.Unit r1 = kotlin.Unit.f62964a
            goto L22
        Lc:
            com.apple.android.music.viewmodel.e r0 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
            com.apple.android.music.viewmodel.e r2 = r2.f15327a
            if (r2 != r0) goto L20
            boolean r2 = A.b.g()
            if (r2 == 0) goto L20
            java.lang.Object r1 = r1.f4442b
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            r2 = 0
            r1.W0(r2)
        L20:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L22:
            return r1
        L23:
            Ei.D r2 = (Ei.D) r2
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r2, r0)
            Bi.m r2 = r2.j()
            uj.p0 r0 = p426uj.p0.INVARIANT
            java.lang.Object r1 = r1.f4442b
            Bi.m r1 = (Bi.m) r1
            uj.H r1 = r1.v()
            uj.H r1 = r2.i(r0, r1)
            return r1
    }
}
