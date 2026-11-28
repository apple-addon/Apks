.class public final LRe/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/D0;Lcom/google/android/gms/internal/measurement/X;LRe/D0;)V
    .locals 0

    const/4 p3, 0x1

    iput p3, p0, LRe/z;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/z;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/z;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LRe/v;LRe/w1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/z;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/z;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/z;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LRe/z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/z;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LRe/D0;

    .line 9
    .line 10
    iget-object v1, v0, LRe/D0;->b:LRe/C0;

    .line 11
    .line 12
    iget-object v2, v1, LRe/C0;->a:LRe/R0;

    .line 13
    .line 14
    iget-object v3, v2, LRe/R0;->k:LRe/O0;

    .line 15
    .line 16
    invoke-static {v3}, LRe/R0;->h(LRe/x1;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3}, LRe/O0;->g()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LRe/z;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lcom/google/android/gms/internal/measurement/X;

    .line 25
    .line 26
    iget-object v2, v2, LRe/R0;->j:LRe/m0;

    .line 27
    .line 28
    new-instance v3, Landroid/os/Bundle;

    .line 29
    .line 30
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v4, "package_name"

    .line 34
    .line 35
    iget-object v0, v0, LRe/D0;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v3, v4, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :try_start_0
    invoke-interface {p0, v3}, Lcom/google/android/gms/internal/measurement/X;->o(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    if-nez p0, :cond_0

    .line 45
    .line 46
    invoke-static {v2}, LRe/R0;->h(LRe/x1;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, v2, LRe/m0;->f:LRe/o0;

    .line 50
    .line 51
    const-string v0, "Install Referrer Service returned a null response"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, LRe/o0;->b(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catch_0
    move-exception p0

    .line 58
    invoke-static {v2}, LRe/R0;->h(LRe/x1;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    iget-object v0, v2, LRe/m0;->f:LRe/o0;

    .line 66
    .line 67
    const-string v2, "Exception occurred while retrieving the Install Referrer"

    .line 68
    .line 69
    invoke-virtual {v0, p0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_0
    :goto_0
    iget-object p0, v1, LRe/C0;->a:LRe/R0;

    .line 73
    .line 74
    iget-object p0, p0, LRe/R0;->k:LRe/O0;

    .line 75
    .line 76
    invoke-static {p0}, LRe/R0;->h(LRe/x1;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, LRe/O0;->g()V

    .line 80
    .line 81
    .line 82
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 83
    .line 84
    const-string v0, "Unexpected call on client side"

    .line 85
    .line 86
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p0

    .line 90
    :pswitch_0
    iget-object v0, p0, LRe/z;->b:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast v0, LRe/w1;

    .line 93
    .line 94
    invoke-interface {v0}, LRe/w1;->f()LRe/e;

    .line 95
    .line 96
    .line 97
    invoke-static {}, LRe/e;->g()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_1

    .line 102
    .line 103
    iget-object v0, p0, LRe/z;->b:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, LRe/w1;

    .line 106
    .line 107
    invoke-interface {v0}, LRe/w1;->k()LRe/O0;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0, p0}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 112
    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_1
    iget-object v0, p0, LRe/z;->c:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, LRe/v;

    .line 118
    .line 119
    iget-wide v0, v0, LRe/v;->c:J

    .line 120
    .line 121
    const-wide/16 v2, 0x0

    .line 122
    .line 123
    cmp-long v0, v0, v2

    .line 124
    .line 125
    if-eqz v0, :cond_2

    .line 126
    .line 127
    const/4 v0, 0x1

    .line 128
    goto :goto_1

    .line 129
    :cond_2
    const/4 v0, 0x0

    .line 130
    :goto_1
    iget-object v1, p0, LRe/z;->c:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v1, LRe/v;

    .line 133
    .line 134
    iput-wide v2, v1, LRe/v;->c:J

    .line 135
    .line 136
    if-eqz v0, :cond_3

    .line 137
    .line 138
    iget-object p0, p0, LRe/z;->c:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast p0, LRe/v;

    .line 141
    .line 142
    invoke-virtual {p0}, LRe/v;->c()V

    .line 143
    .line 144
    .line 145
    :cond_3
    :goto_2
    return-void

    .line 146
    nop

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
