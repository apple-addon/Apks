.class public final synthetic Lwa/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lwa/B0;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I

.field public final synthetic f:Loi/l;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Ljava/lang/String;Lwa/B0;Ljava/lang/String;ILoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/b0;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lwa/b0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lwa/b0;->c:Lwa/B0;

    .line 9
    .line 10
    iput-object p4, p0, Lwa/b0;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, Lwa/b0;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lwa/b0;->f:Loi/l;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lwa/b0;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object v5, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v5, v1

    .line 19
    :goto_0
    iget-object v4, p0, Lwa/b0;->b:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v4, :cond_4

    .line 22
    .line 23
    if-eqz v5, :cond_4

    .line 24
    .line 25
    iget-object v0, p0, Lwa/b0;->c:Lwa/B0;

    .line 26
    .line 27
    instance-of v2, v0, Lwa/a;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    sget-object v2, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-static {v5}, Lcom/apple/android/music/replayinapp/a$a;->a(Ljava/lang/String;)Lcom/apple/android/music/replayinapp/a;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    :goto_1
    move-object v7, v2

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    instance-of v2, v0, Lwa/m;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    sget-object v2, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    invoke-static {v5}, Lcom/apple/android/music/replayinapp/a$a;->b(Ljava/lang/String;)Lcom/apple/android/music/replayinapp/a;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    goto :goto_1

    .line 56
    :cond_2
    sget-object v2, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    .line 60
    .line 61
    const/4 v2, 0x0

    .line 62
    invoke-static {v5, v2}, Lcom/apple/android/music/replayinapp/a$a;->c(Ljava/lang/String;Z)Lcom/apple/android/music/replayinapp/a;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    goto :goto_1

    .line 67
    :goto_2
    new-instance v2, Lcom/apple/android/music/replayinapp/data/ReplayRoomData;

    .line 68
    .line 69
    invoke-interface {v0}, Lwa/B0;->getId()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-interface {v0}, Lwa/B0;->getYear()I

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    instance-of v3, v0, Lwa/m;

    .line 78
    .line 79
    if-eqz v3, :cond_3

    .line 80
    .line 81
    check-cast v0, Lwa/m;

    .line 82
    .line 83
    iget v0, v0, Lwa/m;->f:I

    .line 84
    .line 85
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    :cond_3
    move-object v9, v1

    .line 90
    iget-object v3, p0, Lwa/b0;->d:Ljava/lang/String;

    .line 91
    .line 92
    iget v10, p0, Lwa/b0;->e:I

    .line 93
    .line 94
    invoke-direct/range {v2 .. v10}, Lcom/apple/android/music/replayinapp/data/ReplayRoomData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILjava/lang/Integer;I)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Lwa/b0;->f:Loi/l;

    .line 98
    .line 99
    invoke-interface {p0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0
.end method
