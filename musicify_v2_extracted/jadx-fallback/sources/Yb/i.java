package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00068\u0014@\u0014X\u0094\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001d¨\u0006&"}, d2 = {"LYb/i;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "", "hasUberForPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "", "indexInShelf", "", "entities", "Landroid/os/Bundle;", "extras", "", "onLockupClicked", "(ILjava/util/List;Landroid/os/Bundle;)V", "onLockupLongClicked", "hasDarkHeader", "Z", "getHasDarkHeader", "()Z", "setHasDarkHeader", "(Z)V", "LZb/g;", "mixedContentLockupFactory", "LZb/g;", "getMixedContentLockupFactory", "()LZb/g;", "Lcom/apple/android/music/common/t0;", "viewController$delegate", "Lai/k;", "getViewController", "()Lcom/apple/android/music/common/t0;", "viewController", "getLockupFactory", "lockupFactory", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class i extends Yb.f {
    public static final int $stable = 8;
    private boolean hasDarkHeader;
    private final Zb.g mixedContentLockupFactory;
    private final p020ai.k viewController$delegate;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f26940a = null;

        static {
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType[] r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.values()
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Yb.i.a.f26940a = r0
                return
        }
    }

    public i() {
            r2 = this;
            r2.<init>()
            Zb.n r0 = new Zb.n
            r0.<init>()
            r2.mixedContentLockupFactory = r0
            I.q0 r0 = new I.q0
            r1 = 2
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.viewController$delegate = r0
            return
    }

    public static /* synthetic */ void onLockupClicked$default(Yb.i r0, int r1, java.util.List r2, android.os.Bundle r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lb
            r4 = r4 & 4
            if (r4 == 0) goto L7
            r3 = 0
        L7:
            r0.onLockupClicked(r1, r2, r3)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: onLockupClicked"
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ com.apple.android.music.common.C3492t0 s1(Yb.i r0) {
            com.apple.android.music.common.t0 r0 = viewController_delegate$lambda$0(r0)
            return r0
    }

    private static final com.apple.android.music.common.C3492t0 viewController_delegate$lambda$0(Yb.i r2) {
            com.apple.android.music.common.t0 r0 = new com.apple.android.music.common.t0
            android.content.Context r2 = r2.requireContext()
            java.lang.String r1 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    public boolean getHasDarkHeader() {
            r0 = this;
            boolean r0 = r0.hasDarkHeader
            return r0
    }

    public abstract Zb.g getLockupFactory();

    public Zb.g getMixedContentLockupFactory() {
            r0 = this;
            Zb.g r0 = r0.mixedContentLockupFactory
            return r0
    }

    public final com.apple.android.music.common.C3492t0 getViewController() {
            r0 = this;
            ai.k r0 = r0.viewController$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            return r0
    }

    public boolean hasUberForPage(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public void onLockupClicked(int r13, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r14, android.os.Bundle r15) {
            r12 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r14, r0)
            r0 = 0
            if (r15 == 0) goto Lf
            java.lang.String r1 = "KEY_RELATIONSHIP_TITLE"
            java.lang.String r1 = r15.getString(r1)
            goto L10
        Lf:
            r1 = r0
        L10:
            r2 = 0
            if (r15 == 0) goto L1a
            java.lang.String r3 = "KEY_SHELF_INDEX"
            int r3 = r15.getInt(r3)
            goto L1b
        L1a:
            r3 = r2
        L1b:
            java.util.HashMap r3 = com.apple.android.music.metrics.c.e(r3, r1)
            com.apple.android.music.common.t0 r4 = r12.getViewController()
            r4.f41698e = r3
            java.lang.Object r3 = r14.get(r13)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            if (r15 == 0) goto L39
            java.lang.String r4 = "KEY_ITEM_TARGET_TYPE_ORDINAL"
            r5 = -1
            int r4 = r15.getInt(r4, r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L3a
        L39:
            r4 = r0
        L3a:
            if (r4 == 0) goto L57
            hi.b r5 = Yb.i.a.f26940a
            ui.f r6 = p042bi.o.r(r5)
            int r7 = r4.intValue()
            boolean r6 = r6.g(r7)
            if (r6 == 0) goto L57
            int r4 = r4.intValue()
            java.lang.Object r4 = r5.get(r4)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r4
            goto L58
        L57:
            r4 = r0
        L58:
            java.lang.String r5 = r3.getType()
            com.apple.android.music.mediaapi.models.Type r6 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r6 = r6.getType()
            boolean r5 = kotlin.jvm.internal.l.c(r5, r6)
            if (r5 == 0) goto Lae
            if (r4 == 0) goto Lae
            p7.a r6 = new p7.a
            java.util.Collection r14 = (java.util.Collection) r14
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r2]
            java.lang.Object[] r14 = r14.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r14
            r6.<init>(r14, r0, r0)
            com.apple.android.music.model.CollectionItemView r14 = r6.getItemAtIndex(r13)
            java.lang.String r2 = r4.getTargetName()
            if (r15 == 0) goto L89
            java.lang.String r0 = "KEY_RECOMMENDATION_ID"
            java.lang.String r0 = r15.getString(r0)
        L89:
            r9 = r0
            com.apple.android.music.common.t0 r15 = r12.getViewController()
            java.util.ArrayList r10 = r15.M(r14, r13, r2, r9)
            com.apple.android.music.model.CollectionItemView r7 = r6.getItemAtIndex(r13)
            android.content.Context r8 = r12.requireContext()
            java.lang.String r12 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r8, r12)
            android.util.Pair r12 = new android.util.Pair
            java.lang.String r13 = "sectionName"
            r12.<init>(r13, r1)
            android.util.Pair[] r11 = new android.util.Pair[]{r12}
            com.apple.android.music.player.L0.v(r6, r7, r8, r9, r10, r11)
            return
        Lae:
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            if (r4 == 0) goto Lbf
            r0 = 2131363720(0x7f0a0788, float:1.8347257E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r14.put(r0, r4)
        Lbf:
            r0 = 2131363718(0x7f0a0786, float:1.8347253E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            r14.put(r0, r1)
            if (r15 == 0) goto Lfb
            java.lang.String r0 = "key_action_detail_override"
            java.lang.Class<kotlin.Pair> r1 = kotlin.Pair.class
            java.io.Serializable r0 = com.apple.android.music.utils.ExtensionsKt.l(r15, r0, r1)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto Lfb
            java.lang.Object r1 = r0.getFirst()
            boolean r1 = r1 instanceof java.lang.String
            if (r1 == 0) goto Lfb
            java.lang.Object r1 = r0.getSecond()
            if (r1 == 0) goto Lf1
            java.lang.Object r1 = r0.getSecond()
            boolean r1 = r1 instanceof java.lang.String
            if (r1 == 0) goto Lfb
        Lf1:
            r1 = 2131363714(0x7f0a0782, float:1.8347245E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r14.put(r1, r0)
        Lfb:
            if (r15 == 0) goto L10f
            java.lang.String r0 = "ARGS_METRICS_TARGET_ID"
            java.lang.String r0 = r15.getString(r0)
            if (r0 == 0) goto L10f
            r1 = 2131363719(0x7f0a0787, float:1.8347255E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r14.put(r1, r0)
        L10f:
            r0 = 2131363875(0x7f0a0823, float:1.8347571E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            O4.w r2 = E1.M.g(r12)
            r1.<init>(r2)
            r14.put(r0, r1)
            com.apple.android.music.common.t0 r12 = r12.getViewController()
            r12.D0(r3, r14, r13, r15)
            return
    }

    public void onLockupLongClicked(int r4, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5, android.os.Bundle r6) {
            r3 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.common.t0 r0 = r3.getViewController()
            java.lang.Object r5 = r5.get(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            r1 = 2131363875(0x7f0a0823, float:1.8347571E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            O4.w r3 = E1.M.g(r3)
            r2.<init>(r3)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r2)
            java.util.Map r3 = p042bi.G.o(r3)
            r0.E0(r5, r3, r4, r6)
            return
    }

    public void setHasDarkHeader(boolean r1) {
            r0 = this;
            r0.hasDarkHeader = r1
            return
    }
}
