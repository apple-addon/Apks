package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioQualityOptionsSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f49300c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ba.K f49302b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment f49303a;

        public a(com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49303a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                U.d r7 = (U.InterfaceC2404d) r7
                r3 = r8
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                java.lang.String r9 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r9)
                r7 = r8 & 17
                r8 = 16
                if (r7 != r8) goto L21
                boolean r7 = r3.j()
                if (r7 != 0) goto L1d
                goto L21
            L1d:
                r3.I()
                goto L3a
            L21:
                Ba.C r0 = Ba.C.f988a
                int r7 = com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.f49300c
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r6 = r6.f49303a
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r6 = r6.s1()
                int r6 = r6.getScreenTitleRes()
                java.lang.String r1 = O1.q.s(r3, r6)
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L3a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment f49304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f49305b;

        public b(com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f49304a = r1
                r0.f49305b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r6, p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r5 = this;
                U.d r6 = (U.InterfaceC2404d) r6
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r6, r0)
                r6 = r8 & 17
                r8 = 16
                if (r6 != r8) goto L21
                boolean r6 = r7.j()
                if (r6 != 0) goto L1c
                goto L21
            L1c:
                r7.I()
                goto Lca
            L21:
                O0.i$a r6 = O0.i.a.f14365a
                z0.E1 r8 = Rb.n.f17009d
                java.lang.Object r8 = r7.y(r8)
                bc.a r8 = (p036bc.a) r8
                long r0 = r8.f35659q
                z0.E1 r8 = Rb.n.f17011f
                java.lang.Object r8 = r7.y(r8)
                bc.f r8 = (p036bc.f) r8
                a0.g r8 = r8.f35684i
                O0.i r6 = K.C1565w.b(r6, r0, r8)
                O0.e r8 = O0.c.a.f14339a
                r0 = 0
                m1.a0 r8 = S.C2076l.d(r8, r0)
                long r1 = r7.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r7.q()
                O0.i r6 = O0.h.c(r6, r7)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r4 = r7.k()
                if (r4 == 0) goto Lcd
                r7.G()
                boolean r4 = r7.g()
                if (r4 == 0) goto L6c
                r7.H(r3)
                goto L6f
            L6c:
                r7.r()
            L6f:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r8, r3, r7)
                o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r8, r7)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r7, r8, r1)
                o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r7, r8)
                o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r6, r8, r7)
                int r6 = com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.f49300c
                z0.t0 r6 = r5.f49305b
                java.lang.Object r8 = r6.getValue()
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r8 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r8
                java.util.List<Sa.Q> r8 = r8.f49677a
                java.lang.Object r6 = r6.getValue()
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r6 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r6
                com.apple.android.music.playback.model.AudioQuality r6 = r6.f49678b
                r1 = 1541745510(0x5be52b66, float:1.2901097E17)
                r7.P(r1)
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r5 = r5.f49304a
                boolean r1 = r7.C(r5)
                java.lang.Object r2 = r7.A()
                if (r1 != 0) goto Lb6
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r1) goto Lbf
            Lb6:
                com.apple.android.music.collection.mediaapi.fragment.m0 r2 = new com.apple.android.music.collection.mediaapi.fragment.m0
                r1 = 5
                r2.<init>(r5, r1)
                r7.t(r2)
            Lbf:
                oi.l r2 = (p308oi.l) r2
                r7.J()
                Sb.C2315x2.a(r8, r6, r2, r7, r0)
                r7.u()
            Lca:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            Lcd:
                Nj.K.g()
                r5 = 0
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f49306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f49307b;

        public c(p506z0.InterfaceC7000t0 r1, float r2) {
                r0 = this;
                r0.<init>()
                r0.f49306a = r2
                r0.f49307b = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r25, p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r24 = this;
                r0 = r24
                r1 = r25
                U.d r1 = (U.InterfaceC2404d) r1
                r2 = r26
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r27
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$item"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r3 & 17
                r3 = 16
                if (r1 != r3) goto L28
                boolean r1 = r2.j()
                if (r1 != 0) goto L24
                goto L28
            L24:
                r2.I()
                goto L88
            L28:
                int r1 = p507z1.C7015c.f86345e
                int r1 = com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.f49300c
                z0.t0 r1 = r0.f49307b
                java.lang.Object r1 = r1.getValue()
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r1
                int r1 = r1.f49679c
                java.lang.String r1 = O1.q.s(r2, r1)
                r3 = 0
                r4 = 6
                z1.c r1 = p507z1.C7026n.a(r1, r3, r4)
                z0.E1 r3 = Rb.n.f17010e
                java.lang.Object r3 = r2.y(r3)
                bc.g r3 = (p036bc.g) r3
                g8.a r3 = r3.f35716t
                z1.X r19 = r3.d(r2)
                z0.E1 r3 = Rb.n.f17009d
                java.lang.Object r3 = r2.y(r3)
                bc.a r3 = (p036bc.a) r3
                long r4 = r3.f35614A
                O0.i$a r6 = O0.i.a.f14365a
                r3 = 2131166477(0x7f07050d, float:1.79472E38)
                float r8 = E1.M.f(r2, r3)
                r10 = 0
                r11 = 8
                float r7 = r0.f49306a
                r9 = r7
                O0.i r3 = S.O0.j(r6, r7, r8, r9, r10, r11)
                r22 = 0
                r23 = 262136(0x3fff8, float:3.67331E-40)
                r6 = 0
                r8 = 0
                r10 = 0
                r11 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r21 = 0
                r20 = r2
                r2 = r1
                p446w0.S5.c(r2, r3, r4, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            L88:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f49308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment f49309b;

        public d(float r1, com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r2) {
                r0 = this;
                r0.<init>()
                r0.f49308a = r1
                r0.f49309b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r15, p506z0.InterfaceC6988n r16, java.lang.Integer r17) {
                r14 = this;
                r0 = r15
                U.d r0 = (U.InterfaceC2404d) r0
                r11 = r16
                z0.n r11 = (p506z0.InterfaceC6988n) r11
                r1 = r17
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.lang.String r2 = "$this$item"
                kotlin.jvm.internal.l.g(r0, r2)
                r0 = r1 & 17
                r1 = 16
                if (r0 != r1) goto L26
                boolean r0 = r11.j()
                if (r0 != 0) goto L21
                goto L26
            L21:
                r11.I()
                goto Lba
            L26:
                O0.i$a r1 = O0.i.a.f14365a
                float r3 = r14.f49308a
                r6 = 13
                r2 = 0
                r4 = 0
                r5 = 0
                O0.i r0 = S.O0.j(r1, r2, r3, r4, r5, r6)
                z0.E1 r1 = Rb.n.f17009d
                java.lang.Object r1 = r11.y(r1)
                bc.a r1 = (p036bc.a) r1
                long r1 = r1.f35659q
                z0.E1 r3 = Rb.n.f17011f
                java.lang.Object r3 = r11.y(r3)
                bc.f r3 = (p036bc.f) r3
                a0.g r3 = r3.f35684i
                O0.i r0 = K.C1565w.b(r0, r1, r3)
                O0.e r1 = O0.c.a.f14339a
                r2 = 0
                m1.a0 r1 = S.C2076l.d(r1, r2)
                long r2 = r11.m()
                int r2 = java.lang.Long.hashCode(r2)
                z0.J0 r3 = r11.q()
                O0.i r0 = O0.h.c(r0, r11)
                o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
                r4.getClass()
                o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r5 = r11.k()
                if (r5 == 0) goto Lbd
                r11.G()
                boolean r5 = r11.g()
                if (r5 == 0) goto L7c
                r11.H(r4)
                goto L7f
            L7c:
                r11.r()
            L7f:
                o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r1, r4, r11)
                o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r3, r1, r11)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r11, r1, r2)
                o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r11, r1)
                o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r0, r1, r11)
                r0 = 2132019516(0x7f14093c, float:1.967737E38)
                java.lang.String r2 = O1.q.s(r11, r0)
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r14 = r14.f49309b
                r12 = 199680(0x30c00, float:2.79811E-40)
                r13 = 853(0x355, float:1.195E-42)
                r1 = 0
                r3 = 0
                r4 = 1
                r5 = 0
                r6 = 1
                r7 = 0
                Ba.K r8 = r14.f49302b
                r9 = 0
                r10 = 0
                Sb.S4.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                r11.u()
            Lba:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
            Lbd:
                Nj.K.g()
                r14 = 0
                throw r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel) r0
                r0.onConfirmationDismissed()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d f49310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment f49311b;

        public f(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d r1, com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r2) {
                r0 = this;
                r0.<init>()
                r0.f49310a = r1
                r0.f49311b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
                r14 = this;
                r6 = r15
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r15 = r16
                java.lang.Number r15 = (java.lang.Number) r15
                int r15 = r15.intValue()
                r15 = r15 & 3
                r0 = 2
                if (r15 != r0) goto L1b
                boolean r15 = r6.j()
                if (r15 != 0) goto L17
                goto L1b
            L17:
                r6.I()
                goto L62
            L1b:
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r15 = r14.f49310a
                int r15 = r15.f49685c
                java.lang.String r0 = O1.q.s(r6, r15)
                int r15 = com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.f49300c
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r14 = r14.f49311b
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r9 = r14.s1()
                r14 = 1334321869(0x4f8822cd, float:4.567964E9)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r15 = r6.A()
                if (r14 != 0) goto L3f
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r15 != r14) goto L50
            L3f:
                com.apple.android.music.settings2.fragment.l r7 = new com.apple.android.music.settings2.fragment.l
                java.lang.String r12 = "onConfirmationAccepted()V"
                r13 = 0
                r8 = 0
                java.lang.Class<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel> r10 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.class
                java.lang.String r11 = "onConfirmationAccepted"
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r15 = r7
            L50:
                vi.g r15 = (p445vi.g) r15
                r6.J()
                r1 = r15
                oi.a r1 = (p308oi.a) r1
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L62:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment f49312a;

        public g(com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49312a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
                r14 = this;
                r6 = r15
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r15 = r16
                java.lang.Number r15 = (java.lang.Number) r15
                int r15 = r15.intValue()
                r15 = r15 & 3
                r0 = 2
                if (r15 != r0) goto L1b
                boolean r15 = r6.j()
                if (r15 != 0) goto L17
                goto L1b
            L17:
                r6.I()
                goto L61
            L1b:
                r15 = 2132017813(0x7f140295, float:1.9673915E38)
                java.lang.String r0 = O1.q.s(r6, r15)
                int r15 = com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.f49300c
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r14 = r14.f49312a
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r9 = r14.s1()
                r14 = 1334329774(0x4f8841ae, float:4.5720115E9)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r15 = r6.A()
                if (r14 != 0) goto L3e
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r15 != r14) goto L4f
            L3e:
                com.apple.android.music.settings2.fragment.m r7 = new com.apple.android.music.settings2.fragment.m
                java.lang.String r12 = "onConfirmationDismissed()V"
                r13 = 0
                r8 = 0
                java.lang.Class<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel> r10 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.class
                java.lang.String r11 = "onConfirmationDismissed"
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r15 = r7
            L4f:
                vi.g r15 = (p445vi.g) r15
                r6.J()
                r1 = r15
                oi.a r1 = (p308oi.a) r1
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L61:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d f49313a;

        public h(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d r1) {
                r0 = this;
                r0.<init>()
                r0.f49313a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                r5 = r8
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r5.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L29
            L19:
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r7 = r7.f49313a
                int r7 = r7.f49683a
                java.lang.String r1 = O1.q.s(r5, r7)
                r0 = 0
                r6 = 0
                r2 = 0
                r3 = 0
                p014ac.g.a(r0, r1, r2, r3, r5, r6)
            L29:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d f49314a;

        public i(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d r1) {
                r0 = this;
                r0.<init>()
                r0.f49314a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L2c
            L19:
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r9 = r9.f49314a
                int r9 = r9.f49684b
                java.lang.String r1 = O1.q.s(r6, r9)
                r7 = 0
                r8 = 29
                r0 = 0
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.e.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L2c:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment f49315a;

        public j(com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r1) {
                r0 = this;
                r0.f49315a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r0 = r0.f49315a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.j f49316a;

        public k(com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.j r1) {
                r0 = this;
                r0.f49316a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$j r0 = r0.f49316a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49317a;

        public l(p020ai.k r1) {
                r0 = this;
                r0.f49317a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49317a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49318a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f49318a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49318a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment f49319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49320b;

        public n(com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49319a = r1
                r0.f49320b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49320b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r2 = r2.f49319a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public AudioQualityOptionsSettingsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$j r0 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$j
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$k r2 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$k
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel> r2 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$l r2 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$l
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$m r3 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$m
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$n r4 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$n
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49301a = r0
            Ba.K r0 = new Ba.K
            r1 = 5
            r0.<init>(r5, r1)
            r5.f49302b = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r18, int r19) {
            r17 = this;
            r0 = r17
            r6 = r18
            r1 = 1579516404(0x5e2581f4, float:2.9815204E18)
            r6.P(r1)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r1 = r0.s1()
            Qj.x0 r1 = r1.getState()
            z0.t0 r13 = p333q3.b.c(r1, r6)
            mh.w r14 = Gj.f.m(r6)
            r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r1 = E1.M.f(r6, r1)
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 6
            r4 = 0
            O0.i r2 = Gj.f.k(r2, r14, r4, r3)
            r3 = 3
            r5 = 0
            U.L r3 = U.O.a(r5, r6, r3)
            Sb.v r7 = Sb.C2298v.f20504a
            r7.getClass()
            r7 = 390(0x186, float:5.47E-43)
            r8 = 2
            S.T0 r4 = Sb.C2298v.e(r5, r4, r6, r7, r8)
            z0.E1 r5 = Rb.n.f17008c
            java.lang.Object r5 = r6.y(r5)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35817b
            S.T0 r5 = S.O0.a(r5, r8)
            S.T0 r4 = O2.j.j(r4, r5, r6)
            r5 = 1759862082(0x68e55d42, float:8.665138E24)
            r6.P(r5)
            boolean r5 = r6.C(r0)
            boolean r7 = r6.O(r13)
            r5 = r5 | r7
            boolean r7 = r6.d(r1)
            r5 = r5 | r7
            java.lang.Object r7 = r6.A()
            z0.n$a$a r15 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L6b
            if (r7 != r15) goto L73
        L6b:
            com.apple.android.music.settings2.fragment.k r7 = new com.apple.android.music.settings2.fragment.k
            r7.<init>(r0, r13, r1)
            r6.t(r7)
        L73:
            r9 = r7
            oi.l r9 = (p308oi.l) r9
            r6.J()
            r7 = 0
            r8 = 0
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = 0
            r5 = 0
            r6 = 0
            r11 = 0
            r12 = 504(0x1f8, float:7.06E-43)
            r10 = r18
            U.C2403c.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r6 = r10
            z0.E1 r1 = Rb.n.f17007b
            z0.P0 r1 = r1.b(r14)
            H0.h r2 = com.apple.android.music.settings2.fragment.p.f49563a
            r3 = 56
            p506z0.F.a(r1, r2, r6, r3)
            java.lang.Object r1 = r13.getValue()
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r1
            java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d> r1 = r1.f49682f
            java.lang.Object r1 = p042bi.v.d0(r1)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r1 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d) r1
            if (r1 != 0) goto La8
            goto L115
        La8:
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r9 = r0.s1()
            r2 = 1815513679(0x6c368a4f, float:8.827106E26)
            r6.P(r2)
            boolean r2 = r6.C(r9)
            java.lang.Object r3 = r6.A()
            if (r2 != 0) goto Lbe
            if (r3 != r15) goto Lcf
        Lbe:
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$e r7 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$e
            java.lang.String r12 = "onConfirmationDismissed()V"
            r13 = 0
            r8 = 0
            java.lang.Class<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel> r10 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.class
            java.lang.String r11 = "onConfirmationDismissed"
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r6.t(r7)
            r3 = r7
        Lcf:
            vi.g r3 = (p445vi.g) r3
            r6.J()
            oi.a r3 = (p308oi.a) r3
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$f r2 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$f
            r2.<init>(r1, r0)
            r4 = 878482598(0x345c94a6, float:2.0543175E-7)
            r5 = 1
            H0.h r2 = H0.i.c(r4, r5, r2, r6)
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$g r4 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$g
            r4.<init>(r0)
            r0 = -2120029784(0xffffffff81a2e9a8, float:-5.984468E-38)
            H0.h r0 = H0.i.c(r0, r5, r4, r6)
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$h r4 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$h
            r4.<init>(r1)
            r7 = -1471802327(0xffffffffa8461429, float:-1.09955795E-14)
            H0.h r4 = H0.i.c(r7, r5, r4, r6)
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$i r7 = new com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$i
            r7.<init>(r1)
            r1 = -823574870(0xffffffffcee93eaa, float:-1.956599E9)
            H0.h r5 = H0.i.c(r1, r5, r7, r6)
            r8 = 4
            r1 = r2
            r2 = 0
            r7 = 224304(0x36c30, float:3.14317E-40)
            r16 = r3
            r3 = r0
            r0 = r16
            com.apple.android.music.ui.modal.C4116p.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L115:
            r18.J()
            return
    }

    public final com.apple.android.music.settings2.model.AudioQualityOptionsViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49301a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel) r0
            return r0
    }
}
