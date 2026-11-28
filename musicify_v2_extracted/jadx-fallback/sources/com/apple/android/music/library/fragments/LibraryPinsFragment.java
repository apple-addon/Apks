package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0012²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0010\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/library/fragments/LibraryPinsFragment;", "Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;", "<init>", "()V", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "", "errorTitle", "errorDescription", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "pinItems", "", "isRefreshing", "isEditMode", "pinnedItems", "isRefreshingWorkaround", "showBottomMenu", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryPinsFragment extends com.apple.android.music.medialibrary.BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f43875Q = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43876H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.commerce.fragments.Y f43877L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Nj.J0 f43878M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.library.fragments.U f43879x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public h9.a f43880y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.r<Ck.InterfaceC1032q, java.lang.Boolean, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f43881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> f43883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f43884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f43885e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> f43886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43887g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f43888h;

        public a(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.library.fragments.LibraryPinsFragment r2, p308oi.l r3, p308oi.a r4, int r5, p506z0.InterfaceC7000t0 r6, p506z0.InterfaceC7000t0 r7, android.content.Context r8) {
                r0 = this;
                r0.<init>()
                r0.f43881a = r1
                r0.f43882b = r2
                r0.f43883c = r3
                r0.f43884d = r4
                r0.f43885e = r5
                r0.f43886f = r6
                r0.f43887g = r7
                r0.f43888h = r8
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(Ck.InterfaceC1032q r10, java.lang.Boolean r11, p506z0.InterfaceC6988n r12, java.lang.Integer r13) {
                r9 = this;
                r0 = r10
                Ck.q r0 = (Ck.InterfaceC1032q) r0
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                r11.getClass()
                r7 = r12
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r13 = (java.lang.Number) r13
                int r10 = r13.intValue()
                java.lang.String r11 = "$this$ReorderableItem"
                kotlin.jvm.internal.l.g(r0, r11)
                r11 = r10 & 6
                if (r11 != 0) goto L24
                boolean r11 = r7.O(r0)
                if (r11 == 0) goto L22
                r11 = 4
                goto L23
            L22:
                r11 = 2
            L23:
                r10 = r10 | r11
            L24:
                r11 = r10 & 131(0x83, float:1.84E-43)
                r12 = 130(0x82, float:1.82E-43)
                if (r11 != r12) goto L36
                boolean r11 = r7.j()
                if (r11 != 0) goto L31
                goto L36
            L31:
                r7.I()
                goto L1ca
            L36:
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r9.f43881a
                java.lang.String r11 = r1.getId()
                r12 = -899920314(0xffffffffca5c4e46, float:-3609489.5)
                r7.P(r12)
                boolean r11 = r7.O(r11)
                java.lang.Object r12 = r7.A()
                z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
                if (r11 != 0) goto L50
                if (r12 != r13) goto L59
            L50:
                java.lang.Boolean r11 = java.lang.Boolean.FALSE
                z0.C0 r12 = C4.f.h(r11)
                r7.t(r12)
            L59:
                z0.t0 r12 = (p506z0.InterfaceC7000t0) r12
                r7.J()
                O0.i$a r11 = O0.i.a.f14365a
                O0.e r2 = O0.c.a.f14339a
                r3 = 0
                m1.a0 r2 = S.C2076l.d(r2, r3)
                long r3 = r7.m()
                int r3 = java.lang.Long.hashCode(r3)
                z0.J0 r4 = r7.q()
                O0.i r11 = O0.h.c(r11, r7)
                o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
                r5.getClass()
                o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r6 = r7.k()
                if (r6 == 0) goto L1cd
                r7.G()
                boolean r6 = r7.g()
                if (r6 == 0) goto L91
                r7.H(r5)
                goto L94
            L91:
                r7.r()
            L94:
                o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r2, r5, r7)
                o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r4, r2, r7)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
                o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r7, r2, r3)
                o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r7, r2)
                o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r11, r2, r7)
                int r11 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
                r1.getId()
                r1.getTitle()
                java.lang.Object r11 = r12.getValue()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                r11.getClass()
                r1.getImageUrl()
                r1.getFetchableArtworkToken()
                r11 = -305627963(0xffffffffedc87cc5, float:-7.75598E27)
                r7.P(r11)
                java.lang.Object r11 = r12.getValue()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                r8 = r7
                com.apple.android.music.library.fragments.LibraryPinsFragment r7 = r9.f43882b
                if (r11 == 0) goto L130
                com.apple.android.music.library2.LibraryViewModel r2 = r7.getLibraryViewModel()
                com.apple.android.music.library.fragments.U r3 = r7.f43879x
                r11 = -305617047(0xffffffffedc8a769, float:-7.7624236E27)
                r8.P(r11)
                boolean r11 = r8.C(r7)
                java.lang.Object r4 = r8.A()
                if (r11 != 0) goto Lf5
                if (r4 != r13) goto Lfd
            Lf5:
                com.apple.android.music.library.fragments.S r4 = new com.apple.android.music.library.fragments.S
                r4.<init>(r7)
                r8.t(r4)
            Lfd:
                oi.a r4 = (p308oi.a) r4
                r8.J()
                r11 = -305609364(0xffffffffedc8c56c, float:-7.766959E27)
                r8.P(r11)
                boolean r11 = r8.C(r7)
                java.lang.Object r5 = r8.A()
                if (r11 != 0) goto L114
                if (r5 != r13) goto L11c
            L114:
                com.apple.android.music.library.fragments.T r5 = new com.apple.android.music.library.fragments.T
                r5.<init>(r7)
                r8.t(r5)
            L11c:
                r6 = r5
                oi.l r6 = (p308oi.l) r6
                r8.J()
                oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> r5 = r9.f43883c
                com.apple.android.music.ui.modal.O0 r11 = com.apple.android.music.library3.librarypin.k.b(r1, r2, r3, r4, r5, r6, r7, r8)
                r7.showModalBottomSheet(r11)
                java.lang.Boolean r11 = java.lang.Boolean.FALSE
                r12.setValue(r11)
            L130:
                r8.J()
                r11 = -305586012(0xffffffffedc920a4, float:-7.7807434E27)
                r8.P(r11)
                boolean r11 = r8.C(r7)
                boolean r2 = r8.C(r1)
                r11 = r11 | r2
                int r2 = r9.f43885e
                boolean r3 = r8.e(r2)
                r11 = r11 | r3
                z0.t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r3 = r9.f43886f
                boolean r4 = r8.O(r3)
                r11 = r11 | r4
                java.lang.Object r4 = r8.A()
                if (r11 != 0) goto L158
                if (r4 != r13) goto L160
            L158:
                com.apple.android.music.library.fragments.O r4 = new com.apple.android.music.library.fragments.O
                r4.<init>(r7, r1, r2, r3)
                r8.t(r4)
            L160:
                r3 = r4
                oi.a r3 = (p308oi.a) r3
                r8.J()
                r11 = -305571768(0xffffffffedc95848, float:-7.7891516E27)
                r8.P(r11)
                boolean r11 = r8.O(r12)
                z0.t0 r2 = r9.f43887g
                boolean r4 = r8.O(r2)
                r11 = r11 | r4
                java.lang.Object r4 = r8.A()
                if (r11 != 0) goto L17f
                if (r4 != r13) goto L187
            L17f:
                com.apple.android.music.library.fragments.P r4 = new com.apple.android.music.library.fragments.P
                r4.<init>(r2, r12)
                r8.t(r4)
            L187:
                oi.a r4 = (p308oi.a) r4
                r8.J()
                java.lang.Object r11 = r2.getValue()
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r5 = r11.booleanValue()
                r11 = -305561879(0xffffffffedc97ee9, float:-7.794989E27)
                r8.P(r11)
                boolean r11 = r8.C(r7)
                android.content.Context r12 = r9.f43888h
                boolean r2 = r8.C(r12)
                r11 = r11 | r2
                java.lang.Object r2 = r8.A()
                if (r11 != 0) goto L1af
                if (r2 != r13) goto L1b7
            L1af:
                com.apple.android.music.library.fragments.Q r2 = new com.apple.android.music.library.fragments.Q
                r2.<init>(r7, r12)
                r8.t(r2)
            L1b7:
                r6 = r2
                oi.l r6 = (p308oi.l) r6
                r8.J()
                r10 = r10 & 14
                oi.a<kotlin.Unit> r2 = r9.f43884d
                r7 = r8
                r8 = r10
                com.apple.android.music.library3.librarypin.LibraryPinKt.b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                r8 = r7
                r8.u()
            L1ca:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            L1cd:
                Nj.K.g()
                r9 = 0
                throw r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43889a;

        public b(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43889a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r1 = this;
                V.v r2 = (V.InterfaceC2530v) r2
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r2, r0)
                r2 = r4 & 17
                r4 = 16
                if (r2 != r4) goto L20
                boolean r2 = r3.j()
                if (r2 != 0) goto L1c
                goto L20
            L1c:
                r3.I()
                goto L28
            L20:
                int r2 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
                com.apple.android.music.library.fragments.LibraryPinsFragment r1 = r1.f43889a
                r2 = 0
                r1.w1(r3, r2)
            L28:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.M f43890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List f43891b;

        public d(com.apple.android.music.library.fragments.M r1, java.util.List r2) {
                r0 = this;
                r0.<init>()
                r0.f43890a = r1
                r0.f43891b = r2
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r3) {
                r2 = this;
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                java.util.List r1 = r2.f43891b
                java.lang.Object r3 = r1.get(r3)
                com.apple.android.music.library.fragments.M r2 = r2.f43890a
                java.lang.Object r2 = r2.invoke(r0, r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.l<java.lang.Integer, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f43892a;

        public e(java.util.List r1) {
                r0 = this;
                r0.<init>()
                r0.f43892a = r1
                return
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                java.util.List r0 = r0.f43892a
                r0.get(r1)
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.r<V.InterfaceC2530v, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List f43893a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Ck.c0 f43894b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43895c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f43896d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p308oi.a f43897e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43898f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43899g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f43900h;

        public f(java.util.List r1, Ck.c0 r2, com.apple.android.music.library.fragments.LibraryPinsFragment r3, p308oi.l r4, p308oi.a r5, p506z0.InterfaceC7000t0 r6, p506z0.InterfaceC7000t0 r7, android.content.Context r8) {
                r0 = this;
                r0.<init>()
                r0.f43893a = r1
                r0.f43894b = r2
                r0.f43895c = r3
                r0.f43896d = r4
                r0.f43897e = r5
                r0.f43898f = r6
                r0.f43899g = r7
                r0.f43900h = r8
                return
        }

        @Override // p308oi.r
        public final kotlin.Unit invoke(V.InterfaceC2530v r22, java.lang.Integer r23, p506z0.InterfaceC6988n r24, java.lang.Integer r25) {
                r21 = this;
                r0 = r21
                r1 = r22
                V.v r1 = (V.InterfaceC2530v) r1
                r2 = r23
                java.lang.Number r2 = (java.lang.Number) r2
                int r8 = r2.intValue()
                r2 = r24
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r25
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r4 = r3 & 6
                if (r4 != 0) goto L29
                boolean r4 = r2.O(r1)
                if (r4 == 0) goto L26
                r4 = 4
                goto L27
            L26:
                r4 = 2
            L27:
                r4 = r4 | r3
                goto L2a
            L29:
                r4 = r3
            L2a:
                r3 = r3 & 48
                if (r3 != 0) goto L3a
                boolean r3 = r2.e(r8)
                if (r3 == 0) goto L37
                r3 = 32
                goto L39
            L37:
                r3 = 16
            L39:
                r4 = r4 | r3
            L3a:
                r12 = r4
                r3 = r12 & 147(0x93, float:2.06E-43)
                r4 = 146(0x92, float:2.05E-43)
                r13 = 1
                if (r3 == r4) goto L44
                r3 = r13
                goto L45
            L44:
                r3 = 0
            L45:
                r4 = r12 & 1
                boolean r3 = r2.s(r4, r3)
                if (r3 == 0) goto Lc0
                java.util.List r3 = r0.f43893a
                java.lang.Object r3 = r3.get(r8)
                r4 = r3
                com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
                r3 = 327682350(0x1388092e, float:3.434028E-27)
                r2.P(r3)
                int r3 = r4.getContentType()
                java.lang.Long r5 = r4.getPersistentId()
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r7 = "library-pin_item-key-type:"
                r6.<init>(r7)
                r6.append(r3)
                java.lang.String r3 = "-pid:"
                r6.append(r3)
                r6.append(r5)
                java.lang.String r14 = r6.toString()
                O0.i$a r15 = O0.i.a.f14365a
                r3 = 2131165603(0x7f0701a3, float:1.7945428E38)
                float r19 = E1.M.f(r2, r3)
                r16 = 0
                r20 = 7
                r17 = 0
                r18 = 0
                O0.i r15 = S.O0.j(r15, r16, r17, r18, r19, r20)
                com.apple.android.music.library.fragments.LibraryPinsFragment$a r3 = new com.apple.android.music.library.fragments.LibraryPinsFragment$a
                android.content.Context r11 = r0.f43900h
                com.apple.android.music.library.fragments.LibraryPinsFragment r5 = r0.f43895c
                oi.l r6 = r0.f43896d
                oi.a r7 = r0.f43897e
                z0.t0 r9 = r0.f43898f
                z0.t0 r10 = r0.f43899g
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
                r4 = 55713759(0x3521fdf, float:6.175004E-37)
                H0.h r6 = H0.i.c(r4, r13, r3, r2)
                r3 = r12 & 14
                r4 = 1572864(0x180000, float:2.204052E-39)
                r8 = r3 | r4
                Ck.c0 r0 = r0.f43894b
                r9 = 24
                r4 = 0
                r5 = 0
                r3 = r1
                r1 = r0
                r0 = r3
                r7 = r2
                r2 = r14
                r3 = r15
                Ck.Y.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                r7.J()
                goto Lc4
            Lc0:
                r7 = r2
                r7.I()
            Lc4:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.fragments.LibraryPinsFragment$LibraryPinItemsContent$reorderableLazyGridState$1$1", f = "LibraryPinsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.r<Nj.G, V.InterfaceC2523n, V.InterfaceC2523n, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ V.InterfaceC2523n f43901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ V.InterfaceC2523n f43902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> f43903c;

        public g(p506z0.InterfaceC7000t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.fragments.LibraryPinsFragment.g> r2) {
                r0 = this;
                r0.f43903c = r1
                r1 = 4
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.r
        public final java.lang.Object invoke(Nj.G r1, V.InterfaceC2523n r2, V.InterfaceC2523n r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                V.n r2 = (V.InterfaceC2523n) r2
                V.n r3 = (V.InterfaceC2523n) r3
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.library.fragments.LibraryPinsFragment$g r1 = new com.apple.android.music.library.fragments.LibraryPinsFragment$g
                z0.t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r0.f43903c
                r1.<init>(r0, r4)
                r1.f43901a = r2
                r1.f43902b = r3
                kotlin.Unit r0 = kotlin.Unit.f62964a
                java.lang.Object r0 = r1.invokeSuspend(r0)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                V.n r3 = r2.f43901a
                V.n r0 = r2.f43902b
                int r1 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
                z0.t0<java.util.List<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r2.f43903c
                java.lang.Object r1 = r2.getValue()
                java.util.List r1 = (java.util.List) r1
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.ArrayList r1 = p042bi.v.O0(r1)
                int r3 = r3.getIndex()
                int r0 = r0.getIndex()
                com.apple.android.music.utils.ExtensionsKt.s(r1, r3, r0)
                r2.setValue(r1)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43904a;

        public h(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
                r0 = this;
                r0.f43904a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryPinsFragment r0 = r0.f43904a
                androidx.fragment.app.t r0 = r0.requireActivity()
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43905a;

        public i(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
                r0 = this;
                r0.f43905a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryPinsFragment r0 = r0.f43905a
                androidx.fragment.app.t r0 = r0.requireActivity()
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43906a;

        public j(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
                r0 = this;
                r0.f43906a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r1 = this;
                com.apple.android.music.library.fragments.LibraryPinsFragment r1 = r1.f43906a
                androidx.fragment.app.t r1 = r1.requireActivity()
                androidx.lifecycle.e0$c r1 = r1.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "requireActivity().defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.fragments.LibraryPinsFragment$onViewCreated$1", f = "LibraryPinsFragment.kt", l = {190}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43908b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43909a;

            /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryPinsFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0527a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f43910a = null;

                static {
                        com.apple.android.music.viewmodel.g[] r0 = com.apple.android.music.viewmodel.g.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_PINS     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_PINS_FORCE_NEW_QUERY     // Catch: java.lang.NoSuchFieldError -> L19
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                        r2 = 2
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                    L19:
                        com.apple.android.music.library.fragments.LibraryPinsFragment.k.a.C0527a.f43910a = r0
                        return
                }
            }

            public a(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43909a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    P9.e r1 = (P9.e) r1
                    int r2 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
                    com.apple.android.music.viewmodel.g r2 = r1.f15332a
                    java.util.Objects.toString(r2)
                    int[] r2 = com.apple.android.music.library.fragments.LibraryPinsFragment.k.a.C0527a.f43910a
                    com.apple.android.music.viewmodel.g r1 = r1.f15332a
                    int r1 = r1.ordinal()
                    r1 = r2[r1]
                    com.apple.android.music.library.fragments.LibraryPinsFragment r0 = r0.f43909a
                    r2 = 1
                    if (r1 == r2) goto L2b
                    r2 = 2
                    if (r1 == r2) goto L27
                    java.lang.String r0 = "LibraryPinsFragment"
                    java.lang.String r1 = "No handling event"
                    int r0 = android.util.Log.d(r0, r1)
                    Nj.K.c(r0)
                    goto L32
                L27:
                    r0.loadData()
                    goto L32
                L2b:
                    com.apple.android.music.library.LibraryPinsViewModel r0 = r0.z1()
                    r0.setEditMode(r2)
                L32:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public k(com.apple.android.music.library.fragments.LibraryPinsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.fragments.LibraryPinsFragment.k> r2) {
                r0 = this;
                r0.f43908b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryPinsFragment$k r1 = new com.apple.android.music.library.fragments.LibraryPinsFragment$k
                com.apple.android.music.library.fragments.LibraryPinsFragment r0 = r0.f43908b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.fragments.LibraryPinsFragment$k r0 = (com.apple.android.music.library.fragments.LibraryPinsFragment.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f43907a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L31
            L15:
                p020ai.r.b(r5)
                P9.f r5 = P9.f.f15333a
                r5.getClass()
                Qj.k0 r5 = P9.f.f15341i
                com.apple.android.music.library.fragments.LibraryPinsFragment$k$a r1 = new com.apple.android.music.library.fragments.LibraryPinsFragment$k$a
                com.apple.android.music.library.fragments.LibraryPinsFragment r3 = r4.f43908b
                r1.<init>(r3)
                r4.f43907a = r2
                Qj.i0 r5 = r5.f16132a
                java.lang.Object r4 = r5.collect(r1, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43911a;

        public l(com.apple.android.music.library.fragments.LibraryPinsFragment r1) {
                r0 = this;
                r0.f43911a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryPinsFragment r0 = r0.f43911a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment.l f43912a;

        public m(com.apple.android.music.library.fragments.LibraryPinsFragment.l r1) {
                r0 = this;
                r0.f43912a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.library.fragments.LibraryPinsFragment$l r0 = r0.f43912a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43913a;

        public n(p020ai.k r1) {
                r0 = this;
                r0.f43913a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43913a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43914a;

        public o(p020ai.k r1) {
                r0 = this;
                r0.f43914a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43914a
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
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library.fragments.LibraryPinsFragment f43915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43916b;

        public p(com.apple.android.music.library.fragments.LibraryPinsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43915a = r1
                r0.f43916b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43916b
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
                com.apple.android.music.library.fragments.LibraryPinsFragment r2 = r2.f43915a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public LibraryPinsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.library.fragments.LibraryPinsFragment$l r0 = new com.apple.android.music.library.fragments.LibraryPinsFragment$l
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.library.fragments.LibraryPinsFragment$m r2 = new com.apple.android.music.library.fragments.LibraryPinsFragment$m
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library.LibraryPinsViewModel> r2 = com.apple.android.music.library.LibraryPinsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.library.fragments.LibraryPinsFragment$n r2 = new com.apple.android.music.library.fragments.LibraryPinsFragment$n
            r2.<init>(r0)
            com.apple.android.music.library.fragments.LibraryPinsFragment$o r3 = new com.apple.android.music.library.fragments.LibraryPinsFragment$o
            r3.<init>(r0)
            com.apple.android.music.library.fragments.LibraryPinsFragment$p r4 = new com.apple.android.music.library.fragments.LibraryPinsFragment$p
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f43876H = r0
            return
    }

    public final void A1(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L25
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L25
            com.apple.android.music.library2.LibraryViewModel r0 = r4.getLibraryViewModel()
            com.apple.android.music.library.LibraryPinsViewModel r1 = r4.z1()
            boolean r1 = r1.isEditMode()
            com.apple.android.music.library.fragments.N r2 = new com.apple.android.music.library.fragments.N
            r3 = 0
            r2.<init>(r4, r3, r5)
            r0.unpinItem(r5, r1, r2)
            return
        L25:
            boolean r5 = A.b.g()
            if (r5 == 0) goto L40
            Qb.a r5 = Qb.a.f15781a
            r5.getClass()
            boolean r5 = Qb.a.j()
            if (r5 == 0) goto L40
            androidx.fragment.app.t r4 = r4.getActivity()
            if (r4 == 0) goto L3f
            com.apple.android.music.common.r.u0(r4)
        L3f:
            return
        L40:
            com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r5 = new com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload
            java.lang.String r0 = "subscribe"
            r1 = 0
            r5.<init>(r0, r1, r1)
            r0 = 15
            r4.notifyActivityOfEvent(r0, r5)
            return
    }

    public final void B1() {
            r2 = this;
            androidx.fragment.app.t r2 = r2.getActivity()
            boolean r0 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto Lb
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 == 0) goto L28
            com.apple.android.music.commerce.fragments.b$c r0 = new com.apple.android.music.commerce.fragments.b$c
            r0.<init>()
            r1 = 2132018700(0x7f14060c, float:1.9675714E38)
            java.lang.String r1 = r2.getString(r1)
            r0.f40223a = r1
            r1 = 2132018699(0x7f14060b, float:1.9675712E38)
            java.lang.String r1 = r2.getString(r1)
            r0.f40224b = r1
            r2.l0(r0)
        L28:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r9, int r10) {
            r8 = this;
            r0 = -1600762771(0xffffffffa0964c6d, float:-2.5461563E-19)
            r9.P(r0)
            com.apple.android.music.library.LibraryPinsViewModel r0 = r8.z1()
            Qj.x0 r0 = r0.getErrorTitle()
            z0.t0 r0 = p333q3.b.c(r0, r9)
            com.apple.android.music.library.LibraryPinsViewModel r1 = r8.z1()
            Qj.x0 r1 = r1.getErrorDescription()
            z0.t0 r1 = p333q3.b.c(r1, r9)
            com.apple.android.music.library.LibraryPinsViewModel r2 = r8.z1()
            Qj.x0 r2 = r2.getPinItems()
            z0.t0 r2 = p333q3.b.c(r2, r9)
            java.lang.Object r3 = r2.getValue()
            java.util.List r3 = (java.util.List) r3
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L50
            r0 = 1342486188(0x5004b6ac, float:8.906256E9)
            r9.P(r0)
            java.lang.Object r0 = r2.getValue()
            java.util.List r0 = (java.util.List) r0
            int r10 = r10 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r8.x1(r0, r9, r10)
            r9.J()
            r7 = r9
            goto L6f
        L50:
            r8 = 1342548498(0x5005aa12, float:8.970062E9)
            r9.P(r8)
            java.lang.Object r8 = r0.getValue()
            r6 = r8
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r8 = r1.getValue()
            r5 = r8
            java.lang.String r5 = (java.lang.String) r5
            r3 = 10
            r4 = 0
            r2 = 0
            r7 = r9
            Sb.Z0.b(r2, r3, r4, r5, r6, r7)
            r7.J()
        L6f:
            r7.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r1 = this;
            android.os.Bundle r0 = r1.getArguments()
            if (r0 == 0) goto L15
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto L15
            boolean r1 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r1)
            r0 = 1
            if (r1 != r0) goto L15
            r1 = 0
            return r1
        L15:
            r1 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r1
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
            r0 = this;
            com.apple.android.music.library.LibraryPinsViewModel r0 = r0.z1()
            r0.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 != 0) goto L8
            goto L18
        L8:
            if (r0 == 0) goto L18
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.library.fragments.LibraryPinsFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.library.fragments.LibraryPinsFragment$observeChangesForNavigationFragment$1
            r2.<init>(r3, r1)
            r3 = 60
            r0.observeEvent(r3, r2)
        L18:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.loadData()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library2.LibraryViewModel> r0 = com.apple.android.music.library2.LibraryViewModel.class
            vi.d r4 = r4.b(r0)
            com.apple.android.music.library.fragments.LibraryPinsFragment$h r0 = new com.apple.android.music.library.fragments.LibraryPinsFragment$h
            r0.<init>(r3)
            com.apple.android.music.library.fragments.LibraryPinsFragment$i r1 = new com.apple.android.music.library.fragments.LibraryPinsFragment$i
            r1.<init>(r3)
            com.apple.android.music.library.fragments.LibraryPinsFragment$j r2 = new com.apple.android.music.library.fragments.LibraryPinsFragment$j
            r2.<init>(r3)
            androidx.lifecycle.d0 r4 = androidx.fragment.app.a0.a(r3, r4, r0, r1, r2)
            com.apple.android.music.library.LibraryPinsViewModel r0 = r3.z1()
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.library2.LibraryViewModel r4 = (com.apple.android.music.library2.LibraryViewModel) r4
            com.apple.android.music.library.model.LibraryState r4 = r4.getCurrentLibraryState()
            r0.setCurrentLibraryState(r4)
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L3c
            com.apple.android.music.library.LibraryPinsViewModel r3 = r3.z1()
            r3.parseArguments(r4)
        L3c:
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r3, r0)
            android.view.View r3 = super.onCreateView(r3, r4, r5)
            android.content.Context r4 = r2.requireContext()
            androidx.lifecycle.C r5 = r2.getViewLifecycleOwner()
            com.apple.android.music.library2.LibraryViewModel r0 = r2.getLibraryViewModel()
            com.apple.android.music.library.fragments.U r1 = new com.apple.android.music.library.fragments.U
            kotlin.jvm.internal.l.d(r4)
            kotlin.jvm.internal.l.d(r5)
            r1.<init>(r4, r5, r0)
            r2.f43879x = r1
            h9.a r4 = new h9.a
            android.content.Context r5 = r2.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            J9.a r0 = r2.getPlaylistSession()
            r1 = 0
            r4.<init>(r5, r1, r0, r1)
            r2.f43880y = r4
            com.apple.android.music.library.LibraryPinsViewModel r4 = r2.z1()
            r4.createView()
            com.apple.android.music.commerce.fragments.Y r4 = new com.apple.android.music.commerce.fragments.Y
            r5 = 1
            r4.<init>(r2, r5)
            r2.f43877L = r4
            com.apple.android.music.library2.LibraryViewModel r5 = r2.getLibraryViewModel()
            androidx.lifecycle.H r5 = r5.getLibraryStateLiveResult()
            androidx.lifecycle.C r0 = r2.getViewLifecycleOwner()
            r5.observe(r0, r4)
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            java.lang.String r5 = "library / "
            r4.<init>(r5)
            boolean r5 = r2.isDownloadedMusicMode()
            if (r5 == 0) goto L67
            java.lang.String r5 = "downloaded_music / "
            r4.append(r5)
        L67:
            java.lang.String r5 = "pins"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "toString(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            r2.setPlayActivityFeatureName(r4)
            return r3
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r4 = this;
            super.onDestroyView()
            com.apple.android.music.commerce.fragments.Y r0 = r4.f43877L
            r1 = 0
            if (r0 == 0) goto L15
            com.apple.android.music.library2.LibraryViewModel r2 = r4.getLibraryViewModel()
            androidx.lifecycle.H r2 = r2.getLibraryStateLiveResult()
            r2.removeObserver(r0)
            r4.f43877L = r1
        L15:
            r4.f43879x = r1
            r4.f43880y = r1
            Nj.J0 r0 = r4.f43878M
            if (r0 == 0) goto L27
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r3 = "fragment view destroyed"
            r2.<init>(r3)
            r0.Q(r2)
        L27:
            r4.f43878M = r1
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.getItemId()
            r1 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            if (r0 != r1) goto L13
            r3 = 1
            r2.setIsShowLibrarySectionEditMode(r3)
            return r3
        L13:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            boolean r0 = r1.isTablet()
            if (r0 == 0) goto Ld
            r0 = 0
            r1.setHasOptionsMenu(r0)
        Ld:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(android.view.Menu r2) {
            r1 = this;
            java.lang.String r0 = "menu"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 2131363532(0x7f0a06cc, float:1.8346875E38)
            android.view.MenuItem r2 = r2.findItem(r0)
            boolean r0 = A.b.g()
            if (r2 == 0) goto L26
            if (r0 == 0) goto L22
            boolean r0 = r1.isDownloadedMusicMode()
            if (r0 != 0) goto L22
            boolean r1 = r1.isTablet()
            if (r1 == 0) goto L22
            r1 = 1
            goto L23
        L22:
            r1 = 0
        L23:
            r2.setVisible(r1)
        L26:
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.loadData()
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r1.isDownloadedMusicMode()
            if (r2 == 0) goto Le
            r1.loadData()
        Le:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            boolean r0 = r1.isTablet()
            if (r0 == 0) goto L13
            int r0 = r1.getOptionsMenuLayout()
            if (r0 == 0) goto L13
            r0 = 1
            r1.setHasOptionsMenu(r0)
        L13:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onSaveInstanceState(r2)
            java.lang.String r0 = "intent_key_library_downloaded_music"
            boolean r1 = r1.isDownloadedMusicMode()
            r2.putBoolean(r0, r1)
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r1.isDownloadedMusicMode()
            if (r2 == 0) goto Le
            r1.loadData()
        Le:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r0 = this;
            super.onStart()
            com.apple.android.music.library.LibraryPinsViewModel r0 = r0.z1()
            r0.onStart()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            r3 = 0
            r4 = 1
            Yb.f.dismissModalBottomSheet$default(r2, r3, r4, r3)
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            androidx.lifecycle.x r4 = E.a.g(r4)
            com.apple.android.music.library.fragments.LibraryPinsFragment$k r0 = new com.apple.android.music.library.fragments.LibraryPinsFragment$k
            r0.<init>(r2, r3)
            r1 = 3
            Nj.J0 r3 = Nj.C1699g.c(r4, r3, r3, r0, r1)
            r2.f43878M = r3
            return
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
            r1 = this;
            com.apple.android.music.library.LibraryPinsViewModel r0 = r1.z1()
            r0.onDownloadedLibraryStateChanged()
            r1.loadData()
            return
    }

    public final void w1(p506z0.InterfaceC6988n r24, int r25) {
            r23 = this;
            r0 = r23
            r1 = r25
            r2 = -601697184(0xffffffffdc22d460, float:-1.8332982E17)
            r3 = r24
            z0.q r13 = r3.i(r2)
            boolean r2 = r13.C(r0)
            r3 = 2
            if (r2 == 0) goto L16
            r2 = 4
            goto L17
        L16:
            r2 = r3
        L17:
            r2 = r2 | r1
            r2 = r2 & 3
            if (r2 != r3) goto L28
            boolean r2 = r13.j()
            if (r2 != 0) goto L23
            goto L28
        L23:
            r13.I()
            goto L118
        L28:
            r2 = 1663065803(0x63205ecb, float:2.9583096E21)
            r13.P(r2)
            z0.T r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r2 = r13.y(r2)
            android.content.res.Configuration r2 = (android.content.res.Configuration) r2
            int r2 = r2.screenWidthDp
            float r2 = (float) r2
            r4 = 0
            r13.Y(r4)
            r5 = 1051371084(0x3eaaa64c, float:0.3333)
            float r2 = r2 * r5
            O0.i$a r5 = O0.i.a.f14365a
            r6 = 2131165316(0x7f070084, float:1.7944846E38)
            float r6 = E1.M.f(r13, r6)
            O0.i r6 = S.C2062f1.f(r5, r6)
            E1.M.c(r6, r13)
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r6 = S.C2062f1.e(r5, r6)
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r7 = E1.M.f(r13, r7)
            r8 = 0
            O0.i r6 = S.O0.h(r6, r7, r8, r3)
            S.e$c r7 = S.C2057e.f18735e
            O0.e$b r9 = O0.c.a.f14348j
            r10 = 6
            S.a1 r7 = S.Y0.a(r7, r9, r13, r10)
            long r9 = r13.f86140T
            int r9 = java.lang.Long.hashCode(r9)
            z0.J0 r10 = r13.T()
            O0.i r6 = O0.h.c(r6, r13)
            o1.g$a r11 = p291o1.InterfaceC5563g.f66765I
            r11.getClass()
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r13.G()
            boolean r12 = r13.f86139S
            if (r12 == 0) goto L8c
            r13.H(r11)
            goto L8f
        L8c:
            r13.r()
        L8f:
            o1.g$a$c r11 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r11, r13)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r10, r7, r13)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)
            o1.g$a$b r9 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r13, r7, r9)
            o1.g$a$a r7 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r13, r7)
            o1.g$a$d r7 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r6, r7, r13)
            r6 = -761946773(0xffffffffd2959d6b, float:-3.2129558E11)
            r13.P(r6)
            boolean r6 = r13.C(r0)
            java.lang.Object r7 = r13.A()
            if (r6 != 0) goto Lc0
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r6) goto Lca
        Lc0:
            I.A0 r7 = new I.A0
            r6 = 8
            r7.<init>(r0, r6)
            r13.t(r7)
        Lca:
            oi.a r7 = (p308oi.a) r7
            r13.Y(r4)
            r4 = 2131165314(0x7f070082, float:1.7944842E38)
            float r4 = E1.M.f(r13, r4)
            O0.i r4 = S.C2062f1.h(r5, r4, r8, r3)
            O0.i r4 = S.C2062f1.t(r4, r2, r8, r3)
            r2 = 2131165396(0x7f0700d4, float:1.7945008E38)
            float r2 = E1.M.f(r13, r2)
            a0.g r6 = p003a0.h.a(r2)
            r2 = 2131099777(0x7f060081, float:1.7811917E38)
            long r15 = p411u1.a.a(r13, r2)
            r3 = 2131100754(0x7f060452, float:1.7813898E38)
            long r17 = p411u1.a.a(r13, r3)
            long r21 = p411u1.a.a(r13, r2)
            long r19 = p411u1.a.a(r13, r3)
            w0.B r14 = new w0.B
            r14.<init>(r15, r17, r19, r21)
            H0.h r12 = com.apple.android.music.library.fragments.C3619b.f43986a
            r10 = 0
            r11 = 0
            r5 = 0
            r8 = 0
            r9 = 0
            r3 = r7
            r7 = r14
            r14 = 805306368(0x30000000, float:4.656613E-10)
            r15 = 484(0x1e4, float:6.78E-43)
            p446w0.L.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r2 = 1
            r13.Y(r2)
        L118:
            z0.S0 r2 = r13.a0()
            if (r2 == 0) goto L126
            com.apple.android.music.commerce.fragments.Z r3 = new com.apple.android.music.commerce.fragments.Z
            r4 = 1
            r3.<init>(r1, r4, r0)
            r2.f85921d = r3
        L126:
            return
    }

    public final void x1(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r32, p506z0.InterfaceC6988n r33, int r34) {
            r31 = this;
            r3 = r31
            r8 = r32
            r0 = -2030610444(0xffffffff86f757f4, float:-9.304031E-35)
            r1 = r33
            z0.q r10 = r1.i(r0)
            r0 = r34 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r10.C(r8)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r34 | r0
            goto L1f
        L1d:
            r0 = r34
        L1f:
            r2 = r34 & 48
            if (r2 != 0) goto L2f
            boolean r2 = r10.C(r3)
            if (r2 == 0) goto L2c
            r2 = 32
            goto L2e
        L2c:
            r2 = 16
        L2e:
            r0 = r0 | r2
        L2f:
            r0 = r0 & 19
            r2 = 18
            if (r0 != r2) goto L42
            boolean r0 = r10.j()
            if (r0 != 0) goto L3c
            goto L42
        L3c:
            r10.I()
            r2 = r10
            goto L316
        L42:
            com.apple.android.music.library.LibraryPinsViewModel r0 = r3.z1()
            Qj.x0 r0 = r0.getLibraryRefreshingState()
            z0.t0 r0 = p333q3.b.c(r0, r10)
            com.apple.android.music.library.LibraryPinsViewModel r2 = r3.z1()
            Qj.x0 r2 = r2.getLibraryPinsState()
            z0.t0 r6 = p333q3.b.c(r2, r10)
            r8.size()
            java.lang.Object r2 = r0.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.getClass()
            r2 = 804207598(0x2fef3bee, float:4.351643E-10)
            r10.P(r2)
            boolean r2 = r10.O(r8)
            java.lang.Object r4 = r10.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != 0) goto L7a
            if (r4 != r5) goto L81
        L7a:
            z0.C0 r4 = C4.f.h(r8)
            r10.t(r4)
        L81:
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r11 = 0
            r10.Y(r11)
            V.Z r12 = V.c0.a(r10)
            r2 = 804213825(0x2fef5441, float:4.3533713E-10)
            r10.P(r2)
            boolean r2 = r10.O(r4)
            java.lang.Object r7 = r10.A()
            r13 = 0
            if (r2 != 0) goto L9e
            if (r7 != r5) goto La6
        L9e:
            com.apple.android.music.library.fragments.LibraryPinsFragment$g r7 = new com.apple.android.music.library.fragments.LibraryPinsFragment$g
            r7.<init>(r4, r13)
            r10.t(r7)
        La6:
            oi.r r7 = (p308oi.r) r7
            r10.Y(r11)
            Ck.c0 r2 = Ck.Y.b(r12, r7, r10)
            r7 = 804223654(0x2fef7aa6, float:4.3560994E-10)
            r10.P(r7)
            boolean r7 = r10.O(r4)
            boolean r14 = r10.C(r3)
            r7 = r7 | r14
            java.lang.Object r14 = r10.A()
            if (r7 != 0) goto Lc6
            if (r14 != r5) goto Lcf
        Lc6:
            com.apple.android.music.collection.mediaapi.fragment.U0 r14 = new com.apple.android.music.collection.mediaapi.fragment.U0
            r7 = 1
            r14.<init>(r3, r7, r4)
            r10.t(r14)
        Lcf:
            oi.a r14 = (p308oi.a) r14
            r10.Y(r11)
            r7 = 804238962(0x2fefb672, float:4.3603482E-10)
            r10.P(r7)
            boolean r7 = r10.C(r3)
            java.lang.Object r15 = r10.A()
            if (r7 != 0) goto Le6
            if (r15 != r5) goto Lef
        Le6:
            I.E0 r15 = new I.E0
            r7 = 5
            r15.<init>(r3, r7)
            r10.t(r15)
        Lef:
            oi.l r15 = (p308oi.l) r15
            r7 = 804246056(0x2fefd228, float:4.3623172E-10)
            java.lang.Object r7 = J3.C.d(r7, r10, r11)
            if (r7 != r5) goto L10a
            java.lang.Object r7 = r0.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            z0.C0 r7 = C4.f.h(r7)
            r10.t(r7)
        L10a:
            z0.t0 r7 = (p506z0.InterfaceC7000t0) r7
            r10.Y(r11)
            java.lang.Object r16 = r0.getValue()
            r13 = r16
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            r13.getClass()
            r1 = 804248918(0x2fefdd56, float:4.3631115E-10)
            r10.P(r1)
            boolean r1 = r10.O(r0)
            java.lang.Object r11 = r10.A()
            if (r1 != 0) goto L12c
            if (r11 != r5) goto L135
        L12c:
            I.F0 r11 = new I.F0
            r1 = 2
            r11.<init>(r0, r1, r7)
            r10.t(r11)
        L135:
            oi.l r11 = (p308oi.l) r11
            r0 = 0
            r10.Y(r0)
            p506z0.V.c(r13, r11, r10)
            java.lang.Object r0 = r7.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 804254199(0x2feff1f7, float:4.3645773E-10)
            r10.P(r1)
            boolean r1 = r10.C(r3)
            java.lang.Object r11 = r10.A()
            if (r1 != 0) goto L15a
            if (r11 != r5) goto L163
        L15a:
            K.K0 r11 = new K.K0
            r1 = 5
            r11.<init>(r3, r1)
            r10.t(r11)
        L163:
            oi.a r11 = (p308oi.a) r11
            r1 = 0
            r10.Y(r1)
            u0.m r11 = Ei.k0.i(r0, r11, r10)
            p1.M0 r0 = com.apple.android.music.library3.librarypin.q.n(r10)
            z0.E1 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r1 = r10.y(r1)
            android.content.Context r1 = (android.content.Context) r1
            O0.i$a r13 = O0.i.a.f14365a
            java.lang.Object r18 = r7.getValue()
            java.lang.Boolean r18 = (java.lang.Boolean) r18
            boolean r18 = r18.booleanValue()
            r23 = 1
            r8 = r18 ^ 1
            O0.i r8 = com.google.android.gms.internal.measurement.C4625j2.g(r11, r8)
            r18 = r7
            O0.e r7 = O0.c.a.f14339a
            r19 = r11
            r11 = 0
            m1.a0 r7 = S.C2076l.d(r7, r11)
            r20 = r12
            long r11 = r10.f86140T
            int r11 = java.lang.Long.hashCode(r11)
            z0.J0 r12 = r10.T()
            O0.i r8 = O0.h.c(r8, r10)
            o1.g$a r21 = p291o1.InterfaceC5563g.f66765I
            r21.getClass()
            r21 = r11
            o1.E$a r11 = p291o1.InterfaceC5563g.a.f66767b
            r10.G()
            boolean r9 = r10.f86139S
            if (r9 == 0) goto L1bc
            r10.H(r11)
            goto L1bf
        L1bc:
            r10.r()
        L1bf:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r7, r9, r10)
            o1.g$a$e r7 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r12, r7, r10)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r21)
            r21 = r5
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r12, r5)
            o1.g$a$a r12 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r12)
            r22 = r6
            o1.g$a$d r6 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r8, r6, r10)
            S.q r8 = S.C2086q.f18836a
            r24 = r8
            r8 = 1065353216(0x3f800000, float:1.0)
            O0.i r25 = S.C2062f1.d(r13, r8)
            r8 = 2131166195(0x7f0703f3, float:1.7946628E38)
            float r27 = E1.M.f(r10, r8)
            r8 = 2131166474(0x7f07050a, float:1.7947194E38)
            float r29 = E1.M.f(r10, r8)
            r26 = 0
            r28 = 0
            r30 = 5
            O0.i r8 = S.O0.j(r25, r26, r27, r28, r29, r30)
            r25 = r14
            r14 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r14 = E1.M.f(r10, r14)
            r26 = r15
            r15 = 0
            r27 = r2
            r2 = 2
            O0.i r2 = S.O0.h(r8, r14, r15, r2)
            S.e$l r8 = S.C2057e.f18733c
            O0.e$a r14 = O0.c.a.f14350m
            r15 = 0
            S.z r8 = S.C2099x.a(r8, r14, r10, r15)
            long r14 = r10.f86140T
            int r14 = java.lang.Long.hashCode(r14)
            z0.J0 r15 = r10.T()
            O0.i r2 = O0.h.c(r2, r10)
            r10.G()
            r28 = r4
            boolean r4 = r10.f86139S
            if (r4 == 0) goto L239
            r10.H(r11)
            goto L23c
        L239:
            r10.r()
        L23c:
            p506z0.H1.c(r8, r9, r10)
            p506z0.H1.c(r15, r7, r10)
            J3.C1366x.f(r14, r10, r5, r10, r12)
            p506z0.H1.c(r2, r6, r10)
            Sb.v r2 = Sb.C2298v.f20504a
            r2.getClass()
            r2 = 48
            r4 = r23
            r5 = 0
            S.T0 r8 = Sb.C2298v.d(r5, r10, r2, r4)
            V.b$a r9 = new V.b$a
            int r2 = r3.y1(r1)
            r9.<init>(r2)
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.e(r13, r2)
            r4 = 0
            O0.i r11 = p154h1.f.a(r2, r0, r4)
            r0 = 2131166195(0x7f0703f3, float:1.7946628E38)
            float r2 = E1.M.f(r10, r0)
            S.e$j r15 = S.C2057e.g(r2)
            float r0 = E1.M.f(r10, r0)
            S.e$j r14 = S.C2057e.g(r0)
            r0 = 613371055(0x248f4caf, float:6.214627E-17)
            r10.P(r0)
            r4 = r28
            boolean r0 = r10.O(r4)
            r2 = r27
            boolean r5 = r10.O(r2)
            r0 = r0 | r5
            boolean r5 = r10.C(r3)
            r0 = r0 | r5
            r5 = r26
            boolean r6 = r10.O(r5)
            r0 = r0 | r6
            r6 = r25
            boolean r7 = r10.O(r6)
            r0 = r0 | r7
            r7 = r22
            boolean r12 = r10.O(r7)
            r0 = r0 | r12
            boolean r12 = r10.C(r1)
            r0 = r0 | r12
            java.lang.Object r12 = r10.A()
            if (r0 != 0) goto L2bd
            r0 = r21
            if (r12 != r0) goto L2ba
            goto L2bd
        L2ba:
            r25 = r18
            goto L2d0
        L2bd:
            com.apple.android.music.library.fragments.K r0 = new com.apple.android.music.library.fragments.K
            r25 = r7
            r7 = r1
            r1 = r4
            r4 = r5
            r5 = r6
            r6 = r25
            r25 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10.t(r0)
            r12 = r0
        L2d0:
            oi.l r12 = (p308oi.l) r12
            r0 = 0
            r10.Y(r0)
            r18 = 0
            r21 = 0
            r16 = 0
            r17 = 0
            r22 = 912(0x390, float:1.278E-42)
            r1 = r13
            r0 = r19
            r13 = r8
            r19 = r12
            r12 = r20
            r20 = r10
            r10 = r9
            V.C2517h.a(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r2 = r20
            r4 = 1
            r2.Y(r4)
            O0.e r4 = O0.c.a.f14340b
            r5 = r24
            O0.i r12 = r5.a(r1, r4)
            java.lang.Object r1 = r25.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r10 = r1.booleanValue()
            r13 = 0
            r15 = 0
            r18 = 64
            r11 = r0
            r17 = r2
            p410u0.h.b(r10, r11, r12, r13, r15, r17, r18)
            r4 = 1
            r2.Y(r4)
        L316:
            z0.S0 r0 = r2.a0()
            if (r0 == 0) goto L327
            com.apple.android.music.library.fragments.L r1 = new com.apple.android.music.library.fragments.L
            r8 = r32
            r9 = r34
            r1.<init>(r3, r8, r9)
            r0.f85921d = r1
        L327:
            return
    }

    public final int y1(android.content.Context r3) {
            r2 = this;
            android.os.Bundle r0 = r2.getArguments()
            r1 = 1
            if (r0 == 0) goto L1f
            android.os.Bundle r2 = r2.getArguments()
            if (r2 == 0) goto L1f
            boolean r2 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r2)
            if (r2 != r1) goto L1f
            android.content.res.Resources r2 = r3.getResources()
            r3 = 2131427448(0x7f0b0078, float:1.8476513E38)
            int r2 = r2.getInteger(r3)
            return r2
        L1f:
            r2 = 3
            int r2 = W.K.e(r2, r3, r1)
            return r2
    }

    public final com.apple.android.music.library.LibraryPinsViewModel z1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f43876H
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library.LibraryPinsViewModel r0 = (com.apple.android.music.library.LibraryPinsViewModel) r0
            return r0
    }
}
