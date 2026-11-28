.class public final Lle/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LTe/k;

.field public final synthetic b:Lle/O;


# direct methods
.method public constructor <init>(Lle/O;LTe/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lle/N;->a:LTe/k;

    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lle/N;->b:Lle/O;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lle/N;->b:Lle/O;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lle/N;->a:LTe/k;

    .line 7
    .line 8
    iget-object v1, p0, LTe/k;->b:Lje/b;

    .line 9
    .line 10
    invoke-virtual {v1}, Lje/b;->a0()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_5

    .line 15
    .line 16
    iget-object p0, p0, LTe/k;->c:Lne/F;

    .line 17
    .line 18
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lne/F;->c:Lje/b;

    .line 22
    .line 23
    invoke-virtual {v1}, Lje/b;->a0()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    new-instance v2, Ljava/lang/Exception;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/Exception;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "Sign-in succeeded with resolve account failure: "

    .line 39
    .line 40
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    iget-object p0, v0, Lle/O;->l:Lle/B;

    .line 44
    .line 45
    invoke-virtual {p0, v1}, Lle/B;->b(Lje/b;)V

    .line 46
    .line 47
    .line 48
    iget-object p0, v0, Lle/O;->k:LSe/f;

    .line 49
    .line 50
    invoke-interface {p0}, Lke/a$f;->j()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    iget-object v1, v0, Lle/O;->l:Lle/B;

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    iget-object p0, p0, Lne/F;->b:Landroid/os/IBinder;

    .line 58
    .line 59
    if-nez p0, :cond_1

    .line 60
    .line 61
    move-object v4, v2

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    sget v3, Lne/i$a;->f:I

    .line 64
    .line 65
    const-string v3, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 66
    .line 67
    invoke-interface {p0, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    instance-of v5, v4, Lne/i;

    .line 72
    .line 73
    if-eqz v5, :cond_2

    .line 74
    .line 75
    check-cast v4, Lne/i;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    new-instance v4, Lne/i0;

    .line 79
    .line 80
    invoke-direct {v4, p0, v3}, LIe/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    if-eqz v4, :cond_4

    .line 87
    .line 88
    iget-object p0, v0, Lle/O;->i:Ljava/util/Set;

    .line 89
    .line 90
    if-nez p0, :cond_3

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    iput-object v4, v1, Lle/B;->c:Lne/i;

    .line 94
    .line 95
    iput-object p0, v1, Lle/B;->d:Ljava/util/Set;

    .line 96
    .line 97
    iget-boolean v2, v1, Lle/B;->e:Z

    .line 98
    .line 99
    if-eqz v2, :cond_6

    .line 100
    .line 101
    iget-object v1, v1, Lle/B;->a:Lke/a$f;

    .line 102
    .line 103
    invoke-interface {v1, v4, p0}, Lke/a$f;->h(Lne/i;Ljava/util/Set;)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    :goto_1
    new-instance p0, Ljava/lang/Exception;

    .line 108
    .line 109
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 110
    .line 111
    .line 112
    new-instance p0, Lje/b;

    .line 113
    .line 114
    const/4 v3, 0x4

    .line 115
    invoke-direct {p0, v3, v2, v2}, Lje/b;-><init>(ILandroid/app/PendingIntent;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, p0}, Lle/B;->b(Lje/b;)V

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    iget-object p0, v0, Lle/O;->l:Lle/B;

    .line 123
    .line 124
    invoke-virtual {p0, v1}, Lle/B;->b(Lje/b;)V

    .line 125
    .line 126
    .line 127
    :cond_6
    :goto_2
    iget-object p0, v0, Lle/O;->k:LSe/f;

    .line 128
    .line 129
    invoke-interface {p0}, Lke/a$f;->j()V

    .line 130
    .line 131
    .line 132
    return-void
.end method
