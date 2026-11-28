.class public final synthetic LU5/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, LU5/Q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/Q;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LU5/Q;->b:Ljava/lang/String;

    .line 3
    .line 4
    iget p0, p0, LU5/Q;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LV/M;

    .line 10
    .line 11
    sget p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->e:I

    .line 12
    .line 13
    const-string p0, "$this$StackedGridScreen"

    .line 14
    .line 15
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, LE1/K;

    .line 19
    .line 20
    const/16 v2, 0x8

    .line 21
    .line 22
    invoke-direct {p0, v2}, LE1/K;-><init>(I)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$c;

    .line 26
    .line 27
    invoke-direct {v2, v1}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment$c;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v1, LH0/h;

    .line 31
    .line 32
    const v3, 0x1b96dc29

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, v3, v2, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x5

    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-static {p1, v2, p0, v1, v0}, LV/M;->c(LV/M;Ljava/lang/String;Loi/l;LH0/h;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 47
    .line 48
    const-string p0, "_connection"

    .line 49
    .line 50
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string p0, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 54
    .line 55
    invoke-interface {p1, p0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    :try_start_0
    invoke-interface {p0, v0, v1}, Lo5/c;->J(ILjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance p1, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-interface {p0}, Lo5/c;->H0()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_0

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-interface {p0, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-interface {p0, v0}, Lo5/c;->n0(I)J

    .line 79
    .line 80
    .line 81
    move-result-wide v2

    .line 82
    long-to-int v2, v2

    .line 83
    invoke-static {v2}, LU5/X;->f(I)LM5/C$b;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    new-instance v3, LU5/z$b;

    .line 88
    .line 89
    const-string v4, "id"

    .line 90
    .line 91
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const-string v4, "state"

    .line 95
    .line 96
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object v1, v3, LU5/z$b;->a:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v2, v3, LU5/z$b;->b:LM5/C$b;

    .line 105
    .line 106
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :catchall_0
    move-exception p1

    .line 111
    goto :goto_1

    .line 112
    :cond_0
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 113
    .line 114
    .line 115
    return-object p1

    .line 116
    :goto_1
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 117
    .line 118
    .line 119
    throw p1

    .line 120
    nop

    .line 121
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
