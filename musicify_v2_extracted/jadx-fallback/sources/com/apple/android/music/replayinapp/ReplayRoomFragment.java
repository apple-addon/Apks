package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\b\u0007\u0018\u0000 [2\u00020\u0001:\u0001\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001e\u001a\u00020\u0006*\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u001e\u001a\u00020\u0006*\u00020 2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u001e\u0010!J\u000f\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001bH\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J/\u0010/\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\"2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\u0010.\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b3\u00102J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J%\u00109\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u00108\u001a\u00020*H\u0002¢\u0006\u0004\b9\u0010:J'\u0010?\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\"2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u001b\u0010F\u001a\u0004\u0018\u00010\u00132\b\u0010E\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR\u001a\u0010W\u001a\u00020V8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z¨\u0006a²\u0006\f\u0010^\u001a\u00020]8\nX\u008a\u0084\u0002²\u0006\u0012\u0010`\u001a\b\u0012\u0004\u0012\u00020%0_8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayRoomFragment;", "Lcom/apple/android/music/room2/PathRoomFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "type", "LW8/c;", "getGridStyleFromType", "(Ljava/lang/String;Lz0/n;I)LW8/c;", "LU/E;", "title", "subtitle", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "headers", "(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "LV/M;", "(LV/M;Ljava/lang/String;Ljava/lang/String;)V", "", "getOptionsMenuLayout", "()I", "LBa/C$d;", "rememberActionItems", "(Lz0/n;I)Ljava/util/List;", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "indexInShelf", "extras", "onLockupClicked", "(ILjava/util/List;Landroid/os/Bundle;)V", "getMetricPageId", "()Ljava/lang/String;", "getMetricPageType", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "isShuffle", "playTracks", "(Ljava/util/List;Z)V", "tabId", "selectedYear", "Lcom/apple/android/music/replayinapp/a;", "assetKind", "shareAction", "(Ljava/lang/String;ILcom/apple/android/music/replayinapp/a;)V", "Ljava/io/File;", "assetFile", "launchShareBottomSheet", "(Ljava/io/File;)V", "entityType", "getCategoryForPageEvent", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "roomData", "Lcom/apple/android/music/replayinapp/data/ReplayRoomData;", "Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "shareViewModel$delegate", "Lai/k;", "getShareViewModel", "()Lcom/apple/android/music/replayinapp/ReplayShareViewModel;", "shareViewModel", "Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "viewModel$delegate", "getViewModel", "()Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "viewModel", "LZb/g;", "lockupFactory", "LZb/g;", "getLockupFactory", "()LZb/g;", "Companion", "a", "Lcom/apple/android/music/room2/b;", "roomUiState", "", "accumulator", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayRoomFragment extends com.apple.android.music.room2.PathRoomFragment {
    public static final int $stable = 8;
    public static final com.apple.android.music.replayinapp.ReplayRoomFragment.a Companion = null;
    private static final java.lang.String TAG = "ReplayRoomFragment";
    private final Zb.g lockupFactory;
    private com.apple.android.music.replayinapp.data.ReplayRoomData roomData;
    private final p020ai.k shareViewModel$delegate;
    private final p020ai.k viewModel$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment f48469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48470c;

        public b(java.lang.String r1, com.apple.android.music.replayinapp.ReplayRoomFragment r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f48468a = r1
                r0.f48469b = r2
                r0.f48470c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                U.d r7 = (U.InterfaceC2404d) r7
                z0.n r8 = (p506z0.InterfaceC6988n) r8
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r0)
                r7 = r9 & 17
                r9 = 16
                if (r7 != r9) goto L20
                boolean r7 = r8.j()
                if (r7 != 0) goto L1c
                goto L20
            L1c:
                r8.I()
                goto L55
            L20:
                O0.i$a r0 = O0.i.a.f14365a
                z0.E1 r7 = Rb.n.f17008c
                java.lang.Object r7 = r8.y(r7)
                bc.l r7 = (p036bc.l) r7
                float r1 = r7.f35817b
                r2 = 0
                r5 = 14
                r3 = 0
                r4 = 0
                O0.i r7 = S.O0.j(r0, r1, r2, r3, r4, r5)
                com.apple.android.music.replayinapp.ReplayRoomFragment r9 = r6.f48469b
                com.apple.android.music.replayinapp.data.ReplayRoomData r9 = com.apple.android.music.replayinapp.ReplayRoomFragment.access$getRoomData$p(r9)
                java.lang.String r1 = r6.f48470c
                java.lang.String r9 = com.apple.android.music.replayinapp.q.b(r9, r1, r8)
                java.lang.String r6 = r6.f48468a
                r1 = 0
                p456wa.w0.a(r1, r7, r6, r9, r8)
                r6 = 2131166574(0x7f07056e, float:1.7947397E38)
                float r6 = E1.M.f(r8, r6)
                O0.i r6 = S.C2062f1.f(r0, r6)
                E1.M.c(r6, r8)
            L55:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment f48471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f48472b;

        public c(com.apple.android.music.replayinapp.ReplayRoomFragment r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f48471a = r1
                r0.f48472b = r2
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
                goto Laf
            L26:
                O0.i$a r1 = O0.i.a.f14365a
                z0.E1 r0 = Rb.n.f17008c
                java.lang.Object r0 = r11.y(r0)
                bc.l r0 = (p036bc.l) r0
                float r2 = r0.f35817b
                r0 = 2131166574(0x7f07056e, float:1.7947397E38)
                float r5 = E1.M.f(r11, r0)
                r4 = 0
                r6 = 6
                r3 = 0
                O0.i r1 = S.O0.j(r1, r2, r3, r4, r5, r6)
                r0 = 2132019153(0x7f1407d1, float:1.9676633E38)
                java.lang.String r5 = O1.q.s(r11, r0)
                r0 = 2132019726(0x7f140a0e, float:1.9677795E38)
                java.lang.String r6 = O1.q.s(r11, r0)
                r0 = -1943597742(0xffffffff8c270d52, float:-1.286922E-31)
                r11.P(r0)
                com.apple.android.music.replayinapp.ReplayRoomFragment r0 = r14.f48471a
                boolean r2 = r11.C(r0)
                java.util.ArrayList r14 = r14.f48472b
                boolean r3 = r11.C(r14)
                r2 = r2 | r3
                java.lang.Object r3 = r11.A()
                z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != 0) goto L6b
                if (r3 != r4) goto L74
            L6b:
                Sa.u r3 = new Sa.u
                r2 = 1
                r3.<init>(r0, r2, r14)
                r11.t(r3)
            L74:
                r9 = r3
                oi.a r9 = (p308oi.a) r9
                r11.J()
                r2 = -1943592879(0xffffffff8c272051, float:-1.2874937E-31)
                r11.P(r2)
                boolean r2 = r11.C(r0)
                boolean r3 = r11.C(r14)
                r2 = r2 | r3
                java.lang.Object r3 = r11.A()
                if (r2 != 0) goto L91
                if (r3 != r4) goto L9a
            L91:
                cb.H0 r3 = new cb.H0
                r2 = 4
                r3.<init>(r0, r2, r14)
                r11.t(r3)
            L9a:
                r10 = r3
                oi.a r10 = (p308oi.a) r10
                r11.J()
                r12 = 1769472(0x1b0000, float:2.479558E-39)
                r13 = 6
                r2 = 0
                r4 = 0
                r7 = 2131231666(0x7f0803b2, float:1.807942E38)
                r8 = 2131231672(0x7f0803b8, float:1.8079432E38)
                Sb.a6.b(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            Laf:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment f48474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48475c;

        public d(java.lang.String r1, com.apple.android.music.replayinapp.ReplayRoomFragment r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f48473a = r1
                r0.f48474b = r2
                r0.f48475c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                V.v r7 = (V.InterfaceC2530v) r7
                z0.n r8 = (p506z0.InterfaceC6988n) r8
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r7, r0)
                r7 = r9 & 17
                r9 = 16
                if (r7 != r9) goto L20
                boolean r7 = r8.j()
                if (r7 != 0) goto L1c
                goto L20
            L1c:
                r8.I()
                goto L62
            L20:
                O0.i$a r0 = O0.i.a.f14365a
                r7 = 2131166574(0x7f07056e, float:1.7947397E38)
                float r7 = E1.M.f(r8, r7)
                z0.E1 r9 = Rb.n.f17008c
                java.lang.Object r9 = r8.y(r9)
                bc.l r9 = (p036bc.l) r9
                float r9 = r9.f35823h
                float r7 = r7 - r9
                O1.f r9 = new O1.f
                r9.<init>(r7)
                r7 = 0
                float r1 = (float) r7
                O1.f r2 = new O1.f
                r2.<init>(r1)
                int r1 = r9.compareTo(r2)
                if (r1 >= 0) goto L47
                r9 = r2
            L47:
                r2 = 0
                r5 = 7
                r1 = 0
                r3 = 0
                float r4 = r9.f14397a
                O0.i r9 = S.O0.j(r0, r1, r2, r3, r4, r5)
                com.apple.android.music.replayinapp.ReplayRoomFragment r0 = r6.f48474b
                com.apple.android.music.replayinapp.data.ReplayRoomData r0 = com.apple.android.music.replayinapp.ReplayRoomFragment.access$getRoomData$p(r0)
                java.lang.String r1 = r6.f48475c
                java.lang.String r0 = com.apple.android.music.replayinapp.q.b(r0, r1, r8)
                java.lang.String r6 = r6.f48473a
                p456wa.w0.a(r7, r9, r6, r0, r8)
            L62:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment f48476a;

        public e(com.apple.android.music.replayinapp.ReplayRoomFragment r1) {
                r0 = this;
                r0.f48476a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayRoomFragment r0 = r0.f48476a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment.e f48477a;

        public f(com.apple.android.music.replayinapp.ReplayRoomFragment.e r1) {
                r0 = this;
                r0.f48477a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayRoomFragment$e r0 = r0.f48477a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48478a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f48478a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48478a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48479a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f48479a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48479a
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
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment f48480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48481b;

        public i(com.apple.android.music.replayinapp.ReplayRoomFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f48480a = r1
                r0.f48481b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f48481b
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
                com.apple.android.music.replayinapp.ReplayRoomFragment r2 = r2.f48480a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment f48482a;

        public j(com.apple.android.music.replayinapp.ReplayRoomFragment r1) {
                r0 = this;
                r0.f48482a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayRoomFragment r0 = r0.f48482a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.replayinapp.ReplayRoomFragment.j f48483a;

        public k(com.apple.android.music.replayinapp.ReplayRoomFragment.j r1) {
                r0 = this;
                r0.f48483a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.replayinapp.ReplayRoomFragment$j r0 = r0.f48483a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48484a;

        public l(p020ai.k r1) {
                r0 = this;
                r0.f48484a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48484a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48485a;

        public m(p020ai.k r1) {
                r0 = this;
                r0.f48485a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48485a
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

    static {
            com.apple.android.music.replayinapp.ReplayRoomFragment$a r0 = new com.apple.android.music.replayinapp.ReplayRoomFragment$a
            r0.<init>()
            com.apple.android.music.replayinapp.ReplayRoomFragment.Companion = r0
            return
    }

    public ReplayRoomFragment() {
            r7 = this;
            r7.<init>()
            com.apple.android.music.replayinapp.ReplayRoomFragment$e r0 = new com.apple.android.music.replayinapp.ReplayRoomFragment$e
            r0.<init>(r7)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.replayinapp.ReplayRoomFragment$f r2 = new com.apple.android.music.replayinapp.ReplayRoomFragment$f
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.replayinapp.ReplayShareViewModel> r3 = com.apple.android.music.replayinapp.ReplayShareViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.replayinapp.ReplayRoomFragment$g r4 = new com.apple.android.music.replayinapp.ReplayRoomFragment$g
            r4.<init>(r0)
            com.apple.android.music.replayinapp.ReplayRoomFragment$h r5 = new com.apple.android.music.replayinapp.ReplayRoomFragment$h
            r5.<init>(r0)
            com.apple.android.music.replayinapp.ReplayRoomFragment$i r6 = new com.apple.android.music.replayinapp.ReplayRoomFragment$i
            r6.<init>(r7, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r3, r4, r5, r6)
            r7.shareViewModel$delegate = r0
            Ck.G r0 = new Ck.G
            r3 = 10
            r0.<init>(r7, r3)
            com.apple.android.music.replayinapp.ReplayRoomFragment$j r3 = new com.apple.android.music.replayinapp.ReplayRoomFragment$j
            r3.<init>(r7)
            com.apple.android.music.replayinapp.ReplayRoomFragment$k r4 = new com.apple.android.music.replayinapp.ReplayRoomFragment$k
            r4.<init>(r3)
            ai.k r1 = p020ai.l.a(r1, r4)
            java.lang.Class<com.apple.android.music.replayinapp.ReplayRoomViewModel> r3 = com.apple.android.music.replayinapp.ReplayRoomViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.replayinapp.ReplayRoomFragment$l r3 = new com.apple.android.music.replayinapp.ReplayRoomFragment$l
            r3.<init>(r1)
            com.apple.android.music.replayinapp.ReplayRoomFragment$m r4 = new com.apple.android.music.replayinapp.ReplayRoomFragment$m
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r7, r2, r3, r4, r0)
            r7.viewModel$delegate = r0
            wa.s0 r0 = new wa.s0
            r0.<init>()
            r7.lockupFactory = r0
            return
    }

    public static /* synthetic */ kotlin.Unit A1(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            kotlin.Unit r0 = shareAction$lambda$16$lambda$15(r0)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.e0.c B1(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            androidx.lifecycle.e0$c r0 = viewModel_delegate$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit C1(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            kotlin.Unit r0 = shareAction$lambda$14(r0)
            return r0
    }

    public static /* synthetic */ V.C2512c D1(V.InterfaceC2532x r0) {
            V.c r0 = headers$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit E1(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            kotlin.Unit r0 = onOptionsItemSelected$lambda$9(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit F1(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            kotlin.Unit r0 = rememberActionItems$lambda$8$lambda$6(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit G1(com.apple.android.music.replayinapp.ReplayRoomFragment r0, java.io.File r1) {
            kotlin.Unit r0 = shareAction$lambda$17(r0, r1)
            return r0
    }

    public static /* synthetic */ java.util.List H1() {
            java.util.List r0 = rememberActionItems$lambda$8$lambda$4()
            return r0
    }

    public static /* synthetic */ kotlin.Unit I1(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            kotlin.Unit r0 = shareAction$lambda$16(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit J1(com.apple.android.music.replayinapp.ReplayRoomFragment r0, java.io.File r1, java.lang.String r2) {
            kotlin.Unit r0 = launchShareBottomSheet$lambda$18(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit K1(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            kotlin.Unit r0 = rememberActionItems$lambda$8$lambda$7(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.replayinapp.data.ReplayRoomData access$getRoomData$p(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            com.apple.android.music.replayinapp.data.ReplayRoomData r0 = r0.roomData
            return r0
    }

    public static final /* synthetic */ void access$playTracks(com.apple.android.music.replayinapp.ReplayRoomFragment r0, java.util.List r1, boolean r2) {
            r0.playTracks(r1, r2)
            return
    }

    private final java.lang.String getCategoryForPageEvent(java.lang.String r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            r1 = 0
            if (r0 == 0) goto L1c
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L1b
            r3 = 2132017890(0x7f1402e2, float:1.9674071E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L1b:
            return r1
        L1c:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L37
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L36
            r3 = 2132017889(0x7f1402e1, float:1.967407E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L36:
            return r1
        L37:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L52
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L51
            r3 = 2132017888(0x7f1402e0, float:1.9674067E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L51:
            return r1
        L52:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L6d
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L6c
            r3 = 2132017887(0x7f1402df, float:1.9674065E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L6c:
            return r1
        L6d:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.PLAYLIST_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L88
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L87
            r3 = 2132017891(0x7f1402e3, float:1.9674073E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L87:
            return r1
        L88:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.PLAYLISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto La3
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto La2
            r3 = 2132017892(0x7f1402e4, float:1.9674075E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        La2:
            return r1
        La3:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto Lbe
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto Lbd
            r3 = 2132017894(0x7f1402e6, float:1.967408E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        Lbd:
            return r1
        Lbe:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L10d
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto Ld7
            goto L10d
        Ld7:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.STATION_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto Lf2
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto Lf1
            r3 = 2132017895(0x7f1402e7, float:1.9674081E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        Lf1:
            return r1
        Lf2:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
            java.lang.String r0 = r0.getType()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto L10c
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L10c
            r3 = 2132017884(0x7f1402dc, float:1.967406E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L10c:
            return r1
        L10d:
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L11b
            r3 = 2132017893(0x7f1402e5, float:1.9674077E38)
            java.lang.String r2 = r2.getString(r3)
            return r2
        L11b:
            return r1
    }

    private final com.apple.android.music.replayinapp.ReplayShareViewModel getShareViewModel() {
            r0 = this;
            ai.k r0 = r0.shareViewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.replayinapp.ReplayShareViewModel r0 = (com.apple.android.music.replayinapp.ReplayShareViewModel) r0
            return r0
    }

    private static final V.C2512c headers$lambda$2(V.InterfaceC2532x r2) {
            java.lang.String r0 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r0)
            int r2 = r2.a()
            long r0 = Gj.C1149a.b(r2)
            V.c r2 = new V.c
            r2.<init>(r0)
            return r2
    }

    private final void launchShareBottomSheet(java.io.File r4) {
            r3 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            Ck.I r1 = new Ck.I
            r2 = 6
            r1.<init>(r3, r2, r4)
            com.apple.android.music.ui.modal.d1 r4 = com.apple.android.music.replayinapp.q.a(r0, r4, r1)
            r3.showModalBottomSheet(r4)
            return
    }

    private static final kotlin.Unit launchShareBottomSheet$lambda$18(com.apple.android.music.replayinapp.ReplayRoomFragment r2, java.io.File r3, java.lang.String r4) {
            java.lang.String r0 = "platformId"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r2.isAdded()
            if (r0 == 0) goto L20
            r0 = 1
            r1 = 0
            Yb.f.dismissModalBottomSheet$default(r2, r1, r0, r1)
            com.apple.android.music.replayinapp.ReplayShareViewModel r0 = r2.getShareViewModel()
            androidx.fragment.app.t r2 = r2.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.shareAssetToPlatform(r3, r4, r2)
        L20:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit onOptionsItemSelected$lambda$9(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            r0.dismissAlertDialog()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final void playTracks(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r11, boolean r12) {
            r10 = this;
            p7.a r0 = new p7.a
            java.util.Collection r11 = (java.util.Collection) r11
            r1 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r1]
            java.lang.Object[] r11 = r11.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r11
            r2 = 0
            r0.<init>(r11, r2, r2)
            r11 = r1
            com.apple.android.music.model.CollectionItemView r1 = r0.getItemAtIndex(r11)
            android.content.Context r4 = r10.requireContext()
            java.lang.String r10 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r4, r10)
            android.util.Pair[] r7 = new android.util.Pair[r11]
            r6 = 0
            r8 = 0
            r3 = 0
            r5 = 0
            r9 = 256(0x100, float:3.59E-43)
            r2 = r12
            com.apple.android.music.player.L0.y(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    private static final com.apple.android.music.room2.b rememberActionItems$lambda$3(p506z0.D1<? extends com.apple.android.music.room2.b> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.room2.b r0 = (com.apple.android.music.room2.b) r0
            return r0
    }

    private static final java.util.List rememberActionItems$lambda$8$lambda$4() {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    private static final java.util.List<Ba.C.d> rememberActionItems$lambda$8$lambda$5(p020ai.k<? extends java.util.List<Ba.C.d>> r0) {
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private static final kotlin.Unit rememberActionItems$lambda$8$lambda$6(com.apple.android.music.replayinapp.ReplayRoomFragment r2) {
            com.apple.android.music.common.views.b0 r0 = new com.apple.android.music.common.views.b0
            r1 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            r0.<init>(r1)
            r2.onOptionsItemSelected(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit rememberActionItems$lambda$8$lambda$7(com.apple.android.music.replayinapp.ReplayRoomFragment r2) {
            com.apple.android.music.common.views.b0 r0 = new com.apple.android.music.common.views.b0
            r1 = 2131361971(0x7f0a00b3, float:1.834371E38)
            r0.<init>(r1)
            r2.onOptionsItemSelected(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private final void shareAction(java.lang.String r12, int r13, com.apple.android.music.replayinapp.a r14) {
            r11 = this;
            com.apple.android.music.ui.modal.B0 r0 = new com.apple.android.music.ui.modal.B0
            android.content.Context r1 = r11.requireContext()
            r2 = 2132019359(0x7f14089f, float:1.967705E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            Ck.V r2 = new Ck.V
            r3 = 11
            r2.<init>(r11, r3)
            r3 = 0
            r0.<init>(r1, r3, r2)
            r11.showAlertDialog(r0)
            android.content.Context r0 = r11.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r0 = com.apple.android.music.utils.C4153i.x(r0)
            if (r0 == 0) goto L33
            wa.b r0 = p456wa.EnumC6668b.DARK
        L31:
            r5 = r0
            goto L36
        L33:
            wa.b r0 = p456wa.EnumC6668b.LIGHT
            goto L31
        L36:
            com.apple.android.music.replayinapp.ReplayShareViewModel r1 = r11.getShareViewModel()
            Sa.r r7 = new Sa.r
            r0 = 10
            r7.<init>(r11, r0)
            Ck.W r8 = new Ck.W
            r0 = 7
            r8.<init>(r11, r0)
            r10 = 0
            r6 = 0
            r9 = 16
            r2 = r12
            r4 = r13
            r3 = r14
            com.apple.android.music.replayinapp.ReplayShareViewModel.downloadShareAsset$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    private static final kotlin.Unit shareAction$lambda$14(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            r0.dismissAlertDialog()
            com.apple.android.music.replayinapp.ReplayShareViewModel r0 = r0.getShareViewModel()
            r0.cancelDownloading()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit shareAction$lambda$16(com.apple.android.music.replayinapp.ReplayRoomFragment r5) {
            com.apple.android.music.ui.modal.a r0 = new com.apple.android.music.ui.modal.a
            android.content.Context r1 = r5.getContext()
            r2 = 0
            if (r1 == 0) goto L11
            r3 = 2132019345(0x7f140891, float:1.9677022E38)
            java.lang.String r1 = r1.getString(r3)
            goto L12
        L11:
            r1 = r2
        L12:
            Sa.p r3 = new Sa.p
            r4 = 12
            r3.<init>(r5, r4)
            r0.<init>(r1, r2, r3)
            r5.showAlertDialog(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }

    private static final kotlin.Unit shareAction$lambda$16$lambda$15(com.apple.android.music.replayinapp.ReplayRoomFragment r0) {
            r0.dismissAlertDialog()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit shareAction$lambda$17(com.apple.android.music.replayinapp.ReplayRoomFragment r1, java.io.File r2) {
            java.lang.String r0 = "assetFile"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.dismissAlertDialog()
            r1.launchShareBottomSheet(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final androidx.lifecycle.e0.c viewModel_delegate$lambda$0(com.apple.android.music.replayinapp.ReplayRoomFragment r3) {
            com.apple.android.music.replayinapp.ReplayRoomViewModel$a r0 = new com.apple.android.music.replayinapp.ReplayRoomViewModel$a
            com.apple.android.music.replayinapp.data.ReplayRoomData r1 = r3.roomData
            if (r1 == 0) goto Lb
            java.lang.String r1 = r1.getViewId()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.String r2 = r3.getPath()
            java.util.Map r3 = r3.getExtraQueryParams()
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public W8.c getGridStyleFromType(java.lang.String r1, p506z0.InterfaceC6988n r2, int r3) {
            r0 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = -208238331(0xfffffffff3968905, float:-2.385326E31)
            r2.P(r0)
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUMS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ALBUM_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.PLAYLIST_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.STATION_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L48
            goto L8d
        L48:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8a
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8a
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8a
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTIST_PERIOD_SUMMARIES
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L79
            goto L8a
        L79:
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L88
            W8.c r0 = W8.c.f24809c
            goto L8f
        L88:
            r0 = 0
            goto L8f
        L8a:
            W8.c r0 = W8.c.edgeToEdge
            goto L8f
        L8d:
            W8.c r0 = W8.c.f24807b
        L8f:
            r2.J()
            return r0
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, Yb.i
    public Zb.g getLockupFactory() {
            r0 = this;
            Zb.g r0 = r0.lockupFactory
            return r0
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageId() {
            r4 = this;
            com.apple.android.music.replayinapp.data.ReplayRoomData r0 = r4.roomData
            r1 = 0
            if (r0 == 0) goto La
            java.lang.Integer r0 = r0.getSelectedMonth()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 == 0) goto L48
            java.util.Locale r0 = java.util.Locale.getDefault()
            com.apple.android.music.replayinapp.data.ReplayRoomData r2 = r4.roomData
            if (r2 == 0) goto L1a
            java.lang.Integer r2 = r2.getSelectedMonth()
            goto L1b
        L1a:
            r2 = r1
        L1b:
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r3 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "%02d"
            java.lang.String r0 = java.lang.String.format(r0, r3, r2)
            com.apple.android.music.replayinapp.data.ReplayRoomData r2 = r4.roomData
            if (r2 == 0) goto L37
            int r2 = r2.getSelectedYear()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L38
        L37:
            r2 = r1
        L38:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            goto L56
        L48:
            com.apple.android.music.replayinapp.data.ReplayRoomData r0 = r4.roomData
            if (r0 == 0) goto L55
            int r0 = r0.getSelectedYear()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L56
        L55:
            r0 = r1
        L56:
            android.content.Context r2 = r4.getContext()
            if (r2 == 0) goto L74
            com.apple.android.music.replayinapp.data.ReplayRoomData r3 = r4.roomData
            if (r3 == 0) goto L64
            java.lang.String r1 = r3.getEntityType()
        L64:
            java.lang.String r4 = r4.getCategoryForPageEvent(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r4}
            r0 = 2132019346(0x7f140892, float:1.9677024E38)
            java.lang.String r4 = r2.getString(r0, r4)
            return r4
        L74:
            return r1
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Replay"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689494(0x7f0f0016, float:1.9008005E38)
            return r0
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public com.apple.android.music.replayinapp.ReplayRoomViewModel getViewModel() {
            r0 = this;
            ai.k r0 = r0.viewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.replayinapp.ReplayRoomViewModel r0 = (com.apple.android.music.replayinapp.ReplayRoomViewModel) r0
            return r0
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public /* bridge */ /* synthetic */ com.apple.android.music.room2.PathRoomViewModel getViewModel() {
            r0 = this;
            com.apple.android.music.replayinapp.ReplayRoomViewModel r0 = r0.getViewModel()
            return r0
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public void headers(U.E r5, java.lang.String r6, java.lang.String r7, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r8) {
            r4 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.replayinapp.ReplayRoomFragment$b r0 = new com.apple.android.music.replayinapp.ReplayRoomFragment$b
            r0.<init>(r6, r4, r7)
            H0.h r6 = new H0.h
            r7 = -2011020027(0xffffffff88224505, float:-4.8831234E-34)
            r1 = 1
            r6.<init>(r7, r0, r1)
            r7 = 0
            r0 = 3
            U.E.f(r5, r7, r6, r0)
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r4.roomData
            if (r6 == 0) goto L21
            java.lang.String r6 = r6.getViewId()
            goto L22
        L21:
            r6 = r7
        L22:
            java.lang.String r2 = "top-songs"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r2)
            if (r6 != 0) goto L4e
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r4.roomData
            if (r6 == 0) goto L33
            java.lang.String r6 = r6.getViewId()
            goto L34
        L33:
            r6 = r7
        L34:
            java.lang.String r2 = "top-song-by-month"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r2)
            if (r6 != 0) goto L4e
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r4.roomData
            if (r6 == 0) goto L45
            java.lang.String r6 = r6.getViewId()
            goto L46
        L45:
            r6 = r7
        L46:
            java.lang.String r2 = "top-songs-for-months"
            boolean r6 = kotlin.jvm.internal.l.c(r6, r2)
            if (r6 == 0) goto Lb9
        L4e:
            if (r8 == 0) goto L9f
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r8, r2)
            r6.<init>(r2)
            java.util.Iterator r8 = r8.iterator()
        L61:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r8.next()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r3 == 0) goto L75
            r3 = r2
            com.apple.android.music.mediaapi.models.MusicSummaries r3 = (com.apple.android.music.mediaapi.models.MusicSummaries) r3
            goto L76
        L75:
            r3 = r7
        L76:
            if (r3 == 0) goto L80
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.unwrapEntity()
            if (r3 != 0) goto L7f
            goto L80
        L7f:
            r2 = r3
        L80:
            r6.add(r2)
            goto L61
        L84:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r6 = r6.iterator()
        L8d:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto La0
            java.lang.Object r2 = r6.next()
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.Song
            if (r3 == 0) goto L8d
            r8.add(r2)
            goto L8d
        L9f:
            r8 = r7
        La0:
            if (r8 == 0) goto Lb9
            boolean r6 = r8.isEmpty()
            if (r6 == 0) goto La9
            goto Lb9
        La9:
            com.apple.android.music.replayinapp.ReplayRoomFragment$c r6 = new com.apple.android.music.replayinapp.ReplayRoomFragment$c
            r6.<init>(r4, r8)
            H0.h r4 = new H0.h
            r8 = 879154043(0x3466d37b, float:2.1497355E-7)
            r4.<init>(r8, r6, r1)
            U.E.f(r5, r7, r4, r0)
        Lb9:
            return
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public void headers(V.M r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            Bc.a r0 = new Bc.a
            r1 = 11
            r0.<init>(r1)
            com.apple.android.music.replayinapp.ReplayRoomFragment$d r1 = new com.apple.android.music.replayinapp.ReplayRoomFragment$d
            r1.<init>(r4, r2, r5)
            H0.h r2 = new H0.h
            r4 = 979825946(0x3a66f51a, float:8.8103267E-4)
            r5 = 1
            r2.<init>(r4, r1, r5)
            r4 = 5
            r5 = 0
            V.M.c(r3, r5, r0, r2, r4)
            return
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onCollectionsDownloadedRefresh() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L14
            java.lang.String r0 = "intent_key_room_data"
            java.lang.Class<com.apple.android.music.replayinapp.data.ReplayRoomData> r1 = com.apple.android.music.replayinapp.data.ReplayRoomData.class
            android.os.Parcelable r3 = com.apple.android.music.utils.ExtensionsKt.j(r3, r0, r1)
            com.apple.android.music.replayinapp.data.ReplayRoomData r3 = (com.apple.android.music.replayinapp.data.ReplayRoomData) r3
            goto L15
        L14:
            r3 = 0
        L15:
            r2.roomData = r3
            return
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "Replay"
            r1.pushPlayActivityFeatureName(r0)
            android.view.View r1 = super.onCreateView(r2, r3, r4)
            return r1
    }

    @Override // p398t8.c
    public /* bridge */ /* synthetic */ void onDownloadEventData(p398t8.b r1, java.lang.Object r2) {
            r0 = this;
            return
    }

    @Override // Yb.i
    public void onLockupClicked(int r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r5.get(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.MusicSummariesMilestones
            r2 = 0
            if (r1 == 0) goto L3a
            com.apple.android.music.replayinapp.data.ReplayRoomData r4 = r3.roomData
            if (r4 == 0) goto L19
            java.lang.String r4 = r4.getTabId()
            goto L1a
        L19:
            r4 = r2
        L1a:
            com.apple.android.music.replayinapp.data.ReplayRoomData r5 = r3.roomData
            if (r5 == 0) goto L27
            int r5 = r5.getSelectedYear()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L28
        L27:
            r5 = r2
        L28:
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r3.roomData
            if (r6 == 0) goto L30
            java.lang.Integer r2 = r6.getSelectedMonth()
        L30:
            O4.w r3 = E1.M.g(r3)
            com.apple.android.music.mediaapi.models.MusicSummariesMilestones r0 = (com.apple.android.music.mediaapi.models.MusicSummariesMilestones) r0
            com.apple.android.music.replayinapp.q.d(r3, r0, r4, r5, r2)
            return
        L3a:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            if (r6 == 0) goto L44
            r0.putAll(r6)
        L44:
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r3.roomData
            if (r6 == 0) goto L4c
            java.lang.String r2 = r6.getTabId()
        L4c:
            java.lang.String r6 = "intent_key_tab_id"
            r0.putString(r6, r2)
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r3.roomData
            if (r6 == 0) goto L5e
            int r6 = r6.getSelectedYear()
            java.lang.String r1 = "intent_key_selected_year"
            r0.putInt(r1, r6)
        L5e:
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r3.roomData
            if (r6 == 0) goto L71
            java.lang.Integer r6 = r6.getSelectedMonth()
            if (r6 == 0) goto L71
            int r6 = r6.intValue()
            java.lang.String r1 = "intent_key_selected_month"
            r0.putInt(r1, r6)
        L71:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            super.onLockupClicked(r4, r5, r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(android.view.MenuItem r18) {
            r17 = this;
            r0 = r17
            r1 = 10
            r2 = 1
            java.lang.String r3 = "item"
            r4 = r18
            kotlin.jvm.internal.l.g(r4, r3)
            int r3 = r4.getItemId()
            r5 = 0
            r6 = 2131361971(0x7f0a00b3, float:1.834371E38)
            r10 = 0
            if (r3 == r6) goto L7b
            r6 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            if (r3 == r6) goto L21
            boolean r0 = super.onOptionsItemSelected(r18)
            return r0
        L21:
            com.apple.android.music.replayinapp.data.ReplayRoomData r3 = r0.roomData
            if (r3 == 0) goto L2a
            java.lang.String r3 = r3.getTabId()
            goto L2b
        L2a:
            r3 = r10
        L2b:
            com.apple.android.music.replayinapp.data.ReplayRoomData r4 = r0.roomData
            if (r4 == 0) goto L38
            int r4 = r4.getSelectedYear()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L39
        L38:
            r4 = r10
        L39:
            com.apple.android.music.replayinapp.data.ReplayRoomData r6 = r0.roomData
            if (r6 == 0) goto L42
            com.apple.android.music.replayinapp.a r6 = r6.getAssetKind()
            goto L43
        L42:
            r6 = r10
        L43:
            java.util.Objects.toString(r6)
            if (r3 == 0) goto L55
            if (r4 == 0) goto L55
            if (r6 != 0) goto L4d
            goto L55
        L4d:
            int r1 = r4.intValue()
            r0.shareAction(r3, r1, r6)
            goto L6f
        L55:
            com.apple.android.music.ui.modal.a r3 = new com.apple.android.music.ui.modal.a
            android.content.Context r4 = r0.getContext()
            if (r4 == 0) goto L64
            r6 = 2132019345(0x7f140891, float:1.9677022E38)
            java.lang.String r10 = r4.getString(r6)
        L64:
            E5.a r4 = new E5.a
            r4.<init>(r0, r1)
            r3.<init>(r10, r5, r4)
            r0.showAlertDialog(r3)
        L6f:
            android.content.Context r1 = r0.requireContext()
            java.lang.String r0 = r0.getMetricPageId()
            com.apple.android.music.metrics.b.L(r1, r0)
            return r2
        L7b:
            com.apple.android.music.replayinapp.ReplayRoomViewModel r3 = r0.getViewModel()
            Qj.x0 r3 = r3.getRoomUiStateFlow()
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.room2.b r3 = (com.apple.android.music.room2.b) r3
            boolean r4 = r3 instanceof com.apple.android.music.room2.b.c
            if (r4 == 0) goto L17d
            com.apple.android.music.room2.b$c r3 = (com.apple.android.music.room2.b.c) r3
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r3.f48697d
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = p042bi.p.A(r3, r1)
            r4.<init>(r6)
            java.util.Iterator r3 = r3.iterator()
        La0:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto Lc3
            java.lang.Object r6 = r3.next()
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r7 == 0) goto Lb4
            r7 = r6
            com.apple.android.music.mediaapi.models.MusicSummaries r7 = (com.apple.android.music.mediaapi.models.MusicSummaries) r7
            goto Lb5
        Lb4:
            r7 = r10
        Lb5:
            if (r7 == 0) goto Lbf
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.unwrapEntity()
            if (r7 != 0) goto Lbe
            goto Lbf
        Lbe:
            r6 = r7
        Lbf:
            r4.add(r6)
            goto La0
        Lc3:
            androidx.fragment.app.t r7 = r0.requireActivity()
            java.lang.String r3 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r7, r3)
            boolean r3 = F9.o.t()
            if (r3 != 0) goto Ld6
            com.apple.android.music.common.r.u0(r7)
            return r2
        Ld6:
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r6 = "intent_destination_id"
            r8 = 2131361931(0x7f0a008b, float:1.8343628E38)
            r3.putInt(r6, r8)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r3)
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            int r6 = r6.getPosition()
            java.lang.String r8 = "intent_key_library_detail_pagetype_position"
            r3.putInt(r8, r6)
            com.apple.android.music.model.Playlist r6 = new com.apple.android.music.model.Playlist
            r6.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            int r1 = p042bi.p.A(r4, r1)
            r8.<init>(r1)
            java.util.Iterator r1 = r4.iterator()
            r4 = 0
        L104:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L12a
            java.lang.Object r9 = r1.next()
            int r11 = r4 + 1
            if (r4 < 0) goto L126
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            java.lang.String r4 = java.lang.String.valueOf(r4)
            com.apple.android.music.model.CollectionItemView r9 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r9, r10, r2, r10)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r4, r9)
            r8.add(r12)
            r4 = r11
            goto L104
        L126:
            p042bi.o.z()
            throw r5
        L12a:
            java.util.Map r1 = p042bi.H.y(r8)
            r6.setChildren(r1)
            java.lang.String r1 = "intent_key_add_item_to_playlist"
            r3.putSerializable(r1, r6)
            java.lang.String r1 = "intent_key_is_adding_multiple_items_to_playlist"
            r3.putBoolean(r1, r2)
            java.lang.String r1 = "startEnterTransition"
            r4 = 2130771988(0x7f010014, float:1.7147082E38)
            r3.putInt(r1, r4)
            java.lang.String r1 = "startExitTransition"
            r4 = 2130771982(0x7f01000e, float:1.714707E38)
            r3.putInt(r1, r4)
            java.lang.String r1 = "finishEnterTransition"
            r3.putInt(r1, r4)
            java.lang.String r1 = "finishExitTransition"
            r4 = 2130771983(0x7f01000f, float:1.7147072E38)
            r3.putInt(r1, r4)
            java.lang.String r1 = "intent_key_fragments_to_pop"
            r3.putInt(r1, r2)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST
            java.util.HashMap r13 = r1.getActionDetail()
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            r11 = 0
            r12 = 0
            com.apple.android.music.metrics.b.t(r7, r8, r9, r10, r11, r12, r13)
            O4.w r11 = E1.M.g(r0)
            r12 = 2131361931(0x7f0a008b, float:1.8343628E38)
            r16 = 12
            r14 = 0
            r15 = 0
            r13 = r3
            M9.p.p(r11, r12, r13, r14, r15, r16)
        L17d:
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onViewCreated(r2, r3)
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            r2 = 0
            com.apple.android.music.metrics.c.i(r1, r2)
            return
    }

    @Override // com.apple.android.music.room2.PathRoomFragment, com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.replayinapp.ReplayRoomViewModel r1 = r1.getViewModel()
            r1.reloadPage()
            return
    }

    @Override // com.apple.android.music.room2.PathRoomFragment
    public java.util.List<Ba.C.d> rememberActionItems(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r15 = -1159588033(0xffffffffbae2173f, float:-0.001724936)
            r14.P(r15)
            com.apple.android.music.replayinapp.ReplayRoomViewModel r15 = r13.getViewModel()
            Qj.x0 r15 = r15.getRoomUiStateFlow()
            z0.t0 r15 = p333q3.b.c(r15, r14)
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r0 = r14.y(r0)
            android.content.res.Resources r0 = (android.content.res.Resources) r0
            com.apple.android.music.room2.b r1 = rememberActionItems$lambda$3(r15)
            boolean r1 = r1 instanceof com.apple.android.music.room2.b.c
            r2 = 607951496(0x243c9a88, float:4.0896895E-17)
            r14.P(r2)
            boolean r1 = r14.c(r1)
            boolean r2 = r14.O(r0)
            r1 = r1 | r2
            java.lang.Object r2 = r14.A()
            if (r1 != 0) goto L39
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L103
        L39:
            com.apple.android.music.collection.mediaapi.viewmodel.c r1 = new com.apple.android.music.collection.mediaapi.viewmodel.c
            r2 = 2
            r1.<init>(r2)
            ai.t r1 = p020ai.l.b(r1)
            com.apple.android.music.replayinapp.data.ReplayRoomData r2 = r13.roomData
            r3 = 0
            if (r2 == 0) goto L4d
            java.lang.String r2 = r2.getEntityType()
            goto L4e
        L4d:
            r2 = r3
        L4e:
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.PLAYLIST_PERIOD_SUMMARIES
            java.lang.String r4 = r4.getType()
            boolean r4 = kotlin.jvm.internal.l.c(r2, r4)
            java.lang.String r5 = "getString(...)"
            if (r4 != 0) goto L99
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.STATION_PERIOD_SUMMARIES
            java.lang.String r4 = r4.getType()
            boolean r4 = kotlin.jvm.internal.l.c(r2, r4)
            if (r4 != 0) goto L99
            com.apple.android.music.mediaapi.models.Type r4 = com.apple.android.music.mediaapi.models.Type.MUSIC_SUMMARIES_MILESTONES
            java.lang.String r4 = r4.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L75
            goto L99
        L75:
            java.util.List r2 = rememberActionItems$lambda$8$lambda$5(r1)
            Ba.C$d r6 = new Ba.C$d
            r4 = 2132019620(0x7f1409a4, float:1.967758E38)
            java.lang.String r7 = r0.getString(r4)
            kotlin.jvm.internal.l.f(r7, r5)
            Sa.t r11 = new Sa.t
            r4 = 10
            r11.<init>(r13, r4)
            r9 = 0
            r10 = 0
            r8 = 2131231957(0x7f0804d5, float:1.808001E38)
            r12 = 12
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r2.add(r6)
        L99:
            com.apple.android.music.room2.b r15 = rememberActionItems$lambda$3(r15)
            boolean r15 = r15 instanceof com.apple.android.music.room2.b.c
            if (r15 == 0) goto Lf3
            com.apple.android.music.replayinapp.data.ReplayRoomData r15 = r13.roomData
            if (r15 == 0) goto Laa
            java.lang.String r15 = r15.getEntityType()
            goto Lab
        Laa:
            r15 = r3
        Lab:
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r15, r2)
            if (r2 != 0) goto Lcf
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.SONG_PERIOD_SUMMARIES
            java.lang.String r2 = r2.getType()
            boolean r2 = kotlin.jvm.internal.l.c(r15, r2)
            if (r2 != 0) goto Lcf
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.MONTHLY_SONG_PERIOD_SUMMARIES
            java.lang.String r2 = r2.getType()
            boolean r15 = kotlin.jvm.internal.l.c(r15, r2)
            if (r15 == 0) goto Lf3
        Lcf:
            java.util.List r15 = rememberActionItems$lambda$8$lambda$5(r1)
            Ba.C$d r6 = new Ba.C$d
            r2 = 2132017539(0x7f140183, float:1.967336E38)
            java.lang.String r7 = r0.getString(r2)
            kotlin.jvm.internal.l.f(r7, r5)
            O.l r11 = new O.l
            r0 = 10
            r11.<init>(r13, r0)
            r9 = 0
            r10 = 0
            r8 = 2131232853(0x7f080855, float:1.8081827E38)
            r12 = 12
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r15.add(r6)
        Lf3:
            boolean r13 = r1.isInitialized()
            if (r13 == 0) goto Lff
            java.util.List r13 = rememberActionItems$lambda$8$lambda$5(r1)
            r2 = r13
            goto L100
        Lff:
            r2 = r3
        L100:
            r14.t(r2)
        L103:
            java.util.List r2 = (java.util.List) r2
            r14.J()
            r14.J()
            return r2
    }
}
