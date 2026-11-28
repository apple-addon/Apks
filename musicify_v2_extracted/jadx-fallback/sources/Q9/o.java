package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15774c;

    public /* synthetic */ o(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f15772a = r2
            r0.f15773b = r3
            r0.f15774c = r4
            r0.<init>()
            return
    }

    public /* synthetic */ o(java.lang.Integer r2, int[] r3) {
            r1 = this;
            r0 = 1
            r1.f15772a = r0
            r1.<init>()
            r1.f15773b = r2
            r1.f15774c = r3
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            java.lang.Object r0 = r8.f15774c
            java.lang.Object r1 = r8.f15773b
            r2 = 1
            int r8 = r8.f15772a
            switch(r8) {
                case 0: goto L58;
                case 1: goto L21;
                default: goto La;
            }
        La:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r8 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
            int r8 = com.apple.android.music.library3.librarypin.o.m(r2)
            com.apple.android.music.radio3.RadioScheduleFragment r1 = (com.apple.android.music.radio3.RadioScheduleFragment) r1
            com.apple.android.music.radio3.e r0 = (com.apple.android.music.radio3.e) r0
            r1.t1(r0, r9, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L21:
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a[] r9 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout.a[]) r9
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r8 = r10.booleanValue()
            java.lang.String r10 = "maskSet"
            kotlin.jvm.internal.l.g(r9, r10)
            int r10 = r9.length
            r3 = 0
        L30:
            if (r3 >= r10) goto L55
            r4 = r9[r3]
            int r5 = r4.f42331c
            r6 = r1
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 != 0) goto L3c
            goto L42
        L3c:
            int r6 = r6.intValue()
            if (r5 == r6) goto L53
        L42:
            if (r8 == 0) goto L47
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L48
        L47:
            r5 = 0
        L48:
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r6 = 0
            r7 = r0
            int[] r7 = (int[]) r7
            r4.b(r7, r6, r5)
        L53:
            int r3 = r3 + r2
            goto L30
        L55:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L58:
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.getClass()
            int r8 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.util.List r1 = (java.util.List) r1
            O0.i r0 = (O0.i) r0
            Q9.q.b(r8, r0, r1, r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
