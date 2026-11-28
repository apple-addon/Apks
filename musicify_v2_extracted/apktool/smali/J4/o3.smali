.class public final synthetic LJ4/o3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;
.implements LM0/e;
.implements Lcom/google/android/material/tabs/c$b;
.implements LDh/e;
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/o3;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/o3;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, LJ4/o3;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 7
    .line 8
    iget-object p0, p0, LJ4/o3;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/settings/fragment/e;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    invoke-virtual {v0, p1, v1}, LKa/c;->t(Lcom/apple/android/medialibrary/results/l;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->u1()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object p0, p0, LJ4/o3;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 25
    .line 26
    check-cast p1, Ljava/lang/Throwable;

    .line 27
    .line 28
    invoke-static {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->b(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 3

    .line 1
    iget-object p0, p0, LJ4/o3;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/common/ReactionsFragment;

    .line 4
    .line 5
    const-string v0, "  "

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez p2, :cond_1

    .line 9
    .line 10
    const p2, 0x7f14085e

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getAllReactions()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p1, p0}, Lcom/google/android/material/tabs/TabLayout$g;->b(Ljava/lang/CharSequence;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionList()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    add-int/lit8 p2, p2, -0x1

    .line 66
    .line 67
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getReactionToListMap()Ljava/util/Map;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Ljava/util/ArrayList;

    .line 86
    .line 87
    if-eqz p0, :cond_2

    .line 88
    .line 89
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p1, p0}, Lcom/google/android/material/tabs/TabLayout$g;->b(Ljava/lang/CharSequence;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public dispose()V
    .locals 2

    .line 1
    iget-object p0, p0, LJ4/o3;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Loi/p;

    .line 4
    .line 5
    sget-object v0, LM0/n;->c:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LM0/n;->h:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Iterable;

    .line 11
    .line 12
    check-cast v1, Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v1, p0}, Lbi/v;->q0(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sput-object p0, LM0/n;->h:Ljava/lang/Object;

    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    monitor-exit v0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p0

    .line 25
    monitor-exit v0

    .line 26
    throw p0
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LJ4/b2;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iget-object v0, p1, LJ4/b2;->H:LJ4/A1$b$b;

    .line 8
    .line 9
    iget-object v1, p1, LJ4/b2;->G:LJ4/A1$b;

    .line 10
    .line 11
    iget-object p0, p0, LJ4/o3;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Ljava/lang/String;

    .line 14
    .line 15
    invoke-interface {v0, v1, p3, p0}, LJ4/A1$b$b;->q(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    new-instance v0, LJ4/Z1;

    .line 20
    .line 21
    invoke-direct {v0, p1, p2, p0}, LJ4/Z1;-><init>(LJ4/b2;LJ4/q2$e;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance p0, LJ4/U1;

    .line 25
    .line 26
    invoke-direct {p0, p1}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, v0, p0}, LZf/o;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 30
    .line 31
    .line 32
    return-object p3
.end method

.method public onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/E0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/o3;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->j(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lcom/apple/android/music/E0;Lcom/airbnb/epoxy/l$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
