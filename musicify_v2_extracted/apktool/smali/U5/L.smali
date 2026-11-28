.class public final synthetic LU5/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LU5/L;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/L;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LU5/L;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LU5/L;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lw1/L;

    .line 7
    .line 8
    const-string v0, "$this$semantics"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LU5/L;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Lkotlin/jvm/internal/B;

    .line 16
    .line 17
    iget-boolean v0, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 18
    .line 19
    iget-object p0, p0, LU5/L;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Landroid/content/Context;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const v0, 0x7f140910

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const v0, 0x7f140b7f

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    invoke-static {p0, p1}, Lw1/H;->p(Ljava/lang/String;Lw1/L;)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_0
    iget-object v0, p0, LU5/L;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Ljava/lang/String;

    .line 55
    .line 56
    iget-object p0, p0, LU5/L;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Ljava/lang/String;

    .line 59
    .line 60
    check-cast p1, Lo5/a;

    .line 61
    .line 62
    const-string v1, "_connection"

    .line 63
    .line 64
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "DELETE FROM cached_recommendation WHERE parentId = ? AND type = ?"

    .line 68
    .line 69
    invoke-interface {p1, v1}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const/4 v1, 0x1

    .line 74
    :try_start_0
    invoke-interface {p1, v1, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const/4 v0, 0x2

    .line 78
    invoke-interface {p1, v0, p0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {p1}, Lo5/c;->H0()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 85
    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    :catchall_0
    move-exception p0

    .line 91
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 92
    .line 93
    .line 94
    throw p0

    .line 95
    :pswitch_1
    check-cast p1, LU/E;

    .line 96
    .line 97
    const-string v0, "$this$LazyColumn"

    .line 98
    .line 99
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, LU5/L;->b:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v0, Loi/l;

    .line 105
    .line 106
    if-eqz v0, :cond_1

    .line 107
    .line 108
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    :cond_1
    iget-object p0, p0, LU5/L;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast p0, Loi/l;

    .line 114
    .line 115
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_2
    iget-object v0, p0, LU5/L;->c:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    .line 124
    .line 125
    check-cast p1, Ljava/lang/Boolean;

    .line 126
    .line 127
    iget-object p0, p0, LU5/L;->b:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast p0, Landroidx/lifecycle/MediatorLiveData;

    .line 130
    .line 131
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->a(Landroidx/lifecycle/MediatorLiveData;Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;Ljava/lang/Boolean;)Lkotlin/Unit;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    return-object p0

    .line 136
    :pswitch_3
    check-cast p1, Lo5/a;

    .line 137
    .line 138
    const-string v0, "_connection"

    .line 139
    .line 140
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, LU5/L;->b:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, LU5/S;

    .line 146
    .line 147
    iget-object v0, v0, LU5/S;->c:LU5/S$b;

    .line 148
    .line 149
    iget-object p0, p0, LU5/L;->c:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast p0, LU5/z;

    .line 152
    .line 153
    invoke-virtual {v0, p1, p0}, Landroidx/room/e;->handle(Lo5/a;Ljava/lang/Object;)I

    .line 154
    .line 155
    .line 156
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    return-object p0

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
