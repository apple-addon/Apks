package com.apple.android.music.remoteclient.generated;

import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.google.protobuf.AbstractC17989h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "-initializesystemPlaybackGenericTracklistQueueProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "systemPlaybackGenericTracklistQueueProtobuf", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "-initializesystemPlaybackCustomDataQueueProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "systemPlaybackCustomDataQueueProtobuf", "Dsl", "SystemPlaybackGenericTracklistQueueProtobufKt", "SystemPlaybackCustomDataQueueProtobufKt", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SystemPlaybackQueueProtobufKt {
    public static final SystemPlaybackQueueProtobufKt INSTANCE = new SystemPlaybackQueueProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010*\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010.\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010-R$\u00104\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010:\u001a\u0002052\u0006\u0010\u001f\u001a\u0002058G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0017\u0010=\u001a\u0004\u0018\u000105*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b;\u0010<R$\u0010C\u001a\u00020>2\u0006\u0010\u001f\u001a\u00020>8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0017\u0010F\u001a\u0004\u0018\u00010>*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bD\u0010ER$\u0010L\u001a\u00020G2\u0006\u0010\u001f\u001a\u00020G8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010O\u001a\u00020G2\u0006\u0010\u001f\u001a\u00020G8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010I\"\u0004\bN\u0010K¨\u0006Q"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;", "", "clearType", "()V", "", "hasType", "()Z", "clearReplaceIntent", "hasReplaceIntent", "clearIsRequestingImmediatePlayback", "hasIsRequestingImmediatePlayback", "clearFeatureName", "hasFeatureName", "clearCustomData", "hasCustomData", "clearTracklist", "hasTracklist", "clearUserInfo", "hasUserInfo", "clearMetrics", "hasMetrics", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;", "value", "getType", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;", "setType", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)V", "type", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;", "getReplaceIntent", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;", "setReplaceIntent", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)V", "replaceIntent", "getIsRequestingImmediatePlayback", "setIsRequestingImmediatePlayback", "(Z)V", "isRequestingImmediatePlayback", "", "getFeatureName", "()Ljava/lang/String;", "setFeatureName", "(Ljava/lang/String;)V", "featureName", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "getCustomData", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "setCustomData", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)V", "customData", "getCustomDataOrNull", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "customDataOrNull", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "getTracklist", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "setTracklist", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)V", "tracklist", "getTracklistOrNull", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "tracklistOrNull", "Lcom/google/protobuf/h;", "getUserInfo", "()Lcom/google/protobuf/h;", "setUserInfo", "(Lcom/google/protobuf/h;)V", "userInfo", "getMetrics", "setMetrics", "metrics", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final SystemPlaybackQueueProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(SystemPlaybackQueueProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SystemPlaybackQueueProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ SystemPlaybackQueueProtobuf _build() {
            SystemPlaybackQueueProtobuf systemPlaybackQueueProtobufBuild = this._builder.build();
            C19981l.m26524f(systemPlaybackQueueProtobufBuild, "build(...)");
            return systemPlaybackQueueProtobufBuild;
        }

        public final void clearCustomData() {
            this._builder.clearCustomData();
        }

        public final void clearFeatureName() {
            this._builder.clearFeatureName();
        }

        public final void clearIsRequestingImmediatePlayback() {
            this._builder.clearIsRequestingImmediatePlayback();
        }

        public final void clearMetrics() {
            this._builder.clearMetrics();
        }

        public final void clearReplaceIntent() {
            this._builder.clearReplaceIntent();
        }

        public final void clearTracklist() {
            this._builder.clearTracklist();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final void clearUserInfo() {
            this._builder.clearUserInfo();
        }

        public final SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomData() {
            SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf customData = this._builder.getCustomData();
            C19981l.m26524f(customData, "getCustomData(...)");
            return customData;
        }

        public final SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomDataOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SystemPlaybackQueueProtobufKtKt.getCustomDataOrNull(dsl._builder);
        }

        public final String getFeatureName() {
            String featureName = this._builder.getFeatureName();
            C19981l.m26524f(featureName, "getFeatureName(...)");
            return featureName;
        }

        public final boolean getIsRequestingImmediatePlayback() {
            return this._builder.getIsRequestingImmediatePlayback();
        }

        public final AbstractC17989h getMetrics() {
            AbstractC17989h metrics = this._builder.getMetrics();
            C19981l.m26524f(metrics, "getMetrics(...)");
            return metrics;
        }

        public final SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent getReplaceIntent() {
            SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent replaceIntent = this._builder.getReplaceIntent();
            C19981l.m26524f(replaceIntent, "getReplaceIntent(...)");
            return replaceIntent;
        }

        public final SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklist() {
            SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf tracklist = this._builder.getTracklist();
            C19981l.m26524f(tracklist, "getTracklist(...)");
            return tracklist;
        }

        public final SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklistOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return SystemPlaybackQueueProtobufKtKt.getTracklistOrNull(dsl._builder);
        }

        public final SystemPlaybackQueueProtobuf.SystemPlaybackQueueType getType() {
            SystemPlaybackQueueProtobuf.SystemPlaybackQueueType type = this._builder.getType();
            C19981l.m26524f(type, "getType(...)");
            return type;
        }

        public final AbstractC17989h getUserInfo() {
            AbstractC17989h userInfo = this._builder.getUserInfo();
            C19981l.m26524f(userInfo, "getUserInfo(...)");
            return userInfo;
        }

        public final boolean hasCustomData() {
            return this._builder.hasCustomData();
        }

        public final boolean hasFeatureName() {
            return this._builder.hasFeatureName();
        }

        public final boolean hasIsRequestingImmediatePlayback() {
            return this._builder.hasIsRequestingImmediatePlayback();
        }

        public final boolean hasMetrics() {
            return this._builder.hasMetrics();
        }

        public final boolean hasReplaceIntent() {
            return this._builder.hasReplaceIntent();
        }

        public final boolean hasTracklist() {
            return this._builder.hasTracklist();
        }

        public final boolean hasType() {
            return this._builder.hasType();
        }

        public final boolean hasUserInfo() {
            return this._builder.hasUserInfo();
        }

        public final void setCustomData(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setCustomData(value);
        }

        public final void setFeatureName(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setFeatureName(value);
        }

        public final void setIsRequestingImmediatePlayback(boolean z10) {
            this._builder.setIsRequestingImmediatePlayback(z10);
        }

        public final void setMetrics(AbstractC17989h value) {
            C19981l.m26525g(value, "value");
            this._builder.setMetrics(value);
        }

        public final void setReplaceIntent(SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent value) {
            C19981l.m26525g(value, "value");
            this._builder.setReplaceIntent(value);
        }

        public final void setTracklist(SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setTracklist(value);
        }

        public final void setType(SystemPlaybackQueueProtobuf.SystemPlaybackQueueType value) {
            C19981l.m26525g(value, "value");
            this._builder.setType(value);
        }

        public final void setUserInfo(AbstractC17989h value) {
            C19981l.m26525g(value, "value");
            this._builder.setUserInfo(value);
        }

        private Dsl(SystemPlaybackQueueProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class SystemPlaybackCustomDataQueueProtobufKt {
        public static final SystemPlaybackCustomDataQueueProtobufKt INSTANCE = new SystemPlaybackCustomDataQueueProtobufKt();

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "", "clearIdentifier", "()V", "", "hasIdentifier", "()Z", "clearData", "hasData", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;", "", "value", "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "Lcom/google/protobuf/h;", "getData", "()Lcom/google/protobuf/h;", "setData", "(Lcom/google/protobuf/h;)V", "data", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(C19976g c19976g) {
                    this();
                }

                public final /* synthetic */ Dsl _create(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder builder) {
                    C19981l.m26525g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder builder, C19976g c19976g) {
                this(builder);
            }

            public final /* synthetic */ SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf _build() {
                SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf systemPlaybackCustomDataQueueProtobufBuild = this._builder.build();
                C19981l.m26524f(systemPlaybackCustomDataQueueProtobufBuild, "build(...)");
                return systemPlaybackCustomDataQueueProtobufBuild;
            }

            public final void clearData() {
                this._builder.clearData();
            }

            public final void clearIdentifier() {
                this._builder.clearIdentifier();
            }

            public final AbstractC17989h getData() {
                AbstractC17989h data = this._builder.getData();
                C19981l.m26524f(data, "getData(...)");
                return data;
            }

            public final String getIdentifier() {
                String identifier = this._builder.getIdentifier();
                C19981l.m26524f(identifier, "getIdentifier(...)");
                return identifier;
            }

            public final boolean hasData() {
                return this._builder.hasData();
            }

            public final boolean hasIdentifier() {
                return this._builder.hasIdentifier();
            }

            public final void setData(AbstractC17989h value) {
                C19981l.m26525g(value, "value");
                this._builder.setData(value);
            }

            public final void setIdentifier(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setIdentifier(value);
            }

            private Dsl(SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder builder) {
                this._builder = builder;
            }
        }

        private SystemPlaybackCustomDataQueueProtobufKt() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class SystemPlaybackGenericTracklistQueueProtobufKt {
        public static final SystemPlaybackGenericTracklistQueueProtobufKt INSTANCE = new SystemPlaybackGenericTracklistQueueProtobufKt();

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010'\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010-\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020(8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00103\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020.8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00065"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "", "clearFirstTrackIdentifier", "()V", "", "hasFirstTrackIdentifier", "()Z", "clearTrackIdentifiers", "hasTrackIdentifiers", "clearCollectionIdentifierSet", "hasCollectionIdentifierSet", "clearShuffleMode", "hasShuffleMode", "clearRepeatMode", "hasRepeatMode", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;", "", "value", "getFirstTrackIdentifier", "()Ljava/lang/String;", "setFirstTrackIdentifier", "(Ljava/lang/String;)V", "firstTrackIdentifier", "getTrackIdentifiers", "setTrackIdentifiers", "trackIdentifiers", "Lcom/google/protobuf/h;", "getCollectionIdentifierSet", "()Lcom/google/protobuf/h;", "setCollectionIdentifierSet", "(Lcom/google/protobuf/h;)V", "collectionIdentifierSet", "Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "getShuffleMode", "()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "setShuffleMode", "(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V", "shuffleMode", "Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "getRepeatMode", "()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "setRepeatMode", "(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)V", "repeatMode", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(C19976g c19976g) {
                    this();
                }

                public final /* synthetic */ Dsl _create(SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder builder) {
                    C19981l.m26525g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder builder, C19976g c19976g) {
                this(builder);
            }

            public final /* synthetic */ SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf _build() {
                SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf systemPlaybackGenericTracklistQueueProtobufBuild = this._builder.build();
                C19981l.m26524f(systemPlaybackGenericTracklistQueueProtobufBuild, "build(...)");
                return systemPlaybackGenericTracklistQueueProtobufBuild;
            }

            public final void clearCollectionIdentifierSet() {
                this._builder.clearCollectionIdentifierSet();
            }

            public final void clearFirstTrackIdentifier() {
                this._builder.clearFirstTrackIdentifier();
            }

            public final void clearRepeatMode() {
                this._builder.clearRepeatMode();
            }

            public final void clearShuffleMode() {
                this._builder.clearShuffleMode();
            }

            public final void clearTrackIdentifiers() {
                this._builder.clearTrackIdentifiers();
            }

            public final AbstractC17989h getCollectionIdentifierSet() {
                AbstractC17989h collectionIdentifierSet = this._builder.getCollectionIdentifierSet();
                C19981l.m26524f(collectionIdentifierSet, "getCollectionIdentifierSet(...)");
                return collectionIdentifierSet;
            }

            public final String getFirstTrackIdentifier() {
                String firstTrackIdentifier = this._builder.getFirstTrackIdentifier();
                C19981l.m26524f(firstTrackIdentifier, "getFirstTrackIdentifier(...)");
                return firstTrackIdentifier;
            }

            public final RepeatModeProtobuf getRepeatMode() {
                RepeatModeProtobuf repeatMode = this._builder.getRepeatMode();
                C19981l.m26524f(repeatMode, "getRepeatMode(...)");
                return repeatMode;
            }

            public final ShuffleModeProtobuf getShuffleMode() {
                ShuffleModeProtobuf shuffleMode = this._builder.getShuffleMode();
                C19981l.m26524f(shuffleMode, "getShuffleMode(...)");
                return shuffleMode;
            }

            public final String getTrackIdentifiers() {
                String trackIdentifiers = this._builder.getTrackIdentifiers();
                C19981l.m26524f(trackIdentifiers, "getTrackIdentifiers(...)");
                return trackIdentifiers;
            }

            public final boolean hasCollectionIdentifierSet() {
                return this._builder.hasCollectionIdentifierSet();
            }

            public final boolean hasFirstTrackIdentifier() {
                return this._builder.hasFirstTrackIdentifier();
            }

            public final boolean hasRepeatMode() {
                return this._builder.hasRepeatMode();
            }

            public final boolean hasShuffleMode() {
                return this._builder.hasShuffleMode();
            }

            public final boolean hasTrackIdentifiers() {
                return this._builder.hasTrackIdentifiers();
            }

            public final void setCollectionIdentifierSet(AbstractC17989h value) {
                C19981l.m26525g(value, "value");
                this._builder.setCollectionIdentifierSet(value);
            }

            public final void setFirstTrackIdentifier(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setFirstTrackIdentifier(value);
            }

            public final void setRepeatMode(RepeatModeProtobuf value) {
                C19981l.m26525g(value, "value");
                this._builder.setRepeatMode(value);
            }

            public final void setShuffleMode(ShuffleModeProtobuf value) {
                C19981l.m26525g(value, "value");
                this._builder.setShuffleMode(value);
            }

            public final void setTrackIdentifiers(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setTrackIdentifiers(value);
            }

            private Dsl(SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder builder) {
                this._builder = builder;
            }
        }

        private SystemPlaybackGenericTracklistQueueProtobufKt() {
        }
    }

    private SystemPlaybackQueueProtobufKt() {
    }

    /* JADX INFO: renamed from: -initializesystemPlaybackCustomDataQueueProtobuf, reason: not valid java name */
    public final SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf m32450initializesystemPlaybackCustomDataQueueProtobuf(InterfaceC21233l<? super SystemPlaybackCustomDataQueueProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        SystemPlaybackCustomDataQueueProtobufKt.Dsl.Companion companion = SystemPlaybackCustomDataQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder builderNewBuilder = SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        SystemPlaybackCustomDataQueueProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: renamed from: -initializesystemPlaybackGenericTracklistQueueProtobuf, reason: not valid java name */
    public final SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf m32451initializesystemPlaybackGenericTracklistQueueProtobuf(InterfaceC21233l<? super SystemPlaybackGenericTracklistQueueProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        SystemPlaybackGenericTracklistQueueProtobufKt.Dsl.Companion companion = SystemPlaybackGenericTracklistQueueProtobufKt.Dsl.INSTANCE;
        SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder builderNewBuilder = SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        SystemPlaybackGenericTracklistQueueProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
