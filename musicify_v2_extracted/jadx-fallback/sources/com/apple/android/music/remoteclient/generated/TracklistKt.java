package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "-initializeindexPath", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "indexPath", "Dsl", "IndexPathKt", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TracklistKt {
    public static final com.apple.android.music.remoteclient.generated.TracklistKt INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 G2\u00020\u0001:\u0003GHIB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0087\n¢\u0006\u0004\b%\u0010$J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0007¢\u0006\u0004\b&\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0087\n¢\u0006\u0004\b'\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020!H\u0087\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\tH\u0007¢\u0006\u0004\b*\u0010\u001fJ\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\r¢\u0006\u0004\b0\u0010,J\r\u00101\u001a\u00020-¢\u0006\u0004\b1\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u001d\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b3\u00104R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t8F¢\u0006\u0006\u001a\u0004\b6\u00104R$\u0010=\u001a\u0002082\u0006\u0010\f\u001a\u0002088G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010@\u001a\u0004\u0018\u000108*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b>\u0010?R$\u0010F\u001a\u00020A2\u0006\u0010\f\u001a\u00020A8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006J"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/Tracklist;", "_build", "()Lcom/apple/android/music/remoteclient/generated/Tracklist;", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/DelegateInfo;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$AccountInfoProxy;", "value", "", "addAccountInfo", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)V", "add", "plusAssignAccountInfo", "plusAssign", "", "values", "addAllAccountInfo", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllAccountInfo", "", "index", "setAccountInfo", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DelegateInfo;)V", "set", "clearAccountInfo", "(Ldh/a;)V", "clear", "Lcom/apple/android/music/remoteclient/generated/Container;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$ContainerProxy;", "addContainer", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/Container;)V", "plusAssignContainer", "addAllContainer", "plusAssignAllContainer", "setContainer", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/Container;)V", "clearContainer", "clearStartingItemIndexPath", "()V", "", "hasStartingItemIndexPath", "()Z", "clearShuffleMode", "hasShuffleMode", "Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;", "getAccountInfo", "()Ldh/a;", "accountInfo", "getContainer", "container", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "getStartingItemIndexPath", "()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "setStartingItemIndexPath", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;)V", "startingItemIndexPath", "getStartingItemIndexPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "startingItemIndexPathOrNull", "Lcom/apple/android/music/remoteclient/generated/Tracklist$ShuffleMode;", "getShuffleMode", "()Lcom/apple/android/music/remoteclient/generated/Tracklist$ShuffleMode;", "setShuffleMode", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$ShuffleMode;)V", "shuffleMode", "Companion", "AccountInfoProxy", "ContainerProxy", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {
        public static final com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.Companion Companion = null;
        private final com.apple.android.music.remoteclient.generated.Tracklist.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$AccountInfoProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AccountInfoProxy extends p085dh.b {
            private AccountInfoProxy() {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.TracklistKt.Dsl _create(com.apple.android.music.remoteclient.generated.Tracklist.Builder r2) {
                    r1 = this;
                    java.lang.String r1 = "builder"
                    kotlin.jvm.internal.l.g(r2, r1)
                    com.apple.android.music.remoteclient.generated.TracklistKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.TracklistKt$Dsl
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$ContainerProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ContainerProxy extends p085dh.b {
            private ContainerProxy() {
                    r0 = this;
                    r0.<init>()
                    return
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.TracklistKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.TracklistKt$Dsl$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.Companion = r0
                return
        }

        private Dsl(com.apple.android.music.remoteclient.generated.Tracklist.Builder r1) {
                r0 = this;
                r0.<init>()
                r0._builder = r1
                return
        }

        public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.Tracklist.Builder r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final /* synthetic */ com.apple.android.music.remoteclient.generated.Tracklist _build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.Tracklist r1 = r1.build()
                java.lang.String r0 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final /* synthetic */ void addAccountInfo(p085dh.a r2, com.apple.android.music.remoteclient.generated.DelegateInfo r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.addAccountInfo(r3)
                return
        }

        public final /* synthetic */ void addAllAccountInfo(p085dh.a r2, java.lang.Iterable r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "values"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.addAllAccountInfo(r3)
                return
        }

        public final /* synthetic */ void addAllContainer(p085dh.a r2, java.lang.Iterable r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "values"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.addAllContainer(r3)
                return
        }

        public final /* synthetic */ void addContainer(p085dh.a r2, com.apple.android.music.remoteclient.generated.Container r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r3, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.addContainer(r3)
                return
        }

        public final /* synthetic */ void clearAccountInfo(p085dh.a r2) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.clearAccountInfo()
                return
        }

        public final /* synthetic */ void clearContainer(p085dh.a r2) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.clearContainer()
                return
        }

        public final void clearShuffleMode() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0._builder
                r0.clearShuffleMode()
                return
        }

        public final void clearStartingItemIndexPath() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0._builder
                r0.clearStartingItemIndexPath()
                return
        }

        public final /* synthetic */ p085dh.a getAccountInfo() {
                r2 = this;
                dh.a r0 = new dh.a
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r2 = r2._builder
                java.util.List r2 = r2.getAccountInfoList()
                java.lang.String r1 = "getAccountInfoList(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final /* synthetic */ p085dh.a getContainer() {
                r2 = this;
                dh.a r0 = new dh.a
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r2 = r2._builder
                java.util.List r2 = r2.getContainerList()
                java.lang.String r1 = "getContainerList(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        public final com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode getShuffleMode() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.Tracklist$ShuffleMode r1 = r1.getShuffleMode()
                java.lang.String r0 = "getShuffleMode(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getStartingItemIndexPath() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r1.getStartingItemIndexPath()
                java.lang.String r0 = "getStartingItemIndexPath(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.Tracklist.IndexPath getStartingItemIndexPathOrNull(com.apple.android.music.remoteclient.generated.TracklistKt.Dsl r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r1._builder
                com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r0 = com.apple.android.music.remoteclient.generated.TracklistKtKt.getStartingItemIndexPathOrNull(r0)
                return r0
        }

        public final boolean hasShuffleMode() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0._builder
                boolean r0 = r0.hasShuffleMode()
                return r0
        }

        public final boolean hasStartingItemIndexPath() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r0 = r0._builder
                boolean r0 = r0.hasStartingItemIndexPath()
                return r0
        }

        public final /* synthetic */ void plusAssignAccountInfo(p085dh.a<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.AccountInfoProxy> r2, com.apple.android.music.remoteclient.generated.DelegateInfo r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.addAccountInfo(r2, r3)
                return
        }

        public final /* synthetic */ void plusAssignAllAccountInfo(p085dh.a<com.apple.android.music.remoteclient.generated.DelegateInfo, com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.AccountInfoProxy> r2, java.lang.Iterable<com.apple.android.music.remoteclient.generated.DelegateInfo> r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "values"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.addAllAccountInfo(r2, r3)
                return
        }

        public final /* synthetic */ void plusAssignAllContainer(p085dh.a<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.ContainerProxy> r2, java.lang.Iterable<com.apple.android.music.remoteclient.generated.Container> r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "values"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.addAllContainer(r2, r3)
                return
        }

        public final /* synthetic */ void plusAssignContainer(p085dh.a<com.apple.android.music.remoteclient.generated.Container, com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.ContainerProxy> r2, com.apple.android.music.remoteclient.generated.Container r3) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.addContainer(r2, r3)
                return
        }

        public final /* synthetic */ void setAccountInfo(p085dh.a r2, int r3, com.apple.android.music.remoteclient.generated.DelegateInfo r4) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r4, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.setAccountInfo(r3, r4)
                return
        }

        public final /* synthetic */ void setContainer(p085dh.a r2, int r3, com.apple.android.music.remoteclient.generated.Container r4) {
                r1 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "value"
                kotlin.jvm.internal.l.g(r4, r2)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.setContainer(r3, r4)
                return
        }

        public final void setShuffleMode(com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.setShuffleMode(r2)
                return
        }

        public final void setStartingItemIndexPath(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = r1._builder
                r1.setStartingItemIndexPath(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class IndexPathKt {
        public static final com.apple.android.music.remoteclient.generated.TracklistKt.IndexPathKt INSTANCE = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "value", "", "containerIndex", "getContainerIndex", "()J", "setContainerIndex", "(J)V", "clearContainerIndex", "", "hasContainerIndex", "", "itemIndex", "getItemIndex", "setItemIndex", "clearItemIndex", "hasItemIndex", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Dsl {
            public static final com.apple.android.music.remoteclient.generated.TracklistKt.IndexPathKt.Dsl.Companion Companion = null;
            private final com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Companion {
                private Companion() {
                        r0 = this;
                        r0.<init>()
                        return
                }

                public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                        r0 = this;
                        r0.<init>()
                        return
                }

                public final /* synthetic */ com.apple.android.music.remoteclient.generated.TracklistKt.IndexPathKt.Dsl _create(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder r2) {
                        r1 = this;
                        java.lang.String r1 = "builder"
                        kotlin.jvm.internal.l.g(r2, r1)
                        com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt$Dsl
                        r0 = 0
                        r1.<init>(r2, r0)
                        return r1
                }
            }

            static {
                    com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt$Dsl$Companion
                    r1 = 0
                    r0.<init>(r1)
                    com.apple.android.music.remoteclient.generated.TracklistKt.IndexPathKt.Dsl.Companion = r0
                    return
            }

            private Dsl(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder r1) {
                    r0 = this;
                    r0.<init>()
                    r0._builder = r1
                    return
            }

            public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.Builder r1, kotlin.jvm.internal.C5263g r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.Tracklist.IndexPath _build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r1 = r1._builder
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r1 = r1.build()
                    java.lang.String r0 = "build(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final void clearContainerIndex() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0._builder
                    r0.clearContainerIndex()
                    return
            }

            public final void clearItemIndex() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0._builder
                    r0.clearItemIndex()
                    return
            }

            public final long getContainerIndex() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r2 = r2._builder
                    long r0 = r2.getContainerIndex()
                    return r0
            }

            public final long getItemIndex() {
                    r2 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r2 = r2._builder
                    long r0 = r2.getItemIndex()
                    return r0
            }

            public final boolean hasContainerIndex() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0._builder
                    boolean r0 = r0.hasContainerIndex()
                    return r0
            }

            public final boolean hasItemIndex() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0._builder
                    boolean r0 = r0.hasItemIndex()
                    return r0
            }

            public final void setContainerIndex(long r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0._builder
                    r0.setContainerIndex(r1)
                    return
            }

            public final void setItemIndex(long r1) {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = r0._builder
                    r0.setItemIndex(r1)
                    return
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt r0 = new com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt
                r0.<init>()
                com.apple.android.music.remoteclient.generated.TracklistKt.IndexPathKt.INSTANCE = r0
                return
        }

        private IndexPathKt() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.TracklistKt r0 = new com.apple.android.music.remoteclient.generated.TracklistKt
            r0.<init>()
            com.apple.android.music.remoteclient.generated.TracklistKt.INSTANCE = r0
            return
    }

    private TracklistKt() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX INFO: renamed from: -initializeindexPath, reason: not valid java name */
    public final com.apple.android.music.remoteclient.generated.Tracklist.IndexPath m149initializeindexPath(p308oi.l<? super com.apple.android.music.remoteclient.generated.TracklistKt.IndexPathKt.Dsl, kotlin.Unit> r3) {
            r2 = this;
            java.lang.String r2 = "block"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt$Dsl$Companion r2 = com.apple.android.music.remoteclient.generated.TracklistKt.IndexPathKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath$Builder r0 = com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.newBuilder()
            java.lang.String r1 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.remoteclient.generated.TracklistKt$IndexPathKt$Dsl r2 = r2._create(r0)
            r3.invoke(r2)
            com.apple.android.music.remoteclient.generated.Tracklist$IndexPath r2 = r2._build()
            return r2
    }
}
