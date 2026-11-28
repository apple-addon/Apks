.class public final LN5/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LZf/q;LNj/l;I)V
    .locals 0

    iput p3, p0, LN5/x;->a:I

    packed-switch p3, :pswitch_data_0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LN5/x;->b:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LN5/x;->c:Ljava/lang/Object;

    return-void

    :pswitch_0
    if-eqz p1, :cond_0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN5/x;->b:Ljava/lang/Object;

    iput-object p2, p0, LN5/x;->c:Ljava/lang/Object;

    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "futureToObserve"

    invoke-static {p1}, Lkotlin/jvm/internal/l;->j(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 7
    const-class p1, Lkotlin/jvm/internal/l;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->k(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    .line 8
    throw p0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Lle/h0;Lle/s;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LN5/x;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LN5/x;->b:Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, LN5/x;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, LN5/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN5/x;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lle/h0;

    .line 9
    .line 10
    iget v1, v0, Lle/h0;->b:I

    .line 11
    .line 12
    iget-object p0, p0, LN5/x;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Lle/s;

    .line 15
    .line 16
    if-lez v1, :cond_1

    .line 17
    .line 18
    iget-object v1, v0, Lle/h0;->c:Landroid/os/Bundle;

    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const-string v2, "ConnectionlessLifecycleHelper"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-virtual {p0, v1}, Lle/c0;->c(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget v1, v0, Lle/h0;->b:I

    .line 34
    .line 35
    const/4 v2, 0x2

    .line 36
    if-lt v1, v2, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lle/s;->f()V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget v1, v0, Lle/h0;->b:I

    .line 42
    .line 43
    const/4 v2, 0x3

    .line 44
    if-lt v1, v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Lle/s;->d()V

    .line 47
    .line 48
    .line 49
    :cond_3
    iget v0, v0, Lle/h0;->b:I

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    if-lt v0, v1, :cond_4

    .line 53
    .line 54
    invoke-virtual {p0}, Lle/s;->g()V

    .line 55
    .line 56
    .line 57
    :cond_4
    return-void

    .line 58
    :pswitch_0
    iget-object v0, p0, LN5/x;->b:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, LZf/q;

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iget-object p0, p0, LN5/x;->c:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p0, LNj/l;

    .line 69
    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    const/4 v0, 0x0

    .line 73
    invoke-virtual {p0, v0}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_5
    :try_start_0
    invoke-static {v0}, LT1/b;->r(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0, v0}, LNj/l;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :catch_0
    move-exception v0

    .line 86
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p0, v0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :goto_1
    return-void

    .line 100
    :cond_6
    new-instance p0, Lai/i;

    .line 101
    .line 102
    invoke-direct {p0}, Lai/i;-><init>()V

    .line 103
    .line 104
    .line 105
    const-class v0, Lkotlin/jvm/internal/l;

    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->k(Ljava/lang/RuntimeException;Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p0

    .line 115
    :pswitch_1
    iget-object v0, p0, LN5/x;->b:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, LZf/q;

    .line 118
    .line 119
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    iget-object p0, p0, LN5/x;->c:Ljava/lang/Object;

    .line 124
    .line 125
    check-cast p0, LNj/l;

    .line 126
    .line 127
    if-eqz v1, :cond_7

    .line 128
    .line 129
    const/4 v0, 0x0

    .line 130
    invoke-virtual {p0, v0}, LNj/l;->q(Ljava/lang/Throwable;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_7
    :try_start_1
    invoke-static {v0}, LN5/p0;->b(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    invoke-virtual {p0, v0}, LNj/l;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1

    .line 139
    .line 140
    .line 141
    goto :goto_2

    .line 142
    :catch_1
    move-exception v0

    .line 143
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {p0, v0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :goto_2
    return-void

    .line 158
    nop

    .line 159
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
