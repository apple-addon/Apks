package com.apple.android.music.remoteclient.generated;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.protobuf.w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p085dh.a;
import p085dh.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackQueueProtobufKt {
    public static final PlaybackQueueProtobufKt INSTANCE = new PlaybackQueueProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 n2\u00020\u0001:\u0004nopqB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n¢\u0006\u0004\b\u001d\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0007¢\u0006\u0004\b#\u0010$J\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010\u000bJ\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010\u000eJ\r\u0010(\u001a\u00020\t¢\u0006\u0004\b(\u0010\u000bJ\r\u0010)\u001a\u00020\f¢\u0006\u0004\b)\u0010\u000eJ\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000eJ\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u000bJ\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010\u000eJ\r\u0010.\u001a\u00020\t¢\u0006\u0004\b.\u0010\u000bJ\r\u0010/\u001a\u00020\f¢\u0006\u0004\b/\u0010\u000eJ'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0007¢\u0006\u0004\b1\u0010\u0014J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\n¢\u0006\u0004\b2\u0010\u0014J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0007¢\u0006\u0004\b3\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0087\n¢\u0006\u0004\b4\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u0010H\u0087\u0002¢\u0006\u0004\b5\u0010!J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000fH\u0007¢\u0006\u0004\b6\u0010$J'\u0010\u0015\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u0006\u0010\u0012\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J(\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u0006\u0010\u0012\u001a\u000207H\u0087\n¢\u0006\u0004\b;\u0010:J-\u0010\u001c\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002070\u0018H\u0007¢\u0006\u0004\b<\u0010\u001bJ.\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002070\u0018H\u0087\n¢\u0006\u0004\b=\u0010\u001bJ0\u0010\"\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u000207H\u0087\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010%\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000fH\u0007¢\u0006\u0004\b@\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR$\u0010F\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001d\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f8F¢\u0006\u0006\u001a\u0004\bG\u0010HR$\u0010O\u001a\u00020J2\u0006\u0010\u0012\u001a\u00020J8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0017\u0010R\u001a\u0004\u0018\u00010J*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bP\u0010QR$\u0010W\u001a\u0002072\u0006\u0010\u0012\u001a\u0002078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010]\u001a\u00020X2\u0006\u0010\u0012\u001a\u00020X8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\u0017\u0010`\u001a\u0004\u0018\u00010X*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b^\u0010_R*\u0010e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f8G@GX\u0087\u000e¢\u0006\u0012\u0012\u0004\bd\u0010\u000b\u001a\u0004\ba\u0010\u000e\"\u0004\bb\u0010cR$\u0010h\u001a\u0002072\u0006\u0010\u0012\u001a\u0002078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010T\"\u0004\bg\u0010VR&\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002000\u000f8FX\u0087\u0004¢\u0006\f\u0012\u0004\bj\u0010\u000b\u001a\u0004\bi\u0010HR\u001d\u0010m\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u000f8F¢\u0006\u0006\u001a\u0004\bl\u0010H¨\u0006r"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;", "", "clearLocation", "()V", "", "hasLocation", "()Z", "Ldh/a;", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ContentItemProxy;", "value", "addContentItem", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V", "add", "plusAssignContentItem", "plusAssign", "", "values", "addAllContentItem", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllContentItem", "", "index", "setContentItem", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)V", "set", "clearContentItem", "(Ldh/a;)V", "clear", "clearContext", "hasContext", "clearRequestID", "hasRequestID", "clearResolvedPlayerPath", "hasResolvedPlayerPath", "clearSendingPlaybackQueueTransaction", "hasSendingPlaybackQueueTransaction", "clearQueueIdentifier", "hasQueueIdentifier", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ParticipantsProxy;", "addParticipants", "plusAssignParticipants", "addAllParticipants", "plusAssignAllParticipants", "setParticipants", "clearParticipants", "", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$HomeUserIdentifiersProxy;", "addHomeUserIdentifiers", "(Ldh/a;Ljava/lang/String;)V", "plusAssignHomeUserIdentifiers", "addAllHomeUserIdentifiers", "plusAssignAllHomeUserIdentifiers", "setHomeUserIdentifiers", "(Ldh/a;ILjava/lang/String;)V", "clearHomeUserIdentifiers", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;", "getLocation", "()I", "setLocation", "(I)V", "location", "getContentItem", "()Ldh/a;", "contentItem", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "getContext", "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "setContext", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V", "context", "getContextOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "contextOrNull", "getRequestID", "()Ljava/lang/String;", "setRequestID", "(Ljava/lang/String;)V", "requestID", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getResolvedPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setResolvedPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "resolvedPlayerPath", "getResolvedPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "resolvedPlayerPathOrNull", "getSendingPlaybackQueueTransaction", "setSendingPlaybackQueueTransaction", "(Z)V", "getSendingPlaybackQueueTransaction$annotations", "sendingPlaybackQueueTransaction", "getQueueIdentifier", "setQueueIdentifier", "queueIdentifier", "getParticipants", "getParticipants$annotations", "participants", "getHomeUserIdentifiers", AccountProperties.HomeUserIdentifiers, "Companion", "ContentItemProxy", "ParticipantsProxy", "HomeUserIdentifiersProxy", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final PlaybackQueueProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(PlaybackQueueProtobuf.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ContentItemProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ContentItemProxy extends b {
            private ContentItemProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$HomeUserIdentifiersProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class HomeUserIdentifiersProxy extends b {
            private HomeUserIdentifiersProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufKt$Dsl$ParticipantsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ParticipantsProxy extends b {
            private ParticipantsProxy() {
            }
        }

        public /* synthetic */ Dsl(PlaybackQueueProtobuf.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ PlaybackQueueProtobuf _build() {
            PlaybackQueueProtobuf playbackQueueProtobufBuild = this._builder.build();
            l.f(playbackQueueProtobufBuild, "build(...)");
            return playbackQueueProtobufBuild;
        }

        public final /* synthetic */ void addAllContentItem(a aVar, Iterable values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            this._builder.addAllContentItem(values);
        }

        public final /* synthetic */ void addAllHomeUserIdentifiers(a aVar, Iterable values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            this._builder.addAllHomeUserIdentifiers(values);
        }

        public final /* synthetic */ void addAllParticipants(a aVar, Iterable values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            this._builder.addAllParticipants(values);
        }

        public final /* synthetic */ void addContentItem(a aVar, ContentItemProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.addContentItem(value);
        }

        public final /* synthetic */ void addHomeUserIdentifiers(a aVar, String value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.addHomeUserIdentifiers(value);
        }

        public final /* synthetic */ void addParticipants(a aVar, ContentItemProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.addParticipants(value);
        }

        public final /* synthetic */ void clearContentItem(a aVar) {
            l.g(aVar, "<this>");
            this._builder.clearContentItem();
        }

        public final void clearContext() {
            this._builder.clearContext();
        }

        public final /* synthetic */ void clearHomeUserIdentifiers(a aVar) {
            l.g(aVar, "<this>");
            this._builder.clearHomeUserIdentifiers();
        }

        public final void clearLocation() {
            this._builder.clearLocation();
        }

        public final /* synthetic */ void clearParticipants(a aVar) {
            l.g(aVar, "<this>");
            this._builder.clearParticipants();
        }

        public final void clearQueueIdentifier() {
            this._builder.clearQueueIdentifier();
        }

        public final void clearRequestID() {
            this._builder.clearRequestID();
        }

        public final void clearResolvedPlayerPath() {
            this._builder.clearResolvedPlayerPath();
        }

        public final void clearSendingPlaybackQueueTransaction() {
            this._builder.clearSendingPlaybackQueueTransaction();
        }

        public final /* synthetic */ a getContentItem() {
            List<ContentItemProtobuf> contentItemList = this._builder.getContentItemList();
            l.f(contentItemList, "getContentItemList(...)");
            return new a(contentItemList);
        }

        public final PlaybackQueueContextProtobuf getContext() {
            PlaybackQueueContextProtobuf context = this._builder.getContext();
            l.f(context, "getContext(...)");
            return context;
        }

        public final PlaybackQueueContextProtobuf getContextOrNull(Dsl dsl) {
            l.g(dsl, "<this>");
            return PlaybackQueueProtobufKtKt.getContextOrNull(dsl._builder);
        }

        public final /* synthetic */ a getHomeUserIdentifiers() {
            w0 homeUserIdentifiersList = this._builder.getHomeUserIdentifiersList();
            l.f(homeUserIdentifiersList, "getHomeUserIdentifiersList(...)");
            return new a(homeUserIdentifiersList);
        }

        public final int getLocation() {
            return this._builder.getLocation();
        }

        public final /* synthetic */ a getParticipants() {
            List<ContentItemProtobuf> participantsList = this._builder.getParticipantsList();
            l.f(participantsList, "getParticipantsList(...)");
            return new a(participantsList);
        }

        public final String getQueueIdentifier() {
            String queueIdentifier = this._builder.getQueueIdentifier();
            l.f(queueIdentifier, "getQueueIdentifier(...)");
            return queueIdentifier;
        }

        public final String getRequestID() {
            String requestID = this._builder.getRequestID();
            l.f(requestID, "getRequestID(...)");
            return requestID;
        }

        public final NowPlayingPlayerPathProtobuf getResolvedPlayerPath() {
            NowPlayingPlayerPathProtobuf resolvedPlayerPath = this._builder.getResolvedPlayerPath();
            l.f(resolvedPlayerPath, "getResolvedPlayerPath(...)");
            return resolvedPlayerPath;
        }

        public final NowPlayingPlayerPathProtobuf getResolvedPlayerPathOrNull(Dsl dsl) {
            l.g(dsl, "<this>");
            return PlaybackQueueProtobufKtKt.getResolvedPlayerPathOrNull(dsl._builder);
        }

        public final boolean getSendingPlaybackQueueTransaction() {
            return this._builder.getSendingPlaybackQueueTransaction();
        }

        public final boolean hasContext() {
            return this._builder.hasContext();
        }

        public final boolean hasLocation() {
            return this._builder.hasLocation();
        }

        public final boolean hasQueueIdentifier() {
            return this._builder.hasQueueIdentifier();
        }

        public final boolean hasRequestID() {
            return this._builder.hasRequestID();
        }

        public final boolean hasResolvedPlayerPath() {
            return this._builder.hasResolvedPlayerPath();
        }

        public final boolean hasSendingPlaybackQueueTransaction() {
            return this._builder.hasSendingPlaybackQueueTransaction();
        }

        public final /* synthetic */ void plusAssignAllContentItem(a<ContentItemProtobuf, ContentItemProxy> aVar, Iterable<ContentItemProtobuf> values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            addAllContentItem(aVar, values);
        }

        public final /* synthetic */ void plusAssignAllHomeUserIdentifiers(a<String, HomeUserIdentifiersProxy> aVar, Iterable<String> values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            addAllHomeUserIdentifiers(aVar, values);
        }

        public final /* synthetic */ void plusAssignAllParticipants(a<ContentItemProtobuf, ParticipantsProxy> aVar, Iterable<ContentItemProtobuf> values) {
            l.g(aVar, "<this>");
            l.g(values, "values");
            addAllParticipants(aVar, values);
        }

        public final /* synthetic */ void plusAssignContentItem(a<ContentItemProtobuf, ContentItemProxy> aVar, ContentItemProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            addContentItem(aVar, value);
        }

        public final /* synthetic */ void plusAssignHomeUserIdentifiers(a<String, HomeUserIdentifiersProxy> aVar, String value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            addHomeUserIdentifiers(aVar, value);
        }

        public final /* synthetic */ void plusAssignParticipants(a<ContentItemProtobuf, ParticipantsProxy> aVar, ContentItemProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            addParticipants(aVar, value);
        }

        public final /* synthetic */ void setContentItem(a aVar, int i10, ContentItemProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.setContentItem(i10, value);
        }

        public final void setContext(PlaybackQueueContextProtobuf value) {
            l.g(value, "value");
            this._builder.setContext(value);
        }

        public final /* synthetic */ void setHomeUserIdentifiers(a aVar, int i10, String value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.setHomeUserIdentifiers(i10, value);
        }

        public final void setLocation(int i10) {
            this._builder.setLocation(i10);
        }

        public final /* synthetic */ void setParticipants(a aVar, int i10, ContentItemProtobuf value) {
            l.g(aVar, "<this>");
            l.g(value, "value");
            this._builder.setParticipants(i10, value);
        }

        public final void setQueueIdentifier(String value) {
            l.g(value, "value");
            this._builder.setQueueIdentifier(value);
        }

        public final void setRequestID(String value) {
            l.g(value, "value");
            this._builder.setRequestID(value);
        }

        public final void setResolvedPlayerPath(NowPlayingPlayerPathProtobuf value) {
            l.g(value, "value");
            this._builder.setResolvedPlayerPath(value);
        }

        public final void setSendingPlaybackQueueTransaction(boolean z10) {
            this._builder.setSendingPlaybackQueueTransaction(z10);
        }

        private Dsl(PlaybackQueueProtobuf.Builder builder) {
            this._builder = builder;
        }

        @InterfaceC2824d
        public static /* synthetic */ void getParticipants$annotations() {
        }

        @InterfaceC2824d
        public static /* synthetic */ void getSendingPlaybackQueueTransaction$annotations() {
        }
    }

    private PlaybackQueueProtobufKt() {
    }
}
