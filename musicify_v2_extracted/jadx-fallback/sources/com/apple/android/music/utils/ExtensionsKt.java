package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ExtensionsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p252m1.C5461o f51081a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.Integer, java.lang.Integer, java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.utils.ExtensionsKt.a f51082a = null;

        static {
                com.apple.android.music.utils.ExtensionsKt$a r0 = new com.apple.android.music.utils.ExtensionsKt$a
                java.lang.String r4 = "min(II)I"
                r5 = 1
                r1 = 2
                java.lang.Class<qi.a> r2 = p347qi.a.class
                java.lang.String r3 = "min"
                r0.<init>(r1, r2, r3, r4, r5)
                com.apple.android.music.utils.ExtensionsKt.a.f51082a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Integer invoke(java.lang.Integer r1, java.lang.Integer r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r0 = r1.intValue()
                java.lang.Number r2 = (java.lang.Number) r2
                int r1 = r2.intValue()
                int r0 = java.lang.Math.min(r0, r1)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51083a = null;

        static {
                com.apple.android.music.utils.w0[] r0 = com.apple.android.music.utils.EnumC4181w0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.utils.w0 r2 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.utils.w0 r3 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.utils.w0 r3 = com.apple.android.music.utils.EnumC4181w0.EXISTING_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r4 = 3
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.utils.w0 r3 = com.apple.android.music.utils.EnumC4181w0.COVER_ONLY     // Catch: java.lang.NoSuchFieldError -> L2b
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r4 = 4
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.utils.ExtensionsKt.b.f51083a = r0
                O.D0[] r0 = O.D0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                O.D0 r3 = O.D0.Vertical     // Catch: java.lang.NoSuchFieldError -> L3c
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
            L3c:
                O.D0 r1 = O.D0.Horizontal     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<O0.i, p506z0.InterfaceC6988n, java.lang.Integer, O0.i> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.utils.ExtensionsKt.c f51084a = null;

        static {
                com.apple.android.music.utils.ExtensionsKt$c r0 = new com.apple.android.music.utils.ExtensionsKt$c
                r0.<init>()
                com.apple.android.music.utils.ExtensionsKt.c.f51084a = r0
                return
        }

        @Override // p308oi.q
        public final O0.i invoke(O0.i r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                r0 = r7
                O0.i r0 = (O0.i) r0
                z0.n r8 = (p506z0.InterfaceC6988n) r8
                java.lang.Number r9 = (java.lang.Number) r9
                r9.intValue()
                java.lang.String r6 = "$this$composed"
                kotlin.jvm.internal.l.g(r0, r6)
                r6 = 881161613(0x3485758d, float:2.485871E-7)
                r8.P(r6)
                z0.E1 r6 = Rb.n.f17008c
                java.lang.Object r6 = r8.y(r6)
                bc.l r6 = (p036bc.l) r6
                float r1 = r6.f35836v
                r4 = 0
                r5 = 10
                r2 = 0
                r3 = r1
                S.O0.j(r0, r1, r2, r3, r4, r5)
                r8.J()
                return r0
        }
    }

    static {
            m1.o r0 = new m1.o
            com.apple.android.music.utils.ExtensionsKt$a r1 = com.apple.android.music.utils.ExtensionsKt.a.f51082a
            r0.<init>(r1)
            com.apple.android.music.utils.ExtensionsKt.f51081a = r0
            return
    }

    public static java.lang.String A(long r0) {
            int r0 = F3.m.L(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "#%08X"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            return r0
    }

    public static final float B(float r1, p506z0.InterfaceC6988n r2) {
            r0 = 214297861(0xcc5ed05, float:3.0495307E-31)
            r2.P(r0)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r2.y(r0)
            O1.c r0 = (O1.c) r0
            float r1 = r0.A1(r1)
            r2.J()
            return r1
    }

    public static final void a(android.os.Bundle r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "key_enter_anim"
            r1 = 2130771988(0x7f010014, float:1.7147082E38)
            r2.putInt(r0, r1)
            java.lang.String r0 = "key_pop_exit_anim"
            r1 = 2130771983(0x7f01000f, float:1.7147072E38)
            r2.putInt(r0, r1)
            return
    }

    public static final O0.i b(O0.i r3, java.lang.String r4, p506z0.InterfaceC6988n r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1497894978(0x59481042, float:3.5195544E15)
            r5.P(r0)
            O0.i$a r0 = O0.i.a.f14365a
            r1 = -1580141924(0xffffffffa1d0f29c, float:-1.4158846E-18)
            r5.P(r1)
            java.lang.Object r1 = r5.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L29
            I.b1 r1 = new I.b1
            r2 = 5
            r1.<init>(r2)
            r5.t(r1)
        L29:
            oi.l r1 = (p308oi.l) r1
            r5.J()
            r2 = 0
            O0.i r0 = p447w1.v.b(r0, r2, r1)
            O0.i r4 = p312p1.C5651c1.a(r0, r4)
            O0.i r3 = r3.d1(r4)
            r5.J()
            return r3
    }

    public static final java.lang.String c(java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "<[^>]*>"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "compile(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.regex.Matcher r2 = r0.matcher(r2)
            java.lang.String r0 = ""
            java.lang.String r2 = r2.replaceAll(r0)
            java.lang.String r0 = "replaceAll(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public static O0.i d(O0.i r9, float r10, V0.f0 r11) {
            r0 = 0
            float r1 = (float) r0
            int r1 = O1.f.a(r10, r1)
            if (r1 <= 0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = r0
        Lb:
            long r5 = V0.N.f23197a
            java.lang.String r2 = "$this$clippedShadow"
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "shape"
            kotlin.jvm.internal.l.g(r11, r2)
            float r0 = (float) r0
            int r0 = O1.f.a(r10, r0)
            if (r0 <= 0) goto L2b
            com.apple.android.music.utils.e0 r2 = new com.apple.android.music.utils.e0
            r7 = r5
            r4 = r10
            r3 = r11
            r2.<init>(r3, r4, r5, r7)
            O0.i r9 = S0.l.b(r9, r2)
            goto L2c
        L2b:
            r3 = r11
        L2c:
            if (r1 == 0) goto L32
            O0.i r9 = Kf.f.f(r9, r3)
        L32:
            return r9
    }

    public static final S.T0 e(S.R0 r1, float r2, float r3, float r4, float r5, p506z0.InterfaceC6988n r6, int r7) {
            java.lang.String r0 = "$this$copy"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 381572701(0x16be565d, float:3.0750658E-25)
            r6.P(r0)
            r0 = r7 & 1
            if (r0 == 0) goto L1b
            z0.E1 r2 = p312p1.C5675o0.f67971n
            java.lang.Object r2 = r6.y(r2)
            O1.n r2 = (O1.n) r2
            float r2 = S.O0.d(r1, r2)
        L1b:
            r0 = r7 & 2
            if (r0 == 0) goto L23
            float r3 = r1.d()
        L23:
            r0 = r7 & 4
            if (r0 == 0) goto L33
            z0.E1 r4 = p312p1.C5675o0.f67971n
            java.lang.Object r4 = r6.y(r4)
            O1.n r4 = (O1.n) r4
            float r4 = S.O0.c(r1, r4)
        L33:
            r7 = r7 & 8
            if (r7 == 0) goto L3b
            float r5 = r1.a()
        L3b:
            S.T0 r1 = new S.T0
            r1.<init>(r2, r3, r4, r5)
            r6.J()
            return r1
    }

    public static final int f(float r1, p506z0.InterfaceC6988n r2) {
            r0 = -2021705218(0xffffffff877f39fe, float:-1.920111E-34)
            r2.P(r0)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r2.y(r0)
            O1.c r0 = (O1.c) r0
            float r1 = r0.A1(r1)
            int r1 = (int) r1
            r2.J()
            return r1
    }

    public static final long g(p506z0.InterfaceC6988n r2) {
            r0 = 1669846182(0x6387d4a6, float:5.011267E21)
            r2.P(r0)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r2.y(r0)
            O1.c r0 = (O1.c) r0
            r1 = 8
            float r1 = (float) r1
            long r0 = r0.B(r1)
            r2.J()
            return r0
    }

    public static final float h(float r2, p506z0.InterfaceC6988n r3) {
            r0 = 62161919(0x3b483ff, float:1.0609754E-36)
            r3.P(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L33
            r0 = 879067443(0x34658133, float:2.137429E-7)
            r3.P(r0)
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r0 = r3.y(r0)
            android.content.res.Resources r0 = (android.content.res.Resources) r0
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r1 = 2
            float r2 = android.util.TypedValue.applyDimension(r1, r2, r0)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r3.y(r0)
            O1.c r0 = (O1.c) r0
            float r2 = r0.r1(r2)
            r3.J()
            goto L49
        L33:
            r0 = 879321457(0x34696171, float:2.1735265E-7)
            r3.P(r0)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r3.y(r0)
            O1.c r0 = (O1.c) r0
            float r0 = r0.y1()
            float r2 = r2 * r0
            r3.J()
        L49:
            r3.J()
            return r2
    }

    public static final java.lang.Object i(com.apple.android.music.storeapi.model.UserProfile r6, com.apple.android.music.common.MainActivity r7, int r8, int r9, p150gi.c r10) {
            r0 = 0
            r1 = 1
            boolean r2 = r10 instanceof com.apple.android.music.utils.C4152h0
            if (r2 == 0) goto L15
            r2 = r10
            com.apple.android.music.utils.h0 r2 = (com.apple.android.music.utils.C4152h0) r2
            int r3 = r2.f51282b
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.f51282b = r3
            goto L1a
        L15:
            com.apple.android.music.utils.h0 r2 = new com.apple.android.music.utils.h0
            r2.<init>(r10)
        L1a:
            java.lang.Object r10 = r2.f51281a
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f51282b
            if (r4 == 0) goto L30
            if (r4 != r1) goto L28
            p020ai.r.b(r10)
            goto L7f
        L28:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L30:
            p020ai.r.b(r10)
            com.apple.android.music.storeapi.model.UserProfileImage r6 = r6.getProfileImage()
            r10 = 0
            if (r6 == 0) goto L86
            java.lang.String r6 = r6.getUrl()
            if (r6 == 0) goto L86
            i6.g$a r4 = new i6.g$a
            r4.<init>(r7)
            r4.f59616c = r6
            r4.e(r8, r9)
            r4.b(r0)
            l6.a r6 = new l6.a
            r6.<init>()
            l6.c[] r7 = new p238l6.c[r1]
            r7[r0] = r6
            java.util.List r6 = p042bi.n.m0(r7)
            java.util.List r6 = p276n6.b.a(r6)
            r4.f59620g = r6
            r4.f59630r = r10
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r4.f59629q = r6
            i6.g r6 = r4.a()
            com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r7 = com.apple.android.music.AppleMusicApplication.a.c()
            X5.g r7 = X5.a.a(r7)
            r2.f51282b = r1
            java.lang.Object r10 = r7.b(r6, r2)
            if (r10 != r3) goto L7f
            return r3
        L7f:
            i6.h r10 = (p178i6.h) r10
            android.graphics.drawable.Drawable r6 = r10.a()
            return r6
        L86:
            return r10
    }

    public static final <T extends android.os.Parcelable> T j(android.os.Bundle r2, java.lang.String r3, java.lang.Class<T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L12
            java.lang.Object r2 = com.apple.android.music.utils.Z.a(r2, r3, r4)
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            return r2
        L12:
            android.os.Parcelable r2 = r2.getParcelable(r3)
            if (r2 == 0) goto L19
            return r2
        L19:
            r2 = 0
            return r2
    }

    public static final void k(android.os.Bundle r4, com.apple.android.music.utils.EnumC4181w0 r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "launchMode"
            kotlin.jvm.internal.l.g(r5, r0)
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            com.apple.android.music.storeapi.model.BagConfig r0 = r0.lastBagConfig()
            if (r0 == 0) goto L1d
            boolean r0 = r0.isAnthemEnabled()
            goto L1e
        L1d:
            r0 = 0
        L1e:
            r1 = 2131361926(0x7f0a0086, float:1.8343618E38)
            java.lang.String r2 = "intent_destination_id"
            if (r0 == 0) goto L92
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L92
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = com.apple.android.music.utils.C4153i.y(r0)
            if (r0 == 0) goto L3d
            goto L92
        L3d:
            int[] r0 = com.apple.android.music.utils.ExtensionsKt.b.f51083a
            int r3 = r5.ordinal()
            r0 = r0[r3]
            r3 = 1
            if (r0 == r3) goto L88
            r3 = 2
            if (r0 == r3) goto L7e
            r3 = 3
            if (r0 == r3) goto L7e
            r1 = 4
            if (r0 != r1) goto L78
            r0 = 2131361898(0x7f0a006a, float:1.8343561E38)
            r4.putInt(r2, r0)
            java.lang.String r0 = "key_enter_anim"
            r1 = 2130771985(0x7f010011, float:1.7147076E38)
            r4.putInt(r0, r1)
            java.lang.String r0 = "key_exit_anim"
            r1 = 2130771986(0x7f010012, float:1.7147078E38)
            r4.putInt(r0, r1)
            java.lang.String r0 = "key_pop_enter_anim"
            r1 = 2130771984(0x7f010010, float:1.7147074E38)
            r4.putInt(r0, r1)
            java.lang.String r0 = "key_pop_exit_anim"
            r1 = 2130771987(0x7f010013, float:1.714708E38)
            r4.putInt(r0, r1)
            goto L9b
        L78:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L7e:
            r4.putInt(r2, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r4)
            a(r4)
            goto L9b
        L88:
            r0 = 2131361920(0x7f0a0080, float:1.8343606E38)
            r4.putInt(r2, r0)
            a(r4)
            goto L9b
        L92:
            r4.putInt(r2, r1)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r4)
            a(r4)
        L9b:
            java.lang.String r0 = "pl_edit_launchMode"
            r4.putSerializable(r0, r5)
            return
    }

    public static final <T extends java.io.Serializable> T l(android.os.Bundle r2, java.lang.String r3, java.lang.Class<T> r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.ClassLoader r0 = r4.getClassLoader()
            r2.setClassLoader(r0)
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.RuntimeException -> L23
            r1 = 33
            if (r0 < r1) goto L1c
            java.io.Serializable r2 = com.apple.android.music.utils.Y.a(r2, r3, r4)     // Catch: java.lang.RuntimeException -> L23
            return r2
        L1c:
            java.io.Serializable r2 = r2.getSerializable(r3)     // Catch: java.lang.RuntimeException -> L23
            if (r2 == 0) goto L23
            return r2
        L23:
            r2 = 0
            return r2
    }

    public static final java.io.Serializable m(java.lang.String r2, android.content.Intent r3) {
            java.lang.Class<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r3.setExtrasClassLoader(r0)
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.RuntimeException -> L1b
            r1 = 33
            if (r0 < r1) goto L14
            java.io.Serializable r2 = X3.w.a(r2, r3)     // Catch: java.lang.RuntimeException -> L1b
            return r2
        L14:
            java.io.Serializable r2 = r3.getSerializableExtra(r2)     // Catch: java.lang.RuntimeException -> L1b
            if (r2 == 0) goto L1b
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public static final boolean n(p506z0.InterfaceC6988n r1) {
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r1.y(r0)
            O1.c r1 = (O1.c) r1
            float r1 = r1.y1()
            r0 = 1069547520(0x3fc00000, float:1.5)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 < 0) goto L14
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public static final boolean o() {
            int r0 = p212k.f.f61552b
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L1c
            r3 = 2
            if (r0 == r3) goto L1b
            android.content.res.Resources r0 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.uiMode
            r0 = r0 & 48
            r3 = 32
            if (r0 != r3) goto L1a
            return r2
        L1a:
            return r1
        L1b:
            return r2
        L1c:
            return r1
    }

    public static final boolean p(android.content.res.Resources r1) {
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.uiMode
            r1 = r1 & 48
            if (r1 == 0) goto L15
            r0 = 16
            if (r1 == r0) goto L15
            r0 = 32
            if (r1 == r0) goto L13
            goto L15
        L13:
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }

    @android.annotation.SuppressLint({"ComposableNaming"})
    public static final void q(java.lang.String r3, H0.h r4, p506z0.InterfaceC6988n r5, int r6) {
            r0 = 1486050025(0x589352e9, float:1.2958744E15)
            z0.q r5 = r5.i(r0)
            boolean r0 = r5.O(r3)
            if (r0 == 0) goto Lf
            r0 = 4
            goto L10
        Lf:
            r0 = 2
        L10:
            r0 = r0 | r6
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L22
            boolean r1 = r5.j()
            if (r1 != 0) goto L1e
            goto L22
        L1e:
            r5.I()
            goto L32
        L22:
            int r1 = r3.length()
            if (r1 != 0) goto L29
            goto L32
        L29:
            r0 = r0 & 126(0x7e, float:1.77E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.invoke(r3, r5, r0)
        L32:
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L3f
            com.apple.android.music.utils.c0 r0 = new com.apple.android.music.utils.c0
            r0.<init>(r3, r4, r6)
            r5.f85921d = r0
        L3f:
            return
    }

    public static final boolean r(com.apple.android.music.playback.model.MediaPlayerTrackInfo r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.getRoleFlags()
            r1 = 4096(0x1000, float:5.74E-42)
            r0 = r0 & r1
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L12
            r0 = r3
            goto L13
        L12:
            r0 = r2
        L13:
            int r4 = r4.getRoleFlags()
            r1 = 1024(0x400, float:1.435E-42)
            r4 = r4 & r1
            if (r4 != r1) goto L1e
            r4 = r3
            goto L1f
        L1e:
            r4 = r2
        L1f:
            if (r0 == 0) goto L24
            if (r4 == 0) goto L24
            return r3
        L24:
            return r2
    }

    public static final void s(java.util.ArrayList r1, int r2, int r3) {
            if (r2 != r3) goto L3
            goto L2a
        L3:
            if (r2 < 0) goto L2a
            int r0 = r1.size()
            if (r2 < r0) goto Lc
            goto L2a
        Lc:
            if (r3 < 0) goto L2a
            int r0 = r1.size()
            if (r3 < r0) goto L15
            goto L2a
        L15:
            r0 = 1
            if (r2 > r3) goto L22
            int r3 = r3 + r0
            java.util.List r1 = r1.subList(r2, r3)
            r2 = -1
            java.util.Collections.rotate(r1, r2)
            return
        L22:
            int r2 = r2 + r0
            java.util.List r1 = r1.subList(r3, r2)
            java.util.Collections.rotate(r1, r0)
        L2a:
            return
    }

    public static final void t(androidx.lifecycle.MutableLiveData r4, androidx.lifecycle.C r5, Ba.X r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r4.getValue()
            kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
            r1.<init>()
            Sb.p2 r2 = new Sb.p2
            r3 = 1
            r2.<init>(r1, r0, r6, r3)
            com.apple.android.music.utils.ExtensionsKt$sam$androidx_lifecycle_Observer$0 r6 = new com.apple.android.music.utils.ExtensionsKt$sam$androidx_lifecycle_Observer$0
            r6.<init>(r2)
            r4.observe(r5, r6)
            return
    }

    public static final O0.i u(O0.i r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.utils.ExtensionsKt$c r0 = com.apple.android.music.utils.ExtensionsKt.c.f51084a
            p1.G0$a r1 = p312p1.G0.f67799a
            O0.i r2 = O0.h.a(r2, r1, r0)
            return r2
    }

    public static final float v(p506z0.InterfaceC6988n r1, int r2) {
            r0 = 1103070848(0x41bf8680, float:23.940674)
            r1.P(r0)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r1.y(r0)
            O1.c r0 = (O1.c) r0
            float r2 = r0.q1(r2)
            r1.J()
            return r2
    }

    public static final void w(androidx.fragment.app.DialogFragment r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.fragment.app.G r0 = r2.getParentFragmentManager()     // Catch: java.lang.IllegalStateException -> L18
            java.lang.String r1 = "getParentFragmentManager(...)"
            kotlin.jvm.internal.l.f(r0, r1)     // Catch: java.lang.IllegalStateException -> L18
            boolean r0 = r0.Q()     // Catch: java.lang.IllegalStateException -> L18
            if (r0 == 0) goto L15
            return
        L15:
            r2.dismiss()     // Catch: java.lang.IllegalStateException -> L18
        L18:
            return
    }

    public static final <T> void x(androidx.lifecycle.MutableLiveData<T> r2, T r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L17
            r2.setValue(r3)
            return
        L17:
            r2.postValue(r3)
            return
    }

    public static final long y(java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            java.lang.String r1 = "#"
            boolean r0 = Gj.w.E(r2, r1, r0)
            if (r0 == 0) goto Lf
            goto L13
        Lf:
            java.lang.String r2 = r1.concat(r2)
        L13:
            int r2 = android.graphics.Color.parseColor(r2)
            long r0 = F3.m.c(r2)
            return r0
    }

    public static final java.lang.String z(long r10, com.apple.android.music.utils.U0 r12, p506z0.InterfaceC6988n r13) {
            r0 = 163182860(0x9b9f90c, float:4.4771333E-33)
            r13.P(r0)
            int r0 = Hj.a.f6551d
            Hj.c r0 = Hj.c.HOURS
            long r0 = Hj.a.t(r10, r0)
            int r2 = Hj.a.o(r10)
            int r3 = Hj.a.q(r10)
            Hj.a.p(r10)
            r10 = 2132020186(0x7f140bda, float:1.9678728E38)
            java.lang.String r10 = O1.q.s(r13, r10)
            r4 = 0
            int r11 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r4 = 1
            r5 = 0
            r6 = 3
            r7 = 2
            if (r11 > 0) goto L4f
            java.lang.String r11 = "%s"
            java.lang.String[] r11 = new java.lang.String[]{r11}
            java.lang.String r8 = r12.f51189a
            r9 = 6
            java.util.List r11 = Gj.A.a0(r8, r11, r9)
            int r11 = r11.size()
            if (r11 <= r7) goto L3e
            goto L4f
        L3e:
            java.lang.Object[] r11 = new java.lang.Object[r6]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r11[r5] = r0
            r11[r4] = r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r11[r7] = r10
            goto L69
        L4f:
            r11 = 5
            java.lang.Object[] r11 = new java.lang.Object[r11]
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r11[r5] = r0
            r11[r4] = r10
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r11[r7] = r0
            r11[r6] = r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r0 = 4
            r11[r0] = r10
        L69:
            java.util.Locale r10 = java.util.Locale.getDefault()
            java.lang.String r12 = r12.f51189a
            int r0 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r0)
            int r0 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r0)
            java.lang.String r10 = java.lang.String.format(r10, r12, r11)
            r13.J()
            return r10
    }
}
