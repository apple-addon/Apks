.class public final Lk8/t1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Loi/l;

.field public final synthetic c:LSb/B3;


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/l;LSb/B3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/t1;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/t1;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/t1;->c:LSb/B3;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    move-object v6, p3

    .line 10
    check-cast v6, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    and-int/lit8 p4, p3, 0x6

    .line 19
    .line 20
    if-nez p4, :cond_1

    .line 21
    .line 22
    invoke-interface {v6, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x2

    .line 31
    :goto_0
    or-int/2addr p1, p3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move p1, p3

    .line 34
    :goto_1
    and-int/lit8 p3, p3, 0x30

    .line 35
    .line 36
    if-nez p3, :cond_3

    .line 37
    .line 38
    invoke-interface {v6, p2}, Lz0/n;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    if-eqz p3, :cond_2

    .line 43
    .line 44
    const/16 p3, 0x20

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 p3, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr p1, p3

    .line 50
    :cond_3
    and-int/lit16 p3, p1, 0x93

    .line 51
    .line 52
    const/16 p4, 0x92

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    const/4 v1, 0x1

    .line 56
    if-eq p3, p4, :cond_4

    .line 57
    .line 58
    move p3, v1

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    move p3, v0

    .line 61
    :goto_3
    and-int/2addr p1, v1

    .line 62
    invoke-interface {v6, p1, p3}, Lz0/n;->s(IZ)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_8

    .line 67
    .line 68
    iget-object p1, p0, Lk8/t1;->a:Ljava/util/List;

    .line 69
    .line 70
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lj8/C;

    .line 75
    .line 76
    const p3, 0x588dce05

    .line 77
    .line 78
    .line 79
    invoke-interface {v6, p3}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    const p3, 0x135f7550

    .line 83
    .line 84
    .line 85
    invoke-interface {v6, p3}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    iget-object p3, p0, Lk8/t1;->b:Loi/l;

    .line 89
    .line 90
    invoke-interface {v6, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result p4

    .line 94
    invoke-interface {v6, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    or-int/2addr p4, v2

    .line 99
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    if-nez p4, :cond_5

    .line 104
    .line 105
    sget-object p4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    if-ne v2, p4, :cond_6

    .line 108
    .line 109
    :cond_5
    new-instance v2, Lk8/s1;

    .line 110
    .line 111
    invoke-direct {v2, p3, p1}, Lk8/s1;-><init>(Loi/l;Lj8/C;)V

    .line 112
    .line 113
    .line 114
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_6
    check-cast v2, Loi/a;

    .line 118
    .line 119
    invoke-interface {v6}, Lz0/n;->J()V

    .line 120
    .line 121
    .line 122
    iget-object p0, p0, Lk8/t1;->c:LSb/B3;

    .line 123
    .line 124
    iget-object p0, p0, LSb/B3;->a:Ljava/util/List;

    .line 125
    .line 126
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 127
    .line 128
    .line 129
    move-result p0

    .line 130
    sub-int/2addr p0, v1

    .line 131
    if-ge p2, p0, :cond_7

    .line 132
    .line 133
    move v3, v1

    .line 134
    goto :goto_4

    .line 135
    :cond_7
    move v3, v0

    .line 136
    :goto_4
    const/4 v7, 0x0

    .line 137
    const/16 v8, 0x32

    .line 138
    .line 139
    const/4 v1, 0x0

    .line 140
    const/4 v4, 0x0

    .line 141
    const/4 v5, 0x0

    .line 142
    move-object v0, p1

    .line 143
    invoke-static/range {v0 .. v8}, Lk8/q1;->a(Lj8/C;Lb1/d;Loi/a;ZZZLz0/n;II)V

    .line 144
    .line 145
    .line 146
    invoke-interface {v6}, Lz0/n;->J()V

    .line 147
    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_8
    invoke-interface {v6}, Lz0/n;->I()V

    .line 151
    .line 152
    .line 153
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0
.end method
