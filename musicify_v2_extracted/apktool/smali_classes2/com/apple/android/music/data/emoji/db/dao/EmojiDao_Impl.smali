.class public final Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0096@\u00a2\u0006\u0004\u0008\r\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ$\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0013\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00080\u0015\"\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000cH\u0096@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0096@\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\u001e\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000f2\u0006\u0010\u001b\u001a\u00020\u000cH\u0096@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ$\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000f2\u000c\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u000fH\u0096@\u00a2\u0006\u0004\u0008 \u0010\u0012J\u0010\u0010!\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0004\u0008!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0004\u0008\"\u0010\u0019J\u001e\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000f2\u0006\u0010$\u001a\u00020#H\u0096@\u00a2\u0006\u0004\u0008%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\'R\u001a\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u00080(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u001a\u0010,\u001a\u0008\u0012\u0004\u0012\u00020\u00080+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u001a\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00080+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010-\u00a8\u00060"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;",
        "Landroidx/room/w;",
        "__db",
        "<init>",
        "(Landroidx/room/w;)V",
        "Lo5/c;",
        "statement",
        "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
        "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji",
        "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
        "emoji",
        "",
        "insert",
        "(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "emojiList",
        "",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "emojiGroup",
        "delete",
        "",
        "update",
        "([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "size",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getAllEmojis",
        "emojiId",
        "getVariationsOfEmoji",
        "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "codePoints",
        "getEmojiByCodePoints",
        "deleteAllRecord",
        "resetAutoIncrementNumber",
        "Lp5/a;",
        "completeQuery",
        "getEmojis",
        "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/room/w;",
        "Landroidx/room/f;",
        "__insertAdapterOfEmoji",
        "Landroidx/room/f;",
        "Landroidx/room/e;",
        "__deleteAdapterOfEmoji",
        "Landroidx/room/e;",
        "__updateAdapterOfEmoji",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;


# instance fields
.field private final __db:Landroidx/room/w;

.field private final __deleteAdapterOfEmoji:Landroidx/room/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/e<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;"
        }
    .end annotation
.end field

.field private final __insertAdapterOfEmoji:Landroidx/room/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/f<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;"
        }
    .end annotation
.end field

.field private final __updateAdapterOfEmoji:Landroidx/room/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/e<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->$stable:I

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroidx/room/w;)V
    .locals 1

    .line 1
    const-string v0, "__db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 10
    .line 11
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$1;

    .line 12
    .line 13
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$1;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__insertAdapterOfEmoji:Landroidx/room/f;

    .line 17
    .line 18
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$2;

    .line 19
    .line 20
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$2;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__deleteAdapterOfEmoji:Landroidx/room/e;

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$3;

    .line 26
    .line 27
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl$3;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__updateAdapterOfEmoji:Landroidx/room/e;

    .line 31
    .line 32
    return-void
.end method

