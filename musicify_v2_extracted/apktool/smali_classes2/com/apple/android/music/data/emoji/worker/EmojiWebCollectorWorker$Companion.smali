.class public final Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\"\u0004\u0008\u0008\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;",
        "",
        "<init>",
        "()V",
        "TAG",
        "",
        "getTAG",
        "()Ljava/lang/String;",
        "setTAG",
        "(Ljava/lang/String;)V",
        "REPEAT_DOWNLOAD_DAYS",
        "",
        "getREPEAT_DOWNLOAD_DAYS",
        "()J",
        "setREPEAT_DOWNLOAD_DAYS",
        "(J)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getREPEAT_DOWNLOAD_DAYS()J
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->access$getREPEAT_DOWNLOAD_DAYS$cp()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getTAG()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final setREPEAT_DOWNLOAD_DAYS(J)V
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->access$setREPEAT_DOWNLOAD_DAYS$cp(J)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final setTAG(Ljava/lang/String;)V
    .locals 0

    .line 1
    const-string p0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->access$setTAG$cp(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
