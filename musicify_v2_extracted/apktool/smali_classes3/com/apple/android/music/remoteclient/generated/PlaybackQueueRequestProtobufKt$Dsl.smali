.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dsl"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;,
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$ContentItemIdentifiersProxy;,
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedArtworkFormatsProxy;,
        Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedRemoteArtworkFormatsProxy;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u001c\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u0006\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008!\u0008\u0007\u0018\u0000 \u00a9\u00012\u00020\u0001:\u0008\u00a9\u0001\u00aa\u0001\u00ab\u0001\u00ac\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\r\u0010\u0015\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u000eJ\r\u0010\u0017\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0017\u0010\u000bJ\r\u0010\u0018\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0018\u0010\u000eJ\r\u0010\u0019\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0019\u0010\u000bJ\r\u0010\u001a\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001a\u0010\u000eJ\r\u0010\u001b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001b\u0010\u000bJ\r\u0010\u001c\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001c\u0010\u000eJ\r\u0010\u001d\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001d\u0010\u000bJ\r\u0010\u001e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001e\u0010\u000eJ\r\u0010\u001f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\u000c\u00a2\u0006\u0004\u0008 \u0010\u000eJ\r\u0010!\u001a\u00020\t\u00a2\u0006\u0004\u0008!\u0010\u000bJ\r\u0010\"\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\"\u0010\u000eJ\'\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u0010&\u001a\u00020$H\u0007\u00a2\u0006\u0004\u0008\'\u0010(J(\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u0010&\u001a\u00020$H\u0087\n\u00a2\u0006\u0004\u0008*\u0010(J-\u00100\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020$0,H\u0007\u00a2\u0006\u0004\u0008.\u0010/J.\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020$0,H\u0087\n\u00a2\u0006\u0004\u00081\u0010/J0\u00106\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#2\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020$H\u0087\u0002\u00a2\u0006\u0004\u00084\u00105J\u001f\u00109\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#H\u0007\u00a2\u0006\u0004\u00087\u00108J\r\u0010:\u001a\u00020\t\u00a2\u0006\u0004\u0008:\u0010\u000bJ\r\u0010;\u001a\u00020\u000c\u00a2\u0006\u0004\u0008;\u0010\u000eJ\r\u0010<\u001a\u00020\t\u00a2\u0006\u0004\u0008<\u0010\u000bJ\r\u0010=\u001a\u00020\u000c\u00a2\u0006\u0004\u0008=\u0010\u000eJ\r\u0010>\u001a\u00020\t\u00a2\u0006\u0004\u0008>\u0010\u000bJ\r\u0010?\u001a\u00020\u000c\u00a2\u0006\u0004\u0008?\u0010\u000eJ\r\u0010@\u001a\u00020\t\u00a2\u0006\u0004\u0008@\u0010\u000bJ\r\u0010A\u001a\u00020\u000c\u00a2\u0006\u0004\u0008A\u0010\u000eJ\r\u0010B\u001a\u00020\t\u00a2\u0006\u0004\u0008B\u0010\u000bJ\r\u0010C\u001a\u00020\u000c\u00a2\u0006\u0004\u0008C\u0010\u000eJ\r\u0010D\u001a\u00020\t\u00a2\u0006\u0004\u0008D\u0010\u000bJ\r\u0010E\u001a\u00020\u000c\u00a2\u0006\u0004\u0008E\u0010\u000eJ\r\u0010F\u001a\u00020\t\u00a2\u0006\u0004\u0008F\u0010\u000bJ\r\u0010G\u001a\u00020\u000c\u00a2\u0006\u0004\u0008G\u0010\u000eJ\'\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u0006\u0010&\u001a\u00020$H\u0007\u00a2\u0006\u0004\u0008I\u0010(J(\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u0006\u0010&\u001a\u00020$H\u0087\n\u00a2\u0006\u0004\u0008J\u0010(J-\u00100\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020$0,H\u0007\u00a2\u0006\u0004\u0008K\u0010/J.\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020$0,H\u0087\n\u00a2\u0006\u0004\u0008L\u0010/J0\u00106\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#2\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020$H\u0087\u0002\u00a2\u0006\u0004\u0008M\u00105J\u001f\u00109\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#H\u0007\u00a2\u0006\u0004\u0008N\u00108J\'\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u0006\u0010&\u001a\u00020$H\u0007\u00a2\u0006\u0004\u0008P\u0010(J(\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u0006\u0010&\u001a\u00020$H\u0087\n\u00a2\u0006\u0004\u0008Q\u0010(J-\u00100\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020$0,H\u0007\u00a2\u0006\u0004\u0008R\u0010/J.\u0010+\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020$0,H\u0087\n\u00a2\u0006\u0004\u0008S\u0010/J0\u00106\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#2\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020$H\u0087\u0002\u00a2\u0006\u0004\u0008T\u00105J\u001f\u00109\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#H\u0007\u00a2\u0006\u0004\u0008U\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010VR$\u0010[\u001a\u0002022\u0006\u0010&\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR$\u0010^\u001a\u0002022\u0006\u0010&\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\\\u0010X\"\u0004\u0008]\u0010ZR$\u0010b\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008_\u0010\u000e\"\u0004\u0008`\u0010aR$\u0010h\u001a\u00020c2\u0006\u0010&\u001a\u00020c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008d\u0010e\"\u0004\u0008f\u0010gR$\u0010k\u001a\u00020c2\u0006\u0010&\u001a\u00020c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008i\u0010e\"\u0004\u0008j\u0010gR$\u0010n\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008l\u0010\u000e\"\u0004\u0008m\u0010aR$\u0010q\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008o\u0010\u000e\"\u0004\u0008p\u0010aR$\u0010t\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008r\u0010\u000e\"\u0004\u0008s\u0010aR$\u0010w\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008u\u0010\u000e\"\u0004\u0008v\u0010aR$\u0010}\u001a\u00020x2\u0006\u0010&\u001a\u00020x8G@GX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008y\u0010z\"\u0004\u0008{\u0010|R\u0018\u0010\u0080\u0001\u001a\u0004\u0018\u00010x*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008~\u0010\u007fR)\u0010\u0085\u0001\u001a\u00020$2\u0006\u0010&\u001a\u00020$8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0081\u0001\u0010\u0082\u0001\"\u0006\u0008\u0083\u0001\u0010\u0084\u0001R \u0010\u0088\u0001\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8F\u00a2\u0006\u0008\u001a\u0006\u0008\u0086\u0001\u0010\u0087\u0001R\'\u0010\u008b\u0001\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0089\u0001\u0010\u000e\"\u0005\u0008\u008a\u0001\u0010aR+\u0010\u0091\u0001\u001a\u00030\u008c\u00012\u0007\u0010&\u001a\u00030\u008c\u00018G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u008d\u0001\u0010\u008e\u0001\"\u0006\u0008\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u008c\u0001*\u00020\u00008F\u00a2\u0006\u0008\u001a\u0006\u0008\u0092\u0001\u0010\u0093\u0001R\'\u0010\u0097\u0001\u001a\u0002022\u0006\u0010&\u001a\u0002028G@GX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0095\u0001\u0010X\"\u0005\u0008\u0096\u0001\u0010ZR)\u0010\u009a\u0001\u001a\u00020$2\u0006\u0010&\u001a\u00020$8G@GX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0098\u0001\u0010\u0082\u0001\"\u0006\u0008\u0099\u0001\u0010\u0084\u0001R\'\u0010\u009d\u0001\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009b\u0001\u0010\u000e\"\u0005\u0008\u009c\u0001\u0010aR.\u0010\u00a1\u0001\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0087\u000e\u00a2\u0006\u0015\u0012\u0005\u0008\u00a0\u0001\u0010\u000b\u001a\u0005\u0008\u009e\u0001\u0010\u000e\"\u0005\u0008\u009f\u0001\u0010aR\'\u0010\u00a4\u0001\u001a\u00020\u000c2\u0006\u0010&\u001a\u00020\u000c8G@GX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00a2\u0001\u0010\u000e\"\u0005\u0008\u00a3\u0001\u0010aR \u0010\u00a6\u0001\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020H0#8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00a5\u0001\u0010\u0087\u0001R \u0010\u00a8\u0001\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020O0#8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00a7\u0001\u0010\u0087\u0001\u00a8\u0006\u00ad\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;",
        "_builder",
        "<init>",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)V",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;",
        "_build",
        "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;",
        "",
        "clearLocation",
        "()V",
        "",
        "hasLocation",
        "()Z",
        "clearLength",
        "hasLength",
        "clearIncludeMetadata",
        "hasIncludeMetadata",
        "clearArtworkWidth",
        "hasArtworkWidth",
        "clearArtworkHeight",
        "hasArtworkHeight",
        "clearIncludeLyrics",
        "hasIncludeLyrics",
        "clearIncludeSections",
        "hasIncludeSections",
        "clearIncludeInfo",
        "hasIncludeInfo",
        "clearIncludeLanguageOptions",
        "hasIncludeLanguageOptions",
        "clearContext",
        "hasContext",
        "clearRequestID",
        "hasRequestID",
        "Ldh/a;",
        "",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$ContentItemIdentifiersProxy;",
        "value",
        "addContentItemIdentifiers",
        "(Ldh/a;Ljava/lang/String;)V",
        "add",
        "plusAssignContentItemIdentifiers",
        "plusAssign",
        "",
        "values",
        "addAllContentItemIdentifiers",
        "(Ldh/a;Ljava/lang/Iterable;)V",
        "addAll",
        "plusAssignAllContentItemIdentifiers",
        "",
        "index",
        "setContentItemIdentifiers",
        "(Ldh/a;ILjava/lang/String;)V",
        "set",
        "clearContentItemIdentifiers",
        "(Ldh/a;)V",
        "clear",
        "clearReturnContentItemAssetsInUserCompletion",
        "hasReturnContentItemAssetsInUserCompletion",
        "clearPlayerPath",
        "hasPlayerPath",
        "clearCachingPolicy",
        "hasCachingPolicy",
        "clearLabel",
        "hasLabel",
        "clearIsLegacyNowPlayingInfoRequest",
        "hasIsLegacyNowPlayingInfoRequest",
        "clearIncludeParticipants",
        "hasIncludeParticipants",
        "clearIncludeAvailableArtworkFormats",
        "hasIncludeAvailableArtworkFormats",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedArtworkFormatsProxy;",
        "addRequestedArtworkFormats",
        "plusAssignRequestedArtworkFormats",
        "addAllRequestedArtworkFormats",
        "plusAssignAllRequestedArtworkFormats",
        "setRequestedArtworkFormats",
        "clearRequestedArtworkFormats",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedRemoteArtworkFormatsProxy;",
        "addRequestedRemoteArtworkFormats",
        "plusAssignRequestedRemoteArtworkFormats",
        "addAllRequestedRemoteArtworkFormats",
        "plusAssignAllRequestedRemoteArtworkFormats",
        "setRequestedRemoteArtworkFormats",
        "clearRequestedRemoteArtworkFormats",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;",
        "getLocation",
        "()I",
        "setLocation",
        "(I)V",
        "location",
        "getLength",
        "setLength",
        "length",
        "getIncludeMetadata",
        "setIncludeMetadata",
        "(Z)V",
        "includeMetadata",
        "",
        "getArtworkWidth",
        "()D",
        "setArtworkWidth",
        "(D)V",
        "artworkWidth",
        "getArtworkHeight",
        "setArtworkHeight",
        "artworkHeight",
        "getIncludeLyrics",
        "setIncludeLyrics",
        "includeLyrics",
        "getIncludeSections",
        "setIncludeSections",
        "includeSections",
        "getIncludeInfo",
        "setIncludeInfo",
        "includeInfo",
        "getIncludeLanguageOptions",
        "setIncludeLanguageOptions",
        "includeLanguageOptions",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
        "getContext",
        "()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
        "setContext",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V",
        "context",
        "getContextOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
        "contextOrNull",
        "getRequestID",
        "()Ljava/lang/String;",
        "setRequestID",
        "(Ljava/lang/String;)V",
        "requestID",
        "getContentItemIdentifiers",
        "()Ldh/a;",
        "contentItemIdentifiers",
        "getReturnContentItemAssetsInUserCompletion",
        "setReturnContentItemAssetsInUserCompletion",
        "returnContentItemAssetsInUserCompletion",
        "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "getPlayerPath",
        "()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "setPlayerPath",
        "(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V",
        "playerPath",
        "getPlayerPathOrNull",
        "(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
        "playerPathOrNull",
        "getCachingPolicy",
        "setCachingPolicy",
        "cachingPolicy",
        "getLabel",
        "setLabel",
        "label",
        "getIsLegacyNowPlayingInfoRequest",
        "setIsLegacyNowPlayingInfoRequest",
        "isLegacyNowPlayingInfoRequest",
        "getIncludeParticipants",
        "setIncludeParticipants",
        "getIncludeParticipants$annotations",
        "includeParticipants",
        "getIncludeAvailableArtworkFormats",
        "setIncludeAvailableArtworkFormats",
        "includeAvailableArtworkFormats",
        "getRequestedArtworkFormats",
        "requestedArtworkFormats",
        "getRequestedRemoteArtworkFormats",
        "requestedRemoteArtworkFormats",
        "Companion",
        "ContentItemIdentifiersProxy",
        "RequestedArtworkFormatsProxy",
        "RequestedRemoteArtworkFormatsProxy",
        "SV_RemoteClient_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;


