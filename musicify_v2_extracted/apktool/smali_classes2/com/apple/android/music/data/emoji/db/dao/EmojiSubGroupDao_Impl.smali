.class public final Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0096@\u00a2\u0006\u0004\u0008\r\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u0016\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0096@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0004\u0008\u0019\u0010\u0017J\u001e\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001eR\u001a\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00080\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R\u001a\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\u00080\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010$R\u001a\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00080\"8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010$\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;",
        "Landroidx/room/w;",
        "__db",
        "<init>",
        "(Landroidx/room/w;)V",
        "Lo5/c;",
        "statement",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
        "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup",
        "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
        "emojiSubGroup",
        "",
        "insert",
        "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "emojiSubGroupList",
        "",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "delete",
        "(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V",
        "update",
        "getAllSubGroups",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "deleteAllRecord",
        "resetAutoIncrementNumber",
        "Lp5/a;",
        "completeQuery",
        "getSubGroups",
        "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/room/w;",
        "Landroidx/room/f;",
        "__insertAdapterOfEmojiSubGroup",
        "Landroidx/room/f;",
        "Landroidx/room/e;",
        "__deleteAdapterOfEmojiSubGroup",
        "Landroidx/room/e;",
        "__updateAdapterOfEmojiSubGroup",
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

.field public static final Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;


# instance fields
.field private final __db:Landroidx/room/w;

.field private final __deleteAdapterOfEmojiSubGroup:Landroidx/room/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/e<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;"
        }
    .end annotation
.end field

.field private final __insertAdapterOfEmojiSubGroup:Landroidx/room/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/f<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;"
        }
    .end annotation
.end field

.field private final __updateAdapterOfEmojiSubGroup:Landroidx/room/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/e<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->$stable:I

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
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    .line 10
    .line 11
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$1;

    .line 12
    .line 13
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$1;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__insertAdapterOfEmojiSubGroup:Landroidx/room/f;

    .line 17
    .line 18
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$2;

    .line 19
    .line 20
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$2;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__deleteAdapterOfEmojiSubGroup:Landroidx/room/e;

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$3;

    .line 26
    .line 27
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$3;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__updateAdapterOfEmojiSubGroup:Landroidx/room/e;

    .line 31
    .line 32
    return-void
.end method

