.class public final Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$1;
.super Landroidx/room/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/f<",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "com/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$1",
        "Landroidx/room/f;",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;",
        "",
        "createQuery",
        "()Ljava/lang/String;",
        "Lo5/c;",
        "statement",
        "entity",
        "",
        "bind",
        "(Lo5/c;Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;)V",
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
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/room/f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bind(Lo5/c;Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;)V
    .locals 2

    const-string p0, "statement"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "entity"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x1

    .line 2
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->getCodePoint()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, p0, v0}, Lo5/c;->J(ILjava/lang/String;)V

    const/4 p0, 0x2

    .line 3
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->getFirstTimeUsedInMillis()J

    move-result-wide v0

    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    const/4 p0, 0x3

    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->getLastTimeUsedInMillis()J

    move-result-wide v0

    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    return-void
.end method

.method public bridge synthetic bind(Lo5/c;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl$1;->bind(Lo5/c;Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;)V

    return-void
.end method

.method public createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR IGNORE INTO `emoji_recently_used` (`emoji_code_point`,`first_time_used_in_millis`,`last_time_used_in_millis`) VALUES (?,?,?)"

    .line 2
    .line 3
    return-object p0
.end method
