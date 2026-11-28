.class public final Lb0/Q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lb0/R0;


# instance fields
.field public final a:Lp1/a1;

.field public b:Lb0/S0;

.field public c:LT0/o;


# direct methods
.method public constructor <init>(Lp1/a1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/Q0;->a:Lp1/a1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Lb0/S0;
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/Q0;->b:Lb0/S0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "keyboardActions"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final b(I)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x5

    .line 3
    const/4 v2, 0x6

    .line 4
    const/4 v3, 0x2

    .line 5
    const/4 v4, 0x1

    .line 6
    const/4 v5, 0x7

    .line 7
    if-ne p1, v5, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lb0/Q0;->a()Lb0/S0;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    iget-object v6, v6, Lb0/S0;->a:Loi/l;

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    if-ne p1, v3, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lb0/Q0;->a()Lb0/S0;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    iget-object v6, v6, Lb0/S0;->b:Loi/l;

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    if-ne p1, v2, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Lb0/Q0;->a()Lb0/S0;

    .line 28
    .line 29
    .line 30
    move-result-object v6

    .line 31
    iget-object v6, v6, Lb0/S0;->c:Loi/l;

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_2
    if-ne p1, v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lb0/Q0;->a()Lb0/S0;

    .line 37
    .line 38
    .line 39
    :goto_0
    move-object v6, v0

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    const/4 v6, 0x3

    .line 42
    if-ne p1, v6, :cond_4

    .line 43
    .line 44
    invoke-virtual {p0}, Lb0/Q0;->a()Lb0/S0;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    iget-object v6, v6, Lb0/S0;->d:Loi/l;

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/4 v6, 0x4

    .line 52
    if-ne p1, v6, :cond_5

    .line 53
    .line 54
    invoke-virtual {p0}, Lb0/Q0;->a()Lb0/S0;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    iget-object v6, v6, Lb0/S0;->e:Loi/l;

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_5
    if-ne p1, v4, :cond_6

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_6
    if-nez p1, :cond_d

    .line 65
    .line 66
    :goto_1
    goto :goto_0

    .line 67
    :goto_2
    if-eqz v6, :cond_7

    .line 68
    .line 69
    invoke-interface {v6, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    return v4

    .line 73
    :cond_7
    const-string v6, "focusManager"

    .line 74
    .line 75
    if-ne p1, v2, :cond_9

    .line 76
    .line 77
    iget-object p0, p0, Lb0/Q0;->c:LT0/o;

    .line 78
    .line 79
    if-eqz p0, :cond_8

    .line 80
    .line 81
    invoke-interface {p0, v4}, LT0/o;->d(I)Z

    .line 82
    .line 83
    .line 84
    return v4

    .line 85
    :cond_8
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw v0

    .line 89
    :cond_9
    if-ne p1, v1, :cond_b

    .line 90
    .line 91
    iget-object p0, p0, Lb0/Q0;->c:LT0/o;

    .line 92
    .line 93
    if-eqz p0, :cond_a

    .line 94
    .line 95
    invoke-interface {p0, v3}, LT0/o;->d(I)Z

    .line 96
    .line 97
    .line 98
    return v4

    .line 99
    :cond_a
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    throw v0

    .line 103
    :cond_b
    if-ne p1, v5, :cond_c

    .line 104
    .line 105
    iget-object p0, p0, Lb0/Q0;->a:Lp1/a1;

    .line 106
    .line 107
    if-eqz p0, :cond_c

    .line 108
    .line 109
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 110
    .line 111
    .line 112
    return v4

    .line 113
    :cond_c
    const/4 p0, 0x0

    .line 114
    return p0

    .line 115
    :cond_d
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 116
    .line 117
    const-string p1, "invalid ImeAction"

    .line 118
    .line 119
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    throw p0
.end method
