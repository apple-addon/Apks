package com.apple.android.music.remoteclient.generated;

import ai.InterfaceC8527d;
import com.google.firebase.messaging.Constants;
import com.google.protobuf.InterfaceC18020w0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaybackQueueRequestProtobufKt {
    public static final PlaybackQueueRequestProtobufKt INSTANCE = new PlaybackQueueRequestProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b!\b\u0007\u0018\u0000 ©\u00012\u00020\u0001:\b©\u0001ª\u0001«\u0001¬\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u000eJ\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\u000bJ\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u000eJ'\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u0010&\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J(\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u0010&\u001a\u00020$H\u0087\n¢\u0006\u0004\b*\u0010(J-\u00100\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0,H\u0007¢\u0006\u0004\b.\u0010/J.\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0,H\u0087\n¢\u0006\u0004\b1\u0010/J0\u00106\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020$H\u0087\u0002¢\u0006\u0004\b4\u00105J\u001f\u00109\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#H\u0007¢\u0006\u0004\b7\u00108J\r\u0010:\u001a\u00020\t¢\u0006\u0004\b:\u0010\u000bJ\r\u0010;\u001a\u00020\f¢\u0006\u0004\b;\u0010\u000eJ\r\u0010<\u001a\u00020\t¢\u0006\u0004\b<\u0010\u000bJ\r\u0010=\u001a\u00020\f¢\u0006\u0004\b=\u0010\u000eJ\r\u0010>\u001a\u00020\t¢\u0006\u0004\b>\u0010\u000bJ\r\u0010?\u001a\u00020\f¢\u0006\u0004\b?\u0010\u000eJ\r\u0010@\u001a\u00020\t¢\u0006\u0004\b@\u0010\u000bJ\r\u0010A\u001a\u00020\f¢\u0006\u0004\bA\u0010\u000eJ\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010\u000bJ\r\u0010C\u001a\u00020\f¢\u0006\u0004\bC\u0010\u000eJ\r\u0010D\u001a\u00020\t¢\u0006\u0004\bD\u0010\u000bJ\r\u0010E\u001a\u00020\f¢\u0006\u0004\bE\u0010\u000eJ\r\u0010F\u001a\u00020\t¢\u0006\u0004\bF\u0010\u000bJ\r\u0010G\u001a\u00020\f¢\u0006\u0004\bG\u0010\u000eJ'\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u0006\u0010&\u001a\u00020$H\u0007¢\u0006\u0004\bI\u0010(J(\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u0006\u0010&\u001a\u00020$H\u0087\n¢\u0006\u0004\bJ\u0010(J-\u00100\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0,H\u0007¢\u0006\u0004\bK\u0010/J.\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0,H\u0087\n¢\u0006\u0004\bL\u0010/J0\u00106\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020$H\u0087\u0002¢\u0006\u0004\bM\u00105J\u001f\u00109\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#H\u0007¢\u0006\u0004\bN\u00108J'\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u0006\u0010&\u001a\u00020$H\u0007¢\u0006\u0004\bP\u0010(J(\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u0006\u0010&\u001a\u00020$H\u0087\n¢\u0006\u0004\bQ\u0010(J-\u00100\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0,H\u0007¢\u0006\u0004\bR\u0010/J.\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020$0,H\u0087\n¢\u0006\u0004\bS\u0010/J0\u00106\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020$H\u0087\u0002¢\u0006\u0004\bT\u00105J\u001f\u00109\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#H\u0007¢\u0006\u0004\bU\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010VR$\u0010[\u001a\u0002022\u0006\u0010&\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010^\u001a\u0002022\u0006\u0010&\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010ZR$\u0010b\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010\u000e\"\u0004\b`\u0010aR$\u0010h\u001a\u00020c2\u0006\u0010&\u001a\u00020c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010k\u001a\u00020c2\u0006\u0010&\u001a\u00020c8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010e\"\u0004\bj\u0010gR$\u0010n\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010\u000e\"\u0004\bm\u0010aR$\u0010q\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010\u000e\"\u0004\bp\u0010aR$\u0010t\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010\u000e\"\u0004\bs\u0010aR$\u0010w\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010\u000e\"\u0004\bv\u0010aR$\u0010}\u001a\u00020x2\u0006\u0010&\u001a\u00020x8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u0018\u0010\u0080\u0001\u001a\u0004\u0018\u00010x*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR)\u0010\u0085\u0001\u001a\u00020$2\u0006\u0010&\u001a\u00020$8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u0088\u0001\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8F¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R'\u0010\u008b\u0001\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u0010\u000e\"\u0005\b\u008a\u0001\u0010aR+\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0007\u0010&\u001a\u00030\u008c\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008c\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R'\u0010\u0097\u0001\u001a\u0002022\u0006\u0010&\u001a\u0002028G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0095\u0001\u0010X\"\u0005\b\u0096\u0001\u0010ZR)\u0010\u009a\u0001\u001a\u00020$2\u0006\u0010&\u001a\u00020$8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0001\u0010\u0082\u0001\"\u0006\b\u0099\u0001\u0010\u0084\u0001R'\u0010\u009d\u0001\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009b\u0001\u0010\u000e\"\u0005\b\u009c\u0001\u0010aR.\u0010¡\u0001\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0087\u000e¢\u0006\u0015\u0012\u0005\b \u0001\u0010\u000b\u001a\u0005\b\u009e\u0001\u0010\u000e\"\u0005\b\u009f\u0001\u0010aR'\u0010¤\u0001\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b¢\u0001\u0010\u000e\"\u0005\b£\u0001\u0010aR \u0010¦\u0001\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#8F¢\u0006\b\u001a\u0006\b¥\u0001\u0010\u0087\u0001R \u0010¨\u0001\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#8F¢\u0006\b\u001a\u0006\b§\u0001\u0010\u0087\u0001¨\u0006\u00ad\u0001"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;", "", "clearLocation", "()V", "", "hasLocation", "()Z", "clearLength", "hasLength", "clearIncludeMetadata", "hasIncludeMetadata", "clearArtworkWidth", "hasArtworkWidth", "clearArtworkHeight", "hasArtworkHeight", "clearIncludeLyrics", "hasIncludeLyrics", "clearIncludeSections", "hasIncludeSections", "clearIncludeInfo", "hasIncludeInfo", "clearIncludeLanguageOptions", "hasIncludeLanguageOptions", "clearContext", "hasContext", "clearRequestID", "hasRequestID", "Ldh/a;", "", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$ContentItemIdentifiersProxy;", "value", "addContentItemIdentifiers", "(Ldh/a;Ljava/lang/String;)V", "add", "plusAssignContentItemIdentifiers", "plusAssign", "", "values", "addAllContentItemIdentifiers", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllContentItemIdentifiers", "", "index", "setContentItemIdentifiers", "(Ldh/a;ILjava/lang/String;)V", "set", "clearContentItemIdentifiers", "(Ldh/a;)V", "clear", "clearReturnContentItemAssetsInUserCompletion", "hasReturnContentItemAssetsInUserCompletion", "clearPlayerPath", "hasPlayerPath", "clearCachingPolicy", "hasCachingPolicy", "clearLabel", "hasLabel", "clearIsLegacyNowPlayingInfoRequest", "hasIsLegacyNowPlayingInfoRequest", "clearIncludeParticipants", "hasIncludeParticipants", "clearIncludeAvailableArtworkFormats", "hasIncludeAvailableArtworkFormats", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedArtworkFormatsProxy;", "addRequestedArtworkFormats", "plusAssignRequestedArtworkFormats", "addAllRequestedArtworkFormats", "plusAssignAllRequestedArtworkFormats", "setRequestedArtworkFormats", "clearRequestedArtworkFormats", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedRemoteArtworkFormatsProxy;", "addRequestedRemoteArtworkFormats", "plusAssignRequestedRemoteArtworkFormats", "addAllRequestedRemoteArtworkFormats", "plusAssignAllRequestedRemoteArtworkFormats", "setRequestedRemoteArtworkFormats", "clearRequestedRemoteArtworkFormats", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;", "getLocation", "()I", "setLocation", "(I)V", "location", "getLength", "setLength", "length", "getIncludeMetadata", "setIncludeMetadata", "(Z)V", "includeMetadata", "", "getArtworkWidth", "()D", "setArtworkWidth", "(D)V", "artworkWidth", "getArtworkHeight", "setArtworkHeight", "artworkHeight", "getIncludeLyrics", "setIncludeLyrics", "includeLyrics", "getIncludeSections", "setIncludeSections", "includeSections", "getIncludeInfo", "setIncludeInfo", "includeInfo", "getIncludeLanguageOptions", "setIncludeLanguageOptions", "includeLanguageOptions", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "getContext", "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "setContext", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V", "context", "getContextOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;", "contextOrNull", "getRequestID", "()Ljava/lang/String;", "setRequestID", "(Ljava/lang/String;)V", "requestID", "getContentItemIdentifiers", "()Ldh/a;", "contentItemIdentifiers", "getReturnContentItemAssetsInUserCompletion", "setReturnContentItemAssetsInUserCompletion", "returnContentItemAssetsInUserCompletion", "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "getPlayerPath", "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "setPlayerPath", "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V", "playerPath", "getPlayerPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;", "playerPathOrNull", "getCachingPolicy", "setCachingPolicy", "cachingPolicy", "getLabel", "setLabel", Constants.ScionAnalytics.PARAM_LABEL, "getIsLegacyNowPlayingInfoRequest", "setIsLegacyNowPlayingInfoRequest", "isLegacyNowPlayingInfoRequest", "getIncludeParticipants", "setIncludeParticipants", "getIncludeParticipants$annotations", "includeParticipants", "getIncludeAvailableArtworkFormats", "setIncludeAvailableArtworkFormats", "includeAvailableArtworkFormats", "getRequestedArtworkFormats", "requestedArtworkFormats", "getRequestedRemoteArtworkFormats", "requestedRemoteArtworkFormats", "Companion", "ContentItemIdentifiersProxy", "RequestedArtworkFormatsProxy", "RequestedRemoteArtworkFormatsProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final PlaybackQueueRequestProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(PlaybackQueueRequestProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$ContentItemIdentifiersProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class ContentItemIdentifiersProxy extends AbstractC18156b {
            private ContentItemIdentifiersProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedArtworkFormatsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class RequestedArtworkFormatsProxy extends AbstractC18156b {
            private RequestedArtworkFormatsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedRemoteArtworkFormatsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class RequestedRemoteArtworkFormatsProxy extends AbstractC18156b {
            private RequestedRemoteArtworkFormatsProxy() {
            }
        }

        public /* synthetic */ Dsl(PlaybackQueueRequestProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ PlaybackQueueRequestProtobuf _build() {
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobufBuild = this._builder.build();
            C19981l.m26524f(playbackQueueRequestProtobufBuild, "build(...)");
            return playbackQueueRequestProtobufBuild;
        }

        public final /* synthetic */ void addAllContentItemIdentifiers(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllContentItemIdentifiers(values);
        }

        public final /* synthetic */ void addAllRequestedArtworkFormats(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllRequestedArtworkFormats(values);
        }

        public final /* synthetic */ void addAllRequestedRemoteArtworkFormats(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllRequestedRemoteArtworkFormats(values);
        }

        public final /* synthetic */ void addContentItemIdentifiers(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addContentItemIdentifiers(value);
        }

        public final /* synthetic */ void addRequestedArtworkFormats(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addRequestedArtworkFormats(value);
        }

        public final /* synthetic */ void addRequestedRemoteArtworkFormats(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addRequestedRemoteArtworkFormats(value);
        }

        public final void clearArtworkHeight() {
            this._builder.clearArtworkHeight();
        }

        public final void clearArtworkWidth() {
            this._builder.clearArtworkWidth();
        }

        public final void clearCachingPolicy() {
            this._builder.clearCachingPolicy();
        }

        public final /* synthetic */ void clearContentItemIdentifiers(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearContentItemIdentifiers();
        }

        public final void clearContext() {
            this._builder.clearContext();
        }

        public final void clearIncludeAvailableArtworkFormats() {
            this._builder.clearIncludeAvailableArtworkFormats();
        }

        public final void clearIncludeInfo() {
            this._builder.clearIncludeInfo();
        }

        public final void clearIncludeLanguageOptions() {
            this._builder.clearIncludeLanguageOptions();
        }

        public final void clearIncludeLyrics() {
            this._builder.clearIncludeLyrics();
        }

        public final void clearIncludeMetadata() {
            this._builder.clearIncludeMetadata();
        }

        public final void clearIncludeParticipants() {
            this._builder.clearIncludeParticipants();
        }

        public final void clearIncludeSections() {
            this._builder.clearIncludeSections();
        }

        public final void clearIsLegacyNowPlayingInfoRequest() {
            this._builder.clearIsLegacyNowPlayingInfoRequest();
        }

        public final void clearLabel() {
            this._builder.clearLabel();
        }

        public final void clearLength() {
            this._builder.clearLength();
        }

        public final void clearLocation() {
            this._builder.clearLocation();
        }

        public final void clearPlayerPath() {
            this._builder.clearPlayerPath();
        }

        public final void clearRequestID() {
            this._builder.clearRequestID();
        }

        public final /* synthetic */ void clearRequestedArtworkFormats(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearRequestedArtworkFormats();
        }

        public final /* synthetic */ void clearRequestedRemoteArtworkFormats(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearRequestedRemoteArtworkFormats();
        }

        public final void clearReturnContentItemAssetsInUserCompletion() {
            this._builder.clearReturnContentItemAssetsInUserCompletion();
        }

        public final double getArtworkHeight() {
            return this._builder.getArtworkHeight();
        }

        public final double getArtworkWidth() {
            return this._builder.getArtworkWidth();
        }

        public final int getCachingPolicy() {
            return this._builder.getCachingPolicy();
        }

        public final /* synthetic */ C18155a getContentItemIdentifiers() {
            InterfaceC18020w0 contentItemIdentifiersList = this._builder.getContentItemIdentifiersList();
            C19981l.m26524f(contentItemIdentifiersList, "getContentItemIdentifiersList(...)");
            return new C18155a(contentItemIdentifiersList);
        }

        public final PlaybackQueueContextProtobuf getContext() {
            PlaybackQueueContextProtobuf context = this._builder.getContext();
            C19981l.m26524f(context, "getContext(...)");
            return context;
        }

        public final PlaybackQueueContextProtobuf getContextOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return PlaybackQueueRequestProtobufKtKt.getContextOrNull(dsl._builder);
        }

        public final boolean getIncludeAvailableArtworkFormats() {
            return this._builder.getIncludeAvailableArtworkFormats();
        }

        public final boolean getIncludeInfo() {
            return this._builder.getIncludeInfo();
        }

        public final boolean getIncludeLanguageOptions() {
            return this._builder.getIncludeLanguageOptions();
        }

        public final boolean getIncludeLyrics() {
            return this._builder.getIncludeLyrics();
        }

        public final boolean getIncludeMetadata() {
            return this._builder.getIncludeMetadata();
        }

        public final boolean getIncludeParticipants() {
            return this._builder.getIncludeParticipants();
        }

        public final boolean getIncludeSections() {
            return this._builder.getIncludeSections();
        }

        public final boolean getIsLegacyNowPlayingInfoRequest() {
            return this._builder.getIsLegacyNowPlayingInfoRequest();
        }

        public final String getLabel() {
            String label = this._builder.getLabel();
            C19981l.m26524f(label, "getLabel(...)");
            return label;
        }

        public final int getLength() {
            return this._builder.getLength();
        }

        public final int getLocation() {
            return this._builder.getLocation();
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPath() {
            NowPlayingPlayerPathProtobuf playerPath = this._builder.getPlayerPath();
            C19981l.m26524f(playerPath, "getPlayerPath(...)");
            return playerPath;
        }

        public final NowPlayingPlayerPathProtobuf getPlayerPathOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return PlaybackQueueRequestProtobufKtKt.getPlayerPathOrNull(dsl._builder);
        }

        public final String getRequestID() {
            String requestID = this._builder.getRequestID();
            C19981l.m26524f(requestID, "getRequestID(...)");
            return requestID;
        }

        public final /* synthetic */ C18155a getRequestedArtworkFormats() {
            InterfaceC18020w0 requestedArtworkFormatsList = this._builder.getRequestedArtworkFormatsList();
            C19981l.m26524f(requestedArtworkFormatsList, "getRequestedArtworkFormatsList(...)");
            return new C18155a(requestedArtworkFormatsList);
        }

        public final /* synthetic */ C18155a getRequestedRemoteArtworkFormats() {
            InterfaceC18020w0 requestedRemoteArtworkFormatsList = this._builder.getRequestedRemoteArtworkFormatsList();
            C19981l.m26524f(requestedRemoteArtworkFormatsList, "getRequestedRemoteArtworkFormatsList(...)");
            return new C18155a(requestedRemoteArtworkFormatsList);
        }

        public final boolean getReturnContentItemAssetsInUserCompletion() {
            return this._builder.getReturnContentItemAssetsInUserCompletion();
        }

        public final boolean hasArtworkHeight() {
            return this._builder.hasArtworkHeight();
        }

        public final boolean hasArtworkWidth() {
            return this._builder.hasArtworkWidth();
        }

        public final boolean hasCachingPolicy() {
            return this._builder.hasCachingPolicy();
        }

        public final boolean hasContext() {
            return this._builder.hasContext();
        }

        public final boolean hasIncludeAvailableArtworkFormats() {
            return this._builder.hasIncludeAvailableArtworkFormats();
        }

        public final boolean hasIncludeInfo() {
            return this._builder.hasIncludeInfo();
        }

        public final boolean hasIncludeLanguageOptions() {
            return this._builder.hasIncludeLanguageOptions();
        }

        public final boolean hasIncludeLyrics() {
            return this._builder.hasIncludeLyrics();
        }

        public final boolean hasIncludeMetadata() {
            return this._builder.hasIncludeMetadata();
        }

        public final boolean hasIncludeParticipants() {
            return this._builder.hasIncludeParticipants();
        }

        public final boolean hasIncludeSections() {
            return this._builder.hasIncludeSections();
        }

        public final boolean hasIsLegacyNowPlayingInfoRequest() {
            return this._builder.hasIsLegacyNowPlayingInfoRequest();
        }

        public final boolean hasLabel() {
            return this._builder.hasLabel();
        }

        public final boolean hasLength() {
            return this._builder.hasLength();
        }

        public final boolean hasLocation() {
            return this._builder.hasLocation();
        }

        public final boolean hasPlayerPath() {
            return this._builder.hasPlayerPath();
        }

        public final boolean hasRequestID() {
            return this._builder.hasRequestID();
        }

        public final boolean hasReturnContentItemAssetsInUserCompletion() {
            return this._builder.hasReturnContentItemAssetsInUserCompletion();
        }

        public final /* synthetic */ void plusAssignAllContentItemIdentifiers(C18155a<String, ContentItemIdentifiersProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllContentItemIdentifiers(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllRequestedArtworkFormats(C18155a<String, RequestedArtworkFormatsProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllRequestedArtworkFormats(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllRequestedRemoteArtworkFormats(C18155a<String, RequestedRemoteArtworkFormatsProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllRequestedRemoteArtworkFormats(c18155a, values);
        }

        public final /* synthetic */ void plusAssignContentItemIdentifiers(C18155a<String, ContentItemIdentifiersProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addContentItemIdentifiers(c18155a, value);
        }

        public final /* synthetic */ void plusAssignRequestedArtworkFormats(C18155a<String, RequestedArtworkFormatsProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addRequestedArtworkFormats(c18155a, value);
        }

        public final /* synthetic */ void plusAssignRequestedRemoteArtworkFormats(C18155a<String, RequestedRemoteArtworkFormatsProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addRequestedRemoteArtworkFormats(c18155a, value);
        }

        public final void setArtworkHeight(double d10) {
            this._builder.setArtworkHeight(d10);
        }

        public final void setArtworkWidth(double d10) {
            this._builder.setArtworkWidth(d10);
        }

        public final void setCachingPolicy(int i10) {
            this._builder.setCachingPolicy(i10);
        }

        public final /* synthetic */ void setContentItemIdentifiers(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setContentItemIdentifiers(i10, value);
        }

        public final void setContext(PlaybackQueueContextProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setContext(value);
        }

        public final void setIncludeAvailableArtworkFormats(boolean z10) {
            this._builder.setIncludeAvailableArtworkFormats(z10);
        }

        public final void setIncludeInfo(boolean z10) {
            this._builder.setIncludeInfo(z10);
        }

        public final void setIncludeLanguageOptions(boolean z10) {
            this._builder.setIncludeLanguageOptions(z10);
        }

        public final void setIncludeLyrics(boolean z10) {
            this._builder.setIncludeLyrics(z10);
        }

        public final void setIncludeMetadata(boolean z10) {
            this._builder.setIncludeMetadata(z10);
        }

        public final void setIncludeParticipants(boolean z10) {
            this._builder.setIncludeParticipants(z10);
        }

        public final void setIncludeSections(boolean z10) {
            this._builder.setIncludeSections(z10);
        }

        public final void setIsLegacyNowPlayingInfoRequest(boolean z10) {
            this._builder.setIsLegacyNowPlayingInfoRequest(z10);
        }

        public final void setLabel(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLabel(value);
        }

        public final void setLength(int i10) {
            this._builder.setLength(i10);
        }

        public final void setLocation(int i10) {
            this._builder.setLocation(i10);
        }

        public final void setPlayerPath(NowPlayingPlayerPathProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlayerPath(value);
        }

        public final void setRequestID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setRequestID(value);
        }

        public final /* synthetic */ void setRequestedArtworkFormats(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setRequestedArtworkFormats(i10, value);
        }

        public final /* synthetic */ void setRequestedRemoteArtworkFormats(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setRequestedRemoteArtworkFormats(i10, value);
        }

        public final void setReturnContentItemAssetsInUserCompletion(boolean z10) {
            this._builder.setReturnContentItemAssetsInUserCompletion(z10);
        }

        private Dsl(PlaybackQueueRequestProtobuf.Builder builder) {
            this._builder = builder;
        }

        @InterfaceC8527d
        public static /* synthetic */ void getIncludeParticipants$annotations() {
        }
    }

    private PlaybackQueueRequestProtobufKt() {
    }
}
