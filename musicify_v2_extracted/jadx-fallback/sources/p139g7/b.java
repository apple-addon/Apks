package p139g7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends p280nb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.Map<java.lang.String, ? extends java.lang.Object> f58655b;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<g7.b.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ g7.b.a[] $VALUES = null;
        public static final g7.b.a CARRIER = null;
        public static final g7.b.a ICLOUD = null;
        public static final g7.b.a ORGANIC = null;
        public static final g7.b.a SDK = null;

        static {
                g7.b$a r0 = new g7.b$a
                java.lang.String r1 = "ORGANIC"
                r2 = 0
                r0.<init>(r1, r2)
                g7.b.a.ORGANIC = r0
                g7.b$a r1 = new g7.b$a
                java.lang.String r2 = "ICLOUD"
                r3 = 1
                r1.<init>(r2, r3)
                g7.b.a.ICLOUD = r1
                g7.b$a r2 = new g7.b$a
                java.lang.String r3 = "SDK"
                r4 = 2
                r2.<init>(r3, r4)
                g7.b.a.SDK = r2
                g7.b$a r3 = new g7.b$a
                java.lang.String r4 = "CARRIER"
                r5 = 3
                r3.<init>(r4, r5)
                g7.b.a.CARRIER = r3
                g7.b$a[] r0 = new g7.b.a[]{r0, r1, r2, r3}
                g7.b.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                g7.b.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static g7.b.a valueOf(java.lang.String r1) {
                java.lang.Class<g7.b$a> r0 = g7.b.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                g7.b$a r1 = (g7.b.a) r1
                return r1
        }

        public static g7.b.a[] values() {
                g7.b$a[] r0 = g7.b.a.$VALUES
                java.lang.Object r0 = r0.clone()
                g7.b$a[] r0 = (g7.b.a[]) r0
                return r0
        }
    }

    /* JADX INFO: renamed from: g7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0695b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f58656a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f58657b = null;

        static {
                yb.c$b[] r0 = yb.c.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                yb.c$b r2 = yb.c.b.HSA2Code     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                yb.c$b r2 = yb.c.b.Authentication     // Catch: java.lang.NoSuchFieldError -> L19
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r3 = 2
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                yb.c$b r2 = yb.c.b.DuplicatesInPlaylist     // Catch: java.lang.NoSuchFieldError -> L22
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r3 = 3
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                yb.c$b r2 = yb.c.b.Default     // Catch: java.lang.NoSuchFieldError -> L2b
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r3 = 4
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                yb.c$b r2 = yb.c.b.MissingAccount     // Catch: java.lang.NoSuchFieldError -> L34
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r3 = 5
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                yb.c$b r2 = yb.c.b.Unknown     // Catch: java.lang.NoSuchFieldError -> L3d
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r3 = 6
                r0[r2] = r3     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                p139g7.b.C0695b.f58656a = r0
                nb.a$a[] r0 = p280nb.a.EnumC0778a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                nb.a$a r2 = p280nb.a.EnumC0778a.Completed     // Catch: java.lang.NoSuchFieldError -> L4e
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                p139g7.b.C0695b.f58657b = r0
                return
        }
    }

    @Override // p280nb.a
    public final java.lang.String a(java.lang.String r4) {
            r3 = this;
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            int r0 = r4.hashCode()
            r1 = 2132019932(0x7f140adc, float:1.9678213E38)
            java.lang.String r2 = "getString(...)"
            switch(r0) {
                case -2096875962: goto L6f;
                case -1487179276: goto L5c;
                case -1329246196: goto L49;
                case -1193923021: goto L36;
                case 500526396: goto L23;
                case 1690448867: goto L13;
                default: goto L12;
            }
        L12:
            goto L7f
        L13:
            java.lang.String r0 = "EMPTY_ACCOUNT_BUTTON_CANCEL"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7f
            java.lang.String r3 = r3.getString(r1)
            kotlin.jvm.internal.l.f(r3, r2)
            return r3
        L23:
            java.lang.String r0 = "AUTHENTICATE_RETRY_BUTTON_RETRY"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7f
            r4 = 2132019934(0x7f140ade, float:1.9678217E38)
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.l.f(r3, r2)
            return r3
        L36:
            java.lang.String r0 = "EMPTY_ACCOUNT_BUTTON_CREATE_ACCOUNT"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7f
            r4 = 2132019933(0x7f140add, float:1.9678215E38)
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.l.f(r3, r2)
            return r3
        L49:
            java.lang.String r0 = "EMPTY_ACCOUNT_BUTTON_USE_EXISTING"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7f
            r4 = 2132019936(0x7f140ae0, float:1.967822E38)
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.l.f(r3, r2)
            return r3
        L5c:
            java.lang.String r0 = "EMPTY_ACCOUNT_TITLE"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7f
            r4 = 2132019935(0x7f140adf, float:1.9678219E38)
            java.lang.String r3 = r3.getString(r4)
            kotlin.jvm.internal.l.f(r3, r2)
            return r3
        L6f:
            java.lang.String r0 = "AUTHENTICATE_RETRY_BUTTON_CANCEL"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7f
            java.lang.String r3 = r3.getString(r1)
            kotlin.jvm.internal.l.f(r3, r2)
            return r3
        L7f:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.String r0 = "No mapping for key "
            java.lang.String r4 = r0.concat(r4)
            r3.<init>(r4)
            throw r3
    }

    @Override // p280nb.a
    public final void b(p280nb.a.EnumC0778a r1) {
            r0 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            int[] r0 = p139g7.b.C0695b.f58657b
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 != r1) goto L1a
            Pj.c r0 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.O r0 = com.apple.android.music.utils.O.f51156a
            com.apple.android.music.utils.W.a(r0)
        L1a:
            return
    }

    @Override // p280nb.a
    public final void c(p496yb.a r9, android.os.Bundle r10, com.apple.android.music.library3.T0 r11) {
            r8 = this;
            yb.c$b r8 = r9.f85191a
            if (r8 != 0) goto L6
            yb.c$b r8 = yb.c.b.Unknown
        L6:
            int[] r0 = p139g7.b.C0695b.f58656a
            int r8 = r8.ordinal()
            r8 = r0[r8]
            switch(r8) {
                case 1: goto L5a;
                case 2: goto L17;
                case 3: goto L5a;
                case 4: goto L5a;
                case 5: goto L5a;
                case 6: goto L5a;
                default: goto L11;
            }
        L11:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L17:
            java.util.Map<java.lang.String, ? extends java.lang.Object> r8 = r9.f85198h
            java.lang.String r0 = "dialogContext"
            java.lang.Object r8 = r8.get(r0)
            boolean r0 = r8 instanceof java.lang.String
            r1 = 0
            if (r0 == 0) goto L27
            java.lang.String r8 = (java.lang.String) r8
            goto L28
        L27:
            r8 = r1
        L28:
            g7.b$a[] r0 = g7.b.a.values()
            int r2 = r0.length
            r3 = 0
        L2e:
            if (r3 >= r2) goto L41
            r4 = r0[r3]
            java.lang.String r5 = r4.name()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r8)
            if (r5 == 0) goto L3e
            r1 = r4
            goto L41
        L3e:
            int r3 = r3 + 1
            goto L2e
        L41:
            if (r1 != 0) goto L45
            g7.b$a r1 = g7.b.a.ORGANIC
        L45:
            r5 = r1
            Pj.c r8 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.P r8 = new com.apple.android.music.utils.P
            g7.a r2 = new g7.a
            r7 = 8
            r3 = r9
            r6 = r10
            r4 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r8.<init>(r2)
            com.apple.android.music.utils.W.a(r8)
        L5a:
            return
    }

    @Override // p280nb.a
    public final void d(p496yb.c r7, p308oi.l<? super p496yb.d, kotlin.Unit> r8) {
            r6 = this;
            Pj.c r6 = com.apple.android.music.utils.W.f51194a
            com.apple.android.music.utils.N r6 = new com.apple.android.music.utils.N
            g7.a r0 = new g7.a
            r3 = 0
            r4 = 0
            r5 = 28
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r6.<init>(r0)
            com.apple.android.music.utils.W.a(r6)
            return
    }

    @Override // p280nb.a
    public final java.lang.Object e(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p139g7.c
            if (r0 == 0) goto L13
            r0 = r5
            g7.c r0 = (p139g7.c) r0
            int r1 = r0.f58660c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f58660c = r1
            goto L18
        L13:
            g7.c r0 = new g7.c
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r4 = r0.f58658a
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f58660c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L3f
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            X6.e r4 = X6.e.f25863a
            r0.f58660c = r2
            r1 = 0
            r2 = 3
            java.lang.Object r4 = X6.e.c(r4, r1, r0, r2)
            if (r4 != r5) goto L3f
            return r5
        L3f:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r4
    }
}
