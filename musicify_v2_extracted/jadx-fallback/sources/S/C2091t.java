package S;

/* JADX INFO: renamed from: S.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2091t implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18854c;

    public /* synthetic */ C2091t(H0.h r2, S.C2097w r3) {
            r1 = this;
            r0 = 0
            r1.f18852a = r0
            r1.<init>()
            r1.f18853b = r2
            r1.f18854c = r3
            return
    }

    public /* synthetic */ C2091t(com.apple.android.music.radio3.RadioScheduleFragment r1, java.util.List r2, int r3) {
            r0 = this;
            r3 = 1
            r0.f18852a = r3
            r0.<init>()
            r0.f18853b = r1
            r0.f18854c = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Object r0 = r5.f18853b
            java.lang.Object r1 = r5.f18854c
            r2 = 1
            int r5 = r5.f18852a
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            switch(r5) {
                case 0: goto L21;
                default: goto Le;
            }
        Le:
            r7.getClass()
            int r5 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
            int r5 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.util.List r1 = (java.util.List) r1
            com.apple.android.music.radio3.RadioScheduleFragment r0 = (com.apple.android.music.radio3.RadioScheduleFragment) r0
            r0.v1(r1, r6, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L21:
            int r5 = r7.intValue()
            r7 = r5 & 3
            r3 = 2
            r4 = 0
            if (r7 == r3) goto L2d
            r7 = r2
            goto L2e
        L2d:
            r7 = r4
        L2e:
            r5 = r5 & r2
            boolean r5 = r6.s(r5, r7)
            if (r5 == 0) goto L41
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            H0.h r0 = (H0.h) r0
            S.w r1 = (S.C2097w) r1
            r0.invoke(r1, r6, r5)
            goto L44
        L41:
            r6.I()
        L44:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
