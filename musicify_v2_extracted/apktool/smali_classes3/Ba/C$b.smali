.class public final LBa/C$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LBa/C;->d(Ljava/lang/String;ILz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lz1/X;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz1/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/C$b;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LBa/C$b;->b:Lz1/X;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LS/v;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$BoxWithConstraints"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p3, p2, 0x6

    .line 18
    .line 19
    if-nez p3, :cond_1

    .line 20
    .line 21
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    const/4 p3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p3, 0x2

    .line 30
    :goto_0
    or-int/2addr p2, p3

    .line 31
    :cond_1
    and-int/lit8 p2, p2, 0x13

    .line 32
    .line 33
    const/16 p3, 0x12

    .line 34
    .line 35
    if-ne p2, p3, :cond_3

    .line 36
    .line 37
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-interface {v4}, Lz0/n;->I()V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    :goto_1
    invoke-static {v4}, Lz1/U;->a(Lz0/n;)Lz1/T;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const p2, 0x163dcddf

    .line 53
    .line 54
    .line 55
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p0, LBa/C$b;->a:Ljava/lang/String;

    .line 59
    .line 60
    invoke-interface {v4, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p3

    .line 64
    iget-object v2, p0, LBa/C$b;->b:Lz1/X;

    .line 65
    .line 66
    invoke-interface {v4, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    or-int/2addr p3, v0

    .line 71
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-nez p3, :cond_4

    .line 76
    .line 77
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 78
    .line 79
    if-ne v0, p3, :cond_5

    .line 80
    .line 81
    :cond_4
    const-wide/16 v9, 0x0

    .line 82
    .line 83
    const/16 v11, 0x3f4

    .line 84
    .line 85
    iget-object v6, p0, LBa/C$b;->a:Ljava/lang/String;

    .line 86
    .line 87
    const/4 v8, 0x0

    .line 88
    move-object v7, v2

    .line 89
    invoke-static/range {v5 .. v11}, Lz1/T;->a(Lz1/T;Ljava/lang/String;Lz1/X;IJI)Lz1/Q;

    .line 90
    .line 91
    .line 92
    move-result-object p3

    .line 93
    const/16 v0, 0x20

    .line 94
    .line 95
    iget-wide v5, p3, Lz1/Q;->c:J

    .line 96
    .line 97
    shr-long v0, v5, v0

    .line 98
    .line 99
    long-to-int p3, v0

    .line 100
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-interface {v4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_5
    check-cast v0, Ljava/lang/Number;

    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    invoke-interface {v4}, Lz0/n;->J()V

    .line 114
    .line 115
    .line 116
    invoke-interface {p1}, LS/v;->c()J

    .line 117
    .line 118
    .line 119
    move-result-wide v0

    .line 120
    invoke-static {v0, v1}, LO1/a;->h(J)I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-le v3, p1, :cond_6

    .line 125
    .line 126
    const p1, -0x4e8129fd

    .line 127
    .line 128
    .line 129
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 130
    .line 131
    .line 132
    sget-object v0, LBa/C;->a:LBa/C;

    .line 133
    .line 134
    const/16 v5, 0xc00

    .line 135
    .line 136
    iget-object v1, p0, LBa/C$b;->a:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual/range {v0 .. v5}, LBa/C;->m(Ljava/lang/String;Lz1/X;ILz0/n;I)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v4}, Lz0/n;->J()V

    .line 142
    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_6
    const p0, -0x4e7f6fff

    .line 146
    .line 147
    .line 148
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 149
    .line 150
    .line 151
    sget-object p0, LBa/C;->a:LBa/C;

    .line 152
    .line 153
    const/16 p1, 0x180

    .line 154
    .line 155
    invoke-virtual {p0, p2, v2, v4, p1}, LBa/C;->n(Ljava/lang/String;Lz1/X;Lz0/n;I)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v4}, Lz0/n;->J()V

    .line 159
    .line 160
    .line 161
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 162
    .line 163
    return-object p0
.end method
