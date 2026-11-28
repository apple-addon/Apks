.class public final Lp1/z1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp1/z1$a;
    }
.end annotation


# instance fields
.field public final synthetic a:LUj/d;

.field public final synthetic b:Lz0/E0;

.field public final synthetic c:Lz0/U0;

.field public final synthetic d:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lp1/K0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Landroid/view/View;


# direct methods
.method public constructor <init>(LUj/d;Lz0/E0;Lz0/U0;Lkotlin/jvm/internal/F;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/z1;->a:LUj/d;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/z1;->b:Lz0/E0;

    .line 7
    .line 8
    iput-object p3, p0, Lp1/z1;->c:Lz0/U0;

    .line 9
    .line 10
    iput-object p4, p0, Lp1/z1;->d:Lkotlin/jvm/internal/F;

    .line 11
    .line 12
    iput-object p5, p0, Lp1/z1;->e:Landroid/view/View;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 10

    .line 1
    sget-object v0, Lp1/z1$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    aget p2, v0, p2

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x1

    .line 11
    packed-switch p2, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance p0, Lai/n;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p0

    .line 20
    :pswitch_0
    iget-object p0, p0, Lp1/z1;->c:Lz0/U0;

    .line 21
    .line 22
    invoke-virtual {p0}, Lz0/U0;->z()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    iget-object p0, p0, Lp1/z1;->c:Lz0/U0;

    .line 27
    .line 28
    iget-object p1, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter p1

    .line 31
    :try_start_0
    iput-boolean v1, p0, Lz0/U0;->u:Z

    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    monitor-exit p1

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    move-object p0, v0

    .line 39
    monitor-exit p1

    .line 40
    throw p0

    .line 41
    :pswitch_2
    iget-object p1, p0, Lp1/z1;->b:Lz0/E0;

    .line 42
    .line 43
    const/4 p2, 0x0

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    iget-object p1, p1, Lz0/E0;->b:Lz0/g0;

    .line 47
    .line 48
    iget-object v2, p1, Lz0/g0;->a:Ljava/lang/Object;

    .line 49
    .line 50
    monitor-enter v2

    .line 51
    :try_start_1
    iget-object v3, p1, Lz0/g0;->a:Ljava/lang/Object;

    .line 52
    .line 53
    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 54
    :try_start_2
    iget-boolean v4, p1, Lz0/g0;->d:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    .line 56
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 57
    if-eqz v4, :cond_0

    .line 58
    .line 59
    :goto_0
    monitor-exit v2

    .line 60
    goto :goto_3

    .line 61
    :cond_0
    :try_start_4
    iget-object v3, p1, Lz0/g0;->b:Ljava/util/ArrayList;

    .line 62
    .line 63
    iget-object v4, p1, Lz0/g0;->c:Ljava/util/ArrayList;

    .line 64
    .line 65
    iput-object v4, p1, Lz0/g0;->b:Ljava/util/ArrayList;

    .line 66
    .line 67
    iput-object v3, p1, Lz0/g0;->c:Ljava/util/ArrayList;

    .line 68
    .line 69
    iput-boolean v1, p1, Lz0/g0;->d:Z

    .line 70
    .line 71
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    move v4, p2

    .line 76
    :goto_1
    if-ge v4, p1, :cond_1

    .line 77
    .line 78
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    check-cast v5, Lkotlin/coroutines/Continuation;

    .line 83
    .line 84
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    invoke-interface {v5, v6}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    add-int/2addr v4, v1

    .line 90
    goto :goto_1

    .line 91
    :catchall_1
    move-exception v0

    .line 92
    move-object p0, v0

    .line 93
    goto :goto_2

    .line 94
    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 95
    .line 96
    .line 97
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catchall_2
    move-exception v0

    .line 101
    move-object p0, v0

    .line 102
    monitor-exit v3

    .line 103
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 104
    :goto_2
    monitor-exit v2

    .line 105
    throw p0

    .line 106
    :cond_2
    :goto_3
    iget-object p0, p0, Lp1/z1;->c:Lz0/U0;

    .line 107
    .line 108
    iget-object p1, p0, Lz0/U0;->d:Ljava/lang/Object;

    .line 109
    .line 110
    monitor-enter p1

    .line 111
    :try_start_5
    iget-boolean v1, p0, Lz0/U0;->u:Z

    .line 112
    .line 113
    if-eqz v1, :cond_3

    .line 114
    .line 115
    iput-boolean p2, p0, Lz0/U0;->u:Z

    .line 116
    .line 117
    invoke-virtual {p0}, Lz0/U0;->B()LNj/j;

    .line 118
    .line 119
    .line 120
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 121
    goto :goto_4

    .line 122
    :catchall_3
    move-exception v0

    .line 123
    move-object p0, v0

    .line 124
    goto :goto_5

    .line 125
    :cond_3
    :goto_4
    monitor-exit p1

    .line 126
    if-eqz v0, :cond_4

    .line 127
    .line 128
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    .line 130
    check-cast v0, LNj/l;

    .line 131
    .line 132
    invoke-virtual {v0, p0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_4
    :pswitch_3
    return-void

    .line 136
    :goto_5
    monitor-exit p1

    .line 137
    throw p0

    .line 138
    :pswitch_4
    iget-object p2, p0, Lp1/z1;->a:LUj/d;

    .line 139
    .line 140
    sget-object v2, LNj/I;->UNDISPATCHED:LNj/I;

    .line 141
    .line 142
    new-instance v3, Lp1/z1$b;

    .line 143
    .line 144
    iget-object v4, p0, Lp1/z1;->d:Lkotlin/jvm/internal/F;

    .line 145
    .line 146
    iget-object v5, p0, Lp1/z1;->c:Lz0/U0;

    .line 147
    .line 148
    iget-object v8, p0, Lp1/z1;->e:Landroid/view/View;

    .line 149
    .line 150
    const/4 v9, 0x0

    .line 151
    move-object v7, p0

    .line 152
    move-object v6, p1

    .line 153
    invoke-direct/range {v3 .. v9}, Lp1/z1$b;-><init>(Lkotlin/jvm/internal/F;Lz0/U0;Landroidx/lifecycle/C;Lp1/z1;Landroid/view/View;Lkotlin/coroutines/Continuation;)V

    .line 154
    .line 155
    .line 156
    invoke-static {p2, v0, v2, v3, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    nop

    .line 161
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method