.method private final __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/Emoji;
    .locals 30

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "id"

    .line 4
    .line 5
    invoke-static {v0, v1}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const-string v2, "code_point"

    .line 10
    .line 11
    invoke-static {v0, v2}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    const-string v3, "emoji_group_id"

    .line 16
    .line 17
    invoke-static {v0, v3}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const-string v4, "emoji_subgroup_id"

    .line 22
    .line 23
    invoke-static {v0, v4}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    const-string v5, "status"

    .line 28
    .line 29
    invoke-static {v0, v5}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const-string v6, "name"

    .line 34
    .line 35
    invoke-static {v0, v6}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    const-string v7, "has_variation"

    .line 40
    .line 41
    invoke-static {v0, v7}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    const-string v8, "variation_of_emoji_id"

    .line 46
    .line 47
    invoke-static {v0, v8}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    const-wide/16 v9, 0x0

    .line 52
    .line 53
    const/4 v11, -0x1

    .line 54
    if-ne v1, v11, :cond_0

    .line 55
    .line 56
    move-wide v15, v9

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-interface {v0, v1}, Lo5/c;->n0(I)J

    .line 59
    .line 60
    .line 61
    move-result-wide v12

    .line 62
    move-wide v15, v12

    .line 63
    :goto_0
    if-eq v2, v11, :cond_8

    .line 64
    .line 65
    invoke-interface {v0, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v17

    .line 69
    if-ne v3, v11, :cond_1

    .line 70
    .line 71
    move-wide/from16 v18, v9

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    invoke-interface {v0, v3}, Lo5/c;->n0(I)J

    .line 75
    .line 76
    .line 77
    move-result-wide v1

    .line 78
    move-wide/from16 v18, v1

    .line 79
    .line 80
    :goto_1
    if-ne v4, v11, :cond_2

    .line 81
    .line 82
    move-wide/from16 v20, v9

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_2
    invoke-interface {v0, v4}, Lo5/c;->n0(I)J

    .line 86
    .line 87
    .line 88
    move-result-wide v1

    .line 89
    move-wide/from16 v20, v1

    .line 90
    .line 91
    :goto_2
    if-eq v5, v11, :cond_7

    .line 92
    .line 93
    invoke-interface {v0, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v22

    .line 97
    if-eq v6, v11, :cond_6

    .line 98
    .line 99
    invoke-interface {v0, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v23

    .line 103
    const/4 v1, 0x0

    .line 104
    if-ne v7, v11, :cond_4

    .line 105
    .line 106
    :cond_3
    :goto_3
    move/from16 v24, v1

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_4
    invoke-interface {v0, v7}, Lo5/c;->n0(I)J

    .line 110
    .line 111
    .line 112
    move-result-wide v2

    .line 113
    long-to-int v2, v2

    .line 114
    if-eqz v2, :cond_3

    .line 115
    .line 116
    const/4 v1, 0x1

    .line 117
    goto :goto_3

    .line 118
    :goto_4
    if-ne v8, v11, :cond_5

    .line 119
    .line 120
    :goto_5
    move-wide/from16 v25, v9

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_5
    invoke-interface {v0, v8}, Lo5/c;->n0(I)J

    .line 124
    .line 125
    .line 126
    move-result-wide v9

    .line 127
    goto :goto_5

    .line 128
    :goto_6
    new-instance v14, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 129
    .line 130
    const/16 v28, 0x100

    .line 131
    .line 132
    const/16 v29, 0x0

    .line 133
    .line 134
    const/16 v27, 0x0

    .line 135
    .line 136
    invoke-direct/range {v14 .. v29}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;-><init>(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;ZJLjava/util/List;ILkotlin/jvm/internal/g;)V

    .line 137
    .line 138
    .line 139
    return-object v14

    .line 140
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 141
    .line 142
    const-string v1, "Missing value for a NON-NULL column \'name\', found NULL value instead."

    .line 143
    .line 144
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw v0

    .line 148
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 149
    .line 150
    const-string v1, "Missing value for a NON-NULL column \'status\', found NULL value instead."

    .line 151
    .line 152
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw v0

    .line 156
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 157
    .line 158
    const-string v1, "Missing value for a NON-NULL column \'code_point\', found NULL value instead."

    .line 159
    .line 160
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw v0
.end method

.method public static synthetic d(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->delete$lambda$2(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final delete$lambda$2(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__deleteAdapterOfEmoji:Landroidx/room/e;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p1}, Landroidx/room/e;->handle(Lo5/a;Ljava/lang/Object;)I

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final deleteAllRecord$lambda$8(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :try_start_0
    invoke-interface {p0}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method public static synthetic e(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->insert$lambda$1(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lo5/a;)Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "SELECT * FROM emoji WHERE variation_of_emoji_id = 0"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->getAllEmojis$lambda$5(Ljava/lang/String;Lo5/a;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic g(Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "DELETE FROM emoji"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->deleteAllRecord$lambda$8(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final getAllEmojis$lambda$5(Ljava/lang/String;Lo5/a;)Ljava/util/List;
    .locals 27

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p0

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :try_start_0
    const-string v0, "id"

    .line 15
    .line 16
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const-string v2, "code_point"

    .line 21
    .line 22
    invoke-static {v1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const-string v3, "emoji_group_id"

    .line 27
    .line 28
    invoke-static {v1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const-string v4, "emoji_subgroup_id"

    .line 33
    .line 34
    invoke-static {v1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    const-string v5, "status"

    .line 39
    .line 40
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    const-string v6, "name"

    .line 45
    .line 46
    invoke-static {v1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    const-string v7, "has_variation"

    .line 51
    .line 52
    invoke-static {v1, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    const-string v8, "variation_of_emoji_id"

    .line 57
    .line 58
    invoke-static {v1, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    new-instance v9, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 68
    .line 69
    .line 70
    move-result v10

    .line 71
    if-eqz v10, :cond_1

    .line 72
    .line 73
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 74
    .line 75
    .line 76
    move-result-wide v12

    .line 77
    invoke-interface {v1, v2}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v14

    .line 81
    invoke-interface {v1, v3}, Lo5/c;->n0(I)J

    .line 82
    .line 83
    .line 84
    move-result-wide v15

    .line 85
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 86
    .line 87
    .line 88
    move-result-wide v17

    .line 89
    invoke-interface {v1, v5}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v19

    .line 93
    invoke-interface {v1, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v20

    .line 97
    invoke-interface {v1, v7}, Lo5/c;->n0(I)J

    .line 98
    .line 99
    .line 100
    move-result-wide v10

    .line 101
    long-to-int v10, v10

    .line 102
    if-eqz v10, :cond_0

    .line 103
    .line 104
    const/4 v10, 0x1

    .line 105
    :goto_1
    move/from16 v21, v10

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_0
    const/4 v10, 0x0

    .line 109
    goto :goto_1

    .line 110
    :goto_2
    invoke-interface {v1, v8}, Lo5/c;->n0(I)J

    .line 111
    .line 112
    .line 113
    move-result-wide v22

    .line 114
    new-instance v11, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 115
    .line 116
    const/16 v26, 0x0

    .line 117
    .line 118
    const/16 v24, 0x0

    .line 119
    .line 120
    const/16 v25, 0x100

    .line 121
    .line 122
    invoke-direct/range {v11 .. v26}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;-><init>(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;ZJLjava/util/List;ILkotlin/jvm/internal/g;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :catchall_0
    move-exception v0

    .line 130
    goto :goto_3

    .line 131
    :cond_1
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 132
    .line 133
    .line 134
    return-object v9

    .line 135
    :goto_3
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 136
    .line 137
    .line 138
    throw v0
.end method

.method private static final getEmojiByCodePoints$lambda$7(Ljava/lang/String;Ljava/util/List;Lo5/a;)Ljava/util/List;
    .locals 28

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p0

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    :try_start_0
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v2, 0x1

    .line 19
    move v3, v2

    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    check-cast v4, Ljava/lang/String;

    .line 31
    .line 32
    invoke-interface {v1, v3, v4}, Lo5/c;->J(ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_0
    const-string v0, "id"

    .line 42
    .line 43
    invoke-static {v1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    const-string v3, "code_point"

    .line 48
    .line 49
    invoke-static {v1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const-string v4, "emoji_group_id"

    .line 54
    .line 55
    invoke-static {v1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    const-string v5, "emoji_subgroup_id"

    .line 60
    .line 61
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    const-string v6, "status"

    .line 66
    .line 67
    invoke-static {v1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    const-string v7, "name"

    .line 72
    .line 73
    invoke-static {v1, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v7

    .line 77
    const-string v8, "has_variation"

    .line 78
    .line 79
    invoke-static {v1, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v8

    .line 83
    const-string v9, "variation_of_emoji_id"

    .line 84
    .line 85
    invoke-static {v1, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v9

    .line 89
    new-instance v10, Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 92
    .line 93
    .line 94
    :goto_1
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 95
    .line 96
    .line 97
    move-result v11

    .line 98
    if-eqz v11, :cond_2

    .line 99
    .line 100
    invoke-interface {v1, v0}, Lo5/c;->n0(I)J

    .line 101
    .line 102
    .line 103
    move-result-wide v13

    .line 104
    invoke-interface {v1, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v15

    .line 108
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 109
    .line 110
    .line 111
    move-result-wide v16

    .line 112
    invoke-interface {v1, v5}, Lo5/c;->n0(I)J

    .line 113
    .line 114
    .line 115
    move-result-wide v18

    .line 116
    invoke-interface {v1, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v20

    .line 120
    invoke-interface {v1, v7}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v21

    .line 124
    invoke-interface {v1, v8}, Lo5/c;->n0(I)J

    .line 125
    .line 126
    .line 127
    move-result-wide v11

    .line 128
    long-to-int v11, v11

    .line 129
    if-eqz v11, :cond_1

    .line 130
    .line 131
    move/from16 v22, v2

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_1
    const/4 v11, 0x0

    .line 135
    move/from16 v22, v11

    .line 136
    .line 137
    :goto_2
    invoke-interface {v1, v9}, Lo5/c;->n0(I)J

    .line 138
    .line 139
    .line 140
    move-result-wide v23

    .line 141
    new-instance v12, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 142
    .line 143
    const/16 v27, 0x0

    .line 144
    .line 145
    const/16 v25, 0x0

    .line 146
    .line 147
    const/16 v26, 0x100

    .line 148
    .line 149
    invoke-direct/range {v12 .. v27}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;-><init>(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;ZJLjava/util/List;ILkotlin/jvm/internal/g;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_2
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 157
    .line 158
    .line 159
    return-object v10

    .line 160
    :goto_3
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 161
    .line 162
    .line 163
    throw v0
.end method

.method private static final getEmojis$lambda$10(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lo5/a;)Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p3, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :try_start_0
    iget-object p1, p1, Landroidx/room/z;->a:LW/n;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, LW/n;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    invoke-direct {p2, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmoji(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method private static final getVariationsOfEmoji$lambda$6(Ljava/lang/String;JLo5/a;)Ljava/util/List;
    .locals 28

    .line 1
    move-object/from16 v0, p3

    .line 2
    .line 3
    const-string v1, "_connection"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p0

    .line 9
    .line 10
    invoke-interface {v0, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v0, 0x1

    .line 15
    move-wide/from16 v2, p1

    .line 16
    .line 17
    :try_start_0
    invoke-interface {v1, v0, v2, v3}, Lo5/c;->y(IJ)V

    .line 18
    .line 19
    .line 20
    const-string v2, "id"

    .line 21
    .line 22
    invoke-static {v1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    const-string v3, "code_point"

    .line 27
    .line 28
    invoke-static {v1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    const-string v4, "emoji_group_id"

    .line 33
    .line 34
    invoke-static {v1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    const-string v5, "emoji_subgroup_id"

    .line 39
    .line 40
    invoke-static {v1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    const-string v6, "status"

    .line 45
    .line 46
    invoke-static {v1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    const-string v7, "name"

    .line 51
    .line 52
    invoke-static {v1, v7}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    const-string v8, "has_variation"

    .line 57
    .line 58
    invoke-static {v1, v8}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    const-string v9, "variation_of_emoji_id"

    .line 63
    .line 64
    invoke-static {v1, v9}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v9

    .line 68
    new-instance v10, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    :goto_0
    invoke-interface {v1}, Lo5/c;->H0()Z

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    if-eqz v11, :cond_1

    .line 78
    .line 79
    invoke-interface {v1, v2}, Lo5/c;->n0(I)J

    .line 80
    .line 81
    .line 82
    move-result-wide v13

    .line 83
    invoke-interface {v1, v3}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v15

    .line 87
    invoke-interface {v1, v4}, Lo5/c;->n0(I)J

    .line 88
    .line 89
    .line 90
    move-result-wide v16

    .line 91
    invoke-interface {v1, v5}, Lo5/c;->n0(I)J

    .line 92
    .line 93
    .line 94
    move-result-wide v18

    .line 95
    invoke-interface {v1, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v20

    .line 99
    invoke-interface {v1, v7}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v21

    .line 103
    invoke-interface {v1, v8}, Lo5/c;->n0(I)J

    .line 104
    .line 105
    .line 106
    move-result-wide v11

    .line 107
    long-to-int v11, v11

    .line 108
    if-eqz v11, :cond_0

    .line 109
    .line 110
    move/from16 v22, v0

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_0
    const/4 v11, 0x0

    .line 114
    move/from16 v22, v11

    .line 115
    .line 116
    :goto_1
    invoke-interface {v1, v9}, Lo5/c;->n0(I)J

    .line 117
    .line 118
    .line 119
    move-result-wide v23

    .line 120
    new-instance v12, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 121
    .line 122
    const/16 v27, 0x0

    .line 123
    .line 124
    const/16 v25, 0x0

    .line 125
    .line 126
    const/16 v26, 0x100

    .line 127
    .line 128
    invoke-direct/range {v12 .. v27}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;-><init>(JLjava/lang/String;JJLjava/lang/String;Ljava/lang/String;ZJLjava/util/List;ILkotlin/jvm/internal/g;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :catchall_0
    move-exception v0

    .line 136
    goto :goto_2

    .line 137
    :cond_1
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 138
    .line 139
    .line 140
    return-object v10

    .line 141
    :goto_2
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V

    .line 142
    .line 143
    .line 144
    throw v0
.end method

.method public static synthetic h(Lo5/a;)J
    .locals 2

    .line 1
    const-string v0, "SELECT COUNT(*) FROM emoji"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->size$lambda$4(Ljava/lang/String;Lo5/a;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public static synthetic i(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static final insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)J
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__insertAdapterOfEmoji:Landroidx/room/f;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p1}, Landroidx/room/f;->insertAndReturnId(Lo5/a;Ljava/lang/Object;)J

    .line 9
    .line 10
    .line 11
    move-result-wide p0

    .line 12
    return-wide p0
.end method

.method private static final insert$lambda$1(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__insertAdapterOfEmoji:Landroidx/room/f;

    .line 7
    .line 8
    check-cast p1, Ljava/lang/Iterable;

    .line 9
    .line 10
    invoke-virtual {p0, p2, p1}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Iterable;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method public static synthetic j(Ljava/lang/String;Ljava/util/List;Lo5/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->getEmojiByCodePoints$lambda$7(Ljava/lang/String;Ljava/util/List;Lo5/a;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(JLo5/a;)Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "SELECT * FROM emoji WHERE variation_of_emoji_id = ?"

    .line 2
    .line 3
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->getVariationsOfEmoji$lambda$6(Ljava/lang/String;JLo5/a;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic l(Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "DELETE FROM sqlite_sequence WHERE name=\'emoji\'"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->resetAutoIncrementNumber$lambda$9(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic m(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lo5/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->getEmojis$lambda$10(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;Lo5/a;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->update$lambda$3(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final resetAutoIncrementNumber$lambda$9(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :try_start_0
    invoke-interface {p0}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 21
    .line 22
    .line 23
    throw p1
.end method

.method private static final size$lambda$4(Ljava/lang/String;Lo5/a;)J
    .locals 2

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :try_start_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-interface {p0, p1}, Lo5/c;->n0(I)J

    .line 18
    .line 19
    .line 20
    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const-wide/16 v0, 0x0

    .line 25
    .line 26
    :goto_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 27
    .line 28
    .line 29
    return-wide v0

    .line 30
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 31
    .line 32
    .line 33
    throw p1
.end method

.method private static final update$lambda$3(Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__updateAdapterOfEmoji:Landroidx/room/e;

    .line 7
    .line 8
    invoke-virtual {p0, p2, p1}, Landroidx/room/e;->handleMultiple(Lo5/a;[Ljava/lang/Object;)I

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method


# virtual methods
.method public delete(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v1, LO/z1;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    invoke-direct {v1, p0, v2, p1}, LO/z1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-static {v0, p2, v1, p0, p1}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method public deleteAllRecord(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LBa/q;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-direct {v0, v1}, LBa/q;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {p0, p1, v0, v1, v2}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method public getAllEmojis(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LI/W0;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-direct {v0, v1}, LI/W0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {p0, p1, v0, v1, v2}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public getEmojiByCodePoints(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string v0, "SELECT * FROM emoji WHERE code_point IN ("

    .line 2
    .line 3
    invoke-static {v0}, LG3/f;->c(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v1, v0}, LD1/b;->c(ILjava/lang/StringBuilder;)V

    .line 12
    .line 13
    .line 14
    const-string v1, ")"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "toString(...)"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 29
    .line 30
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/k0;

    .line 31
    .line 32
    const/4 v2, 0x2

    .line 33
    invoke-direct {v1, v0, v2, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-static {p0, p2, v1, p1, v0}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public getEmojis(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp5/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    sget-object v1, Landroidx/room/B;->h:Ljava/util/TreeMap;

    .line 3
    .line 4
    invoke-static {p1}, Landroidx/room/B$a;->a(Lp5/a;)Landroidx/room/B;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    new-instance v1, Landroidx/room/z;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/room/B;->b()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    new-instance v3, LCk/i0;

    .line 15
    .line 16
    invoke-direct {v3, p1, v0}, LCk/i0;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-direct {v1, v2, v3}, Landroidx/room/z;-><init>(Ljava/lang/String;LCk/i0;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 23
    .line 24
    new-instance v3, Lb0/Q1;

    .line 25
    .line 26
    invoke-direct {v3, v2, v1, p0, v0}, Lb0/Q1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-static {p1, p2, v3, p0, v0}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public getVariationsOfEmoji(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/a;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/a;-><init>(J)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    const/4 p2, 0x0

    .line 10
    invoke-static {p0, p3, v0, p1, p2}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public insert(Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    new-instance v1, Lcom/apple/android/music/common/e0;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2, p1}, Lcom/apple/android/music/common/e0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const/4 p0, 0x0

    const/4 p1, 0x1

    invoke-static {v0, p2, v1, p0, p1}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public insert(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    new-instance v1, LAa/h;

    const/4 v2, 0x6

    invoke-direct {v1, p0, v2, p1}, LAa/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    const/4 p0, 0x0

    const/4 p1, 0x1

    invoke-static {v0, p2, v1, p0, p1}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    move-result-object p0

    .line 3
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    if-ne p0, p1, :cond_0

    return-object p0

    .line 4
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public resetAutoIncrementNumber(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LI/U0;

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-direct {v0, v1}, LI/U0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-static {p0, p1, v0, v1, v2}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

.method public size(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LCk/o;

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    invoke-direct {v0, v1}, LCk/o;-><init>(I)V

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {p0, p1, v0, v1, v2}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public update([Lcom/apple/android/music/data/emoji/db/entities/Emoji;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/apple/android/music/data/emoji/db/entities/Emoji;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v1, LV/z;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, p0, v2, p1}, LV/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-static {v0, p2, v1, p0, p1}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
