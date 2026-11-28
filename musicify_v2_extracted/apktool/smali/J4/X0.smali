.class public final synthetic LJ4/X0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LC3/o;
.implements LDh/e;
.implements Lcom/airbnb/epoxy/g0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/X0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/X0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LJ4/X0;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 10

    .line 1
    iget v0, p0, LJ4/X0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/util/Map;

    .line 7
    .line 8
    iget-object v0, p0, LJ4/X0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/common/O;

    .line 11
    .line 12
    iget-object v1, v0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 15
    .line 16
    .line 17
    move-result-wide v2

    .line 18
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/util/List;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lv6/a$a;

    .line 45
    .line 46
    new-instance v3, Lcom/apple/android/music/common/K;

    .line 47
    .line 48
    invoke-direct {v3}, Lcom/apple/android/music/common/K;-><init>()V

    .line 49
    .line 50
    .line 51
    iget-wide v4, v2, Lv6/a$a;->d:J

    .line 52
    .line 53
    iput-wide v4, v3, Lcom/apple/android/music/common/K;->a:J

    .line 54
    .line 55
    iget-object v6, v0, Lcom/apple/android/music/common/O;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 56
    .line 57
    iput-object v6, v3, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 58
    .line 59
    iget-wide v6, v2, Lv6/a$a;->e:J

    .line 60
    .line 61
    const-wide/16 v8, 0x0

    .line 62
    .line 63
    cmp-long v2, v6, v8

    .line 64
    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    iput-wide v6, v3, Lcom/apple/android/music/common/K;->g:J

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_0
    iput-wide v4, v3, Lcom/apple/android/music/common/K;->g:J

    .line 71
    .line 72
    :goto_1
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    iput v2, v3, Lcom/apple/android/music/common/K;->c:I

    .line 77
    .line 78
    iget-object v2, v0, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_1
    iget-object p0, p0, LJ4/X0;->c:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast p0, Ljava/util/concurrent/CountDownLatch;

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :pswitch_0
    check-cast p1, LR3/z;

    .line 93
    .line 94
    iget-object v0, p0, LJ4/X0;->b:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v0, LR3/z$a;

    .line 97
    .line 98
    iget v1, v0, LR3/z$a;->a:I

    .line 99
    .line 100
    iget-object p0, p0, LJ4/X0;->c:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast p0, LR3/t;

    .line 103
    .line 104
    iget-object v0, v0, LR3/z$a;->b:LR3/v$b;

    .line 105
    .line 106
    invoke-interface {p1, v1, v0, p0}, LR3/z;->l(ILR3/v$b;LR3/t;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/Y0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object v0, p0, LJ4/X0;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Ljava/util/List;

    .line 8
    .line 9
    iget-object p0, p0, LJ4/X0;->c:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 12
    .line 13
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->d(Ljava/util/List;Lcom/apple/android/music/search2/SearchLandingEpoxyController;Lcom/apple/android/music/Y0;Lcom/airbnb/epoxy/l$a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/X0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LJ4/e1;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    iget-object p0, p0, LJ4/X0;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lz3/w;

    .line 13
    .line 14
    invoke-virtual {p0, v1, v2}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    iget-object v0, v0, LJ4/e1;->c:LJ4/z1;

    .line 19
    .line 20
    invoke-interface {p1, v0, p2, p0}, LJ4/r;->e1(LJ4/q;ILandroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
