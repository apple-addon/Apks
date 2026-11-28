.class public final Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;",
        "",
        "<init>",
        "()V",
        "mapWebResultToDB",
        "",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
        "emojiWebResult",
        "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;",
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


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;->INSTANCE:Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;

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
.method public final mapWebResultToDB(Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "emojiWebResult"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
