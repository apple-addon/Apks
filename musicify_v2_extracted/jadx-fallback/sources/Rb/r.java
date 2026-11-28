package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17034c;

    public /* synthetic */ r(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f17032a = r2
            r0.f17033b = r1
            r0.f17034c = r3
            r0.<init>()
            return
    }

    public /* synthetic */ r(java.lang.String r2, com.apple.android.music.mediaapi.models.Error r3) {
            r1 = this;
            r0 = 2
            r1.f17032a = r0
            r1.<init>()
            r1.f17034c = r2
            r1.f17033b = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            int r0 = r14.f17032a
            switch(r0) {
                case 0: goto L73;
                case 1: goto L60;
                case 2: goto L53;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r14.f17033b
            F.L r0 = (F.L) r0
            java.lang.Object[] r1 = r0.f3555b
            long[] r0 = r0.f3554a
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L50
            r3 = 0
            r4 = r3
        L14:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4b
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2e:
            if (r9 >= r7) goto L49
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L45
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            java.lang.Object r11 = r14.f17034c
            z0.L r11 = (p506z0.L) r11
            r11.v(r10)
        L45:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2e
        L49:
            if (r7 != r8) goto L50
        L4b:
            if (r4 == r2) goto L50
            int r4 = r4 + 1
            goto L14
        L50:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L53:
            java.lang.Object r0 = r14.f17034c
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r14 = r14.f17033b
            com.apple.android.music.mediaapi.models.Error r14 = (com.apple.android.music.mediaapi.models.Error) r14
            java.lang.String r14 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.g(r0, r14)
            return r14
        L60:
            java.lang.Object r0 = r14.f17033b
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            java.lang.Object r14 = r14.f17034c
            com.apple.android.music.ui.modal.V r14 = (com.apple.android.music.ui.modal.V) r14
            oi.a<kotlin.Unit> r14 = r14.f50840c
            r14.invoke()
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L73:
            java.lang.Object r0 = r14.f17033b
            N8.d r0 = (N8.d) r0
            if (r0 == 0) goto L80
            java.lang.Object r14 = r14.f17034c
            java.lang.String r14 = (java.lang.String) r14
            r0.j(r14)
        L80:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
