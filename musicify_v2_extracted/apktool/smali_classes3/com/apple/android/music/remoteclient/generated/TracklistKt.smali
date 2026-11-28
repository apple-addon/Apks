.class public final Lcom/apple/android/music/remoteclient/generated/TracklistKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;,
        Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u000c\rB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\u000b\u001a\u00020\u00082\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/remoteclient/generated/TracklistKt;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function1;",
        "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;",
        "",
        "block",
        "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;",
        "-initializeindexPath",
        "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;",
        "indexPath",
        "Dsl",
        "IndexPathKt",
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
.field public static final INSTANCE:Lcom/apple/android/music/remoteclient/generated/TracklistKt;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/TracklistKt;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/remoteclient/generated/TracklistKt;->INSTANCE:Lcom/apple/android/music/remoteclient/generated/TracklistKt;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final -initializeindexPath(Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;"
        }
    .end annotation

    .line 1
    const-string p0, "block"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl$Companion;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "newBuilder(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath$Builder;)Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
