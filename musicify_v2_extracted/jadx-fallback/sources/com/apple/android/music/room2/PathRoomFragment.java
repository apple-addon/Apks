package com.apple.android.music.room2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0014\u001a\u00020\u0013*\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0014\u001a\u00020\u0013*\u00020\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b'\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010&J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J'\u00102\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020*2\u0006\u00101\u001a\u000200H\u0003¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b7\u00105R$\u00108\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010&\"\u0004\b;\u0010<R<\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050=8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR$\u0010/\u001a\u00020*2\u0006\u0010>\u001a\u00020*8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b/\u0010C\u001a\u0004\b/\u0010,R\u001b\u0010I\u001a\u00020D8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u0002008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010L¨\u0006P²\u0006\f\u0010.\u001a\u00020-8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/room2/PathRoomFragment;", "LYb/i;", "<init>", "()V", "", "", "types", "type", "LW8/c;", "getGridStyle", "(Ljava/util/Set;Ljava/lang/String;Lz0/n;I)LW8/c;", "getGridStyleFromType", "(Ljava/lang/String;Lz0/n;I)LW8/c;", "LU/E;", "title", "subtitle", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "", "headers", "(LU/E;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "LBa/C$d;", "rememberActionItems", "(Lz0/n;I)Ljava/util/List;", "LV/M;", "(LV/M;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "PageContent", "(Lz0/n;I)V", "Lcom/apple/android/music/common/v0;", "newFavoriteStateItem", "reloadFromFavoriteUpdateEvent", "(Lcom/apple/android/music/common/v0;)V", "getMetricPageType", "()Ljava/lang/String;", "getMetricPageId", "getPageUrl", "getMetricPageUrl", "", "isMetricImpressionEnabled", "()Z", "Lcom/apple/android/music/room2/b;", "roomUiState", "isExpandedDisplayStyle", "LZb/g;", "mixedContentLockupFactory", "RoomContent", "(Lcom/apple/android/music/room2/b;ZLZb/g;Lz0/n;I)V", "getExpandedDisplayStyleFromType", "(Ljava/lang/String;)Z", "ignoreStartPaddingOnStackedList", "ignoreEndPaddingOnStackedList", "path", "Ljava/lang/String;", "getPath", "setPath", "(Ljava/lang/String;)V", "", "value", "extraQueryParams", "Ljava/util/Map;", "getExtraQueryParams", "()Ljava/util/Map;", "Z", "Lcom/apple/android/music/room2/PathRoomViewModel;", "viewModel$delegate", "Lai/k;", "getViewModel", "()Lcom/apple/android/music/room2/PathRoomViewModel;", "viewModel", "lockupFactory$delegate", "getLockupFactory", "()LZb/g;", "lockupFactory", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PathRoomFragment extends Yb.i {
    public static final int $stable = 8;
    public static final com.apple.android.music.room2.PathRoomFragment.a Companion = null;
    public static final java.lang.String INTENT_KEY_ACTION_BAR_TITLE = "intent_key_action_bar_title";
    public static final java.lang.String INTENT_KEY_IS_EXPANDED_DISPLAY_STYLE = "key_is_expanded_display_style";
    public static final java.lang.String INTENT_KEY_PATH = "intent_key_path";
    public static final java.lang.String INTENT_KEY_QUERY_PARAMETERS = "intent_key_query_parameters";
    private static final java.lang.String TAG = "PathRoomFragment";
    private java.util.Map<java.lang.String, java.lang.String> extraQueryParams;
    private boolean isExpandedDisplayStyle;
    private final p020ai.k lockupFactory$delegate;
    private java.lang.String path;
    private final p020ai.k viewModel$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomFragment f48659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48660b;

        public b(com.apple.android.music.room2.PathRoomFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f48659a = r1
                r0.f48660b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r6 = this;
                r4 = r7
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r8 = (java.lang.Number) r8
                int r7 = r8.intValue()
                r7 = r7 & 3
                r8 = 2
                if (r7 != r8) goto L19
                boolean r7 = r4.j()
                if (r7 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L65
            L19:
                r7 = 1269355015(0x4ba8d207, float:2.212763E7)
                r4.P(r7)
                z0.t0 r7 = r6.f48660b
                com.apple.android.music.room2.b r8 = com.apple.android.music.room2.PathRoomFragment.access$PageContent$lambda$3(r7)
                boolean r8 = r8 instanceof com.apple.android.music.room2.b.c
                com.apple.android.music.room2.PathRoomFragment r0 = r6.f48659a
                if (r8 == 0) goto L52
                kotlin.Unit r6 = kotlin.Unit.f62964a
                r8 = 1269357450(0x4ba8db8a, float:2.21325E7)
                r4.P(r8)
                boolean r8 = r4.C(r0)
                java.lang.Object r1 = r4.A()
                if (r8 != 0) goto L41
                z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
                if (r1 != r8) goto L4a
            L41:
                com.apple.android.music.room2.a r1 = new com.apple.android.music.room2.a
                r8 = 0
                r1.<init>(r0, r8)
                r4.t(r1)
            L4a:
                oi.p r1 = (p308oi.p) r1
                r4.J()
                p506z0.V.g(r6, r1, r4)
            L52:
                r4.J()
                com.apple.android.music.room2.b r1 = com.apple.android.music.room2.PathRoomFragment.access$PageContent$lambda$3(r7)
                boolean r2 = r0.isExpandedDisplayStyle()
                Zb.g r3 = r0.getMixedContentLockupFactory()
                r5 = 0
                com.apple.android.music.room2.PathRoomFragment.access$RoomContent(r0, r1, r2, r3, r4, r5)
            L65:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ W8.c f48661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p268mh.C5525w f48662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f48663c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f48664d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.b.c f48665e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomFragment f48666f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48667g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f48668h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f48669j;

        public c(W8.c r1, p268mh.C5525w r2, boolean r3, boolean r4, com.apple.android.music.room2.b.c r5, com.apple.android.music.room2.PathRoomFragment r6, java.lang.String r7, boolean r8, boolean r9) {
                r0 = this;
                r0.<init>()
                r0.f48661a = r1
                r0.f48662b = r2
                r0.f48663c = r3
                r0.f48664d = r4
                r0.f48665e = r5
                r0.f48666f = r6
                r0.f48667g = r7
                r0.f48668h = r8
                r0.f48669j = r9
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
                r16 = this;
                r0 = r16
                r5 = r17
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                r1 = r18
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r1 = r1 & 3
                r2 = 2
                if (r1 != r2) goto L1f
                boolean r1 = r5.j()
                if (r1 != 0) goto L1a
                goto L1f
            L1a:
                r5.I()
                goto L247
            L1f:
                W8.c r1 = W8.c.edgeToEdge
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                W8.c r4 = r0.f48661a
                com.apple.android.music.room2.PathRoomFragment r13 = r0.f48666f
                r6 = 384(0x180, float:5.38E-43)
                r7 = 6
                mh.w r8 = r0.f48662b
                O0.i$a r9 = O0.i.a.f14365a
                r10 = 0
                r12 = 1
                boolean r14 = r0.f48664d
                boolean r15 = r0.f48663c
                com.apple.android.music.room2.b$c r11 = r0.f48665e
                if (r4 != r1) goto L14b
                r1 = -1719595157(0xffffffff99810f6b, float:-1.3344515E-23)
                r5.P(r1)
                O0.i r1 = Gj.f.k(r9, r8, r10, r7)
                Sb.v r4 = Sb.C2298v.f20504a
                r7 = -1579486058(0xffffffffa1daf496, float:-1.4836996E-18)
                r5.P(r7)
                if (r15 != 0) goto L57
                if (r14 == 0) goto L57
                boolean r7 = Rb.I.a(r5)
                if (r7 == 0) goto L55
                goto L57
            L55:
                r7 = 0
                goto L58
            L57:
                r7 = r12
            L58:
                r5.J()
                r4.getClass()
                S.T0 r9 = Sb.C2298v.e(r7, r10, r5, r6, r2)
                r2 = r1
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r11.f48697d
                java.lang.String r4 = r0.f48667g
                boolean r6 = com.apple.android.music.room2.PathRoomFragment.access$ignoreStartPaddingOnStackedList(r13, r4)
                if (r6 == 0) goto L73
                boolean r6 = r0.f48668h
                if (r6 != 0) goto L73
                r6 = r12
                goto L74
            L73:
                r6 = 0
            L74:
                boolean r7 = com.apple.android.music.room2.PathRoomFragment.access$ignoreEndPaddingOnStackedList(r13, r4)
                if (r15 == 0) goto Laa
                r8 = -1718990068(0xffffffff998a4b0c, float:-1.4299177E-23)
                r5.P(r8)
                r8 = -1579470802(0xffffffffa1db302e, float:-1.485277E-18)
                r5.P(r8)
                boolean r8 = r5.C(r13)
                boolean r10 = r5.C(r11)
                r8 = r8 | r10
                java.lang.Object r10 = r5.A()
                if (r8 != 0) goto L97
                if (r10 != r3) goto La0
            L97:
                Aa.h r10 = new Aa.h
                r8 = 0
                r10.<init>(r13, r8, r11)
                r5.t(r10)
            La0:
                r11 = r10
                oi.l r11 = (p308oi.l) r11
                r5.J()
                r5.J()
                goto Le6
            Laa:
                if (r14 == 0) goto Ldc
                r8 = -1718529036(0xffffffff999153f4, float:-1.5026557E-23)
                r5.P(r8)
                r8 = -1579455930(0xffffffffa1db6a46, float:-1.4868148E-18)
                r5.P(r8)
                boolean r8 = r5.C(r13)
                boolean r10 = r5.C(r11)
                r8 = r8 | r10
                java.lang.Object r10 = r5.A()
                if (r8 != 0) goto Lc9
                if (r10 != r3) goto Ld2
            Lc9:
                Aa.i r10 = new Aa.i
                r8 = 0
                r10.<init>(r13, r8, r11)
                r5.t(r10)
            Ld2:
                r11 = r10
                oi.l r11 = (p308oi.l) r11
                r5.J()
                r5.J()
                goto Le6
            Ldc:
                r8 = -1718198793(0xffffffff99965df7, float:-1.5547589E-23)
                r5.P(r8)
                r5.J()
                r11 = 0
            Le6:
                boolean r0 = r0.f48669j
                if (r0 != 0) goto Lf3
                boolean r0 = com.apple.android.music.room2.PathRoomFragment.access$getExpandedDisplayStyleFromType(r13, r4)
                if (r0 == 0) goto Lf1
                goto Lf3
            Lf1:
                r8 = 0
                goto Lf4
            Lf3:
                r8 = r12
            Lf4:
                r0 = -1579442191(0xffffffffa1db9ff1, float:-1.4882353E-18)
                r5.P(r0)
                boolean r0 = r5.C(r13)
                java.lang.Object r4 = r5.A()
                if (r0 != 0) goto L106
                if (r4 != r3) goto L10f
            L106:
                Aa.j r4 = new Aa.j
                r0 = 0
                r4.<init>(r13, r0)
                r5.t(r4)
            L10f:
                oi.q r4 = (p308oi.q) r4
                r5.J()
                r0 = -1579429910(0xffffffffa1dbcfea, float:-1.4895052E-18)
                r5.P(r0)
                boolean r0 = r5.C(r13)
                java.lang.Object r10 = r5.A()
                if (r0 != 0) goto L126
                if (r10 != r3) goto L12f
            L126:
                Aa.k r10 = new Aa.k
                r0 = 0
                r10.<init>(r13, r0)
                r5.t(r10)
            L12f:
                oi.p r10 = (p308oi.p) r10
                r5.J()
                r3 = 0
                r0 = r2
                r2 = r11
                r11 = 0
                r12 = 8
                r14 = r6
                r6 = r4
                r4 = r14
                r14 = r10
                r10 = r5
                r5 = r7
                r7 = r14
                r14 = 0
                Sb.K3.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                r5 = r10
                r5.J()
                goto L237
            L14b:
                r0 = 0
                r1 = -1717321927(0xffffffff99a3bf39, float:-1.6931039E-23)
                r5.P(r1)
                O0.i r1 = Gj.f.k(r9, r8, r10, r7)
                Sb.v r7 = Sb.C2298v.f20504a
                r8 = -1579412394(0xffffffffa1dc1456, float:-1.4913163E-18)
                r5.P(r8)
                if (r15 != 0) goto L16a
                if (r14 == 0) goto L16a
                boolean r8 = Rb.I.a(r5)
                if (r8 == 0) goto L169
                goto L16a
            L169:
                r12 = r0
            L16a:
                r5.J()
                r7.getClass()
                S.T0 r7 = Sb.C2298v.e(r12, r10, r5, r6, r2)
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2 = r11.f48697d
                if (r15 == 0) goto L1a8
                r6 = -1716847751(0xffffffff99aafb79, float:-1.7679157E-23)
                r5.P(r6)
                r6 = -1579401695(0xffffffffa1dc3e21, float:-1.4924225E-18)
                r5.P(r6)
                boolean r6 = r5.C(r13)
                boolean r8 = r5.C(r11)
                r6 = r6 | r8
                java.lang.Object r8 = r5.A()
                if (r6 != 0) goto L195
                if (r8 != r3) goto L19e
            L195:
                Aa.l r8 = new Aa.l
                r6 = 0
                r8.<init>(r13, r6, r11)
                r5.t(r8)
            L19e:
                r11 = r8
                oi.l r11 = (p308oi.l) r11
                r5.J()
                r5.J()
                goto L1e4
            L1a8:
                if (r14 == 0) goto L1da
                r6 = -1716460716(0xffffffff99b0e354, float:-1.828979E-23)
                r5.P(r6)
                r6 = -1579389210(0xffffffffa1dc6ee6, float:-1.4937134E-18)
                r5.P(r6)
                boolean r6 = r5.C(r13)
                boolean r8 = r5.C(r11)
                r6 = r6 | r8
                java.lang.Object r8 = r5.A()
                if (r6 != 0) goto L1c7
                if (r8 != r3) goto L1d0
            L1c7:
                Aa.m r8 = new Aa.m
                r6 = 0
                r8.<init>(r13, r6, r11)
                r5.t(r8)
            L1d0:
                r11 = r8
                oi.l r11 = (p308oi.l) r11
                r5.J()
                r5.J()
                goto L1e4
            L1da:
                r6 = -1716130473(0xffffffff99b5ed57, float:-1.8810822E-23)
                r5.P(r6)
                r5.J()
                r11 = 0
            L1e4:
                r6 = -1579375471(0xffffffffa1dca491, float:-1.495134E-18)
                r5.P(r6)
                boolean r6 = r5.C(r13)
                java.lang.Object r8 = r5.A()
                if (r6 != 0) goto L1f6
                if (r8 != r3) goto L1ff
            L1f6:
                Aa.n r8 = new Aa.n
                r6 = 0
                r8.<init>(r13, r6)
                r5.t(r8)
            L1ff:
                oi.q r8 = (p308oi.q) r8
                r5.J()
                r6 = -1579363190(0xffffffffa1dcd48a, float:-1.4964038E-18)
                r5.P(r6)
                boolean r6 = r5.C(r13)
                java.lang.Object r9 = r5.A()
                if (r6 != 0) goto L216
                if (r9 != r3) goto L21f
            L216:
                Aa.o r9 = new Aa.o
                r3 = 0
                r9.<init>(r13, r3)
                r5.t(r9)
            L21f:
                r6 = r9
                oi.p r6 = (p308oi.p) r6
                r5.J()
                r9 = 0
                r10 = 8
                r3 = 0
                r14 = r8
                r8 = r5
                r5 = r14
                r14 = r0
                r0 = r1
                r1 = r4
                r4 = r11
                Sb.E3.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                r5 = r8
                r5.J()
            L237:
                Ba.C r0 = Ba.C.f988a
                java.util.List r1 = r13.rememberActionItems(r5, r14)
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 14
                r2 = 0
                r3 = 0
                r4 = 0
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L247:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48670a;

        public e(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f48670a = r1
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
                goto L2c
            L21:
                Ba.C r0 = Ba.C.f988a
                java.lang.String r1 = r6.f48670a
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L2c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.q<V.InterfaceC2530v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f48671a;

        public f(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f48671a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(V.InterfaceC2530v r7, p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r6 = this;
                V.v r7 = (V.InterfaceC2530v) r7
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
                goto L2c
            L21:
                Ba.C r0 = Ba.C.f988a
                java.lang.String r1 = r6.f48671a
                r2 = 0
                r4 = 384(0x180, float:5.38E-43)
                r5 = 2
                r0.d(r1, r2, r3, r4, r5)
            L2c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomFragment f48672a;

        public g(com.apple.android.music.room2.PathRoomFragment r1) {
                r0 = this;
                r0.f48672a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.room2.PathRoomFragment r0 = r0.f48672a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room2.PathRoomFragment.g f48673a;

        public h(com.apple.android.music.room2.PathRoomFragment.g r1) {
                r0 = this;
                r0.f48673a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.room2.PathRoomFragment$g r0 = r0.f48673a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48674a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f48674a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48674a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48675a;

        public j(p020ai.k r1) {
                r0 = this;
                r0.f48675a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48675a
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
            com.apple.android.music.room2.PathRoomFragment$a r0 = new com.apple.android.music.room2.PathRoomFragment$a
            r0.<init>()
            com.apple.android.music.room2.PathRoomFragment.Companion = r0
            return
    }

    public PathRoomFragment() {
            r5 = this;
            r5.<init>()
            bi.y r0 = p042bi.y.f36259a
            r5.extraQueryParams = r0
            Aa.e r0 = new Aa.e
            r1 = 0
            r0.<init>(r5, r1)
            com.apple.android.music.room2.PathRoomFragment$g r1 = new com.apple.android.music.room2.PathRoomFragment$g
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.room2.PathRoomFragment$h r3 = new com.apple.android.music.room2.PathRoomFragment$h
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.room2.PathRoomViewModel> r3 = com.apple.android.music.room2.PathRoomViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.room2.PathRoomFragment$i r3 = new com.apple.android.music.room2.PathRoomFragment$i
            r3.<init>(r1)
            com.apple.android.music.room2.PathRoomFragment$j r4 = new com.apple.android.music.room2.PathRoomFragment$j
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.viewModel$delegate = r0
            Aa.f r0 = new Aa.f
            r1 = 0
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.lockupFactory$delegate = r0
            return
    }

    private static final com.apple.android.music.room2.b PageContent$lambda$3(p506z0.D1<? extends com.apple.android.music.room2.b> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.room2.b r0 = (com.apple.android.music.room2.b) r0
            return r0
    }

    private final void RoomContent(com.apple.android.music.room2.b r16, boolean r17, Zb.g r18, p506z0.InterfaceC6988n r19, int r20) {
            r15 = this;
            r10 = r16
            r4 = r18
            r5 = r20
            r0 = 1936906301(0x7372d83d, float:1.9240138E31)
            r2 = r19
            z0.q r11 = r2.i(r0)
            r0 = r5 & 6
            r2 = 2
            if (r0 != 0) goto L28
            r0 = r5 & 8
            if (r0 != 0) goto L1d
            boolean r0 = r11.O(r10)
            goto L21
        L1d:
            boolean r0 = r11.C(r10)
        L21:
            if (r0 == 0) goto L25
            r0 = 4
            goto L26
        L25:
            r0 = r2
        L26:
            r0 = r0 | r5
            goto L29
        L28:
            r0 = r5
        L29:
            r3 = r5 & 48
            if (r3 != 0) goto L3c
            r3 = r17
            boolean r6 = r11.c(r3)
            if (r6 == 0) goto L38
            r6 = 32
            goto L3a
        L38:
            r6 = 16
        L3a:
            r0 = r0 | r6
            goto L3e
        L3c:
            r3 = r17
        L3e:
            r6 = r5 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L57
            r6 = r5 & 512(0x200, float:7.17E-43)
            if (r6 != 0) goto L4b
            boolean r6 = r11.O(r4)
            goto L4f
        L4b:
            boolean r6 = r11.C(r4)
        L4f:
            if (r6 == 0) goto L54
            r6 = 256(0x100, float:3.59E-43)
            goto L56
        L54:
            r6 = 128(0x80, float:1.8E-43)
        L56:
            r0 = r0 | r6
        L57:
            r6 = r5 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L67
            boolean r6 = r11.C(r15)
            if (r6 == 0) goto L64
            r6 = 2048(0x800, float:2.87E-42)
            goto L66
        L64:
            r6 = 1024(0x400, float:1.435E-42)
        L66:
            r0 = r0 | r6
        L67:
            r6 = r0 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r6 != r7) goto L79
            boolean r6 = r11.j()
            if (r6 != 0) goto L74
            goto L79
        L74:
            r11.I()
            goto L1be
        L79:
            boolean r6 = r10 instanceof com.apple.android.music.room2.b.C0566b
            r12 = 0
            r7 = 0
            r13 = 1
            if (r6 == 0) goto L8e
            r0 = -584726120(0xffffffffdd25c998, float:-7.466404E17)
            r11.P(r0)
            Sb.E1.a(r7, r11, r12, r13)
            r11.Y(r12)
            goto L1be
        L8e:
            boolean r6 = r10 instanceof com.apple.android.music.room2.b.a
            if (r6 == 0) goto La5
            r0 = -584724122(0xffffffffdd25d166, float:-7.467777E17)
            r11.P(r0)
            r0 = r10
            com.apple.android.music.room2.b$a r0 = (com.apple.android.music.room2.b.a) r0
            java.util.List<com.apple.android.music.mediaapi.models.Error> r0 = r0.f48692a
            Sb.C2189f1.d(r0, r7, r11, r12, r2)
            r11.Y(r12)
            goto L1be
        La5:
            boolean r2 = r10 instanceof com.apple.android.music.room2.b.c
            if (r2 == 0) goto L1f0
            r2 = -946298325(0xffffffffc798a22b, float:-78148.336)
            r11.P(r2)
            r2 = r10
            com.apple.android.music.room2.b$c r2 = (com.apple.android.music.room2.b.c) r2
            java.lang.String r6 = r2.f48698e
            r8 = -584716934(0xffffffffdd25ed7a, float:-7.472717E17)
            r11.P(r8)
            boolean r8 = r11.C(r15)
            java.lang.Object r9 = r11.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != 0) goto Lc8
            if (r9 != r14) goto Ld1
        Lc8:
            Aa.a r9 = new Aa.a
            r8 = 0
            r9.<init>(r15, r8)
            r11.t(r9)
        Ld1:
            oi.l r9 = (p308oi.l) r9
            r11.Y(r12)
            p506z0.V.c(r6, r9, r11)
            r6 = -584712073(0xffffffffdd260077, float:-7.476057E17)
            r11.P(r6)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r6 = r2.f48697d
            boolean r8 = r11.O(r6)
            java.lang.Object r9 = r11.A()
            if (r8 != 0) goto Led
            if (r9 != r14) goto L11a
        Led:
            r8 = r6
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r9 = new java.util.ArrayList
            r14 = 10
            int r14 = p042bi.p.A(r8, r14)
            r9.<init>(r14)
            java.util.Iterator r8 = r8.iterator()
        Lff:
            boolean r14 = r8.hasNext()
            if (r14 == 0) goto L113
            java.lang.Object r14 = r8.next()
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            java.lang.String r14 = r14.getType()
            r9.add(r14)
            goto Lff
        L113:
            java.util.Set r9 = p042bi.v.R0(r9)
            r11.t(r9)
        L11a:
            java.util.Set r9 = (java.util.Set) r9
            r11.Y(r12)
            java.lang.Object r6 = p042bi.v.d0(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            if (r6 == 0) goto L1d4
            java.lang.String r6 = r6.getType()
            if (r6 != 0) goto L12f
            goto L1d4
        L12f:
            int r0 = r0 >> 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            W8.c r0 = r15.getGridStyle(r9, r6, r11, r0)
            if (r0 != 0) goto L14e
            r11.Y(r12)
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto L1ef
            Aa.c r0 = new Aa.c
            r2 = r10
            com.apple.android.music.room2.b$c r2 = (com.apple.android.music.room2.b.c) r2
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
            return
        L14e:
            int r1 = r9.size()
            if (r1 <= r13) goto L156
            r8 = r13
            goto L157
        L156:
            r8 = r12
        L157:
            r1 = -584700968(0xffffffffdd262bd8, float:-7.4836885E17)
            r11.P(r1)
            if (r8 == 0) goto L162
            r4 = r18
            goto L16b
        L162:
            z0.E1 r1 = Rb.n.f17013h
            java.lang.Object r1 = r11.y(r1)
            r4 = r1
            Zb.g r4 = (Zb.g) r4
        L16b:
            r11.Y(r12)
            mh.w r1 = Gj.f.m(r11)
            java.lang.String r3 = r2.f48695b
            if (r3 == 0) goto L178
            r3 = r13
            goto L179
        L178:
            r3 = r12
        L179:
            java.lang.String r2 = r2.f48694a
            if (r2 != 0) goto L18a
            android.os.Bundle r2 = r15.getArguments()
            if (r2 == 0) goto L18b
            java.lang.String r5 = "intent_key_action_bar_title"
            java.lang.String r7 = r2.getString(r5)
            goto L18b
        L18a:
            r7 = r2
        L18b:
            if (r7 == 0) goto L18f
            r2 = r13
            goto L190
        L18f:
            r2 = r12
        L190:
            z0.E1 r5 = Rb.n.f17013h
            z0.P0 r4 = r5.b(r4)
            z0.E1 r5 = Rb.n.f17007b
            z0.P0 r5 = r5.b(r1)
            z0.P0[] r14 = new p506z0.P0[]{r4, r5}
            r4 = r2
            r2 = r1
            r1 = r0
            com.apple.android.music.room2.PathRoomFragment$c r0 = new com.apple.android.music.room2.PathRoomFragment$c
            r5 = r10
            com.apple.android.music.room2.b$c r5 = (com.apple.android.music.room2.b.c) r5
            r9 = r17
            r7 = r6
            r6 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = -777207107(0xffffffffd1acc2bd, float:-9.275019E10)
            H0.h r0 = H0.i.c(r1, r13, r0, r11)
            r1 = 56
            p506z0.F.b(r14, r0, r11, r1)
            r11.Y(r12)
        L1be:
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto L1ef
            Aa.d r0 = new Aa.d
            r1 = r15
            r3 = r17
            r4 = r18
            r5 = r20
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
            return
        L1d4:
            r11.Y(r12)
            z0.S0 r6 = r11.a0()
            if (r6 == 0) goto L1ef
            Aa.b r0 = new Aa.b
            r2 = r16
            com.apple.android.music.room2.b$c r2 = (com.apple.android.music.room2.b.c) r2
            r1 = r15
            r3 = r17
            r4 = r18
            r5 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L1ef:
            return
        L1f0:
            r0 = -584722170(0xffffffffdd25d906, float:-7.4691186E17)
            ai.n r0 = J3.A.a(r0, r11, r12)
            throw r0
    }

    private static final kotlin.Unit RoomContent$lambda$10(com.apple.android.music.room2.PathRoomFragment r6, com.apple.android.music.room2.b r7, boolean r8, Zb.g r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r10 = r10 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.RoomContent(r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final kotlin.Unit RoomContent$lambda$11(com.apple.android.music.room2.PathRoomFragment r6, com.apple.android.music.room2.b r7, boolean r8, Zb.g r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r10 = r10 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.RoomContent(r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final p506z0.Q RoomContent$lambda$6$lambda$5(com.apple.android.music.room2.PathRoomFragment r1, p506z0.S r2) {
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = 0
            com.apple.android.music.metrics.c.i(r1, r2)
            com.apple.android.music.room2.PathRoomFragment$d r1 = new com.apple.android.music.room2.PathRoomFragment$d
            r1.<init>()
            return r1
    }

    private static final kotlin.Unit RoomContent$lambda$9(com.apple.android.music.room2.PathRoomFragment r6, com.apple.android.music.room2.b r7, boolean r8, Zb.g r9, int r10, p506z0.InterfaceC6988n r11, int r12) {
            r10 = r10 | 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r10)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.RoomContent(r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static final /* synthetic */ com.apple.android.music.room2.b access$PageContent$lambda$3(p506z0.D1 r0) {
            com.apple.android.music.room2.b r0 = PageContent$lambda$3(r0)
            return r0
    }

    public static final /* synthetic */ void access$RoomContent(com.apple.android.music.room2.PathRoomFragment r0, com.apple.android.music.room2.b r1, boolean r2, Zb.g r3, p506z0.InterfaceC6988n r4, int r5) {
            r0.RoomContent(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ boolean access$getExpandedDisplayStyleFromType(com.apple.android.music.room2.PathRoomFragment r0, java.lang.String r1) {
            boolean r0 = r0.getExpandedDisplayStyleFromType(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$ignoreEndPaddingOnStackedList(com.apple.android.music.room2.PathRoomFragment r0, java.lang.String r1) {
            boolean r0 = r0.ignoreEndPaddingOnStackedList(r1)
            return r0
    }

    public static final /* synthetic */ boolean access$ignoreStartPaddingOnStackedList(com.apple.android.music.room2.PathRoomFragment r0, java.lang.String r1) {
            boolean r0 = r0.ignoreStartPaddingOnStackedList(r1)
            return r0
    }

    public static final /* synthetic */ void access$onLockupClicked(com.apple.android.music.room2.PathRoomFragment r0, int r1, java.util.List r2, android.os.Bundle r3) {
            r0.onLockupClicked(r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$onLockupLongClicked(com.apple.android.music.room2.PathRoomFragment r0, int r1, java.util.List r2, android.os.Bundle r3) {
            r0.onLockupLongClicked(r1, r2, r3)
            return
    }

    private final boolean getExpandedDisplayStyleFromType(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            return r0
    }

    public static /* synthetic */ void headers$default(com.apple.android.music.room2.PathRoomFragment r1, U.E r2, java.lang.String r3, java.lang.String r4, java.util.List r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L11
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L8
            r4 = r0
        L8:
            r6 = r6 & 4
            if (r6 == 0) goto Ld
            r5 = r0
        Ld:
            r1.headers(r2, r3, r4, r5)
            return
        L11:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: headers"
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ void headers$default(com.apple.android.music.room2.PathRoomFragment r0, V.M r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lb
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r3 = 0
        L7:
            r0.headers(r1, r2, r3)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: headers"
            r0.<init>(r1)
            throw r0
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

    private final boolean ignoreEndPaddingOnStackedList(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            return r0
    }

    private final boolean ignoreStartPaddingOnStackedList(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.CONCERTS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            r0 = r0 ^ 1
            return r0
    }

    private static final Rb.z lockupFactory_delegate$lambda$1(com.apple.android.music.room2.PathRoomFragment r1) {
            Rb.z r0 = new Rb.z
            android.os.Bundle r1 = r1.getArguments()
            boolean r1 = Bh.b.e(r1)
            r0.<init>(r1)
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.e0.c t1(com.apple.android.music.room2.PathRoomFragment r0) {
            androidx.lifecycle.e0$c r0 = viewModel_delegate$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ V.C2512c u1(V.InterfaceC2532x r0) {
            V.c r0 = headers$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit v1(com.apple.android.music.room2.PathRoomFragment r0, com.apple.android.music.room2.b.c r1, boolean r2, Zb.g r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = RoomContent$lambda$10(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    private static final androidx.lifecycle.e0.c viewModel_delegate$lambda$0(com.apple.android.music.room2.PathRoomFragment r2) {
            com.apple.android.music.room2.PathRoomViewModel$a r0 = new com.apple.android.music.room2.PathRoomViewModel$a
            java.lang.String r1 = r2.path
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.extraQueryParams
            r0.<init>(r1, r2)
            return r0
    }

    public static /* synthetic */ kotlin.Unit w1(com.apple.android.music.room2.PathRoomFragment r0, com.apple.android.music.room2.b.c r1, boolean r2, Zb.g r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = RoomContent$lambda$9(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ p506z0.Q x1(com.apple.android.music.room2.PathRoomFragment r0, p506z0.S r1) {
            z0.Q r0 = RoomContent$lambda$6$lambda$5(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit y1(com.apple.android.music.room2.PathRoomFragment r0, com.apple.android.music.room2.b r1, boolean r2, Zb.g r3, int r4, p506z0.InterfaceC6988n r5, int r6) {
            kotlin.Unit r0 = RoomContent$lambda$11(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public static /* synthetic */ Rb.z z1(com.apple.android.music.room2.PathRoomFragment r0) {
            Rb.z r0 = lockupFactory_delegate$lambda$1(r0)
            return r0
    }

    @Override // Yb.f
    public void PageContent(p506z0.InterfaceC6988n r3, int r4) {
            r2 = this;
            r4 = -291194700(0xffffffffeea4b8b4, float:-2.5489417E28)
            r3.P(r4)
            com.apple.android.music.room2.PathRoomViewModel r4 = r2.getViewModel()
            Qj.x0 r4 = r4.getRoomUiStateFlow()
            z0.t0 r4 = p333q3.b.c(r4, r3)
            z0.E1 r0 = Rb.n.f17013h
            Zb.g r1 = r2.getLockupFactory()
            z0.P0 r0 = r0.b(r1)
            com.apple.android.music.room2.PathRoomFragment$b r1 = new com.apple.android.music.room2.PathRoomFragment$b
            r1.<init>(r2, r4)
            r2 = 1198349684(0x476d5d74, float:60765.453)
            r4 = 1
            H0.h r2 = H0.i.c(r2, r4, r1, r3)
            r4 = 56
            p506z0.F.a(r0, r2, r3, r4)
            r3.J()
            return
    }

    public final java.util.Map<java.lang.String, java.lang.String> getExtraQueryParams() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.extraQueryParams
            return r0
    }

    public W8.c getGridStyle(java.util.Set<java.lang.String> r3, java.lang.String r4, p506z0.InterfaceC6988n r5, int r6) {
            r2 = this;
            java.lang.String r0 = "types"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = -832162827(0xffffffffce6633f5, float:-9.655412E8)
            r5.P(r0)
            int r0 = r3.size()
            r1 = 1
            if (r0 <= r1) goto L26
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r0 = r0.getType()
            boolean r3 = r3.contains(r0)
            if (r3 != 0) goto L26
            W8.c r2 = W8.c.f24807b
            goto L2e
        L26:
            int r3 = r6 >> 3
            r3 = r3 & 126(0x7e, float:1.77E-43)
            W8.c r2 = r2.getGridStyleFromType(r4, r5, r3)
        L2e:
            r5.J()
            return r2
    }

    public W8.c getGridStyleFromType(java.lang.String r1, p506z0.InterfaceC6988n r2, int r3) {
            r0 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1165175591(0x45732b27, float:3890.697)
            r2.P(r0)
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3f
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.CONCERTS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3f
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L3f
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.ARTISTS
            java.lang.String r0 = r0.getType()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3c
            goto L3f
        L3c:
            W8.c r0 = W8.c.f24807b
            goto L41
        L3f:
            W8.c r0 = W8.c.edgeToEdge
        L41:
            r2.J()
            return r0
    }

    @Override // Yb.i
    public Zb.g getLockupFactory() {
            r0 = this;
            ai.k r0 = r0.lockupFactory$delegate
            java.lang.Object r0 = r0.getValue()
            Zb.g r0 = (Zb.g) r0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageId() {
            r1 = this;
            com.apple.android.music.room2.PathRoomViewModel r1 = r1.getViewModel()
            Qj.x0 r1 = r1.getRoomUiStateFlow()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.room2.b r1 = (com.apple.android.music.room2.b) r1
            boolean r0 = r1 instanceof com.apple.android.music.room2.b.c
            if (r0 == 0) goto L17
            com.apple.android.music.room2.b$c r1 = (com.apple.android.music.room2.b.c) r1
            java.lang.String r1 = r1.f48698e
            return r1
        L17:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Room"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public java.lang.String getMetricPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.getPageUrl()
            if (r0 != 0) goto L8
            java.lang.String r0 = ""
        L8:
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public java.lang.String getPageUrl() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public com.apple.android.music.room2.PathRoomViewModel getViewModel() {
            r0 = this;
            ai.k r0 = r0.viewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.room2.PathRoomViewModel r0 = (com.apple.android.music.room2.PathRoomViewModel) r0
            return r0
    }

    public void headers(U.E r1, java.lang.String r2, java.lang.String r3, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4) {
            r0 = this;
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r1, r3)
            boolean r3 = r0.isAddMusicMode()
            r4 = 1
            if (r3 == 0) goto L1a
            android.os.Bundle r0 = r0.getArguments()
            if (r0 == 0) goto L1a
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 != r4) goto L1a
            r0 = r4
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r2 == 0) goto L31
            if (r0 != 0) goto L31
            com.apple.android.music.room2.PathRoomFragment$e r0 = new com.apple.android.music.room2.PathRoomFragment$e
            r0.<init>(r2)
            H0.h r2 = new H0.h
            r3 = 1712510722(0x6612d702, float:1.7335793E23)
            r2.<init>(r3, r0, r4)
            r0 = 3
            r3 = 0
            U.E.f(r1, r3, r2, r0)
        L31:
            return
    }

    public void headers(V.M r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r3, r5)
            boolean r5 = r2.isAddMusicMode()
            r0 = 1
            if (r5 == 0) goto L1a
            android.os.Bundle r2 = r2.getArguments()
            if (r2 == 0) goto L1a
            boolean r2 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r2)
            if (r2 != r0) goto L1a
            r2 = r0
            goto L1b
        L1a:
            r2 = 0
        L1b:
            if (r4 == 0) goto L37
            if (r2 != 0) goto L37
            Aa.g r2 = new Aa.g
            r5 = 0
            r2.<init>(r5)
            com.apple.android.music.room2.PathRoomFragment$f r5 = new com.apple.android.music.room2.PathRoomFragment$f
            r5.<init>(r4)
            H0.h r4 = new H0.h
            r1 = 425954945(0x19638e81, float:1.1764403E-23)
            r4.<init>(r1, r5, r0)
            r5 = 5
            r0 = 0
            V.M.c(r3, r0, r2, r4, r5)
        L37:
            return
    }

    public final boolean isExpandedDisplayStyle() {
            r0 = this;
            boolean r0 = r0.isExpandedDisplayStyle
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            android.os.Bundle r4 = r3.getArguments()
            r0 = 0
            if (r4 == 0) goto L11
            java.lang.String r1 = "intent_key_path"
            java.lang.String r4 = r4.getString(r1)
            goto L12
        L11:
            r4 = r0
        L12:
            r3.path = r4
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L25
            java.lang.String r1 = "intent_key_query_parameters"
            java.lang.Class<java.util.HashMap> r2 = java.util.HashMap.class
            java.io.Serializable r4 = com.apple.android.music.utils.ExtensionsKt.l(r4, r1, r2)
            java.util.HashMap r4 = (java.util.HashMap) r4
            goto L26
        L25:
            r4 = r0
        L26:
            if (r4 == 0) goto L29
            r0 = r4
        L29:
            if (r0 == 0) goto L2c
            goto L2e
        L2c:
            bi.y r0 = p042bi.y.f36259a
        L2e:
            r3.extraQueryParams = r0
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L3d
            java.lang.String r0 = "key_is_expanded_display_style"
            boolean r4 = r4.getBoolean(r0)
            goto L3e
        L3d:
            r4 = 0
        L3e:
            r3.isExpandedDisplayStyle = r4
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void reloadFromFavoriteUpdateEvent(com.apple.android.music.common.v0 r2) {
            r1 = this;
            java.lang.String r0 = "newFavoriteStateItem"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.room2.PathRoomViewModel r1 = r1.getViewModel()
            r1.reloadPage()
            return
    }

    public java.util.List<Ba.C.d> rememberActionItems(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            r0 = -1640605215(0xffffffff9e3659e1, float:-9.653586E-21)
            r1.P(r0)
            r1.J()
            r0 = 0
            return r0
    }

    public final void setPath(java.lang.String r1) {
            r0 = this;
            r0.path = r1
            return
    }
}
