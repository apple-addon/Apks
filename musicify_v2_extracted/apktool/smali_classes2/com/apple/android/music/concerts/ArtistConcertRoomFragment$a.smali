.class public final Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->PageContent(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$a;->a:Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget p1, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->d:I

    .line 27
    .line 28
    iget-object p1, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$a;->b:Lz0/t0;

    .line 29
    .line 30
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    move-object v0, p1

    .line 35
    check-cast v0, Lcom/apple/android/music/concerts/c;

    .line 36
    .line 37
    const p1, 0x40160342

    .line 38
    .line 39
    .line 40
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 41
    .line 42
    .line 43
    iget-object v7, p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment$a;->a:Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;

    .line 44
    .line 45
    invoke-interface {v4, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 54
    .line 55
    if-nez p0, :cond_2

    .line 56
    .line 57
    if-ne p1, p2, :cond_3

    .line 58
    .line 59
    :cond_2
    new-instance v5, Lcom/apple/android/music/concerts/a;

    .line 60
    .line 61
    const-class v8, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;

    .line 62
    .line 63
    const-string v9, "onLockupClicked"

    .line 64
    .line 65
    const/4 v6, 0x3

    .line 66
    const-string v10, "onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 67
    .line 68
    const/4 v11, 0x0

    .line 69
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    move-object p1, v5

    .line 76
    :cond_3
    check-cast p1, Lvi/g;

    .line 77
    .line 78
    invoke-interface {v4}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    move-object v1, p1

    .line 82
    check-cast v1, Loi/q;

    .line 83
    .line 84
    const p0, 0x40160ae6

    .line 85
    .line 86
    .line 87
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    invoke-interface {v4, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    if-nez p0, :cond_4

    .line 99
    .line 100
    if-ne p1, p2, :cond_5

    .line 101
    .line 102
    :cond_4
    new-instance v5, Lcom/apple/android/music/concerts/b;

    .line 103
    .line 104
    const-class v8, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;

    .line 105
    .line 106
    const-string v9, "onLockupLongClicked"

    .line 107
    .line 108
    const/4 v6, 0x3

    .line 109
    const-string v10, "onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V"

    .line 110
    .line 111
    const/4 v11, 0x0

    .line 112
    invoke-direct/range {v5 .. v11}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    move-object p1, v5

    .line 119
    :cond_5
    check-cast p1, Lvi/g;

    .line 120
    .line 121
    invoke-interface {v4}, Lz0/n;->J()V

    .line 122
    .line 123
    .line 124
    move-object v2, p1

    .line 125
    check-cast v2, Loi/q;

    .line 126
    .line 127
    const/4 v5, 0x0

    .line 128
    move-object v3, v7

    .line 129
    invoke-static/range {v0 .. v5}, Lk8/i;->a(Lcom/apple/android/music/concerts/c;Loi/q;Loi/q;Ljava/lang/Object;Lz0/n;I)V

    .line 130
    .line 131
    .line 132
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0
.end method