.method private final __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;
    .locals 11

    .line 1
    const-string p0, "id"

    .line 2
    .line 3
    invoke-static {p1, p0}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const-string v0, "emoji_group_id"

    .line 8
    .line 9
    invoke-static {p1, v0}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v1, "name"

    .line 14
    .line 15
    invoke-static {p1, v1}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, -0x1

    .line 20
    if-ne p0, v2, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    :goto_0
    move v4, p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-interface {p1, p0}, Lo5/c;->n0(I)J

    .line 26
    .line 27
    .line 28
    move-result-wide v3

    .line 29
    long-to-int p0, v3

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    if-ne v0, v2, :cond_1

    .line 32
    .line 33
    const-wide/16 v5, 0x0

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_1
    invoke-interface {p1, v0}, Lo5/c;->n0(I)J

    .line 37
    .line 38
    .line 39
    move-result-wide v5

    .line 40
    :goto_2
    if-eq v1, v2, :cond_2

    .line 41
    .line 42
    invoke-interface {p1, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    new-instance v3, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 47
    .line 48
    const/16 v9, 0x8

    .line 49
    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v8, 0x0

    .line 52
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;-><init>(IJLjava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 53
    .line 54
    .line 55
    return-object v3

    .line 56
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p1, "Missing value for a NON-NULL column \'name\', found NULL value instead."

    .line 59
    .line 60
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p0
.end method

.method public static synthetic d(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static final delete$lambda$2(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__deleteAdapterOfEmojiSubGroup:Landroidx/room/e;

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

.method private static final deleteAllRecord$lambda$5(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;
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

.method public static synthetic e(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lo5/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->getSubGroups$lambda$7(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lo5/a;)Ljava/util/List;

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
    const-string v0, "SELECT * FROM emoji_sub_group"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->getAllSubGroups$lambda$4(Ljava/lang/String;Lo5/a;)Ljava/util/List;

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
    const-string v0, "DELETE FROM sqlite_sequence WHERE name=\'emoji_sub_group\'"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->resetAutoIncrementNumber$lambda$6(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final getAllSubGroups$lambda$4(Ljava/lang/String;Lo5/a;)Ljava/util/List;
    .locals 13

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
    const-string p1, "id"

    .line 11
    .line 12
    invoke-static {p0, p1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const-string v0, "emoji_group_id"

    .line 17
    .line 18
    invoke-static {p0, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const-string v1, "name"

    .line 23
    .line 24
    invoke-static {p0, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    new-instance v2, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    :goto_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-interface {p0, p1}, Lo5/c;->n0(I)J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    long-to-int v6, v3

    .line 44
    invoke-interface {p0, v0}, Lo5/c;->n0(I)J

    .line 45
    .line 46
    .line 47
    move-result-wide v7

    .line 48
    invoke-interface {p0, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    new-instance v5, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    .line 53
    .line 54
    const/4 v12, 0x0

    .line 55
    const/4 v10, 0x0

    .line 56
    const/16 v11, 0x8

    .line 57
    .line 58
    invoke-direct/range {v5 .. v12}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;-><init>(IJLjava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    move-object p1, v0

    .line 67
    goto :goto_1

    .line 68
    :cond_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 69
    .line 70
    .line 71
    return-object v2

    .line 72
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 73
    .line 74
    .line 75
    throw p1
.end method

.method private static final getSubGroups$lambda$7(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lo5/a;)Ljava/util/List;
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
    invoke-direct {p2, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiSubGroup(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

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

.method public static synthetic h(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->delete$lambda$2(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "DELETE FROM emoji_sub_group"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->deleteAllRecord$lambda$5(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)J
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__insertAdapterOfEmojiSubGroup:Landroidx/room/f;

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

.method private static final insert$lambda$1(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__insertAdapterOfEmojiSubGroup:Landroidx/room/f;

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

.method public static synthetic j(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->insert$lambda$1(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->update$lambda$3(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final resetAutoIncrementNumber$lambda$6(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;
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

.method private static final update$lambda$3(Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__updateAdapterOfEmojiSubGroup:Landroidx/room/e;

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


# virtual methods
.method public delete(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V
    .locals 3

    .line 1
    const-string v0, "emojiSubGroup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    .line 7
    .line 8
    new-instance v1, LO/r;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v1, p0, v2, p1}, LO/r;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-static {v0, p0, p1, v1}, Lue/a;->j(Landroidx/room/w;ZZLoi/l;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return-void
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
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LO/u;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-direct {v0, v1}, LO/u;-><init>(I)V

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

.method public getAllSubGroups(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LBc/b;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-direct {v0, v1}, LBc/b;-><init>(I)V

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

.method public getSubGroups(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp5/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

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
    const/4 v4, 0x2

    .line 17
    invoke-direct {v3, p1, v4}, LCk/i0;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v1, v2, v3}, Landroidx/room/z;-><init>(Ljava/lang/String;LCk/i0;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    .line 24
    .line 25
    new-instance v3, LXb/b;

    .line 26
    .line 27
    invoke-direct {v3, v2, v1, p0, v0}, LXb/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    invoke-static {p1, p2, v3, v0, p0}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public insert(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    new-instance v1, LSa/v;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2, p1}, LSa/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    new-instance v1, LK/H;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2, p1}, LK/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/d;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/dao/d;-><init>(I)V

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

.method public update(Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V
    .locals 3

    .line 1
    const-string v0, "emojiSubGroup"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;->__db:Landroidx/room/w;

    .line 7
    .line 8
    new-instance v1, LQ7/j;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v1, p0, v2, p1}, LQ7/j;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-static {v0, p0, p1, v1}, Lue/a;->j(Landroidx/room/w;ZZLoi/l;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    return-void
.end method
