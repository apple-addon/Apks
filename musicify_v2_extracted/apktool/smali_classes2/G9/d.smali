.class public final LG9/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(ILjava/lang/String;)Lo8/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->INVALID:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->getPosition()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eq p0, v0, :cond_4

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->BEGINNING:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->getPosition()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-ne p0, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->END:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->getPosition()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-ne p0, v0, :cond_1

    .line 25
    .line 26
    sget-object p0, Lo8/f$c;->a:Lo8/f$c;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->AFTER_POSITION:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->getPosition()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-ne p0, v0, :cond_3

    .line 36
    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    new-instance p0, Lo8/f$a;

    .line 40
    .line 41
    invoke-direct {p0, p1}, Lo8/f$a;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string p1, "insertUUID must not be null when positionType is AFTER_POSITION"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 54
    .line 55
    const-string p1, "Unsupported Position Type"

    .line 56
    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_4
    :goto_0
    sget-object p0, Lo8/f$b;->a:Lo8/f$b;

    .line 62
    .line 63
    return-object p0
.end method

.method public static b(Lo8/a$a;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;
    .locals 13

    .line 1
    iget-object v0, p0, Lo8/a$a;->d:Lo8/f;

    .line 2
    .line 3
    invoke-static {v0}, LG9/d;->c(Lo8/f;)Lkotlin/Pair;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    move-object v9, v0

    .line 22
    check-cast v9, Ljava/lang/String;

    .line 23
    .line 24
    new-instance v2, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;

    .line 25
    .line 26
    iget-object v0, p0, Lo8/a$a;->c:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v0, LK9/g;

    .line 29
    .line 30
    iget-object v0, v0, LK9/g;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    iget-object v7, p0, Lo8/a$a;->b:Ljava/lang/String;

    .line 37
    .line 38
    const-string v10, "songs"

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v5, 0x0

    .line 42
    iget-object v6, p0, Lo8/a$a;->a:Ljava/lang/String;

    .line 43
    .line 44
    const/4 v11, 0x5

    .line 45
    const/4 v12, 0x0

    .line 46
    invoke-direct/range {v2 .. v12}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    .line 47
    .line 48
    .line 49
    return-object v2
.end method

.method public static c(Lo8/f;)Lkotlin/Pair;
    .locals 2

    .line 1
    const-string v0, "position"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lo8/f$b;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance p0, Lkotlin/Pair;

    .line 12
    .line 13
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->BEGINNING:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->getPosition()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    instance-of v0, p0, Lo8/f$c;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    new-instance p0, Lkotlin/Pair;

    .line 32
    .line 33
    sget-object v0, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->END:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->getPosition()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_1
    instance-of v0, p0, Lo8/f$a;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    new-instance v0, Lkotlin/Pair;

    .line 52
    .line 53
    sget-object v1, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->AFTER_POSITION:Lcom/apple/android/music/mediaapi/models/anthem/PositionType;

    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/anthem/PositionType;->getPosition()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast p0, Lo8/f$a;

    .line 64
    .line 65
    iget-object p0, p0, Lo8/f$a;->a:Ljava/lang/String;

    .line 66
    .line 67
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    return-object v0

    .line 71
    :cond_2
    new-instance p0, Lai/n;

    .line 72
    .line 73
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 74
    .line 75
    .line 76
    throw p0
.end method
