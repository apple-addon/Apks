.class public final Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;",
        "",
        "<init>",
        "()V",
        "TABLE_NAME",
        "",
        "COLUMN_EMOJI_CODE_POINT",
        "COLUMN_EMOJI_FIRST_TIME_USED",
        "COLUMN_EMOJI_LAST_TIME_USED",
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
.field public static final $stable:I = 0x0

.field public static final COLUMN_EMOJI_CODE_POINT:Ljava/lang/String; = "emoji_code_point"

.field public static final COLUMN_EMOJI_FIRST_TIME_USED:Ljava/lang/String; = "first_time_used_in_millis"

.field public static final COLUMN_EMOJI_LAST_TIME_USED:Ljava/lang/String; = "last_time_used_in_millis"

.field public static final INSTANCE:Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;

.field public static final TABLE_NAME:Ljava/lang/String; = "emoji_recently_used"


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;->INSTANCE:Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;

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
