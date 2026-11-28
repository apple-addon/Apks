.class public final Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\'\u0010\u0011\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u000cR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\r\u0010\u000c\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;",
        "",
        "codePoint",
        "",
        "firstTimeUsedInMillis",
        "",
        "lastTimeUsedInMillis",
        "<init>",
        "(Ljava/lang/String;JJ)V",
        "getCodePoint",
        "()Ljava/lang/String;",
        "getFirstTimeUsedInMillis",
        "()J",
        "getLastTimeUsedInMillis",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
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


# instance fields
.field private final codePoint:Ljava/lang/String;

.field private final firstTimeUsedInMillis:J

.field private final lastTimeUsedInMillis:J


# direct methods
.method public constructor <init>(Ljava/lang/String;JJ)V
    .locals 1

    .line 1
    const-string v0, "codePoint"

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
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 10
    .line 11
    iput-wide p2, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 12
    .line 13
    iput-wide p4, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;Ljava/lang/String;JJILjava/lang/Object;)Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;
    .locals 0

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    iget-wide p2, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p6, p6, 0x4

    .line 14
    .line 15
    if-eqz p6, :cond_2

    .line 16
    .line 17
    iget-wide p4, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 18
    .line 19
    :cond_2
    move-wide p6, p4

    .line 20
    move-wide p4, p2

    .line 21
    move-object p2, p0

    .line 22
    move-object p3, p1

    .line 23
    invoke-virtual/range {p2 .. p7}, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->copy(Ljava/lang/String;JJ)Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component3()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final copy(Ljava/lang/String;JJ)Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;
    .locals 6

    .line 1
    const-string p0, "codePoint"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move-wide v2, p2

    .line 10
    move-wide v4, p4

    .line 11
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;-><init>(Ljava/lang/String;JJ)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-wide v3, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 25
    .line 26
    iget-wide v5, p1, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 27
    .line 28
    cmp-long v1, v3, v5

    .line 29
    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    return v2

    .line 33
    :cond_3
    iget-wide v3, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 34
    .line 35
    iget-wide p0, p1, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 36
    .line 37
    cmp-long p0, v3, p0

    .line 38
    .line 39
    if-eqz p0, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    return v0
.end method

.method public final getCodePoint()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFirstTimeUsedInMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getLastTimeUsedInMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-wide v2, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 11
    .line 12
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-wide v1, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 17
    .line 18
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    add-int/2addr p0, v0

    .line 23
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->codePoint:Ljava/lang/String;

    .line 2
    .line 3
    iget-wide v1, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->firstTimeUsedInMillis:J

    .line 4
    .line 5
    iget-wide v3, p0, Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsed;->lastTimeUsedInMillis:J

    .line 6
    .line 7
    new-instance p0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v5, "EmojiRecentlyUsed(codePoint="

    .line 10
    .line 11
    invoke-direct {p0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, ", firstTimeUsedInMillis="

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", lastTimeUsedInMillis="

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, ")"

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method
