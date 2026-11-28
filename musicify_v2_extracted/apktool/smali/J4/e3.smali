.class public final synthetic LJ4/e3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/n4;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ILJ4/n4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LJ4/e3;->a:LJ4/n4;

    .line 5
    .line 6
    iput p1, p0, LJ4/e3;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/e3;->a:LJ4/n4;

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LJ4/n4;->h(I)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x22

    .line 10
    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, v2}, LJ4/n4;->h(I)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/16 v1, -0x64

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    iget p0, p0, LJ4/e3;->b:I

    .line 24
    .line 25
    if-eq p0, v1, :cond_9

    .line 26
    .line 27
    const/4 v1, -0x1

    .line 28
    if-eq p0, v1, :cond_7

    .line 29
    .line 30
    if-eq p0, v3, :cond_5

    .line 31
    .line 32
    const/16 v1, 0x64

    .line 33
    .line 34
    if-eq p0, v1, :cond_3

    .line 35
    .line 36
    const/16 v1, 0x65

    .line 37
    .line 38
    if-eq p0, v1, :cond_1

    .line 39
    .line 40
    const-string v0, "onAdjustVolume: Ignoring unknown direction: "

    .line 41
    .line 42
    invoke-static {p0, v0}, LA3/f;->f(ILjava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-virtual {v0, v2}, LJ4/n4;->h(I)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-eqz p0, :cond_2

    .line 51
    .line 52
    invoke-virtual {v0}, LJ4/n4;->p0()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    xor-int/2addr p0, v3

    .line 57
    invoke-virtual {v0, v3, p0}, LJ4/n4;->o(IZ)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    invoke-virtual {v0}, LJ4/n4;->p0()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    xor-int/2addr p0, v3

    .line 66
    invoke-virtual {v0, p0}, LJ4/n4;->D(Z)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    invoke-virtual {v0, v2}, LJ4/n4;->h(I)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    const/4 v1, 0x0

    .line 75
    if-eqz p0, :cond_4

    .line 76
    .line 77
    invoke-virtual {v0, v3, v1}, LJ4/n4;->o(IZ)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    invoke-virtual {v0, v1}, LJ4/n4;->D(Z)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_5
    invoke-virtual {v0, v2}, LJ4/n4;->h(I)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-eqz p0, :cond_6

    .line 90
    .line 91
    invoke-virtual {v0, v3}, LJ4/n4;->q(I)V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_6
    invoke-virtual {v0}, LJ4/n4;->G()V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_7
    invoke-virtual {v0, v2}, LJ4/n4;->h(I)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-eqz p0, :cond_8

    .line 104
    .line 105
    invoke-virtual {v0, v3}, LJ4/n4;->z(I)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_8
    invoke-virtual {v0}, LJ4/n4;->p()V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_9
    invoke-virtual {v0, v2}, LJ4/n4;->h(I)Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-eqz p0, :cond_a

    .line 118
    .line 119
    invoke-virtual {v0, v3, v3}, LJ4/n4;->o(IZ)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_a
    invoke-virtual {v0, v3}, LJ4/n4;->D(Z)V

    .line 124
    .line 125
    .line 126
    return-void
.end method
