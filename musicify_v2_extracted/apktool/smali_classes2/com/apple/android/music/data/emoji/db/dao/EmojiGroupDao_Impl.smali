.class public final Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \'2\u00020\u0001:\u0001\'B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001e\u0010\r\u001a\u00020\u00112\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0096@\u00a2\u0006\u0004\u0008\r\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0013\u0010\u000eJ$\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u000b\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00080\u0014\"\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000fH\u0096@\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0004\u0008\u001a\u0010\u0018J\u001e\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0096@\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u001fR\u001a\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00080 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u001a\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u00080#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u001a\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u00080#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010%\u00a8\u0006("
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;",
        "Landroidx/room/w;",
        "__db",
        "<init>",
        "(Landroidx/room/w;)V",
        "Lo5/c;",
        "statement",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
        "__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup",
        "(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
        "emojiGroup",
        "",
        "insert",
        "(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "emojiGroupList",
        "",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "delete",
        "",
        "update",
        "([Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getAllGroups",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "deleteAllRecord",
        "resetAutoIncrementNumber",
        "Lp5/a;",
        "completeQuery",
        "getGroups",
        "(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/room/w;",
        "Landroidx/room/f;",
        "__insertAdapterOfEmojiGroup",
        "Landroidx/room/f;",
        "Landroidx/room/e;",
        "__deleteAdapterOfEmojiGroup",
        "Landroidx/room/e;",
        "__updateAdapterOfEmojiGroup",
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

.field public static final Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;


# instance fields
.field private final __db:Landroidx/room/w;

.field private final __deleteAdapterOfEmojiGroup:Landroidx/room/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/e<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;"
        }
    .end annotation
.end field

.field private final __insertAdapterOfEmojiGroup:Landroidx/room/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/f<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;"
        }
    .end annotation
.end field

.field private final __updateAdapterOfEmojiGroup:Landroidx/room/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/e<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->$stable:I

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
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    .line 10
    .line 11
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$1;

    .line 12
    .line 13
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$1;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__insertAdapterOfEmojiGroup:Landroidx/room/f;

    .line 17
    .line 18
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$2;

    .line 19
    .line 20
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$2;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__deleteAdapterOfEmojiGroup:Landroidx/room/e;

    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$3;

    .line 26
    .line 27
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl$3;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__updateAdapterOfEmojiGroup:Landroidx/room/e;

    .line 31
    .line 32
    return-void
.end method

.method private final __entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;
    .locals 8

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
    const-string v0, "name"

    .line 8
    .line 9
    invoke-static {p1, v0}, LBi/e;->e(Lo5/c;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, -0x1

    .line 14
    if-ne p0, v1, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    :goto_0
    move v3, p0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-interface {p1, p0}, Lo5/c;->n0(I)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    long-to-int p0, v2

    .line 24
    goto :goto_0

    .line 25
    :goto_1
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    invoke-interface {p1, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    new-instance v2, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 32
    .line 33
    const/4 v6, 0x4

    .line 34
    const/4 v7, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;-><init>(ILjava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 37
    .line 38
    .line 39
    return-object v2

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "Missing value for a NON-NULL column \'name\', found NULL value instead."

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0
.end method

.method public static synthetic c(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->update$lambda$3(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->delete$lambda$2(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final delete$lambda$2(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__deleteAdapterOfEmojiGroup:Landroidx/room/e;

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

.method public static synthetic e(Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "DELETE FROM sqlite_sequence WHERE name=\'emoji_group\'"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->resetAutoIncrementNumber$lambda$6(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic f(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lo5/a;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->getGroups$lambda$7(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lo5/a;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "DELETE FROM emoji_group"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->deleteAllRecord$lambda$5(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final getAllGroups$lambda$4(Ljava/lang/String;Lo5/a;)Ljava/util/List;
    .locals 10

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
    const-string v0, "name"

    .line 17
    .line 18
    invoke-static {p0, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    new-instance v1, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    :goto_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-interface {p0, p1}, Lo5/c;->n0(I)J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    long-to-int v5, v2

    .line 38
    invoke-interface {p0, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    new-instance v4, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v8, 0x4

    .line 47
    invoke-direct/range {v4 .. v9}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;-><init>(ILjava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/g;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catchall_0
    move-exception v0

    .line 55
    move-object p1, v0

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 58
    .line 59
    .line 60
    return-object v1

    .line 61
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 62
    .line 63
    .line 64
    throw p1
.end method

.method private static final getGroups$lambda$7(Ljava/lang/String;Landroidx/room/z;Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lo5/a;)Ljava/util/List;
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
    invoke-direct {p2, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__entityStatementConverter_comAppleAndroidMusicDataEmojiDbEntitiesEmojiGroup(Lo5/c;)Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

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

.method public static synthetic h(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->insert$lambda$1(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method private static final insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)J
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__insertAdapterOfEmojiGroup:Landroidx/room/f;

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

.method private static final insert$lambda$1(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;Ljava/util/List;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__insertAdapterOfEmojiGroup:Landroidx/room/f;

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

.method public static synthetic j(Lo5/a;)Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "SELECT * FROM emoji_group ORDER BY id ASC"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->getAllGroups$lambda$4(Ljava/lang/String;Lo5/a;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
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

.method private static final update$lambda$3(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__updateAdapterOfEmojiGroup:Landroidx/room/e;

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
.method public delete(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v1, LQ5/c;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, p0, v2, p1}, LQ5/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LI/e1;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-direct {v0, v1}, LI/e1;-><init>(I)V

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

.method public getAllGroups(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LDc/a;

    .line 4
    .line 5
    const/4 v1, 0x5

    .line 6
    invoke-direct {v0, v1}, LDc/a;-><init>(I)V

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

.method public getGroups(Lp5/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp5/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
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
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    .line 23
    .line 24
    new-instance v3, LY9/c;

    .line 25
    .line 26
    invoke-direct {v3, v2, v1, p0, v0}, LY9/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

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

.method public insert(Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    new-instance v1, LSa/P;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2, p1}, LSa/P;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    new-instance v1, LS/u1;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2, p1}, LS/u1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LI/d1;

    .line 4
    .line 5
    const/4 v1, 0x5

    .line 6
    invoke-direct {v0, v1}, LI/d1;-><init>(I)V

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

.method public update([Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/a1;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, p0, v2, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/a1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
