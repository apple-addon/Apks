package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "-initializesystemPlaybackGenericTracklistQueueProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "systemPlaybackGenericTracklistQueueProtobuf", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "-initializesystemPlaybackCustomDataQueueProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "systemPlaybackCustomDataQueueProtobuf", "Dsl", "SystemPlaybackGenericTracklistQueueProtobufKt", "SystemPlaybackCustomDataQueueProtobufKt", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemPlaybackQueueProtobufKt {
    public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 P2\u00020\u0001:\u0001PB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR$\u0010$\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010*\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020%8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010.\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010-R$\u00104\u001a\u00020/2\u0006\u0010\u001f\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010:\u001a\u0002052\u0006\u0010\u001f\u001a\u0002058G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0017\u0010=\u001a\u0004\u0018\u000105*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b;\u0010<R$\u0010C\u001a\u00020>2\u0006\u0010\u001f\u001a\u00020>8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0017\u0010F\u001a\u0004\u0018\u00010>*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bD\u0010ER$\u0010L\u001a\u00020G2\u0006\u0010\u001f\u001a\u00020G8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010O\u001a\u00020G2\u0006\u0010\u001f\u001a\u00020G8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010I\"\u0004\bN\u0010K¨\u0006Q"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;", "", "clearType", "()V", "", "hasType", "()Z", "clearReplaceIntent", "hasReplaceIntent", "clearIsRequestingImmediatePlayback", "hasIsRequestingImmediatePlayback", "clearFeatureName", "hasFeatureName", "clearCustomData", "hasCustomData", "clearTracklist", "hasTracklist", "clearUserInfo", "hasUserInfo", "clearMetrics", "hasMetrics", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;", "value", "getType", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;", "setType", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)V", "type", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;", "getReplaceIntent", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;", "setReplaceIntent", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)V", "replaceIntent", "getIsRequestingImmediatePlayback", "setIsRequestingImmediatePlayback", "(Z)V", "isRequestingImmediatePlayback", "", "getFeatureName", "()Ljava/lang/String;", "setFeatureName", "(Ljava/lang/String;)V", "featureName", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "getCustomData", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "setCustomData", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)V", "customData", "getCustomDataOrNull", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "customDataOrNull", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "getTracklist", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "setTracklist", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;)V", "tracklist", "getTracklistOrNull", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "tracklistOrNull", "Lcom/google/protobuf/h;", "getUserInfo", "()Lcom/google/protobuf/h;", "setUserInfo", "(Lcom/google/protobuf/h;)V", "userInfo", "getMetrics", "setMetrics", "metrics", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl.Companion Companion = null;
        private final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl _create(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder r2) {
                    r1 = this;
                    java.lang.String r1 = "builder"
                    kotlin.jvm.internal.l.g(r2, r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl.Companion = r0
                return
        }

        private Dsl(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder r1) {
                r0 = this;
                r0.<init>()
                r0._builder = r1
                return
        }

        public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf _build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r1.build()
                java.lang.String r0 = "build(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final void clearCustomData() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearCustomData()
                return
        }

        public final void clearFeatureName() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearFeatureName()
                return
        }

        public final void clearIsRequestingImmediatePlayback() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearIsRequestingImmediatePlayback()
                return
        }

        public final void clearMetrics() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearMetrics()
                return
        }

        public final void clearReplaceIntent() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearReplaceIntent()
                return
        }

        public final void clearTracklist() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearTracklist()
                return
        }

        public final void clearType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearType()
                return
        }

        public final void clearUserInfo() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.clearUserInfo()
                return
        }

        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomData() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r1.getCustomData()
                java.lang.String r0 = "getCustomData(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf getCustomDataOrNull(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r1._builder
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKtKt.getCustomDataOrNull(r0)
                return r0
        }

        public final java.lang.String getFeatureName() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                java.lang.String r1 = r1.getFeatureName()
                java.lang.String r0 = "getFeatureName(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final boolean getIsRequestingImmediatePlayback() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.getIsRequestingImmediatePlayback()
                return r0
        }

        public final com.google.protobuf.AbstractC4890h getMetrics() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                com.google.protobuf.h r1 = r1.getMetrics()
                java.lang.String r0 = "getMetrics(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent getReplaceIntent() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = r1.getReplaceIntent()
                java.lang.String r0 = "getReplaceIntent(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklist() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r1.getTracklist()
                java.lang.String r0 = "getTracklist(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf getTracklistOrNull(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl r1) {
                r0 = this;
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r1._builder
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKtKt.getTracklistOrNull(r0)
                return r0
        }

        public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType getType() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = r1.getType()
                java.lang.String r0 = "getType(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final com.google.protobuf.AbstractC4890h getUserInfo() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                com.google.protobuf.h r1 = r1.getUserInfo()
                java.lang.String r0 = "getUserInfo(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final boolean hasCustomData() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasCustomData()
                return r0
        }

        public final boolean hasFeatureName() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasFeatureName()
                return r0
        }

        public final boolean hasIsRequestingImmediatePlayback() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasIsRequestingImmediatePlayback()
                return r0
        }

        public final boolean hasMetrics() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasMetrics()
                return r0
        }

        public final boolean hasReplaceIntent() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasReplaceIntent()
                return r0
        }

        public final boolean hasTracklist() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasTracklist()
                return r0
        }

        public final boolean hasType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasType()
                return r0
        }

        public final boolean hasUserInfo() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                boolean r0 = r0.hasUserInfo()
                return r0
        }

        public final void setCustomData(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                r1.setCustomData(r2)
                return
        }

        public final void setFeatureName(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                r1.setFeatureName(r2)
                return
        }

        public final void setIsRequestingImmediatePlayback(boolean r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r0._builder
                r0.setIsRequestingImmediatePlayback(r1)
                return
        }

        public final void setMetrics(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                r1.setMetrics(r2)
                return
        }

        public final void setReplaceIntent(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                r1.setReplaceIntent(r2)
                return
        }

        public final void setTracklist(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                r1.setTracklist(r2)
                return
        }

        public final void setType(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                r1.setType(r2)
                return
        }

        public final void setUserInfo(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = r1._builder
                r1.setUserInfo(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SystemPlaybackCustomDataQueueProtobufKt {
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt INSTANCE = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;", "", "clearIdentifier", "()V", "", "hasIdentifier", "()Z", "clearData", "hasData", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;", "", "value", "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", "identifier", "Lcom/google/protobuf/h;", "getData", "()Lcom/google/protobuf/h;", "setData", "(Lcom/google/protobuf/h;)V", "data", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Dsl {
            public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl.Companion Companion = null;
            private final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

                public final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl _create(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder r2) {
                        r1 = this;
                        java.lang.String r1 = "builder"
                        kotlin.jvm.internal.l.g(r2, r1)
                        com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl
                        r0 = 0
                        r1.<init>(r2, r0)
                        return r1
                }
            }

            static {
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl$Companion
                    r1 = 0
                    r0.<init>(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl.Companion = r0
                    return
            }

            private Dsl(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder r1) {
                    r0 = this;
                    r0.<init>()
                    r0._builder = r1
                    return
            }

            public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.Builder r1, kotlin.jvm.internal.C5263g r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf _build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = r1._builder
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r1 = r1.build()
                    java.lang.String r0 = "build(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final void clearData() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0._builder
                    r0.clearData()
                    return
            }

            public final void clearIdentifier() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0._builder
                    r0.clearIdentifier()
                    return
            }

            public final com.google.protobuf.AbstractC4890h getData() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = r1._builder
                    com.google.protobuf.h r1 = r1.getData()
                    java.lang.String r0 = "getData(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getIdentifier() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = r1._builder
                    java.lang.String r1 = r1.getIdentifier()
                    java.lang.String r0 = "getIdentifier(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final boolean hasData() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0._builder
                    boolean r0 = r0.hasData()
                    return r0
            }

            public final boolean hasIdentifier() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = r0._builder
                    boolean r0 = r0.hasIdentifier()
                    return r0
            }

            public final void setData(com.google.protobuf.AbstractC4890h r2) {
                    r1 = this;
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = r1._builder
                    r1.setData(r2)
                    return
            }

            public final void setIdentifier(java.lang.String r2) {
                    r1 = this;
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r1 = r1._builder
                    r1.setIdentifier(r2)
                    return
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.INSTANCE = r0
                return
        }

        private SystemPlaybackCustomDataQueueProtobufKt() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SystemPlaybackGenericTracklistQueueProtobufKt {
        public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt INSTANCE = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R$\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR$\u0010'\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010-\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020(8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00103\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020.8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf;", "", "clearFirstTrackIdentifier", "()V", "", "hasFirstTrackIdentifier", "()Z", "clearTrackIdentifiers", "hasTrackIdentifiers", "clearCollectionIdentifierSet", "hasCollectionIdentifierSet", "clearShuffleMode", "hasShuffleMode", "clearRepeatMode", "hasRepeatMode", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;", "", "value", "getFirstTrackIdentifier", "()Ljava/lang/String;", "setFirstTrackIdentifier", "(Ljava/lang/String;)V", "firstTrackIdentifier", "getTrackIdentifiers", "setTrackIdentifiers", "trackIdentifiers", "Lcom/google/protobuf/h;", "getCollectionIdentifierSet", "()Lcom/google/protobuf/h;", "setCollectionIdentifierSet", "(Lcom/google/protobuf/h;)V", "collectionIdentifierSet", "Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "getShuffleMode", "()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "setShuffleMode", "(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V", "shuffleMode", "Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "getRepeatMode", "()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "setRepeatMode", "(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)V", "repeatMode", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Dsl {
            public static final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl.Companion Companion = null;
            private final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

                public final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl _create(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder r2) {
                        r1 = this;
                        java.lang.String r1 = "builder"
                        kotlin.jvm.internal.l.g(r2, r1)
                        com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl r1 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl
                        r0 = 0
                        r1.<init>(r2, r0)
                        return r1
                }
            }

            static {
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion
                    r1 = 0
                    r0.<init>(r1)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl.Companion = r0
                    return
            }

            private Dsl(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder r1) {
                    r0 = this;
                    r0.<init>()
                    r0._builder = r1
                    return
            }

            public /* synthetic */ Dsl(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.Builder r1, kotlin.jvm.internal.C5263g r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public final /* synthetic */ com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf _build() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r1 = r1.build()
                    java.lang.String r0 = "build(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final void clearCollectionIdentifierSet() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    r0.clearCollectionIdentifierSet()
                    return
            }

            public final void clearFirstTrackIdentifier() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    r0.clearFirstTrackIdentifier()
                    return
            }

            public final void clearRepeatMode() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    r0.clearRepeatMode()
                    return
            }

            public final void clearShuffleMode() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    r0.clearShuffleMode()
                    return
            }

            public final void clearTrackIdentifiers() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    r0.clearTrackIdentifiers()
                    return
            }

            public final com.google.protobuf.AbstractC4890h getCollectionIdentifierSet() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    com.google.protobuf.h r1 = r1.getCollectionIdentifierSet()
                    java.lang.String r0 = "getCollectionIdentifierSet(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getFirstTrackIdentifier() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    java.lang.String r1 = r1.getFirstTrackIdentifier()
                    java.lang.String r0 = "getFirstTrackIdentifier(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r1 = r1.getRepeatMode()
                    java.lang.String r0 = "getRepeatMode(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r1 = r1.getShuffleMode()
                    java.lang.String r0 = "getShuffleMode(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTrackIdentifiers() {
                    r1 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    java.lang.String r1 = r1.getTrackIdentifiers()
                    java.lang.String r0 = "getTrackIdentifiers(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final boolean hasCollectionIdentifierSet() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    boolean r0 = r0.hasCollectionIdentifierSet()
                    return r0
            }

            public final boolean hasFirstTrackIdentifier() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    boolean r0 = r0.hasFirstTrackIdentifier()
                    return r0
            }

            public final boolean hasRepeatMode() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    boolean r0 = r0.hasRepeatMode()
                    return r0
            }

            public final boolean hasShuffleMode() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    boolean r0 = r0.hasShuffleMode()
                    return r0
            }

            public final boolean hasTrackIdentifiers() {
                    r0 = this;
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = r0._builder
                    boolean r0 = r0.hasTrackIdentifiers()
                    return r0
            }

            public final void setCollectionIdentifierSet(com.google.protobuf.AbstractC4890h r2) {
                    r1 = this;
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    r1.setCollectionIdentifierSet(r2)
                    return
            }

            public final void setFirstTrackIdentifier(java.lang.String r2) {
                    r1 = this;
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    r1.setFirstTrackIdentifier(r2)
                    return
            }

            public final void setRepeatMode(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2) {
                    r1 = this;
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    r1.setRepeatMode(r2)
                    return
            }

            public final void setShuffleMode(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2) {
                    r1 = this;
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    r1.setShuffleMode(r2)
                    return
            }

            public final void setTrackIdentifiers(java.lang.String r2) {
                    r1 = this;
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r1 = r1._builder
                    r1.setTrackIdentifiers(r2)
                    return
            }
        }

        static {
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt
                r0.<init>()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.INSTANCE = r0
                return
        }

        private SystemPlaybackGenericTracklistQueueProtobufKt() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt r0 = new com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.INSTANCE = r0
            return
    }

    private SystemPlaybackQueueProtobufKt() {
            r0 = this;
            r0.<init>()
            return
    }

    /* JADX INFO: renamed from: -initializesystemPlaybackCustomDataQueueProtobuf, reason: not valid java name */
    public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf m145initializesystemPlaybackCustomDataQueueProtobuf(p308oi.l<? super com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl, kotlin.Unit> r3) {
            r2 = this;
            java.lang.String r2 = "block"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl$Companion r2 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackCustomDataQueueProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder()
            java.lang.String r1 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackCustomDataQueueProtobufKt$Dsl r2 = r2._create(r0)
            r3.invoke(r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r2 = r2._build()
            return r2
    }

    /* JADX INFO: renamed from: -initializesystemPlaybackGenericTracklistQueueProtobuf, reason: not valid java name */
    public final com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf m146initializesystemPlaybackGenericTracklistQueueProtobuf(p308oi.l<? super com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl, kotlin.Unit> r3) {
            r2 = this;
            java.lang.String r2 = "block"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl$Companion r2 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.SystemPlaybackGenericTracklistQueueProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf$Builder r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackGenericTracklistQueueProtobuf.newBuilder()
            java.lang.String r1 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$SystemPlaybackGenericTracklistQueueProtobufKt$Dsl r2 = r2._create(r0)
            r3.invoke(r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackGenericTracklistQueueProtobuf r2 = r2._build()
            return r2
    }
}
