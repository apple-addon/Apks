.class public final Lb9/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lb9/x;

.field public final synthetic b:Lw0/W4;


# direct methods
.method public constructor <init>(Lb9/x;Lw0/W4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/z;->a:Lb9/x;

    .line 5
    .line 6
    iput-object p2, p0, Lb9/z;->b:Lw0/W4;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LS/A;

    .line 3
    .line 4
    move-object/from16 v11, p2

    .line 5
    .line 6
    check-cast v11, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v1, p3

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const-string v2, "$this$PreferenceCard"

    .line 17
    .line 18
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    and-int/lit8 v0, v1, 0x11

    .line 22
    .line 23
    const/16 v1, 0x10

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-interface {v11}, Lz0/n;->I()V

    .line 35
    .line 36
    .line 37
    goto :goto_5

    .line 38
    :cond_1
    :goto_0
    const v0, 0x7f140b17

    .line 39
    .line 40
    .line 41
    invoke-static {v11, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    iget-object v0, p0, Lb9/z;->a:Lb9/x;

    .line 46
    .line 47
    iget-object v1, v0, Lb9/x;->g:Lz0/C0;

    .line 48
    .line 49
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/lang/String;

    .line 54
    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    :goto_1
    move v4, v1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/4 v1, 0x0

    .line 61
    goto :goto_1

    .line 62
    :goto_2
    iget-object v1, v0, Lb9/x;->g:Lz0/C0;

    .line 63
    .line 64
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Ljava/lang/String;

    .line 69
    .line 70
    const v3, 0x24bcdd01

    .line 71
    .line 72
    .line 73
    invoke-interface {v11, v3}, Lz0/n;->P(I)V

    .line 74
    .line 75
    .line 76
    if-nez v1, :cond_3

    .line 77
    .line 78
    const/4 p0, 0x0

    .line 79
    :goto_3
    move-object v8, p0

    .line 80
    goto :goto_4

    .line 81
    :cond_3
    const v1, -0x7df08ac8

    .line 82
    .line 83
    .line 84
    invoke-interface {v11, v1}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v11, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    invoke-interface {v11}, Lz0/n;->A()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-nez v1, :cond_4

    .line 96
    .line 97
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 98
    .line 99
    if-ne v3, v1, :cond_5

    .line 100
    .line 101
    :cond_4
    new-instance v3, Lb9/y;

    .line 102
    .line 103
    iget-object p0, p0, Lb9/z;->b:Lw0/W4;

    .line 104
    .line 105
    const/4 v1, 0x0

    .line 106
    invoke-direct {v3, v0, v1, p0}, Lb9/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v11, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_5
    move-object p0, v3

    .line 113
    check-cast p0, Loi/a;

    .line 114
    .line 115
    invoke-interface {v11}, Lz0/n;->J()V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :goto_4
    invoke-interface {v11}, Lz0/n;->J()V

    .line 120
    .line 121
    .line 122
    const/4 v12, 0x0

    .line 123
    const/16 v13, 0x375

    .line 124
    .line 125
    const/4 v1, 0x0

    .line 126
    const/4 v3, 0x0

    .line 127
    const/4 v5, 0x0

    .line 128
    const/4 v6, 0x0

    .line 129
    const/4 v7, 0x0

    .line 130
    const/4 v9, 0x0

    .line 131
    const/4 v10, 0x0

    .line 132
    invoke-static/range {v1 .. v13}, LSb/S4;->a(LO0/i;Ljava/lang/String;Ljava/lang/String;ZZZZLoi/a;LH0/h;LH0/h;Lz0/n;II)V

    .line 133
    .line 134
    .line 135
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0
.end method
