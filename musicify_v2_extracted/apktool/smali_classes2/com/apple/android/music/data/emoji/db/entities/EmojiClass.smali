.class public final Lcom/apple/android/music/data/emoji/db/entities/EmojiClass;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/emoji/db/entities/EmojiClass$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiClass;",
        "",
        "<init>",
        "()V",
        "Companion",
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

.field public static final COLUMN_EMOJI_CODE_POINT:Ljava/lang/String; = "code_point"

.field public static final COLUMN_EMOJI_GROUP_ID:Ljava/lang/String; = "emoji_group_id"

.field public static final COLUMN_EMOJI_HAS_VARIATION:Ljava/lang/String; = "has_variation"

.field public static final COLUMN_EMOJI_NAME:Ljava/lang/String; = "name"

.field public static final COLUMN_EMOJI_STATUS:Ljava/lang/String; = "status"

.field public static final COLUMN_EMOJI_SUBGROUP_ID:Ljava/lang/String; = "emoji_subgroup_id"

.field public static final COLUMN_ID:Ljava/lang/String; = "id"

.field public static final COLUMN_VARIATION_OF:Ljava/lang/String; = "variation_of_emoji_id"

.field public static final Companion:Lcom/apple/android/music/data/emoji/db/entities/EmojiClass$Companion;

.field public static final FTS_TABLE_NAME:Ljava/lang/String; = "emoji_fts"

.field public static final TABLE_NAME:Ljava/lang/String; = "emoji"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiClass$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/entities/EmojiClass$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiClass;->Companion:Lcom/apple/android/music/data/emoji/db/entities/EmojiClass$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
