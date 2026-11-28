.class public final synthetic Lcom/google/android/gms/internal/cast/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/internal/cast/v1;

.field public final synthetic b:Lcom/google/android/gms/internal/cast/k3;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/internal/cast/v1;Lcom/google/android/gms/internal/cast/k3;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/cast/V0;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/cast/V0;->b:Lcom/google/android/gms/internal/cast/k3;

    .line 7
    .line 8
    iput p3, p0, Lcom/google/android/gms/internal/cast/V0;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onSuccess(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/V0;->a:Lcom/google/android/gms/internal/cast/v1;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/google/android/gms/internal/cast/V0;->b:Lcom/google/android/gms/internal/cast/k3;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/google/android/gms/internal/cast/k3;->r(Lcom/google/android/gms/internal/cast/k3;)Lcom/google/android/gms/internal/cast/j3;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 23
    .line 24
    .line 25
    iget-object v1, p1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 26
    .line 27
    check-cast v1, Lcom/google/android/gms/internal/cast/k3;

    .line 28
    .line 29
    iget-object v2, v0, Lcom/google/android/gms/internal/cast/v1;->d:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/cast/k3;->u(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 35
    .line 36
    .line 37
    iget-object v1, p1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 38
    .line 39
    check-cast v1, Lcom/google/android/gms/internal/cast/k3;

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/cast/k3;->v(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget-object v1, v0, Lcom/google/android/gms/internal/cast/v1;->e:Ljava/lang/Long;

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v1

    .line 52
    long-to-int v1, v1

    .line 53
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->e()V

    .line 54
    .line 55
    .line 56
    iget-object v2, p1, Lcom/google/android/gms/internal/cast/H6;->b:Lcom/google/android/gms/internal/cast/K6;

    .line 57
    .line 58
    check-cast v2, Lcom/google/android/gms/internal/cast/k3;

    .line 59
    .line 60
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/cast/k3;->w(I)V

    .line 61
    .line 62
    .line 63
    :cond_1
    invoke-virtual {p1}, Lcom/google/android/gms/internal/cast/H6;->g()Lcom/google/android/gms/internal/cast/K6;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Lcom/google/android/gms/internal/cast/k3;

    .line 68
    .line 69
    iget v1, v0, Lcom/google/android/gms/internal/cast/v1;->i:I

    .line 70
    .line 71
    add-int/lit8 v2, v1, -0x1

    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    if-eqz v1, :cond_5

    .line 75
    .line 76
    iget p0, p0, Lcom/google/android/gms/internal/cast/V0;->c:I

    .line 77
    .line 78
    add-int/lit8 p0, p0, -0x1

    .line 79
    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    const/4 v1, 0x1

    .line 83
    if-eq v2, v1, :cond_2

    .line 84
    .line 85
    new-instance v1, LEd/a;

    .line 86
    .line 87
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    sget-object v2, LEd/e;->VERY_LOW:LEd/e;

    .line 92
    .line 93
    invoke-direct {v1, p0, p1, v2, v3}, LEd/a;-><init>(Ljava/lang/Integer;Ljava/lang/Object;LEd/e;LEd/b;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_2
    new-instance v1, LEd/a;

    .line 98
    .line 99
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    sget-object v2, LEd/e;->DEFAULT:LEd/e;

    .line 104
    .line 105
    invoke-direct {v1, p0, p1, v2, v3}, LEd/a;-><init>(Ljava/lang/Integer;Ljava/lang/Object;LEd/e;LEd/b;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    new-instance v1, LEd/a;

    .line 110
    .line 111
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    sget-object v2, LEd/e;->VERY_LOW:LEd/e;

    .line 116
    .line 117
    invoke-direct {v1, p0, p1, v2, v3}, LEd/a;-><init>(Ljava/lang/Integer;Ljava/lang/Object;LEd/e;LEd/b;)V

    .line 118
    .line 119
    .line 120
    :goto_0
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    const-string p1, "analytics event: %s"

    .line 125
    .line 126
    sget-object v2, Lcom/google/android/gms/internal/cast/v1;->j:Lge/b;

    .line 127
    .line 128
    invoke-virtual {v2, p1, p0}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iget-object p0, v0, Lcom/google/android/gms/internal/cast/v1;->g:LEd/h;

    .line 132
    .line 133
    if-eqz p0, :cond_4

    .line 134
    .line 135
    check-cast p0, LHd/x;

    .line 136
    .line 137
    new-instance p1, LHd/w;

    .line 138
    .line 139
    const/4 v0, 0x0

    .line 140
    invoke-direct {p1, v0}, LHd/w;-><init>(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v1, p1}, LHd/x;->a(LEd/a;LEd/j;)V

    .line 144
    .line 145
    .line 146
    :cond_4
    :goto_1
    return-void

    .line 147
    :cond_5
    throw v3
.end method
