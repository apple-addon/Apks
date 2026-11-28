package com.apple.android.music.connect.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.util.Map.Entry<java.lang.String, java.lang.String>> f42956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f42957c;

    public c(com.apple.android.music.connect.fragments.ReportConcernFragment r1, java.util.List<? extends java.util.Map.Entry<java.lang.String, java.lang.String>> r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f42955a = r1
            r0.f42956b = r2
            r0.f42957c = r3
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r5 = r9
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r5.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L77
        L19:
            int r9 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            com.apple.android.music.connect.fragments.ReportConcernFragment r9 = r8.f42955a
            com.apple.android.music.connect.activity.ReportConcernViewModel r10 = r9.t1()
            Qj.x0 r10 = r10.getSelectedConcernFlow()
            z0.t0 r10 = p333q3.b.c(r10, r5)
            java.lang.Object r10 = r10.getValue()
            java.lang.String r10 = (java.lang.String) r10
            java.util.List<java.util.Map$Entry<java.lang.String, java.lang.String>> r0 = r8.f42956b
            int r8 = r8.f42957c
            java.lang.Object r1 = r0.get(r8)
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getKey()
            boolean r10 = kotlin.jvm.internal.l.c(r10, r1)
            r1 = -1396057677(0xffffffffacc9d9b3, float:-5.736933E-12)
            r5.P(r1)
            boolean r1 = r5.C(r9)
            boolean r2 = r5.C(r0)
            r1 = r1 | r2
            boolean r2 = r5.e(r8)
            r1 = r1 | r2
            java.lang.Object r2 = r5.A()
            if (r1 != 0) goto L5f
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L67
        L5f:
            com.apple.android.music.connect.fragments.b r2 = new com.apple.android.music.connect.fragments.b
            r2.<init>(r9, r0, r8)
            r5.t(r2)
        L67:
            r1 = r2
            oi.l r1 = (p308oi.l) r1
            r5.J()
            r6 = 0
            r7 = 60
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r10
            p446w0.C6380c0.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L77:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
