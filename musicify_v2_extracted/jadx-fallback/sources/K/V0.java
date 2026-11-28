package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9554a;

    public /* synthetic */ V0(int r1) {
            r0 = this;
            r0.f9554a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r32 = this;
            r0 = r32
            int r0 = r0.f9554a
            switch(r0) {
                case 0: goto L86;
                case 1: goto L81;
                case 2: goto L7c;
                case 3: goto L79;
                case 4: goto L60;
                case 5: goto L5b;
                case 6: goto L58;
                case 7: goto L50;
                case 8: goto L49;
                default: goto L7;
            }
        L7:
            w0.n6 r1 = new w0.n6
            z1.X r2 = p486y0.W.f84509d
            z1.X r3 = p486y0.W.f84510e
            z1.X r4 = p486y0.W.f84511f
            z1.X r5 = p486y0.W.f84512g
            z1.X r6 = p486y0.W.f84513h
            z1.X r7 = p486y0.W.f84514i
            z1.X r8 = p486y0.W.f84517m
            z1.X r9 = p486y0.W.f84518n
            z1.X r10 = p486y0.W.f84519o
            z1.X r11 = p486y0.W.f84506a
            z1.X r12 = p486y0.W.f84507b
            z1.X r13 = p486y0.W.f84508c
            z1.X r14 = p486y0.W.f84515j
            z1.X r15 = p486y0.W.f84516k
            z1.X r16 = p486y0.W.l
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r15
            r31 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return r1
        L49:
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L50:
            r0 = 2131232654(0x7f08078e, float:1.8081423E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L58:
            java.lang.String r0 = "Error loading more social room items"
            return r0
        L5b:
            java.util.Map r0 = com.apple.mediaservices.amskit.device.AMSStableIdentifier.a()
            return r0
        L60:
            com.apple.android.music.model.notifications.BannerTargetLocation r0 = com.apple.android.music.radio2.w.f48228U
            h8.a r0 = new h8.a
            r1 = 2131363388(0x7f0a063c, float:1.8346583E38)
            r2 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r3 = 2131363387(0x7f0a063b, float:1.8346581E38)
            r0.<init>(r3, r1, r2)
            h8.a[] r0 = new p160h8.a[]{r0}
            java.util.ArrayList r0 = p042bi.o.v(r0)
            return r0
        L79:
            java.lang.String r0 = "AppleCuratorViewModel: Failed to get curator or grouping data"
            return r0
        L7c:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.listennow.ListenNowViewModel.h()
            return r0
        L81:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.E()
            return r0
        L86:
            K.U0 r0 = new K.U0
            r0.<init>()
            return r0
    }
}
