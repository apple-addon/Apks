package p362rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends p263mc.AbstractC5494m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p362rc.k f74939c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f74940d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f74941e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f74942f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.Class<?> f74943g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile java.lang.Object f74944h;

    static {
            rc.k r0 = new rc.k
            r0.<init>()
            p362rc.k.f74939c = r0
            java.lang.Class<rc.k> r0 = p362rc.k.class
            java.lang.String r0 = r0.getSimpleName()
            p362rc.k.f74940d = r0
            java.lang.String r0 = "pins-widget-cache"
            O2.e$a r0 = O2.h.d(r0)
            p362rc.k.f74941e = r0
            p362rc.k.f74942f = r0
            java.lang.Class<com.apple.android.music.widget.PinsWidgetReceiver> r0 = com.apple.android.music.widget.PinsWidgetReceiver.class
            p362rc.k.f74943g = r0
            com.apple.android.music.common.B r0 = new com.apple.android.music.common.B
            r0.<init>()
            bi.y r1 = p042bi.y.f36259a
            p362rc.k.f74944h = r1
            com.apple.android.music.data.emoji.db.dao.d r1 = new com.apple.android.music.data.emoji.db.dao.d
            r2 = 5
            r1.<init>(r2)
            r0.b(r1)
            return
    }

    public k() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p263mc.AbstractC5494m
    public final O2.e.a<java.lang.String> a() {
            r0 = this;
            O2.e$a<java.lang.String> r0 = p362rc.k.f74942f
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.Class<?> b() {
            r0 = this;
            java.lang.Class<?> r0 = p362rc.k.f74943g
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = p362rc.k.f74940d
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final Z2.AbstractC2753f0 e() {
            r0 = this;
            rc.d r0 = p362rc.d.f74911c
            return r0
    }

    @Override // p263mc.AbstractC5494m
    public final java.lang.Object f(boolean r1, p263mc.C5490i r2) {
            r0 = this;
            java.io.Serializable r0 = r0.l(r2)
            return r0
    }

    public final java.lang.Object i(java.lang.String r6, p150gi.c r7) {
            r5 = this;
            boolean r0 = r7 instanceof p362rc.f
            if (r0 == 0) goto L13
            r0 = r7
            rc.f r0 = (p362rc.f) r0
            int r1 = r0.f74922e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74922e = r1
            goto L18
        L13:
            rc.f r0 = new rc.f
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f74920c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f74922e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3e
            if (r2 == r3) goto L36
            if (r2 != r4) goto L2e
            java.lang.String r6 = r0.f74919b
            rc.k r5 = r0.f74918a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L73
            goto L76
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            java.lang.String r6 = r0.f74919b
            rc.k r5 = r0.f74918a
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L73
            goto L61
        L3e:
            p020ai.r.b(r7)
            java.lang.Object r7 = p362rc.k.f74944h
            java.lang.Object r7 = r7.get(r6)
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            if (r7 == 0) goto L4c
            return r7
        L4c:
            rc.g r7 = new rc.g     // Catch: java.lang.Exception -> L73
            r2 = 0
            r7.<init>(r4, r2)     // Catch: java.lang.Exception -> L73
            r0.f74918a = r5     // Catch: java.lang.Exception -> L73
            r0.f74919b = r6     // Catch: java.lang.Exception -> L73
            r0.f74922e = r3     // Catch: java.lang.Exception -> L73
            r2 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r7 = Nj.S0.d(r2, r7, r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L61
            goto L72
        L61:
            r0.f74918a = r5     // Catch: java.lang.Exception -> L73
            r0.f74919b = r6     // Catch: java.lang.Exception -> L73
            r0.f74922e = r4     // Catch: java.lang.Exception -> L73
            java.lang.Object r7 = r5.k(r0)     // Catch: java.lang.Exception -> L73
            if (r7 != r1) goto L6e
            goto L70
        L6e:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L73
        L70:
            if (r7 != r1) goto L76
        L72:
            return r1
        L73:
            r5.getClass()
        L76:
            java.lang.Object r5 = p362rc.k.f74944h
            java.lang.Object r5 = r5.get(r6)
            return r5
    }

    public final java.util.ArrayList j(java.util.List r13) {
            r12 = this;
            r12 = 0
            if (r13 == 0) goto L8a
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r13 = r13.iterator()
        Le:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L89
            java.lang.Object r1 = r13.next()
            r6 = r1
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            rc.k r1 = p362rc.k.f74939c
            r1.getClass()
            r6.getId()
            r6.catalogId()
            r6.getTitle()
            java.lang.String r3 = r6.getId()
            if (r3 != 0) goto L31
        L2f:
            r2 = r12
            goto L83
        L31:
            java.lang.String r1 = r6.getTitle()
            if (r1 == 0) goto L2f
            boolean r2 = Gj.A.Q(r1)
            if (r2 != 0) goto L3f
            r4 = r1
            goto L40
        L3f:
            r4 = r12
        L40:
            if (r4 != 0) goto L43
            goto L2f
        L43:
            boolean r1 = r6 instanceof com.apple.android.music.mediaapi.models.Song
            if (r1 == 0) goto L5f
            java.lang.String r1 = r6.getCloudId()
            if (r1 == 0) goto L5f
            java.lang.Object r2 = p362rc.k.f74944h
            java.lang.Object r1 = r2.get(r1)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r1 == 0) goto L5c
            java.lang.String r1 = r1.getCollectionId()
            goto L5d
        L5c:
            r1 = r12
        L5d:
            r11 = r1
            goto L60
        L5f:
            r11 = r12
        L60:
            java.lang.String r9 = r6.catalogId()
            java.lang.String r5 = r6.getImageUrl()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r6.getLibraryAttributes()
            if (r1 == 0) goto L78
            int r1 = r1.getPinAction()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10 = r1
            goto L79
        L78:
            r10 = r12
        L79:
            boolean r8 = r6.isExplicit()
            mc.F r2 = new mc.F
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L83:
            if (r2 == 0) goto Le
            r0.add(r2)
            goto Le
        L89:
            return r0
        L8a:
            return r12
    }

    public final java.lang.Object k(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof p362rc.h
            if (r0 == 0) goto L13
            r0 = r8
            rc.h r0 = (p362rc.h) r0
            int r1 = r0.f74928e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74928e = r1
            goto L18
        L13:
            rc.h r0 = new rc.h
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f74926c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f74928e
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L3d
            if (r2 == r3) goto L37
            if (r2 != r5) goto L2f
            java.util.ArrayList r7 = r0.f74925b
            rc.k r0 = r0.f74924a
            p020ai.r.b(r8)
            goto L82
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            rc.k r7 = r0.f74924a
            p020ai.r.b(r8)
            goto L54
        L3d:
            p020ai.r.b(r8)
            com.apple.android.music.library.model.LibraryQueryHelper r8 = new com.apple.android.music.library.model.LibraryQueryHelper
            r8.<init>(r4)
            zh.m r8 = r8.getLibraryPins()
            r0.f74924a = r7
            r0.f74928e = r3
            java.lang.Object r8 = com.apple.android.music.utils.P0.a(r8, r0)
            if (r8 != r1) goto L54
            goto L7f
        L54:
            java.lang.String r2 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r8, r2)
            com.apple.android.medialibrary.results.l r8 = (com.apple.android.medialibrary.results.l) r8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r8.getItemCount()
        L64:
            if (r4 >= r3) goto L73
            com.apple.android.music.model.CollectionItemView r6 = r8.getItemAtIndex(r4)
            kotlin.jvm.internal.l.d(r6)
            r2.add(r6)
            int r4 = r4 + 1
            goto L64
        L73:
            r0.f74924a = r7
            r0.f74925b = r2
            r0.f74928e = r5
            java.lang.Object r8 = r7.m(r2, r0)
            if (r8 != r1) goto L80
        L7f:
            return r1
        L80:
            r0 = r7
            r7 = r2
        L82:
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            java.util.Iterator r1 = r7.iterator()
        L8b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La5
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r2)
            java.lang.String r3 = r3.getCloudId()
            if (r3 == 0) goto L8b
            r8.put(r3, r2)
            goto L8b
        La5:
            p362rc.k.f74944h = r8
            r0.getClass()
            java.lang.Object r8 = p362rc.k.f74944h
            r8.size()
            return r7
    }

    public final java.io.Serializable l(p150gi.c r24) {
            r23 = this;
            r0 = r23
            r1 = r24
            boolean r2 = r1 instanceof p362rc.i
            if (r2 == 0) goto L17
            r2 = r1
            rc.i r2 = (p362rc.i) r2
            int r3 = r2.f74931c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f74931c = r3
            goto L1c
        L17:
            rc.i r2 = new rc.i
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f74929a
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f74931c
            r5 = 1
            if (r4 == 0) goto L33
            if (r4 != r5) goto L2b
            p020ai.r.b(r1)
            goto L48
        L2b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L33:
            p020ai.r.b(r1)
            boolean r1 = F9.o.t()
            if (r1 != 0) goto L3f
            bi.x r0 = p042bi.x.f36258a
            return r0
        L3f:
            r2.f74931c = r5
            java.lang.Object r1 = r0.k(r2)
            if (r1 != r3) goto L48
            return r3
        L48:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r1, r2)
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L5b:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc0
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            rc.k r3 = p362rc.k.f74939c
            r3.getClass()
            r2.getId()
            r2.getCollectionId()
            r2.getTitle()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r2)
            int r4 = r2.getContentType()
            r5 = 6
            if (r4 != r5) goto Lb5
            java.lang.String r4 = r2.getImageUrl()
            if (r4 == 0) goto Lb5
            java.lang.String r4 = r3.getImageUrl()
            if (r4 != 0) goto Lb5
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
            if (r4 == 0) goto Lb5
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = new com.apple.android.music.mediaapi.models.internals.Artwork
            java.lang.String r8 = r2.getImageUrl()
            r19 = 0
            r20 = 0
            r6 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r21 = 32763(0x7ffb, float:4.5911E-41)
            r22 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r4.setArtwork(r5)
        Lb5:
            java.lang.String r2 = r2.getId()
            r3.setId(r2)
            r0.add(r3)
            goto L5b
        Lc0:
            return r0
    }

    public final java.lang.Object m(java.util.ArrayList r7, p150gi.c r8) {
            r6 = this;
            boolean r0 = r8 instanceof p362rc.j
            if (r0 == 0) goto L13
            r0 = r8
            rc.j r0 = (p362rc.j) r0
            int r1 = r0.f74938g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f74938g = r1
            goto L18
        L13:
            rc.j r0 = new rc.j
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f74936e
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f74938g
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            M6.d r7 = r0.f74935d
            com.apple.android.music.model.CollectionItemView r1 = r0.f74934c
            java.util.Iterator r3 = r0.f74933b
            com.apple.android.medialibrary.library.MediaLibrary r4 = r0.f74932a
            p020ai.r.b(r6)
            goto L78
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p020ai.r.b(r6)
            com.apple.android.medialibrary.library.MediaLibrary r6 = com.apple.android.medialibrary.library.a.d0()
            if (r6 != 0) goto L46
            r7.size()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L46:
            java.util.Iterator r7 = r7.iterator()
            r4 = r6
            r3 = r7
        L4c:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r3.next()
            r1 = r6
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            M6.d r7 = M6.d.a(r1)
            if (r7 == 0) goto L4c
            java.util.List r6 = Bd.c.l(r7)
            zh.m r6 = r4.q(r6)
            r0.f74932a = r4
            r0.f74933b = r3
            r0.f74934c = r1
            r0.f74935d = r7
            r0.f74938g = r2
            java.lang.Object r6 = com.apple.android.music.utils.P0.a(r6, r0)
            if (r6 != r8) goto L78
            return r8
        L78:
            java.lang.String r5 = "toSuspendable(...)"
            kotlin.jvm.internal.l.f(r6, r5)
            v6.a r6 = (p434v6.a) r6
            java.util.Vector r6 = r6.a(r7)
            if (r6 == 0) goto L4c
            r7 = 0
            java.lang.Object r6 = p042bi.v.e0(r7, r6)
            v6.a$a r6 = (p434v6.a.C0853a) r6
            if (r6 == 0) goto L4c
            java.lang.String r6 = r6.f77396b
            if (r6 == 0) goto L4c
            r1.setImageUrl(r6)
            goto L4c
        L96:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
