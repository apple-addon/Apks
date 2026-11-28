package com.apple.android.music.remoteclient.generated;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "-initializeindexPath", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "indexPath", "Dsl", "IndexPathKt", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class TracklistKt {
    public static final TracklistKt INSTANCE = new TracklistKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 G2\u00020\u0001:\u0003GHIB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\f\u001a\u00020!H\u0087\n¢\u0006\u0004\b%\u0010$J-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0007¢\u0006\u0004\b&\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0087\n¢\u0006\u0004\b'\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020!H\u0087\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\tH\u0007¢\u0006\u0004\b*\u0010\u001fJ\r\u0010+\u001a\u00020\r¢\u0006\u0004\b+\u0010,J\r\u0010.\u001a\u00020-¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\r¢\u0006\u0004\b0\u0010,J\r\u00101\u001a\u00020-¢\u0006\u0004\b1\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u001d\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b3\u00104R\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0\t8F¢\u0006\u0006\u001a\u0004\b6\u00104R$\u0010=\u001a\u0002082\u0006\u0010\f\u001a\u0002088G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010@\u001a\u0004\u0018\u000108*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b>\u0010?R$\u0010F\u001a\u00020A2\u0006\u0010\f\u001a\u00020A8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006J"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/Tracklist;", "_build", "()Lcom/apple/android/music/remoteclient/generated/Tracklist;", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/DelegateInfo;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$AccountInfoProxy;", "value", "", "addAccountInfo", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)V", "add", "plusAssignAccountInfo", "plusAssign", "", "values", "addAllAccountInfo", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllAccountInfo", "", "index", "setAccountInfo", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/DelegateInfo;)V", "set", "clearAccountInfo", "(Ldh/a;)V", "clear", "Lcom/apple/android/music/remoteclient/generated/Container;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$ContainerProxy;", "addContainer", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/Container;)V", "plusAssignContainer", "addAllContainer", "plusAssignAllContainer", "setContainer", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/Container;)V", "clearContainer", "clearStartingItemIndexPath", "()V", "", "hasStartingItemIndexPath", "()Z", "clearShuffleMode", "hasShuffleMode", "Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;", "getAccountInfo", "()Ldh/a;", "accountInfo", "getContainer", "container", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "getStartingItemIndexPath", "()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "setStartingItemIndexPath", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;)V", "startingItemIndexPath", "getStartingItemIndexPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "startingItemIndexPathOrNull", "Lcom/apple/android/music/remoteclient/generated/Tracklist$ShuffleMode;", "getShuffleMode", "()Lcom/apple/android/music/remoteclient/generated/Tracklist$ShuffleMode;", "setShuffleMode", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$ShuffleMode;)V", "shuffleMode", "Companion", "AccountInfoProxy", "ContainerProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Tracklist.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$AccountInfoProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class AccountInfoProxy extends AbstractC18156b {
            private AccountInfoProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(Tracklist.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$ContainerProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class ContainerProxy extends AbstractC18156b {
            private ContainerProxy() {
            }
        }

        public /* synthetic */ Dsl(Tracklist.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ Tracklist _build() {
            Tracklist tracklistBuild = this._builder.build();
            C19981l.m26524f(tracklistBuild, "build(...)");
            return tracklistBuild;
        }

        public final /* synthetic */ void addAccountInfo(C18155a c18155a, DelegateInfo value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addAccountInfo(value);
        }

        public final /* synthetic */ void addAllAccountInfo(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllAccountInfo(values);
        }

        public final /* synthetic */ void addAllContainer(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllContainer(values);
        }

        public final /* synthetic */ void addContainer(C18155a c18155a, Container value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addContainer(value);
        }

        public final /* synthetic */ void clearAccountInfo(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearAccountInfo();
        }

        public final /* synthetic */ void clearContainer(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearContainer();
        }

        public final void clearShuffleMode() {
            this._builder.clearShuffleMode();
        }

        public final void clearStartingItemIndexPath() {
            this._builder.clearStartingItemIndexPath();
        }

        public final /* synthetic */ C18155a getAccountInfo() {
            List<DelegateInfo> accountInfoList = this._builder.getAccountInfoList();
            C19981l.m26524f(accountInfoList, "getAccountInfoList(...)");
            return new C18155a(accountInfoList);
        }

        public final /* synthetic */ C18155a getContainer() {
            List<Container> containerList = this._builder.getContainerList();
            C19981l.m26524f(containerList, "getContainerList(...)");
            return new C18155a(containerList);
        }

        public final Tracklist.ShuffleMode getShuffleMode() {
            Tracklist.ShuffleMode shuffleMode = this._builder.getShuffleMode();
            C19981l.m26524f(shuffleMode, "getShuffleMode(...)");
            return shuffleMode;
        }

        public final Tracklist.IndexPath getStartingItemIndexPath() {
            Tracklist.IndexPath startingItemIndexPath = this._builder.getStartingItemIndexPath();
            C19981l.m26524f(startingItemIndexPath, "getStartingItemIndexPath(...)");
            return startingItemIndexPath;
        }

        public final Tracklist.IndexPath getStartingItemIndexPathOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return TracklistKtKt.getStartingItemIndexPathOrNull(dsl._builder);
        }

        public final boolean hasShuffleMode() {
            return this._builder.hasShuffleMode();
        }

        public final boolean hasStartingItemIndexPath() {
            return this._builder.hasStartingItemIndexPath();
        }

        public final /* synthetic */ void plusAssignAccountInfo(C18155a<DelegateInfo, AccountInfoProxy> c18155a, DelegateInfo value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addAccountInfo(c18155a, value);
        }

        public final /* synthetic */ void plusAssignAllAccountInfo(C18155a<DelegateInfo, AccountInfoProxy> c18155a, Iterable<DelegateInfo> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllAccountInfo(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllContainer(C18155a<Container, ContainerProxy> c18155a, Iterable<Container> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllContainer(c18155a, values);
        }

        public final /* synthetic */ void plusAssignContainer(C18155a<Container, ContainerProxy> c18155a, Container value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addContainer(c18155a, value);
        }

        public final /* synthetic */ void setAccountInfo(C18155a c18155a, int i10, DelegateInfo value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setAccountInfo(i10, value);
        }

        public final /* synthetic */ void setContainer(C18155a c18155a, int i10, Container value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setContainer(i10, value);
        }

        public final void setShuffleMode(Tracklist.ShuffleMode value) {
            C19981l.m26525g(value, "value");
            this._builder.setShuffleMode(value);
        }

        public final void setStartingItemIndexPath(Tracklist.IndexPath value) {
            C19981l.m26525g(value, "value");
            this._builder.setStartingItemIndexPath(value);
        }

        private Dsl(Tracklist.Builder builder) {
            this._builder = builder;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class IndexPathKt {
        public static final IndexPathKt INSTANCE = new IndexPathKt();

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000e¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "value", "", "containerIndex", "getContainerIndex", "()J", "setContainerIndex", "(J)V", "clearContainerIndex", "", "hasContainerIndex", "", "itemIndex", "getItemIndex", "setItemIndex", "clearItemIndex", "hasItemIndex", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final Tracklist.IndexPath.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(C19976g c19976g) {
                    this();
                }

                public final /* synthetic */ Dsl _create(Tracklist.IndexPath.Builder builder) {
                    C19981l.m26525g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(Tracklist.IndexPath.Builder builder, C19976g c19976g) {
                this(builder);
            }

            public final /* synthetic */ Tracklist.IndexPath _build() {
                Tracklist.IndexPath indexPathBuild = this._builder.build();
                C19981l.m26524f(indexPathBuild, "build(...)");
                return indexPathBuild;
            }

            public final void clearContainerIndex() {
                this._builder.clearContainerIndex();
            }

            public final void clearItemIndex() {
                this._builder.clearItemIndex();
            }

            public final long getContainerIndex() {
                return this._builder.getContainerIndex();
            }

            public final long getItemIndex() {
                return this._builder.getItemIndex();
            }

            public final boolean hasContainerIndex() {
                return this._builder.hasContainerIndex();
            }

            public final boolean hasItemIndex() {
                return this._builder.hasItemIndex();
            }

            public final void setContainerIndex(long j10) {
                this._builder.setContainerIndex(j10);
            }

            public final void setItemIndex(long j10) {
                this._builder.setItemIndex(j10);
            }

            private Dsl(Tracklist.IndexPath.Builder builder) {
                this._builder = builder;
            }
        }

        private IndexPathKt() {
        }
    }

    private TracklistKt() {
    }

    /* JADX INFO: renamed from: -initializeindexPath, reason: not valid java name */
    public final Tracklist.IndexPath m32454initializeindexPath(InterfaceC21233l<? super IndexPathKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        IndexPathKt.Dsl.Companion companion = IndexPathKt.Dsl.INSTANCE;
        Tracklist.IndexPath.Builder builderNewBuilder = Tracklist.IndexPath.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        IndexPathKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
