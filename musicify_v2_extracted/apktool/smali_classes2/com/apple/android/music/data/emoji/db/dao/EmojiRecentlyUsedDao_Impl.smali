.class public final Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0016\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0096@\u00a2\u0006\u0004\u0008\u000f\u0010\u000cJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@\u00a2\u0006\u0004\u0008\u0018\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0019R\u001a\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\u00a8\u0006\u001e"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;",
        "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;",
        "Landroidx/room/w;",
        "__db",
        "<init>",
        "(Landroidx/room/w;)V",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;",
        "recentlyUsed",
        "",
        "insert",
        "(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "size",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "",
        "getAll",
        "codePoint",
        "get",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "currentTimeInMillis",
        "",
        "update",
        "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "deleteEarliestUsed",
        "Landroidx/room/w;",
        "Landroidx/room/f;",
        "__insertAdapterOfEmojiRecentlyUsed",
        "Landroidx/room/f;",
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

.field public static final Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;


# instance fields
.field private final __db:Landroidx/room/w;

.field private final __insertAdapterOfEmojiRecentlyUsed:Landroidx/room/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/room/f<",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->Companion:Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->$stable:I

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
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__db:Landroidx/room/w;

    .line 10
    .line 11
    new-instance p1, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$1;

    .line 12
    .line 13
    invoke-direct {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$1;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__insertAdapterOfEmojiRecentlyUsed:Landroidx/room/f;

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Lo5/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "DELETE FROM emoji_recently_used WHERE emoji_code_point = (SELECT emoji_code_point FROM emoji_recently_used WHERE last_time_used_in_millis = (SELECT MIN(last_time_used_in_millis) FROM emoji_recently_used))"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->deleteEarliestUsed$lambda$5(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lo5/a;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lo5/a;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static synthetic c(Ljava/lang/String;JLo5/a;)I
    .locals 1

    .line 1
    const-string v0, "UPDATE emoji_recently_used SET last_time_used_in_millis = ? WHERE emoji_code_point = ? "

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p0, p3}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->update$lambda$4(Ljava/lang/String;JLjava/lang/String;Lo5/a;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static synthetic d(Ljava/lang/String;Lo5/a;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SELECT  emoji_code_point FROM emoji_recently_used WHERE emoji_code_point = ?"

    .line 2
    .line 3
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->get$lambda$3(Ljava/lang/String;Ljava/lang/String;Lo5/a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final deleteEarliestUsed$lambda$5(Ljava/lang/String;Lo5/a;)Lkotlin/Unit;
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

.method public static synthetic e(Lo5/a;)Ljava/util/List;
    .locals 1

    .line 1
    const-string v0, "SELECT emoji_code_point FROM emoji_recently_used ORDER BY last_time_used_in_millis DESC"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->getAll$lambda$2(Ljava/lang/String;Lo5/a;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic f(Lo5/a;)J
    .locals 2

    .line 1
    const-string v0, "SELECT COUNT(*) FROM emoji_recently_used"

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->size$lambda$1(Ljava/lang/String;Lo5/a;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method private static final get$lambda$3(Ljava/lang/String;Ljava/lang/String;Lo5/a;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p2, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 p2, 0x1

    .line 11
    :try_start_0
    invoke-interface {p0, p2, p1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 p2, 0x0

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-interface {p0, p1}, Lo5/c;->N(I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p0, p1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 37
    .line 38
    .line 39
    return-object p2

    .line 40
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 41
    .line 42
    .line 43
    throw p1
.end method

.method private static final getAll$lambda$2(Ljava/lang/String;Lo5/a;)Ljava/util/List;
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
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-interface {p0, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 33
    .line 34
    .line 35
    return-object p1

    .line 36
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 37
    .line 38
    .line 39
    throw p1
.end method

.method private static final insert$lambda$0(Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lo5/a;)J
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__insertAdapterOfEmojiRecentlyUsed:Landroidx/room/f;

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

.method private static final size$lambda$1(Ljava/lang/String;Lo5/a;)J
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

.method private static final update$lambda$4(Ljava/lang/String;JLjava/lang/String;Lo5/a;)I
    .locals 1

    .line 1
    const-string v0, "_connection"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p4, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const/4 v0, 0x1

    .line 11
    :try_start_0
    invoke-interface {p0, v0, p1, p2}, Lo5/c;->y(IJ)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    invoke-interface {p0, p1, p3}, Lo5/c;->J(ILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 19
    .line 20
    .line 21
    invoke-static {p4}, LD0/n;->g(Lo5/a;)I

    .line 22
    .line 23
    .line 24
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 26
    .line 27
    .line 28
    return p1

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 31
    .line 32
    .line 33
    throw p1
.end method


# virtual methods
.method public deleteEarliestUsed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LCk/J;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    invoke-direct {v0, v1}, LCk/J;-><init>(I)V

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

.method public get(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LGj/l;

    .line 4
    .line 5
    const/4 v1, 0x5

    .line 6
    invoke-direct {v0, p1, v1}, LGj/l;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {p0, p2, v0, p1, v1}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public getAll(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LK/o;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    invoke-direct {v0, v1}, LK/o;-><init>(I)V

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

.method public insert(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Long;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/data/emoji/db/dao/b;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2, p1}, Lcom/apple/android/music/data/emoji/db/dao/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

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
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, LSa/T;

    .line 4
    .line 5
    const/4 v1, 0x6

    .line 6
    invoke-direct {v0, v1}, LSa/T;-><init>(I)V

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

.method public update(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->__db:Landroidx/room/w;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/c;

    .line 4
    .line 5
    invoke-direct {v0, p2, p3, p1}, Lcom/apple/android/music/data/emoji/db/dao/c;-><init>(JLjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    const/4 p2, 0x1

    .line 10
    invoke-static {p0, p4, v0, p1, p2}, Lue/a;->k(Landroidx/room/w;Lkotlin/coroutines/Continuation;Loi/l;ZZ)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
