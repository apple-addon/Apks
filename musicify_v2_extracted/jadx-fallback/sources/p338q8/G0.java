package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.text.DateFormat f69971a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.apple.android.music.common.R0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Z6.f f69972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.AbstractC2935h.b f69973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.T.d f69974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Z6.a f69975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p119f8.g f69976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f69977f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ androidx.paging.C2934g f69978g;

        public a(Z6.f r1, androidx.paging.AbstractC2935h.b r2, androidx.paging.T.d r3, Z6.a r4, p119f8.g r5, int r6, androidx.paging.C2934g r7) {
                r0 = this;
                r0.<init>()
                r0.f69972a = r1
                r0.f69973b = r2
                r0.f69974c = r3
                r0.f69975d = r4
                r0.f69976e = r5
                r0.f69977f = r6
                r0.f69978g = r7
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final com.apple.android.music.player.fragment.PlayerMainFragment.l c() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.common.R0.a
        public final void k(int r10, com.apple.android.music.model.CollectionItemView r11) {
                r9 = this;
                Z6.f r10 = r9.f69972a
                int r0 = r10.getItemPosition(r11)
                r1 = -1
                if (r0 == r1) goto L43
                r10.removeItemAt(r0)
                boolean r11 = r11 instanceof com.apple.android.music.model.SocialProfile
                if (r11 == 0) goto L43
                androidx.paging.h$b r11 = r9.f69973b
                androidx.paging.h r11 = r11.a()
                java.lang.String r0 = "dataSource"
                kotlin.jvm.internal.l.g(r11, r0)
                androidx.paging.T$d r5 = r9.f69974c
                Nj.k0 r3 = Nj.C1708k0.f13636a
                Xj.c r0 = Nj.Y.f13596a
                Xj.b r2 = Xj.b.f26480b
                androidx.paging.u r7 = new androidx.paging.u
                r7.<init>(r2, r11)
                int r11 = r5.f32614a
                r7.a(r11)
                int r11 = androidx.paging.T.f32604k
                Oj.e r11 = Uj.q.f22955a
                Oj.e r1 = r11.z0()
                r4 = 0
                r8 = 0
                r6 = 0
                androidx.paging.g r11 = androidx.paging.T.c.a(r1, r2, r3, r4, r5, r6, r7, r8)
                Z6.a r0 = r9.f69975d
                androidx.paging.a<T> r0 = r0.f20916d
                r0.d(r11)
            L43:
                int r11 = r10.getItemCount()
                if (r11 != 0) goto L59
                boolean r11 = r10 instanceof com.apple.android.music.model.PageModule
                if (r11 == 0) goto L59
                f8.g r11 = r9.f69976e
                f8.a r11 = (p119f8.a) r11
                int r9 = r9.f69977f
                com.apple.android.music.model.PageModule r10 = (com.apple.android.music.model.PageModule) r10
                r11.k(r9, r10)
                return
            L59:
                androidx.paging.g r9 = r9.f69978g
                androidx.paging.h r9 = r9.f()
                r9.c()
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final void o(int r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                return
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean r() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.common.R0.a
        public final boolean v() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f69979a = null;

        static {
                com.apple.android.music.model.SocialProfileStatus[] r0 = com.apple.android.music.model.SocialProfileStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                q8.G0.b.f69979a = r0
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = q8.G0.b.f69979a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = q8.G0.b.f69979a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = q8.G0.b.f69979a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_BLOCKED     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = q8.G0.b.f69979a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<q8.G0.c> {
        private static final /* synthetic */ q8.G0.c[] $VALUES = null;
        public static final q8.G0.c MULTIPLY_SHOWCASE = null;
        public static final q8.G0.c NONE = null;
        public static final q8.G0.c SOCIAL_PROFILE = null;

        static {
                q8.G0$c r0 = new q8.G0$c
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2)
                q8.G0.c.NONE = r0
                q8.G0$c r1 = new q8.G0$c
                java.lang.String r2 = "SOCIAL_PROFILE"
                r3 = 1
                r1.<init>(r2, r3)
                q8.G0.c.SOCIAL_PROFILE = r1
                q8.G0$c r2 = new q8.G0$c
                java.lang.String r3 = "MULTIPLY_SHOWCASE"
                r4 = 2
                r2.<init>(r3, r4)
                q8.G0.c.MULTIPLY_SHOWCASE = r2
                q8.G0$c[] r0 = new q8.G0.c[]{r0, r1, r2}
                q8.G0.c.$VALUES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static q8.G0.c valueOf(java.lang.String r1) {
                java.lang.Class<q8.G0$c> r0 = q8.G0.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                q8.G0$c r1 = (q8.G0.c) r1
                return r1
        }

        public static q8.G0.c[] values() {
                q8.G0$c[] r0 = q8.G0.c.$VALUES
                java.lang.Object r0 = r0.clone()
                q8.G0$c[] r0 = (q8.G0.c[]) r0
                return r0
        }
    }

    static {
            android.content.res.Resources r0 = android.content.res.Resources.getSystem()
            android.content.res.Configuration r0 = r0.getConfiguration()
            java.util.Locale r0 = r0.locale
            r1 = 1
            java.text.DateFormat r0 = java.text.DateFormat.getDateInstance(r1, r0)
            p338q8.G0.f69971a = r0
            return
    }

    public static void A(android.view.View r3, float r4, float r5) {
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r1 = r0.topMargin
            float r1 = (float) r1
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto L16
            int r1 = r0.bottomMargin
            float r1 = (float) r1
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 == 0) goto L15
            goto L16
        L15:
            return
        L16:
            int r1 = r0.leftMargin
            int r4 = java.lang.Math.round(r4)
            int r2 = r0.rightMargin
            int r5 = java.lang.Math.round(r5)
            r0.setMargins(r1, r4, r2, r5)
            r3.setLayoutParams(r0)
            return
    }

    public static void B(android.view.View r3, float r4, float r5) {
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 != 0) goto Lb
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 == 0) goto La
            goto Lb
        La:
            return
        Lb:
            int r2 = r3.getPaddingLeft()
            if (r1 == 0) goto L16
            int r4 = java.lang.Math.round(r4)
            goto L1a
        L16:
            int r4 = r3.getPaddingTop()
        L1a:
            int r1 = r3.getPaddingRight()
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L27
            int r5 = java.lang.Math.round(r5)
            goto L2b
        L27:
            int r5 = r3.getPaddingBottom()
        L2b:
            r3.setPadding(r2, r4, r1, r5)
            return
    }

    public static void C(com.apple.android.music.common.views.CustomTextView r2, com.apple.android.music.model.CollectionItemView r3) {
            if (r3 == 0) goto L36
            java.lang.String r3 = r3.getTitle()
            if (r3 == 0) goto L36
            android.content.res.Resources r0 = r2.getResources()
            r1 = 2132018911(0x7f1406df, float:1.9676142E38)
            java.lang.String r0 = r0.getString(r1)
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L28
            android.content.res.Resources r3 = r2.getResources()
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r3.getColor(r0)
            r2.setTextColor(r3)
            return
        L28:
            android.content.res.Resources r3 = r2.getResources()
            r0 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r3 = r3.getColor(r0)
            r2.setTextColor(r3)
        L36:
            return
    }

    public static void D(android.widget.TextView r1, com.apple.android.music.model.CollectionItemView r2) {
            if (r2 == 0) goto L12
            com.apple.android.music.i0 r2 = com.apple.android.music.EnumC3607i0.e(r2)
            com.apple.android.music.i0 r0 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r2 != r0) goto Lc
            r2 = 1
            goto Lf
        Lc:
            r2 = 8388611(0x800003, float:1.1754948E-38)
        Lf:
            r1.setGravity(r2)
        L12:
            return
    }

    public static void E(p338q8.InterfaceC6171w0 r37, androidx.recyclerview.widget.RecyclerView r38, Z6.f r39, p119f8.g r40, androidx.recyclerview.widget.RecyclerView.t r41, int r42, int r43) {
            r0 = r37
            r1 = r38
            r3 = r39
            r10 = r42
            r2 = 2
            r4 = 1
            if (r3 != 0) goto Ld
            return
        Ld:
            r5 = r41
            r1.setRecycledViewPool(r5)
            r5 = 0
            r6 = 202(0xca, float:2.83E-43)
            r7 = 201(0xc9, float:2.82E-43)
            r8 = 14
            r9 = 7
            r11 = 6
            r12 = 5
            if (r10 == r4) goto Ld5
            r14 = 300(0x12c, float:4.2E-43)
            if (r10 == r14) goto Lcf
            if (r10 == r12) goto Ld5
            if (r10 == r11) goto Ld5
            if (r10 == r9) goto Lc9
            if (r10 == r8) goto Lc3
            r14 = 15
            if (r10 == r14) goto Lbd
            if (r10 == r7) goto Ld5
            if (r10 == r6) goto Lb7
            switch(r10) {
                case 9: goto Lb1;
                case 10: goto Lab;
                case 11: goto La5;
                case 12: goto L9f;
                default: goto L35;
            }
        L35:
            switch(r10) {
                case 18: goto L96;
                case 19: goto L8d;
                case 20: goto Ld5;
                case 21: goto L80;
                case 22: goto L7a;
                case 23: goto L74;
                case 24: goto L6d;
                case 25: goto L66;
                case 26: goto L5c;
                case 27: goto L55;
                case 28: goto Ld5;
                default: goto L38;
            }
        L38:
            switch(r10) {
                case 397: goto L4e;
                case 398: goto L4e;
                case 399: goto L4e;
                case 400: goto L47;
                case 401: goto L3e;
                default: goto L3b;
            }
        L3b:
            r14 = 0
            goto Lda
        L3e:
            lc.i r14 = new lc.i
            r14.<init>()
            r14.f64334c = r2
            goto Lda
        L47:
            lc.i r14 = new lc.i
            r14.<init>()
            goto Lda
        L4e:
            com.apple.android.music.shows.e r14 = new com.apple.android.music.shows.e
            r14.<init>(r5)
            goto Lda
        L55:
            lc.g r14 = new lc.g
            r14.<init>()
            goto Lda
        L5c:
            com.apple.android.music.common.x r14 = new com.apple.android.music.common.x
            r15 = 2131560284(0x7f0d075c, float:1.8745936E38)
            r14.<init>(r15)
            goto Lda
        L66:
            lc.k r14 = new lc.k
            r14.<init>()
            goto Lda
        L6d:
            lc.l r14 = new lc.l
            r14.<init>()
            goto Lda
        L74:
            lc.j r14 = new lc.j
            r14.<init>()
            goto Lda
        L7a:
            lc.m r14 = new lc.m
            r14.<init>()
            goto Lda
        L80:
            lc.d r14 = new lc.d
            r14.<init>()
            lc.e r15 = new lc.e
            r15.<init>()
            r14.f64333c = r15
            goto Lda
        L8d:
            com.apple.android.music.common.x r14 = new com.apple.android.music.common.x
            r15 = 2131560275(0x7f0d0753, float:1.8745918E38)
            r14.<init>(r15)
            goto Lda
        L96:
            com.apple.android.music.common.x r14 = new com.apple.android.music.common.x
            r15 = 2131558960(0x7f0d0230, float:1.874325E38)
            r14.<init>(r15)
            goto Lda
        L9f:
            lc.a r14 = new lc.a
            r14.<init>()
            goto Lda
        La5:
            lc.n r14 = new lc.n
            r14.<init>()
            goto Lda
        Lab:
            lc.i r14 = new lc.i
            r14.<init>()
            goto Lda
        Lb1:
            lc.b r14 = new lc.b
            r14.<init>()
            goto Lda
        Lb7:
            com.apple.android.music.browse.h r14 = new com.apple.android.music.browse.h
            r14.<init>(r4)
            goto Lda
        Lbd:
            lc.f r14 = new lc.f
            r14.<init>()
            goto Lda
        Lc3:
            lc.b r14 = new lc.b
            r14.<init>()
            goto Lda
        Lc9:
            lc.e r14 = new lc.e
            r14.<init>()
            goto Lda
        Lcf:
            lc.c r14 = new lc.c
            r14.<init>()
            goto Lda
        Ld5:
            lc.h r14 = new lc.h
            r14.<init>()
        Lda:
            boolean r15 = r3 instanceof com.apple.android.music.model.PageModule
            if (r15 == 0) goto L101
            r16 = r3
            com.apple.android.music.model.PageModule r16 = (com.apple.android.music.model.PageModule) r16
            boolean r22 = r16.isCompact()
            int r23 = r16.getKind()
            java.lang.String r24 = r16.getRecoId()
            r20 = 0
            r21 = 0
            r18 = 0
            r19 = 0
            r17 = r43
            java.util.HashMap r16 = com.apple.android.music.metrics.b.a(r16, r17, r18, r19, r20, r21)
            r13 = r16
            r25 = r24
            goto L108
        L101:
            r23 = 315(0x13b, float:4.41E-43)
            r22 = r5
            r13 = 0
            r25 = 0
        L108:
            r0.getClass()
            R6.b r35 = p338q8.W2.f71416a
            com.apple.android.music.utils.i1 r16 = com.apple.android.music.utils.i1.f51301b
            r16.getClass()
            com.apple.android.music.utils.K r6 = com.apple.android.music.utils.i1.x()
            com.apple.android.music.utils.K r7 = com.apple.android.music.utils.K.FOLDABLE
            if (r6 != r7) goto L12f
            java.lang.Integer r6 = com.apple.android.music.utils.i1.y()
            if (r6 == 0) goto L12e
            int r6 = r6.intValue()
            r7 = 600(0x258, float:8.41E-43)
            if (r6 < r7) goto L12b
            com.apple.android.music.utils.K r6 = com.apple.android.music.utils.K.TABLET
            goto L12f
        L12b:
            com.apple.android.music.utils.K r6 = com.apple.android.music.utils.K.PHONE
            goto L12f
        L12e:
            r6 = 0
        L12f:
            com.apple.android.music.utils.K r7 = com.apple.android.music.utils.K.TABLET
            r24 = 1073741824(0x40000000, float:2.0)
            if (r6 != r7) goto L2f0
            android.content.Context r6 = r1.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r7 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r6 = r6.getInteger(r7)
            android.content.Context r22 = r1.getContext()
            android.content.res.Resources r12 = r22.getResources()
            r7 = 2131427361(0x7f0b0021, float:1.8476336E38)
            r12.getInteger(r7)
            android.content.Context r12 = r1.getContext()
            android.content.res.Resources r12 = r12.getResources()
            r7 = 2131427360(0x7f0b0020, float:1.8476334E38)
            int r7 = r12.getInteger(r7)
            int r12 = r3.getItemCount()
            if (r12 <= 0) goto L170
            com.apple.android.music.model.CollectionItemView r12 = r3.getItemAtIndex(r5)
            int r12 = r12.getContentType()
            goto L171
        L170:
            r12 = r5
        L171:
            if (r10 == r4) goto L1a0
            r5 = 9
            if (r10 == r5) goto L193
            r5 = 11
            if (r10 == r5) goto L19e
            r5 = 21
            if (r10 == r5) goto L193
            r5 = 399(0x18f, float:5.59E-43)
            if (r10 == r5) goto L193
            r5 = 401(0x191, float:5.62E-43)
            if (r10 == r5) goto L193
            if (r10 == r11) goto L195
            if (r10 == r9) goto L1a0
            r5 = 13
            if (r10 == r5) goto L193
            if (r10 == r8) goto L193
        L191:
            r5 = r4
            goto L1a3
        L193:
            r5 = r2
            goto L1a3
        L195:
            if (r12 == r2) goto L193
            if (r12 == r8) goto L193
            r5 = 31
            if (r12 != r5) goto L191
            goto L193
        L19e:
            r5 = 3
            goto L1a3
        L1a0:
            if (r12 != 0) goto L191
            goto L193
        L1a3:
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r8 = r8.getResources()
            r12 = 2131427358(0x7f0b001e, float:1.847633E38)
            int r8 = r8.getInteger(r12)
            android.content.Context r12 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r12 = r12.getResources()
            r28 = r2
            r2 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r2 = r12.getInteger(r2)
            android.content.Context r12 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r12 = r12.getResources()
            r9 = 2131427361(0x7f0b0021, float:1.8476336E38)
            int r9 = r12.getInteger(r9)
            r12 = 5
            if (r10 == r12) goto L1dd
            r9 = 12
            if (r10 == r9) goto L1de
            r8 = r2
            goto L1de
        L1dd:
            r8 = r9
        L1de:
            if (r10 == r4) goto L2e2
            r2 = 18
            if (r10 == r2) goto L2d8
            if (r10 == r11) goto L2be
            r2 = 7
            if (r10 == r2) goto L2b0
            r2 = 201(0xc9, float:2.82E-43)
            if (r10 == r2) goto L2a6
            r2 = 202(0xca, float:2.83E-43)
            if (r10 == r2) goto L29c
            switch(r10) {
                case 9: goto L2b0;
                case 10: goto L292;
                case 11: goto L27d;
                case 12: goto L210;
                case 13: goto L2b0;
                case 14: goto L2e2;
                default: goto L1f4;
            }
        L1f4:
            switch(r10) {
                case 20: goto L207;
                case 21: goto L2b0;
                case 22: goto L2e2;
                case 23: goto L2e2;
                case 24: goto L2e2;
                case 25: goto L2e2;
                default: goto L1f7;
            }
        L1f7:
            switch(r10) {
                case 397: goto L292;
                case 398: goto L292;
                case 399: goto L2b0;
                case 400: goto L29c;
                case 401: goto L2b0;
                default: goto L1fa;
            }
        L1fa:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r2 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r5 = r1.getContext()
            float r6 = (float) r8
            r2.<init>(r6, r5)
        L204:
            r11 = r2
            goto L406
        L207:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L210:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r26 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r27 = r1.getContext()
            float r2 = (float) r8
            float r5 = (float) r5
            float r2 = r2 / r5
            android.content.Context r5 = r1.getContext()
            if (r5 != 0) goto L221
            r6 = 0
            goto L22c
        L221:
            android.content.res.Resources r6 = r5.getResources()
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r6 = r6.getDimensionPixelSize(r7)
        L22c:
            if (r5 != 0) goto L230
            r5 = 0
            goto L23b
        L230:
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2131165588(0x7f070194, float:1.7945397E38)
            int r5 = r5.getDimensionPixelSize(r7)
        L23b:
            int r29 = r6 - r5
            android.content.Context r5 = r1.getContext()
            if (r5 != 0) goto L245
            r5 = 0
            goto L268
        L245:
            android.content.res.Resources r6 = r5.getResources()
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r6 = r6.getDimensionPixelSize(r7)
            boolean r7 = com.apple.android.music.utils.f1.j(r5)
            if (r7 == 0) goto L265
            int r6 = r6 / 2
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2131165588(0x7f070194, float:1.7945397E38)
            int r5 = r5.getDimensionPixelSize(r7)
        L263:
            int r5 = r5 + r6
            goto L268
        L265:
            int r5 = r6 / 2
            goto L263
        L268:
            java.lang.Integer r34 = java.lang.Integer.valueOf(r5)
            r32 = 0
            r33 = -1
            r30 = 0
            r31 = -1
            r28 = r2
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35)
        L279:
            r11 = r26
            goto L406
        L27d:
            float r2 = (float) r6
            float r5 = (float) r7
            float r2 = r2 / r5
            r5 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.max(r2, r5)
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r5 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r6 = r1.getContext()
            r5.<init>(r2, r6)
            r11 = r5
            goto L406
        L292:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L29c:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L2a6:
            androidx.recyclerview.widget.GridLayoutManager r2 = new androidx.recyclerview.widget.GridLayoutManager
            r1.getContext()
            r2.<init>(r8)
            goto L204
        L2b0:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r2 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r5 = r1.getContext()
            float r6 = (float) r6
            float r6 = r6 / r24
            r2.<init>(r6, r5)
            goto L204
        L2be:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r26 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r27 = r1.getContext()
            float r2 = (float) r8
            float r5 = (float) r5
            float r28 = r2 / r5
            r31 = -1
            r32 = 0
            r29 = -1
            r30 = 0
            r33 = -1
            r34 = 0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34, r35)
            goto L279
        L2d8:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L2e2:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r2 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r6 = r1.getContext()
            float r7 = (float) r8
            float r5 = (float) r5
            float r7 = r7 / r5
            r2.<init>(r7, r6)
            goto L204
        L2f0:
            r28 = r2
            int r2 = r3.getItemCount()
            if (r2 <= 0) goto L308
            r2 = 0
            com.apple.android.music.model.CollectionItemView r5 = r3.getItemAtIndex(r2)
            com.apple.android.music.i0 r2 = com.apple.android.music.EnumC3607i0.e(r5)
            com.apple.android.music.i0 r5 = com.apple.android.music.EnumC3607i0.SQUARE
            if (r2 != r5) goto L306
            goto L308
        L306:
            r2 = 0
            goto L309
        L308:
            r2 = r4
        L309:
            r5 = 1077936128(0x40400000, float:3.0)
            if (r10 == r4) goto L3f4
            r12 = 5
            if (r10 == r12) goto L33b
            r6 = 7
            if (r10 == r6) goto L3d4
            r6 = 201(0xc9, float:2.82E-43)
            if (r10 == r6) goto L3c8
            r6 = 202(0xca, float:2.83E-43)
            if (r10 == r6) goto L3be
            switch(r10) {
                case 9: goto L3d4;
                case 10: goto L3b4;
                case 11: goto L3d4;
                case 12: goto L349;
                case 13: goto L3d4;
                case 14: goto L3d4;
                default: goto L31e;
            }
        L31e:
            switch(r10) {
                case 18: goto L33f;
                case 19: goto L33b;
                case 20: goto L331;
                case 21: goto L3d4;
                default: goto L321;
            }
        L321:
            switch(r10) {
                case 397: goto L3b4;
                case 398: goto L3b4;
                case 399: goto L3d4;
                case 400: goto L3be;
                case 401: goto L3d4;
                default: goto L324;
            }
        L324:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r2 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r5 = r1.getContext()
            r6 = r24
            r2.<init>(r6, r5)
            goto L204
        L331:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L33b:
            r6 = r24
            goto L3e1
        L33f:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L349:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r26 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r2 = r1.getContext()
            android.content.Context r5 = r1.getContext()
            if (r5 != 0) goto L357
            r6 = 0
            goto L362
        L357:
            android.content.res.Resources r6 = r5.getResources()
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r6 = r6.getDimensionPixelSize(r7)
        L362:
            if (r5 != 0) goto L366
            r5 = 0
            goto L371
        L366:
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2131165588(0x7f070194, float:1.7945397E38)
            int r5 = r5.getDimensionPixelSize(r7)
        L371:
            int r29 = r6 - r5
            android.content.Context r5 = r1.getContext()
            if (r5 != 0) goto L37b
            r5 = 0
            goto L39e
        L37b:
            android.content.res.Resources r6 = r5.getResources()
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r6 = r6.getDimensionPixelSize(r7)
            boolean r7 = com.apple.android.music.utils.f1.j(r5)
            if (r7 == 0) goto L39b
            int r6 = r6 / 2
            android.content.res.Resources r5 = r5.getResources()
            r7 = 2131165588(0x7f070194, float:1.7945397E38)
            int r5 = r5.getDimensionPixelSize(r7)
        L399:
            int r5 = r5 + r6
            goto L39e
        L39b:
            int r5 = r6 / 2
            goto L399
        L39e:
            java.lang.Integer r30 = java.lang.Integer.valueOf(r5)
            java.lang.String r5 = "context"
            kotlin.jvm.internal.l.g(r2, r5)
            r28 = 1065353216(0x3f800000, float:1.0)
            r31 = 256(0x100, float:3.59E-43)
            r27 = r2
            r26.<init>(r27, r28, r29, r30, r31)
            r2 = r26
            goto L204
        L3b4:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L3be:
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r1.getContext()
            r2.<init>(r4)
            goto L204
        L3c8:
            androidx.recyclerview.widget.GridLayoutManager r2 = new androidx.recyclerview.widget.GridLayoutManager
            r1.getContext()
            r5 = r28
            r2.<init>(r5)
            goto L204
        L3d4:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r2 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r5 = r1.getContext()
            r6 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r6, r5)
            goto L204
        L3e1:
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r7 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r8 = r1.getContext()
            if (r22 == 0) goto L3ed
            if (r2 != 0) goto L3ed
            r12 = r5
            goto L3ee
        L3ed:
            r12 = r6
        L3ee:
            r7.<init>(r12, r8)
            r2 = r7
            goto L204
        L3f4:
            r6 = r24
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r2 = new com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            android.content.Context r7 = r1.getContext()
            if (r22 == 0) goto L400
            r12 = r5
            goto L401
        L400:
            r12 = r6
        L401:
            r2.<init>(r12, r7)
            goto L204
        L406:
            boolean r2 = r11 instanceof com.apple.android.music.common.SnappyGridLayoutManager
            if (r2 == 0) goto L534
            int r2 = r3.getItemCount()
            if (r2 <= 0) goto L534
            boolean r2 = r0.n(r3)
            android.util.DisplayMetrics r6 = com.apple.android.music.utils.f1.g()
            int r6 = r6.widthPixels
            int r6 = com.apple.android.music.common.SnappyGridLayoutManager.f40653Y
            r6 = 0
            float r7 = (float) r6
            float r8 = r7 / r7
            float r8 = r8 - r7
            int r7 = (int) r8
            r8 = 1073741824(0x40000000, float:2.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r8)
            r8 = 1073741823(0x3fffffff, float:1.9999999)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r6)
            if (r2 == 0) goto L44a
            boolean r6 = r3 instanceof com.apple.android.music.model.ItemWrapper
            if (r6 == 0) goto L44a
            r6 = r3
            com.apple.android.music.model.ItemWrapper r6 = (com.apple.android.music.model.ItemWrapper) r6
            com.apple.android.music.model.CollectionItemView r9 = r6.getSourceItem()
            boolean r9 = r9 instanceof com.apple.android.music.model.PageModule
            if (r9 == 0) goto L44a
            com.apple.android.music.model.CollectionItemView r6 = r6.getSourceItem()
            com.apple.android.music.model.PageModule r6 = (com.apple.android.music.model.PageModule) r6
            r9 = 4
            r6.setTrackChartViewItemCount(r9)
        L44a:
            if (r2 != 0) goto L47c
            r2 = 0
            com.apple.android.music.model.CollectionItemView r6 = r3.getItemAtIndex(r2)
            int r2 = r14.a(r6)
            if (r2 == 0) goto L46d
            android.widget.FrameLayout r9 = new android.widget.FrameLayout
            android.content.Context r12 = r1.getContext()
            r9.<init>(r12)
            android.content.Context r12 = r1.getContext()
            android.view.LayoutInflater r12 = android.view.LayoutInflater.from(r12)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r12, r2, r9, r4, r0)
            goto L46e
        L46d:
            r2 = 0
        L46e:
            r9 = 92
            r2.j0(r9, r6)
            boolean r9 = r6 instanceof com.apple.android.music.model.PageModule
            if (r9 == 0) goto L4b3
            int r23 = r6.getKind()
            goto L4b3
        L47c:
            r2 = 0
            java.util.List r6 = r3.getGroupedCollectionItemAtIndex(r2)
            java.lang.Object r6 = r6.get(r2)
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            int r2 = r14.a(r6)
            if (r2 == 0) goto L4a3
            android.widget.FrameLayout r6 = new android.widget.FrameLayout
            android.content.Context r9 = r1.getContext()
            r6.<init>(r9)
            android.content.Context r9 = r1.getContext()
            android.view.LayoutInflater r9 = android.view.LayoutInflater.from(r9)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r9, r2, r6, r4, r0)
            goto L4a4
        L4a3:
            r2 = 0
        L4a4:
            r6 = 45
            r2.j0(r6, r0)
            r6 = 85
            r9 = 0
            java.util.List r12 = r3.getGroupedCollectionItemAtIndex(r9)
            r2.j0(r6, r12)
        L4b3:
            r2.n()
            android.view.View r2 = r2.f30564d
            boolean r6 = r2 instanceof android.view.ViewGroup
            if (r6 == 0) goto L51f
            r6 = r2
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r12 = r6.getChildCount()
            r16 = r4
            r4 = 0
        L4cb:
            if (r4 >= r12) goto L4d7
            android.view.View r5 = r6.getChildAt(r4)
            r9.add(r5)
            int r4 = r4 + 1
            goto L4cb
        L4d7:
            r4 = 0
        L4d8:
            int r5 = r9.size()
            if (r4 >= r5) goto L51f
            java.lang.Object r5 = r9.get(r4)
            android.view.View r5 = (android.view.View) r5
            boolean r6 = r5 instanceof android.widget.TextView
            if (r6 == 0) goto L4fd
            r6 = r5
            android.widget.TextView r6 = (android.widget.TextView) r6
            int r12 = r6.getMaxLines()
            r17 = r4
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r12 == r4) goto L502
            r5 = 2132018755(0x7f140643, float:1.9675826E38)
            r6.setText(r5)
            goto L51c
        L4fd:
            r17 = r4
            r4 = 2147483647(0x7fffffff, float:NaN)
        L502:
            boolean r6 = r5 instanceof android.view.ViewGroup
            if (r6 == 0) goto L51c
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            int r6 = r5.getChildCount()
            r12 = 0
        L50d:
            if (r12 >= r6) goto L51c
            android.view.View r4 = r5.getChildAt(r12)
            r9.add(r4)
            int r12 = r12 + 1
            r4 = 2147483647(0x7fffffff, float:NaN)
            goto L50d
        L51c:
            int r4 = r17 + 1
            goto L4d8
        L51f:
            r2.measure(r7, r8)
            int r2 = r2.getMeasuredHeight()
            r9 = 0
            int r2 = java.lang.Math.max(r9, r2)
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            r4.height = r2
        L531:
            r12 = r23
            goto L536
        L534:
            r9 = 0
            goto L531
        L536:
            androidx.paging.T$d$a r2 = new androidx.paging.T$d$a
            r2.<init>()
            r2.f32621d = r9
            r4 = 5
            r2.b(r4)
            androidx.paging.T$d r5 = r2.a()
            int r2 = r0.g()
            if (r15 == 0) goto L553
            r4 = r3
            com.apple.android.music.model.PageModule r4 = (com.apple.android.music.model.PageModule) r4
            boolean r4 = r0.w(r4)
            r9 = r4
        L553:
            boolean r4 = r0.n(r3)
            if (r4 == 0) goto L579
            Z6.g r4 = new Z6.g
            android.content.Context r6 = r1.getContext()
            f8.d r7 = p119f8.d.f58007a
            r4.<init>(r6, r14, r7)
            Z7.h r6 = new Z7.h
            if (r9 == 0) goto L569
            goto L56c
        L569:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L56c:
            r6.<init>()
            r6.f28247a = r3
            r6.f28248b = r2
        L573:
            r36 = r6
            r6 = r4
            r4 = r36
            goto L588
        L579:
            Z6.e r4 = new Z6.e
            android.content.Context r6 = r1.getContext()
            r4.<init>(r6, r14)
            Z7.f r6 = new Z7.f
            r6.<init>(r3, r9, r2)
            goto L573
        L588:
            androidx.paging.h r2 = r4.a()
            java.lang.String r7 = "dataSource"
            kotlin.jvm.internal.l.g(r2, r7)
            Nj.k0 r28 = Nj.C1708k0.f13636a
            Xj.c r7 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            androidx.paging.u r8 = new androidx.paging.u
            r8.<init>(r7, r2)
            int r2 = r5.f32614a
            r8.a(r2)
            int r2 = androidx.paging.T.f32604k
            Oj.e r2 = Uj.q.f22955a
            Oj.e r26 = r2.z0()
            r29 = 0
            r33 = 0
            r31 = 0
            r30 = r5
            r27 = r7
            r32 = r8
            androidx.paging.g r9 = androidx.paging.T.c.a(r26, r27, r28, r29, r30, r31, r32, r33)
            androidx.paging.a<T> r2 = r6.f20916d
            r2.d(r9)
            android.content.Context r2 = r1.getContext()
            com.apple.android.music.common.R0 r14 = r0.f(r2, r3)
            q8.G0$a r2 = new q8.G0$a
            r7 = r40
            r8 = r43
            r5 = r30
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            com.apple.android.music.common.r r14 = (com.apple.android.music.common.r) r14
            r14.l(r2)
            r14.i0(r3)
            r6.f28192g = r14
            r6.l = r14
            android.content.Context r2 = r1.getContext()
            r6.f28193h = r0
            com.apple.android.music.common.R0 r4 = r6.f28192g
            if (r4 != 0) goto L5f6
            com.apple.android.music.common.R0 r0 = r0.f(r2, r3)
            r6.f28192g = r0
            if (r0 != 0) goto L5f6
            com.apple.android.music.common.r r0 = new com.apple.android.music.common.r
            r0.<init>(r2, r3)
            r6.f28192g = r0
        L5f6:
            r6.f28194i = r12
            r0 = r25
            r6.f28196k = r0
            com.apple.android.music.common.R0 r0 = r6.f28192g
            if (r0 == 0) goto L603
            r0.p(r13)
        L603:
            boolean r0 = r11 instanceof com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager
            if (r0 == 0) goto L637
            boolean r0 = r1 instanceof com.apple.android.music.common.recyclerview.AbsolutePeekCarousel
            if (r0 == 0) goto L637
            r0 = r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r0 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r0
            com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager r11 = (com.apple.android.music.common.recyclerview.CarouselConfiguringLayoutManager) r11
            float r2 = r11.f41713M
            r0.setNumViewsToShowOnScreen(r2)
            java.lang.Integer r2 = r11.f41719X
            if (r2 == 0) goto L620
            int r2 = r2.intValue()
            r0.setPeek(r2)
        L620:
            com.airbnb.epoxy.Carousel$b r12 = new com.airbnb.epoxy.Carousel$b
            int r2 = r11.f41717V
            int r3 = r11.f41718W
            int r13 = r11.f41714Q
            int r14 = r11.f41715T
            int r15 = r11.f41716U
            r16 = r2
            r17 = r3
            r12.<init>(r13, r14, r15, r16, r17)
            r0.setPadding(r12)
            goto L645
        L637:
            r1.setLayoutManager(r11)
            r2 = 18
            if (r10 != r2) goto L645
            androidx.recyclerview.widget.RecyclerView$t r0 = r1.getRecycledViewPool()
            r0.a()
        L645:
            r1.setAdapter(r6)
            return
    }

    public static boolean F(com.apple.android.music.mediaapi.models.MediaEntity r5, boolean r6) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            int r1 = r5.getContentType()
            boolean r1 = F9.o.u(r1)
            boolean r2 = p202ja.L0.d()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            r4 = 1
            if (r3 == 0) goto L23
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r5.getLibraryAttributes()
            boolean r3 = r3.isDownloaded()
            if (r3 == 0) goto L23
            r3 = r4
            goto L24
        L23:
            r3 = r0
        L24:
            if (r1 == 0) goto L2e
            if (r2 != 0) goto L2e
            boolean r2 = r5.isExplicit()
            if (r2 != 0) goto L3a
        L2e:
            if (r1 == 0) goto L34
            if (r6 == 0) goto L34
            if (r3 == 0) goto L3a
        L34:
            boolean r5 = r5.isAvailable()
            if (r5 != 0) goto L3b
        L3a:
            return r4
        L3b:
            return r0
    }

    public static boolean G(com.apple.android.music.model.CollectionItemView r3) {
            boolean r0 = r3 instanceof com.apple.android.music.model.SocialProfile
            r1 = 0
            if (r0 == 0) goto L1e
            com.apple.android.music.model.SocialProfile r3 = (com.apple.android.music.model.SocialProfile) r3
            boolean r0 = r3.isVerified
            r2 = 1
            if (r0 == 0) goto L11
            java.lang.String r0 = r3.networkBadgeUrl
            if (r0 != 0) goto L11
            return r2
        L11:
            boolean r0 = r3.isPrivate
            if (r0 == 0) goto L1e
            com.apple.android.music.model.SocialProfileStatus r3 = r3.getSocialProfileFollowStatus()
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            if (r3 != r0) goto L1e
            return r2
        L1e:
            return r1
    }

    public static void a(android.view.View r2, java.lang.String r3) {
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            boolean r1 = r0 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r1 == 0) goto Lf
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            r0.f30202G = r3
            r2.setLayoutParams(r0)
        Lf:
            return
    }

    public static int b(com.apple.android.music.model.CollectionItemView r3) {
            boolean r0 = r3 instanceof com.apple.android.music.model.PageModule
            r1 = 0
            if (r0 == 0) goto L27
            com.apple.android.music.model.PageModule r3 = (com.apple.android.music.model.PageModule) r3
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = r3.getSeparatorOverride()
            if (r0 == 0) goto L27
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = r3.getSeparatorOverride()
            com.apple.android.music.model.PageModule$SeparatorOverride r2 = com.apple.android.music.model.PageModule.SeparatorOverride.HIDDEN
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L25
            com.apple.android.music.model.PageModule$SeparatorOverride r3 = r3.getSeparatorOverride()
            com.apple.android.music.model.PageModule$SeparatorOverride r0 = com.apple.android.music.model.PageModule.SeparatorOverride.HIDE
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L27
        L25:
            r3 = 4
            return r3
        L27:
            return r1
    }

    public static float c(float r1, android.content.Context r2) {
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r2 = r2.getDimension(r0)
            float r2 = r2 - r1
            return r2
    }

    public static int d(com.apple.android.music.model.SocialProfileStatus r1) {
            int[] r0 = q8.G0.b.f69979a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L2b
            r0 = 2
            if (r1 == r0) goto L27
            r0 = 3
            if (r1 == r0) goto L23
            r0 = 4
            if (r1 == r0) goto L1f
            r0 = 5
            if (r1 == r0) goto L1b
            r1 = 2132019888(0x7f140ab0, float:1.9678124E38)
            return r1
        L1b:
            r1 = 2132019887(0x7f140aaf, float:1.9678122E38)
            return r1
        L1f:
            r1 = 2132019884(0x7f140aac, float:1.9678115E38)
            return r1
        L23:
            r1 = 2132019885(0x7f140aad, float:1.9678118E38)
            return r1
        L27:
            r1 = 2132019886(0x7f140aae, float:1.967812E38)
            return r1
        L2b:
            r1 = 2132019889(0x7f140ab1, float:1.9678126E38)
            return r1
    }

    public static int e(com.apple.android.music.model.CollectionItemView r1) {
            boolean r0 = r1 instanceof com.apple.android.music.model.SocialProfile
            if (r0 == 0) goto L16
            com.apple.android.music.model.SocialProfile r1 = (com.apple.android.music.model.SocialProfile) r1
            boolean r0 = r1.isVerified
            if (r0 == 0) goto Le
            r1 = 2131232828(0x7f08083c, float:1.8081776E38)
            return r1
        Le:
            boolean r1 = r1.isPrivate
            if (r1 == 0) goto L16
            r1 = 2131232822(0x7f080836, float:1.8081764E38)
            return r1
        L16:
            r1 = 0
            return r1
    }

    public static java.lang.String f(android.content.Context r1, int r2, com.apple.android.music.model.SocialProfileStatus r3, int r4, java.lang.String r5) {
            r0 = 37
            if (r2 != r0) goto L32
            r2 = -1
            if (r4 == r2) goto L2a
            if (r4 == 0) goto L21
            r2 = 1
            if (r4 == r2) goto Ld
            goto L37
        Ld:
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            if (r3 != r2) goto L19
            r2 = 2132019885(0x7f140aad, float:1.9678118E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L19:
            r2 = 2132019886(0x7f140aae, float:1.967812E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L21:
            int r2 = d(r3)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L2a:
            r2 = 2132019888(0x7f140ab0, float:1.9678124E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L32:
            r1 = 13
            if (r2 != r1) goto L37
            return r5
        L37:
            r1 = 0
            return r1
    }

    public static java.lang.String g(android.content.Context r3, com.apple.android.music.model.CollectionItemView r4) {
            int r0 = r4.getContentType()
            r1 = 37
            r2 = 0
            if (r0 != r1) goto L5d
            com.apple.android.music.model.SocialProfile r4 = (com.apple.android.music.model.SocialProfile) r4
            java.lang.String r0 = r4.getSubTitle()
            if (r0 == 0) goto L37
            java.lang.String r0 = r4.getSubTitle()
            r1 = 2132017444(0x7f140124, float:1.9673167E38)
            java.lang.String r1 = r3.getString(r1)
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto L27
            java.lang.String r3 = r4.getSubTitle()
            return r3
        L27:
            java.lang.String r4 = r4.getSubTitle()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r0 = 2132019864(0x7f140a98, float:1.9678075E38)
            java.lang.String r3 = r3.getString(r0, r4)
            return r3
        L37:
            java.lang.String r0 = r4.getSecondarySubTitle()
            if (r0 == 0) goto L42
            java.lang.String r3 = r4.getSecondarySubTitle()
            return r3
        L42:
            java.lang.String r0 = r4.getCaption()
            if (r0 == 0) goto L4d
            java.lang.String r3 = r4.getCaption()
            return r3
        L4d:
            boolean r4 = r4.isPrivate
            if (r4 == 0) goto L5d
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2132019839(0x7f140a7f, float:1.9678024E38)
            java.lang.String r3 = r3.getString(r4)
            return r3
        L5d:
            return r2
    }

    public static boolean h(java.lang.String r1, com.apple.android.music.model.CollectionItemView r2) {
            boolean r0 = r2 instanceof com.apple.android.music.model.extensions.Delegator
            if (r0 == 0) goto La
            com.apple.android.music.model.extensions.Delegator r2 = (com.apple.android.music.model.extensions.Delegator) r2
            java.lang.Object r2 = r2.getDelegate()
        La:
            boolean r0 = r2 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r0 == 0) goto L32
            com.apple.android.music.model.PlaylistCollectionItem r2 = (com.apple.android.music.model.PlaylistCollectionItem) r2
            boolean r0 = r2.isSmart()
            if (r0 != 0) goto L32
            boolean r0 = r2.isSmartGenius()
            if (r0 != 0) goto L32
            boolean r0 = r2.isHasCloudArtwork()
            if (r0 != 0) goto L32
            if (r1 != 0) goto L32
            java.lang.String r1 = r2.getArtworkToken()
            if (r1 != 0) goto L32
            boolean r1 = r2.isFolder()
            if (r1 != 0) goto L32
            r1 = 1
            return r1
        L32:
            r1 = 0
            return r1
    }

    public static boolean i() {
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            if (r0 == 0) goto Lf
            boolean r0 = r0.isInvoiceSettingsEnabled()
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            return r0
        Lf:
            r0 = 1
            return r0
    }

    public static boolean j(com.apple.android.music.model.CollectionItemView r7) {
            boolean r0 = r7 instanceof com.apple.android.music.model.PageModule
            r1 = 0
            if (r0 == 0) goto L76
            r0 = r7
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            int r7 = r7.getContentType()
            r2 = 11
            r3 = 1
            if (r7 != r2) goto L24
            java.util.List r7 = r0.getContentItems()
            int r7 = r7.size()
            java.util.List r2 = r0.getContentIds()
            int r2 = r2.size()
            if (r7 >= r2) goto L24
            return r3
        L24:
            int r7 = r0.getKind()
            r2 = 326(0x146, float:4.57E-43)
            if (r7 != r2) goto L5b
            java.lang.String r7 = r0.getRoomUrl()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L37
            return r1
        L37:
            int r7 = r0.getTotalItemCount()
            r2 = r1
        L3c:
            if (r2 >= r7) goto L5b
            com.apple.android.music.model.CollectionItemView r4 = r0.getItemAtIndex(r2)
            boolean r5 = r4 instanceof com.apple.android.music.model.RadioStation
            if (r5 == 0) goto L58
            r5 = r4
            com.apple.android.music.model.RadioStation r5 = (com.apple.android.music.model.RadioStation) r5
            com.apple.android.music.model.RadioStation$StreamType r5 = r5.getStreamType()
            com.apple.android.music.model.RadioStation$StreamType r6 = com.apple.android.music.model.RadioStation.StreamType.HLS
            if (r5 != r6) goto L58
            java.lang.String r4 = r4.getStationProviderName()
            if (r4 == 0) goto L58
            return r1
        L58:
            int r2 = r2 + 1
            goto L3c
        L5b:
            java.util.List r7 = r0.getContentIds()
            if (r7 == 0) goto L75
            java.util.List r7 = r0.getContentIds()
            int r7 = r7.size()
            r2 = 8
            if (r7 > r2) goto L75
            java.util.List r7 = r0.getContentIds()
            r7.size()
            return r1
        L75:
            return r3
        L76:
            return r1
    }

    public static void k(android.view.View r2, java.lang.String r3) {
            if (r2 == 0) goto L21
            r0 = 2131362213(0x7f0a01a5, float:1.83442E38)
            android.view.View r2 = r2.findViewById(r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setText(r3)
            java.util.Locale r0 = java.util.Locale.getDefault()
            r0.getLanguage()
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            q8.H0 r1 = new q8.H0
            r1.<init>(r2, r3)
            r0.addOnGlobalLayoutListener(r1)
        L21:
            return
    }

    public static boolean l(com.apple.android.music.model.CollectionItemView r1) {
            r1.getContentType()
            boolean r0 = r1 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto L10
            r0 = r1
            com.apple.android.music.model.PageModule r0 = (com.apple.android.music.model.PageModule) r0
            java.lang.String r0 = r0.getTag()
            if (r0 != 0) goto L16
        L10:
            java.lang.String r1 = r1.getTitle()
            if (r1 != 0) goto L18
        L16:
            r1 = 1
            return r1
        L18:
            r1 = 0
            return r1
    }

    public static void m(p338q8.InterfaceC6171w0 r16, android.view.View r17, java.lang.String r18, com.apple.android.music.model.CollectionItemView r19, p199j7.a r20, com.apple.android.music.EnumC3607i0 r21, java.lang.String[] r22, java.lang.Integer r23, q8.G0.c r24, float r25, com.apple.android.music.model.ArtworkVariantType r26) {
            r0 = r17
            r3 = r19
            r1 = r21
            r2 = r22
            r16.getClass()
            p179i7.k.a(r0)
            boolean r4 = r0 instanceof com.apple.android.music.common.CustomImageView
            if (r4 == 0) goto L19
            r4 = r0
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            r4.k()
            goto L32
        L19:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            Xc.i r5 = com.bumptech.glide.c.b(r4)
            com.bumptech.glide.l r4 = r5.c(r4)
            r4.getClass()
            com.bumptech.glide.l$b r5 = new com.bumptech.glide.l$b
            r5.<init>(r0)
            r4.n(r5)
        L32:
            int r4 = r0.getVisibility()
            r5 = 8
            if (r4 != r5) goto L3c
            goto L186
        L3c:
            boolean r4 = r0 instanceof com.apple.android.music.common.InterfaceC3450b
            r5 = 1
            if (r4 == 0) goto L140
            r4 = r0
            com.apple.android.music.common.b r4 = (com.apple.android.music.common.InterfaceC3450b) r4
            r6 = 0
            r4.setImageDrawable(r6)
            if (r23 == 0) goto L4f
            int r6 = r23.intValue()
            goto L52
        L4f:
            r6 = 2131232650(0x7f08078a, float:1.8081415E38)
        L52:
            r7 = 0
            if (r1 == 0) goto L63
            com.apple.android.music.i0 r8 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r1 != r8) goto L60
            r4.setCircularImage(r5)
            r0.setClipToOutline(r5)
            goto L63
        L60:
            r4.setCircularImage(r7)
        L63:
            r8 = r16
            if (r3 == 0) goto L7f
            int r6 = r8.b(r3)
            if (r1 != 0) goto L7f
            com.apple.android.music.i0 r1 = com.apple.android.music.EnumC3607i0.e(r3)
            com.apple.android.music.i0 r9 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r1 != r9) goto L7c
            r4.setCircularImage(r5)
            r0.setClipToOutline(r5)
            goto L7f
        L7c:
            r4.setCircularImage(r7)
        L7f:
            boolean r0 = r3 instanceof com.apple.android.music.model.Playlist
            if (r0 == 0) goto Lf6
            r0 = r3
            com.apple.android.music.model.Playlist r0 = (com.apple.android.music.model.Playlist) r0
            java.util.Map r1 = r0.getAllArtworkTokens()
            r0.getTitle()
            r0.isUserCreatedPlaylist()
            java.util.Map r9 = r0.getAllArtworkTokens()
            java.util.Objects.toString(r9)
            long r9 = r0.getPersistentId()
            if (r26 == 0) goto La0
            r11 = r26
            goto La2
        La0:
            com.apple.android.music.model.ArtworkVariantType r11 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
        La2:
            java.util.Set r12 = r1.keySet()
            java.util.Iterator r12 = r12.iterator()
            r13 = r7
        Lab:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto Le5
            java.lang.Object r14 = r12.next()
            com.apple.android.music.model.ArtworkVariantType r14 = (com.apple.android.music.model.ArtworkVariantType) r14
            java.lang.Object r15 = r1.get(r14)
            java.lang.String r15 = (java.lang.String) r15
            java.lang.String r15 = com.apple.android.music.common.N.q(r9, r15, r11)
            java.util.Objects.toString(r14)
            if (r15 == 0) goto Le0
            r23 = r7
            i7.j r7 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> Ld9
            java.lang.String r7 = r7.q(r15)     // Catch: java.io.IOException -> Ld9
            com.apple.android.music.model.ArtworkVariantType r15 = com.apple.android.music.model.ArtworkVariantType.DEFAULT     // Catch: java.io.IOException -> Ld9
            if (r14 != r15) goto Ld5
            if (r7 == 0) goto Ld5
            r13 = r5
        Ld5:
            java.util.Objects.toString(r14)     // Catch: java.io.IOException -> Ld9
            goto Le2
        Ld9:
            r0.getTitle()
            java.util.Objects.toString(r14)
            goto Le2
        Le0:
            r23 = r7
        Le2:
            r7 = r23
            goto Lab
        Le5:
            r23 = r7
            boolean r0 = r0.isUserCreatedPlaylist()
            if (r0 == 0) goto Lf2
            if (r13 != 0) goto Lf2
            com.apple.android.music.model.ArtworkVariantType r0 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            goto Lf4
        Lf2:
            r0 = r26
        Lf4:
            r7 = r0
            goto Lfa
        Lf6:
            r23 = r7
            r7 = r26
        Lfa:
            boolean r0 = h(r18, r19)
            if (r0 != 0) goto L107
            if (r3 != 0) goto L10a
            if (r2 == 0) goto L10a
            int r0 = r2.length
            if (r0 <= r5) goto L10a
        L107:
            r1 = r4
            r4 = r6
            goto L118
        L10a:
            r2 = r18
            r5 = r20
            r1 = r4
            r4 = r6
            r0 = r8
            r6 = r24
            com.apple.android.music.common.G.f(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L186
        L118:
            if (r2 == 0) goto L13a
            int r0 = r2.length
            if (r0 <= 0) goto L13a
            java.util.HashSet r0 = new java.util.HashSet
            java.util.List r6 = java.util.Arrays.asList(r2)
            r0.<init>(r6)
            int r0 = r0.size()
            if (r0 > r5) goto L13a
            int r0 = r2.length
            r5 = 2
            if (r0 <= r5) goto L13a
            r0 = r2[r23]
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r6 = r24
            r2 = r0
            goto L13c
        L13a:
            r6 = r24
        L13c:
            com.apple.android.music.common.G.e(r1, r2, r3, r4, r6)
            goto L186
        L140:
            r2 = r18
            if (r2 == 0) goto L186
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L186
            boolean r1 = r0 instanceof android.widget.ImageView
            if (r1 == 0) goto L186
            r1 = 0
            int r1 = (r25 > r1 ? 1 : (r25 == r1 ? 0 : -1))
            if (r1 <= 0) goto L179
            com.bumptech.glide.l r1 = com.bumptech.glide.c.e(r0)
            com.bumptech.glide.k r1 = r1.s(r2)
            Rc.z r2 = new Rc.z
            int r3 = java.lang.Math.round(r25)
            r2.<init>(r3)
            ad.h r3 = new ad.h
            r3.<init>()
            ad.a r2 = r3.E(r2, r5)
            ad.h r2 = (p015ad.h) r2
            com.bumptech.glide.k r1 = r1.J(r2)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1.O(r0)
            return
        L179:
            com.bumptech.glide.l r1 = com.bumptech.glide.c.e(r0)
            com.bumptech.glide.k r1 = r1.s(r2)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1.O(r0)
        L186:
            return
    }

    public static void n(p338q8.InterfaceC6171w0 r15, android.view.View r16, java.lang.String r17, java.lang.String[] r18, java.lang.String r19, boolean r20, p199j7.a r21, com.apple.android.music.EnumC3607i0 r22, java.lang.Integer r23, int r24, boolean r25) {
            r5 = r16
            r0 = r18
            r1 = r19
            r2 = r22
            r3 = r24
            p179i7.k.a(r5)
            boolean r4 = r5 instanceof com.apple.android.music.common.CustomImageView
            if (r4 == 0) goto L18
            r4 = r5
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            r4.k()
            goto L31
        L18:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            Xc.i r6 = com.bumptech.glide.c.b(r4)
            com.bumptech.glide.l r4 = r6.c(r4)
            r4.getClass()
            com.bumptech.glide.l$b r6 = new com.bumptech.glide.l$b
            r6.<init>(r5)
            r4.n(r6)
        L31:
            r7 = 2131362781(0x7f0a03dd, float:1.8345352E38)
            java.lang.Object r4 = r5.getTag(r7)
            boolean r6 = r4 instanceof Ah.b
            if (r6 == 0) goto L41
            Ah.b r4 = (Ah.b) r4
            r4.dispose()
        L41:
            int r4 = r5.getVisibility()
            r6 = 8
            if (r4 != r6) goto L4b
            goto L160
        L4b:
            boolean r4 = r5 instanceof com.apple.android.music.common.InterfaceC3450b
            if (r4 == 0) goto L144
            r4 = r5
            com.apple.android.music.common.b r4 = (com.apple.android.music.common.InterfaceC3450b) r4
            r6 = 0
            r4.setImageDrawable(r6)
            r8 = 1
            r9 = 0
            if (r2 == 0) goto L68
            com.apple.android.music.i0 r10 = com.apple.android.music.EnumC3607i0.CIRCLE
            if (r2 != r10) goto L65
            r4.setCircularImage(r8)
            r5.setClipToOutline(r8)
            goto L68
        L65:
            r4.setCircularImage(r9)
        L68:
            if (r25 != 0) goto L76
            if (r23 == 0) goto L71
            int r10 = r23.intValue()
            goto L77
        L71:
            int r10 = r15.t(r3)
            goto L77
        L76:
            r10 = r9
        L77:
            r11 = 6
            if (r2 != 0) goto L8f
            if (r3 == r11) goto L8c
            r2 = 11
            if (r3 == r2) goto L8c
            r2 = 37
            if (r3 == r2) goto L8c
            r2 = 45
            if (r3 == r2) goto L8c
            r4.setCircularImage(r9)
            goto L8f
        L8c:
            r4.setCircularImage(r8)
        L8f:
            r2 = 0
            if (r17 == 0) goto Lb2
            if (r21 != 0) goto L99
            j7.a r0 = com.apple.android.music.common.G.b(r3)
            goto L9b
        L99:
            r0 = r21
        L9b:
            r1 = 0
            com.apple.android.music.model.ArtworkVariantType r3 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r18 = r15
            r20 = r17
            r23 = r0
            r21 = r1
            r24 = r2
            r25 = r3
            r19 = r4
            r22 = r10
            com.apple.android.music.common.G.f(r18, r19, r20, r21, r22, r23, r24, r25)
            return
        Lb2:
            r14 = r4
            r4 = r2
            r2 = r14
            if (r0 == 0) goto Lbb
            com.apple.android.music.common.G.e(r2, r0, r6, r10, r4)
            return
        Lbb:
            java.lang.String[] r0 = new java.lang.String[r8]
            if (r3 != r11) goto Ld8
            long r11 = java.lang.Long.parseLong(r6)     // Catch: java.lang.NumberFormatException -> Lf7
            com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist     // Catch: java.lang.NumberFormatException -> Lf7
            M6.d$b r8 = M6.d.b.ID_TYPE_STORE_ID     // Catch: java.lang.NumberFormatException -> Lf7
            M6.d r13 = new M6.d     // Catch: java.lang.NumberFormatException -> Lf7
            r13.<init>(r1, r8, r11)     // Catch: java.lang.NumberFormatException -> Lf7
            java.lang.String r1 = java.lang.Long.toString(r11)     // Catch: java.lang.NumberFormatException -> Lf7
            Mh.l r1 = com.apple.android.music.common.G.c(r13, r1)     // Catch: java.lang.NumberFormatException -> Lf7
            r0[r9] = r6     // Catch: java.lang.NumberFormatException -> Ld6
        Ld6:
            r6 = r1
            goto Lf7
        Ld8:
            if (r1 == 0) goto Lf7
            if (r20 == 0) goto Le5
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(r3)
            M6.d r6 = M6.d.b(r6, r1)
            goto Lf1
        Le5:
            com.apple.android.medialibrary.library.MediaLibrary$e r6 = com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(r3)
            M6.d$b r8 = M6.d.b.ID_TYPE_STORE_CLOUD_ID
            M6.d r11 = new M6.d
            r11.<init>(r6, r8, r1)
            r6 = r11
        Lf1:
            Mh.l r6 = com.apple.android.music.common.G.c(r6, r1)
            r0[r9] = r1
        Lf7:
            if (r6 == 0) goto L123
            zh.l r1 = p502yh.a.a()
            Mh.m r8 = r6.i(r1)
            r1 = r0
            q8.E0 r0 = new q8.E0
            r4 = r15
            r2 = r21
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9 = r0
            q8.F0 r0 = new q8.F0
            r3 = r15
            r4 = r16
            r5 = r17
            r1 = r21
            r2 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r5 = r4
            Hh.f r15 = r8.j(r9, r0)
            r5.setTag(r7, r15)
            goto L160
        L123:
            r6 = r10
            if (r21 != 0) goto L12b
            j7.a r0 = com.apple.android.music.common.G.b(r24)
            goto L12d
        L12b:
            r0 = r21
        L12d:
            r1 = 0
            com.apple.android.music.model.ArtworkVariantType r3 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r18 = r15
            r20 = r17
            r23 = r0
            r21 = r1
            r19 = r2
            r25 = r3
            r24 = r4
            r22 = r6
            com.apple.android.music.common.G.f(r18, r19, r20, r21, r22, r23, r24, r25)
            goto L160
        L144:
            r15 = r17
            if (r15 == 0) goto L160
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto L160
            boolean r0 = r5 instanceof android.widget.ImageView
            if (r0 == 0) goto L160
            com.bumptech.glide.l r0 = com.bumptech.glide.c.e(r5)
            com.bumptech.glide.k r15 = r0.s(r15)
            r0 = r5
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r15.O(r0)
        L160:
            return
    }

    public static void o(android.view.View r8, java.lang.String r9) {
            if (r9 == 0) goto L11
            r1 = r8
            com.apple.android.music.common.CustomImageView r1 = (com.apple.android.music.common.CustomImageView) r1
            com.apple.android.music.model.ArtworkVariantType r7 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r5 = 0
            r6 = 0
            r0 = 0
            r3 = 0
            r4 = 0
            r2 = r9
            com.apple.android.music.common.G.f(r0, r1, r2, r3, r4, r5, r6, r7)
            return
        L11:
            r9 = r8
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            android.content.Context r8 = r8.getContext()
            r0 = 2131232819(0x7f080833, float:1.8081758E38)
            android.graphics.drawable.Drawable r8 = r8.getDrawable(r0)
            r9.setImageDrawable(r8)
            return
    }

    public static void p(android.view.View r2, float r3) {
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 < 0) goto L8
            r(r2, r3, r0)
        L8:
            return
    }

    public static void q(android.view.View r3, float r4) {
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L51
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$b r0 = (androidx.constraintlayout.widget.ConstraintLayout.b) r0
            android.content.Context r1 = r3.getContext()
            boolean r1 = r1 instanceof com.apple.android.music.common.P0
            if (r1 == 0) goto L49
            android.content.Context r1 = r3.getContext()
            com.apple.android.music.common.P0 r1 = (com.apple.android.music.common.P0) r1
            boolean r1 = r1.useWidescreenLayout()
            if (r1 == 0) goto L49
            int r1 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.orientation
            r2 = 2
            if (r1 != r2) goto L49
            android.util.DisplayMetrics r4 = com.apple.android.music.utils.f1.g()
            int r4 = r4.widthPixels
            android.util.DisplayMetrics r1 = com.apple.android.music.utils.f1.g()
            int r1 = r1.heightPixels
            int r4 = r4 - r1
            int r4 = java.lang.Math.abs(r4)
            float r4 = (float) r4
            r1 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r1
        L49:
            int r4 = (int) r4
            r0.leftMargin = r4
            r0.rightMargin = r4
            r3.setLayoutParams(r0)
        L51:
            return
    }

    public static void r(android.view.View r1, float r2, float r3) {
            android.content.Context r0 = r1.getContext()
            boolean r0 = r0 instanceof com.apple.android.music.common.P0
            if (r0 == 0) goto L54
            android.content.Context r0 = r1.getContext()
            com.apple.android.music.common.P0 r0 = (com.apple.android.music.common.P0) r0
            boolean r0 = r0.useWidescreenLayout()
            if (r0 == 0) goto L54
            int r3 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.orientation
            r0 = 2
            if (r3 != r0) goto L47
            android.util.DisplayMetrics r2 = com.apple.android.music.utils.f1.g()
            int r2 = r2.widthPixels
            android.util.DisplayMetrics r3 = com.apple.android.music.utils.f1.g()
            int r3 = r3.heightPixels
            int r2 = r2 - r3
            int r2 = java.lang.Math.abs(r2)
            int r2 = r2 / r0
            int r3 = r1.getPaddingTop()
            int r0 = r1.getPaddingBottom()
            r1.setPadding(r2, r3, r2, r0)
            return
        L47:
            int r2 = (int) r2
            int r3 = r1.getPaddingTop()
            int r0 = r1.getPaddingBottom()
            r1.setPadding(r2, r3, r2, r0)
            return
        L54:
            int r2 = (int) r3
            int r3 = r1.getPaddingTop()
            int r0 = r1.getPaddingBottom()
            r1.setPadding(r2, r3, r2, r0)
            return
    }

    public static void s(android.widget.TextView r0, com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2) {
            boolean r1 = F(r1, r2)
            u(r0, r1)
            return
    }

    public static void t(android.widget.TextView r13, com.apple.android.music.model.CollectionItemView r14) {
            r0 = 0
            if (r14 != 0) goto L4
            goto L66
        L4:
            int r1 = r14.getContentType()
            boolean r1 = F9.o.u(r1)
            boolean r2 = p202ja.L0.d()
            r3 = 1
            if (r1 == 0) goto L52
            boolean r4 = r14.isDownloaded()
            if (r4 != 0) goto L52
            gc.d r4 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()
            r4.getClass()
            long r6 = android.os.SystemClock.elapsedRealtime()
            java.util.concurrent.atomic.AtomicReference<gc.d$c> r4 = r4.f58714e
            java.lang.Object r8 = r4.get()
            gc.d$c r8 = (gc.d.c) r8
            if (r8 == 0) goto L41
            long r9 = r8.f58718b
            long r9 = r6 - r9
            r11 = 1000(0x3e8, double:4.94E-321)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L41
            boolean r4 = r8.f58717a
            goto L4e
        L41:
            boolean r5 = p144gc.d.c(r5)
            gc.d$c r8 = new gc.d$c
            r8.<init>(r6, r5)
            r4.set(r8)
            r4 = r5
        L4e:
            if (r4 != 0) goto L52
            r4 = r3
            goto L53
        L52:
            r4 = r0
        L53:
            if (r1 == 0) goto L5d
            if (r2 != 0) goto L5d
            boolean r1 = r14.isExplicit()
            if (r1 != 0) goto L65
        L5d:
            if (r4 != 0) goto L65
            boolean r14 = r14.isAvailable()
            if (r14 != 0) goto L66
        L65:
            r0 = r3
        L66:
            u(r13, r0)
            return
    }

    public static void u(android.widget.TextView r5, boolean r6) {
            android.content.res.ColorStateList r0 = r5.getTextColors()
            r1 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r1 = new int[]{r1}
            int r2 = r0.getDefaultColor()
            int r1 = r0.getColorForState(r1, r2)
            int r2 = r0.getDefaultColor()
            r3 = 0
            r4 = 1
            if (r1 == r2) goto L1d
            r2 = r4
            goto L1e
        L1d:
            r2 = r3
        L1e:
            if (r6 == 0) goto Laf
            if (r2 == 0) goto L4f
            boolean r6 = r5.isEnabled()
            if (r6 == 0) goto L3d
            java.lang.CharSequence r6 = r5.getText()
            java.util.Objects.toString(r6)
            com.apple.android.music.utils.F.g(r1)
            int r6 = r0.getDefaultColor()
            com.apple.android.music.utils.F.g(r6)
            r5.setEnabled(r3)
            goto L68
        L3d:
            java.lang.CharSequence r6 = r5.getText()
            java.util.Objects.toString(r6)
            com.apple.android.music.utils.F.g(r1)
            int r6 = r0.getDefaultColor()
            com.apple.android.music.utils.F.g(r6)
            goto L68
        L4f:
            int r6 = r0.getDefaultColor()
            r0 = 16777215(0xffffff, float:2.3509886E-38)
            r6 = r6 & r0
            r0 = 1275068416(0x4c000000, float:3.3554432E7)
            r1 = r6 | r0
            r5.setTextColor(r1)
            java.lang.CharSequence r6 = r5.getText()
            java.util.Objects.toString(r6)
            com.apple.android.music.utils.F.g(r1)
        L68:
            boolean r6 = r5 instanceof com.apple.android.music.common.views.CustomTextView
            if (r6 == 0) goto L134
            r6 = r5
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            java.lang.Integer r0 = r6.getExplicitBadgeColor()
            if (r0 == 0) goto L96
            boolean r2 = r6.f42248k
            if (r2 != 0) goto L96
            int r0 = r0.intValue()
            r1 = 1050253722(0x3e99999a, float:0.3)
            int r0 = com.apple.android.music.utils.F.e(r1, r0)
            java.lang.CharSequence r5 = r5.getText()
            java.util.Objects.toString(r5)
            com.apple.android.music.utils.F.g(r0)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r6.setExplicitBadgeColor(r5)
            return
        L96:
            if (r0 != 0) goto La7
            java.lang.CharSequence r5 = r5.getText()
            java.util.Objects.toString(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r6.setExplicitBadgeColor(r5)
            return
        La7:
            java.lang.CharSequence r5 = r5.getText()
            java.util.Objects.toString(r5)
            return
        Laf:
            if (r2 == 0) goto Lde
            boolean r6 = r5.isEnabled()
            if (r6 != 0) goto Lcc
            java.lang.CharSequence r6 = r5.getText()
            java.util.Objects.toString(r6)
            com.apple.android.music.utils.F.g(r1)
            int r6 = r0.getDefaultColor()
            com.apple.android.music.utils.F.g(r6)
            r5.setEnabled(r4)
            goto Lfc
        Lcc:
            java.lang.CharSequence r6 = r5.getText()
            java.util.Objects.toString(r6)
            com.apple.android.music.utils.F.g(r1)
            int r6 = r0.getDefaultColor()
            com.apple.android.music.utils.F.g(r6)
            goto Lfc
        Lde:
            int r6 = r5.getCurrentTextColor()
            int r1 = r0.getDefaultColor()
            if (r6 == r1) goto Lfc
            int r6 = r0.getDefaultColor()
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r6 = r6 | r0
            r5.setTextColor(r6)
            java.lang.CharSequence r0 = r5.getText()
            java.util.Objects.toString(r0)
            com.apple.android.music.utils.F.g(r6)
        Lfc:
            boolean r6 = r5 instanceof com.apple.android.music.common.views.CustomTextView
            if (r6 == 0) goto L134
            r6 = r5
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            java.lang.Integer r0 = r6.getExplicitBadgeColor()
            if (r0 == 0) goto L11f
            boolean r1 = r6.f42248k
            if (r1 == 0) goto L11f
            java.lang.CharSequence r5 = r5.getText()
            java.util.Objects.toString(r5)
            int r5 = r0.intValue()
            com.apple.android.music.utils.F.g(r5)
            r6.setExplicitBadgeColor(r0)
            return
        L11f:
            if (r0 != 0) goto L12d
            java.lang.CharSequence r5 = r5.getText()
            java.util.Objects.toString(r5)
            r5 = 0
            r6.setExplicitBadgeColor(r5)
            return
        L12d:
            java.lang.CharSequence r5 = r5.getText()
            java.util.Objects.toString(r5)
        L134:
            return
    }

    public static void v(android.view.View r1, float r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1c
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 == 0) goto L14
            int r2 = (int) r2
            r0.height = r2
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r1.setLayoutParams(r0)
            return
        L14:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r2 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r1.<init>(r2)
            throw r1
        L1c:
            return
    }

    public static void w(android.widget.TextView r3, com.apple.android.music.model.CollectionItemView r4) {
            if (r4 == 0) goto L5f
            int r0 = r4.getContentType()
            r1 = 43
            if (r0 != r1) goto L30
            java.lang.String r0 = r4.getTitle()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r2 = 2132018911(0x7f1406df, float:1.9676142E38)
            java.lang.String r1 = r1.getString(r2)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L30
            android.content.Context r4 = r3.getContext()
            r0 = 2132017429(0x7f140115, float:1.9673136E38)
            java.lang.String r4 = r4.getString(r0)
            r3.setContentDescription(r4)
            return
        L30:
            boolean r0 = r4.isExplicit()
            if (r0 == 0) goto L58
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = r4.getTitle()
            r0.append(r4)
            android.content.Context r4 = r3.getContext()
            r1 = 2132018467(0x7f140523, float:1.9675241E38)
            java.lang.String r4 = r4.getString(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.setContentDescription(r4)
            return
        L58:
            java.lang.String r4 = r4.getTitle()
            r3.setContentDescription(r4)
        L5f:
            return
    }

    public static void x(android.view.View r3) {
            android.content.Context r0 = r3.getContext()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L1e
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            android.util.DisplayMetrics r1 = com.apple.android.music.utils.f1.g()
            int r1 = r1.widthPixels
            float r1 = (float) r1
            r2 = 1077936128(0x40400000, float:3.0)
            float r1 = r1 / r2
            int r1 = (int) r1
            r0.width = r1
            r3.setLayoutParams(r0)
        L1e:
            return
    }

    public static void y(android.view.View r1, float r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L15
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r2 = java.lang.Math.round(r2)
            r0.setMarginEnd(r2)
            r1.setLayoutParams(r0)
        L15:
            return
    }

    public static void z(android.view.View r1, float r2) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto L15
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r2 = java.lang.Math.round(r2)
            r0.setMarginStart(r2)
            r1.setLayoutParams(r0)
        L15:
            return
    }
}
