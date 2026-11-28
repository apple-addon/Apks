.class public final synthetic LL0/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LL0/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LL0/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LL0/i;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LL0/i;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, LL0/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LO4/s;

    .line 7
    .line 8
    const-string v0, "backStackEntry"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p1, LO4/s;->b:LO4/G;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v0, v1

    .line 20
    :goto_0
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget-object v2, p1, LO4/s;->h:LR4/c;

    .line 24
    .line 25
    invoke-virtual {v2}, LR4/c;->a()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    iget-object v4, p0, LL0/i;->c:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v4, LO4/L;

    .line 32
    .line 33
    iget-object v5, p0, LL0/i;->d:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v5, LO4/S$a;

    .line 36
    .line 37
    iget-object p0, p0, LL0/i;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p0, LO4/S;

    .line 40
    .line 41
    invoke-virtual {p0, v0, v3, v4, v5}, LO4/S;->c(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)LO4/G;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-nez v3, :cond_2

    .line 46
    .line 47
    :goto_1
    move-object p1, v1

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    invoke-virtual {v3, v0}, LO4/G;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    invoke-virtual {p0}, LO4/S;->b()LO4/U;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-virtual {v2}, LR4/c;->a()Landroid/os/Bundle;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v3, p1}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p0, v3, p1}, LO4/U;->a(LO4/G;Landroid/os/Bundle;)LO4/s;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    :goto_2
    return-object p1

    .line 73
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 74
    .line 75
    iget-object p1, p0, LL0/i;->b:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast p1, LL0/l;

    .line 78
    .line 79
    iget-object v0, p1, LL0/l;->b:LF/K;

    .line 80
    .line 81
    iget-object v1, p0, LL0/i;->c:Ljava/lang/Object;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, LF/V;->a(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_4

    .line 88
    .line 89
    iget-object v0, p1, LL0/l;->a:Ljava/util/Map;

    .line 90
    .line 91
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    iget-object v0, p1, LL0/l;->b:LF/K;

    .line 95
    .line 96
    iget-object p0, p0, LL0/i;->d:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, LL0/r;

    .line 99
    .line 100
    invoke-virtual {v0, v1, p0}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    new-instance v0, LL0/k;

    .line 104
    .line 105
    invoke-direct {v0, p1, v1, p0}, LL0/k;-><init>(LL0/l;Ljava/lang/Object;LL0/r;)V

    .line 106
    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string p1, "Key "

    .line 112
    .line 113
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string p1, " was used multiple times "

    .line 120
    .line 121
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 129
    .line 130
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    throw p1

    .line 138
    nop

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