# instance fields
.field private final _builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;-><init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;)V

    return-void
.end method

.method public static synthetic getIncludeParticipants$annotations()V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    return-void
.end method


# virtual methods
.method public final synthetic _build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "build(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic addAllContentItemIdentifiers(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addAllContentItemIdentifiers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllRequestedArtworkFormats(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addAllRequestedArtworkFormats(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addAllRequestedRemoteArtworkFormats(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "values"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addAllRequestedRemoteArtworkFormats(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addContentItemIdentifiers(Ldh/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addContentItemIdentifiers(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addRequestedArtworkFormats(Ldh/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addRequestedArtworkFormats(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic addRequestedRemoteArtworkFormats(Ldh/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->addRequestedRemoteArtworkFormats(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final clearArtworkHeight()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearArtworkHeight()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearArtworkWidth()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearArtworkWidth()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearCachingPolicy()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearCachingPolicy()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearContentItemIdentifiers(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearContentItemIdentifiers()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearContext()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIncludeAvailableArtworkFormats()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIncludeAvailableArtworkFormats()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIncludeInfo()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIncludeInfo()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIncludeLanguageOptions()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIncludeLanguageOptions()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIncludeLyrics()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIncludeLyrics()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIncludeMetadata()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIncludeMetadata()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIncludeParticipants()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIncludeParticipants()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIncludeSections()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIncludeSections()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearIsLegacyNowPlayingInfoRequest()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearIsLegacyNowPlayingInfoRequest()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLabel()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearLabel()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLength()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearLength()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearLocation()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearLocation()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearPlayerPath()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearPlayerPath()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clearRequestID()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearRequestID()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic clearRequestedArtworkFormats(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearRequestedArtworkFormats()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic clearRequestedRemoteArtworkFormats(Ldh/a;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearRequestedRemoteArtworkFormats()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final clearReturnContentItemAssetsInUserCompletion()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->clearReturnContentItemAssetsInUserCompletion()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getArtworkHeight()D
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getArtworkHeight()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getArtworkWidth()D
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getArtworkWidth()D

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getCachingPolicy()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getCachingPolicy()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic getContentItemIdentifiers()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContentItemIdentifiersList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getContentItemIdentifiersList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getContext(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getContextOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKtKt;->getContextOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getIncludeAvailableArtworkFormats()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIncludeAvailableArtworkFormats()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIncludeInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIncludeInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIncludeLanguageOptions()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIncludeLanguageOptions()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIncludeLyrics()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIncludeLyrics()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIncludeMetadata()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIncludeMetadata()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIncludeParticipants()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIncludeParticipants()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIncludeSections()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIncludeSections()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsLegacyNowPlayingInfoRequest()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getIsLegacyNowPlayingInfoRequest()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLabel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getLabel()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getLabel(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getLength()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getLength()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLocation()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getLocation()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getPlayerPath(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final getPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 0

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-static {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKtKt;->getPlayerPathOrNull(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final getRequestID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getRequestID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getRequestID(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final synthetic getRequestedArtworkFormats()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getRequestedArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getRequestedArtworkFormatsList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final synthetic getRequestedRemoteArtworkFormats()Ldh/a;
    .locals 2

    .line 1
    new-instance v0, Ldh/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getRequestedRemoteArtworkFormatsList()Lcom/google/protobuf/w0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getRequestedRemoteArtworkFormatsList(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Ldh/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getReturnContentItemAssetsInUserCompletion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->getReturnContentItemAssetsInUserCompletion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasArtworkHeight()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasArtworkHeight()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasArtworkWidth()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasArtworkWidth()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasCachingPolicy()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasCachingPolicy()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasContext()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasContext()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIncludeAvailableArtworkFormats()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIncludeAvailableArtworkFormats()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIncludeInfo()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIncludeInfo()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIncludeLanguageOptions()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIncludeLanguageOptions()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIncludeLyrics()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIncludeLyrics()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIncludeMetadata()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIncludeMetadata()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIncludeParticipants()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIncludeParticipants()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIncludeSections()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIncludeSections()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasIsLegacyNowPlayingInfoRequest()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasIsLegacyNowPlayingInfoRequest()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLabel()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasLabel()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLength()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasLength()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasLocation()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasLocation()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasPlayerPath()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasPlayerPath()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasRequestID()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasRequestID()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final hasReturnContentItemAssetsInUserCompletion()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->hasReturnContentItemAssetsInUserCompletion()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final synthetic plusAssignAllContentItemIdentifiers(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$ContentItemIdentifiersProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->addAllContentItemIdentifiers(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllRequestedArtworkFormats(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedArtworkFormatsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->addAllRequestedArtworkFormats(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignAllRequestedRemoteArtworkFormats(Ldh/a;Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedRemoteArtworkFormatsProxy;",
            ">;",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->addAllRequestedRemoteArtworkFormats(Ldh/a;Ljava/lang/Iterable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignContentItemIdentifiers(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$ContentItemIdentifiersProxy;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->addContentItemIdentifiers(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignRequestedArtworkFormats(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedArtworkFormatsProxy;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->addRequestedArtworkFormats(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final synthetic plusAssignRequestedRemoteArtworkFormats(Ldh/a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldh/a<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl$RequestedRemoteArtworkFormatsProxy;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "value"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->addRequestedRemoteArtworkFormats(Ldh/a;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setArtworkHeight(D)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setArtworkHeight(D)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setArtworkWidth(D)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setArtworkWidth(D)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setCachingPolicy(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setCachingPolicy(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic setContentItemIdentifiers(Ldh/a;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setContentItemIdentifiers(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setIncludeAvailableArtworkFormats(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeAvailableArtworkFormats(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIncludeInfo(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeInfo(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIncludeLanguageOptions(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeLanguageOptions(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIncludeLyrics(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeLyrics(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIncludeMetadata(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeMetadata(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIncludeParticipants(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeParticipants(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIncludeSections(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIncludeSections(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setIsLegacyNowPlayingInfoRequest(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setIsLegacyNowPlayingInfoRequest(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setLabel(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setLabel(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setLength(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setLength(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setLocation(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setLocation(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setRequestID(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setRequestID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final synthetic setRequestedArtworkFormats(Ldh/a;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setRequestedArtworkFormats(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final synthetic setRequestedRemoteArtworkFormats(Ldh/a;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "value"

    .line 7
    .line 8
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 12
    .line 13
    invoke-virtual {p0, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setRequestedRemoteArtworkFormats(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setReturnContentItemAssetsInUserCompletion(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobufKt$Dsl;->_builder:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;->setReturnContentItemAssetsInUserCompletion(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueRequestProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    return-void
.end method
