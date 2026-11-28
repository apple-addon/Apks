.class public final Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$3;
.super Landroidx/room/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/e<",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0002H\u0014\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "com/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$3",
        "Landroidx/room/e;",
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;",
        "",
        "createQuery",
        "()Ljava/lang/String;",
        "Lo5/c;",
        "statement",
        "entity",
        "",
        "bind",
        "(Lo5/c;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V",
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
    invoke-direct {p0}, Landroidx/room/e;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bind(Lo5/c;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V
    .locals 2

    const-string p0, "statement"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "entity"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getId()I

    move-result p0

    int-to-long v0, p0

    const/4 p0, 0x1

    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    const/4 p0, 0x2

    .line 3
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getEmojiGroupId()J

    move-result-wide v0

    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    const/4 p0, 0x3

    .line 4
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, p0, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 5
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;->getId()I

    move-result p0

    int-to-long v0, p0

    const/4 p0, 0x4

    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    return-void
.end method

.method public bridge synthetic bind(Lo5/c;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl$3;->bind(Lo5/c;Lcom/apple/android/music/data/emoji/db/entities/EmojiSubGroup;)V

    return-void
.end method

.method public createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "UPDATE OR ABORT `emoji_sub_group` SET `id` = ?,`emoji_group_id` = ?,`name` = ? WHERE `id` = ?"

    .line 2
    .line 3
    return-object p0
.end method
