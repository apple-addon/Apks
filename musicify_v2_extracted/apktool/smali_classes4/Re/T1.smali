.class public final LRe/T1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LRe/T1;->a:I

    .line 2
    .line 3
    iput-object p3, p0, LRe/T1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p1, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LRe/T1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/T1;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroid/view/View;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    iget-object p0, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Landroidx/appcompat/widget/b;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sub-int/2addr v2, v0

    .line 27
    div-int/lit8 v2, v2, 0x2

    .line 28
    .line 29
    sub-int/2addr v1, v2

    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0, v1, v0}, Landroid/widget/HorizontalScrollView;->smoothScrollTo(II)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Landroidx/appcompat/widget/b;->a:LRe/T1;

    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_0
    iget-object v0, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, LRe/n3;

    .line 41
    .line 42
    monitor-enter v0

    .line 43
    :try_start_0
    iget-object v1, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, LRe/n3;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    iput-boolean v2, v1, LRe/n3;->a:Z

    .line 49
    .line 50
    iget-object v1, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, LRe/n3;

    .line 53
    .line 54
    iget-object v1, v1, LRe/n3;->c:LRe/K2;

    .line 55
    .line 56
    invoke-virtual {v1}, LRe/K2;->w()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_0

    .line 61
    .line 62
    iget-object v1, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v1, LRe/n3;

    .line 65
    .line 66
    iget-object v1, v1, LRe/n3;->c:LRe/K2;

    .line 67
    .line 68
    invoke-virtual {v1}, LRe/u1;->j()LRe/m0;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 73
    .line 74
    const-string v2, "Connected to remote service"

    .line 75
    .line 76
    invoke-virtual {v1, v2}, LRe/o0;->b(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v1, LRe/n3;

    .line 82
    .line 83
    iget-object v1, v1, LRe/n3;->c:LRe/K2;

    .line 84
    .line 85
    iget-object p0, p0, LRe/T1;->b:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, LRe/U;

    .line 88
    .line 89
    invoke-virtual {v1}, LRe/O;->g()V

    .line 90
    .line 91
    .line 92
    iput-object p0, v1, LRe/K2;->d:LRe/U;

    .line 93
    .line 94
    invoke-virtual {v1}, LRe/K2;->A()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, LRe/K2;->z()V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :catchall_0
    move-exception p0

    .line 102
    goto :goto_1

    .line 103
    :cond_0
    :goto_0
    monitor-exit v0

    .line 104
    return-void

    .line 105
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    throw p0

    .line 107
    :pswitch_1
    iget-object v0, p0, LRe/T1;->b:Ljava/lang/Object;

    .line 108
    .line 109
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 110
    .line 111
    monitor-enter v0

    .line 112
    :try_start_1
    iget-object v1, p0, LRe/T1;->b:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 115
    .line 116
    iget-object v2, p0, LRe/T1;->c:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v2, LRe/I1;

    .line 119
    .line 120
    iget-object v2, v2, LRe/u1;->a:LRe/R0;

    .line 121
    .line 122
    iget-object v3, v2, LRe/R0;->g:LRe/j;

    .line 123
    .line 124
    invoke-virtual {v2}, LRe/R0;->o()LRe/b0;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-virtual {v2}, LRe/b0;->p()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    sget-object v4, LRe/I;->Y:LRe/S;

    .line 136
    .line 137
    invoke-virtual {v3, v2, v4}, LRe/j;->r(Ljava/lang/String;LRe/S;)Z

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 146
    .line 147
    .line 148
    :try_start_2
    iget-object p0, p0, LRe/T1;->b:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast p0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 151
    .line 152
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 153
    .line 154
    .line 155
    monitor-exit v0

    .line 156
    return-void

    .line 157
    :catchall_1
    move-exception p0

    .line 158
    goto :goto_2

    .line 159
    :catchall_2
    move-exception v1

    .line 160
    iget-object p0, p0, LRe/T1;->b:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast p0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 163
    .line 164
    invoke-virtual {p0}, Ljava/lang/Object;->notify()V

    .line 165
    .line 166
    .line 167
    throw v1

    .line 168
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 169
    throw p0

    .line 170
    nop

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
