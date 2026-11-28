.class public final Lw0/o6;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw0/o6$a;
    }
.end annotation


# static fields
.field public static final a:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/V0;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, LK/V0;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lz0/E1;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lw0/o6;->a:Lz0/E1;

    .line 14
    .line 15
    return-void
.end method

.method public static final a(Ly0/V;Lz0/n;)Lz1/X;
    .locals 1

    .line 1
    sget-object v0, Lw0/o6;->a:Lz0/E1;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lw0/n6;

    .line 8
    .line 9
    sget-object v0, Lw0/o6$a;->a:[I

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    aget p0, v0, p0

    .line 16
    .line 17
    packed-switch p0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    new-instance p0, Lai/n;

    .line 21
    .line 22
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :pswitch_0
    iget-object p0, p1, Lw0/n6;->D:Lz1/X;

    .line 27
    .line 28
    return-object p0

    .line 29
    :pswitch_1
    iget-object p0, p1, Lw0/n6;->C:Lz1/X;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_2
    iget-object p0, p1, Lw0/n6;->B:Lz1/X;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_3
    iget-object p0, p1, Lw0/n6;->A:Lz1/X;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_4
    iget-object p0, p1, Lw0/n6;->z:Lz1/X;

    .line 39
    .line 40
    return-object p0

    .line 41
    :pswitch_5
    iget-object p0, p1, Lw0/n6;->y:Lz1/X;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_6
    iget-object p0, p1, Lw0/n6;->x:Lz1/X;

    .line 45
    .line 46
    return-object p0

    .line 47
    :pswitch_7
    iget-object p0, p1, Lw0/n6;->w:Lz1/X;

    .line 48
    .line 49
    return-object p0

    .line 50
    :pswitch_8
    iget-object p0, p1, Lw0/n6;->v:Lz1/X;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_9
    iget-object p0, p1, Lw0/n6;->u:Lz1/X;

    .line 54
    .line 55
    return-object p0

    .line 56
    :pswitch_a
    iget-object p0, p1, Lw0/n6;->t:Lz1/X;

    .line 57
    .line 58
    return-object p0

    .line 59
    :pswitch_b
    iget-object p0, p1, Lw0/n6;->s:Lz1/X;

    .line 60
    .line 61
    return-object p0

    .line 62
    :pswitch_c
    iget-object p0, p1, Lw0/n6;->r:Lz1/X;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_d
    iget-object p0, p1, Lw0/n6;->q:Lz1/X;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_e
    iget-object p0, p1, Lw0/n6;->p:Lz1/X;

    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_f
    iget-object p0, p1, Lw0/n6;->o:Lz1/X;

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_10
    iget-object p0, p1, Lw0/n6;->n:Lz1/X;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_11
    iget-object p0, p1, Lw0/n6;->m:Lz1/X;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_12
    iget-object p0, p1, Lw0/n6;->l:Lz1/X;

    .line 81
    .line 82
    return-object p0

    .line 83
    :pswitch_13
    iget-object p0, p1, Lw0/n6;->k:Lz1/X;

    .line 84
    .line 85
    return-object p0

    .line 86
    :pswitch_14
    iget-object p0, p1, Lw0/n6;->j:Lz1/X;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_15
    iget-object p0, p1, Lw0/n6;->i:Lz1/X;

    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_16
    iget-object p0, p1, Lw0/n6;->h:Lz1/X;

    .line 93
    .line 94
    return-object p0

    .line 95
    :pswitch_17
    iget-object p0, p1, Lw0/n6;->g:Lz1/X;

    .line 96
    .line 97
    return-object p0

    .line 98
    :pswitch_18
    iget-object p0, p1, Lw0/n6;->f:Lz1/X;

    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_19
    iget-object p0, p1, Lw0/n6;->e:Lz1/X;

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_1a
    iget-object p0, p1, Lw0/n6;->d:Lz1/X;

    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_1b
    iget-object p0, p1, Lw0/n6;->c:Lz1/X;

    .line 108
    .line 109
    return-object p0

    .line 110
    :pswitch_1c
    iget-object p0, p1, Lw0/n6;->b:Lz1/X;

    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_1d
    iget-object p0, p1, Lw0/n6;->a:Lz1/X;

    .line 114
    .line 115
    return-object p0

    .line 116
    nop

    .line 117
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
