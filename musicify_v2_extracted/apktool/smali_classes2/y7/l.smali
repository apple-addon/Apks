.class public final Ly7/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LD7/g;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Ly7/v;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Ly7/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ly7/l;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ly7/l;->a:Ly7/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LD7/g;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const-string p0, "kind"

    .line 11
    .line 12
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const p0, 0x6a119c8f

    .line 16
    .line 17
    .line 18
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 19
    .line 20
    .line 21
    const p0, 0x1da3a4d8

    .line 22
    .line 23
    .line 24
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, LD7/g$a;->a:LD7/g$a;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    const p0, -0x764935ad

    .line 36
    .line 37
    .line 38
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 39
    .line 40
    .line 41
    new-instance v0, Ly7/v;

    .line 42
    .line 43
    const p0, 0x7f060421

    .line 44
    .line 45
    .line 46
    invoke-static {p2, p0}, Lu1/a;->a(Lz0/n;I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    sget-wide v4, LV0/y;->e:J

    .line 51
    .line 52
    const p0, 0x7f140185

    .line 53
    .line 54
    .line 55
    invoke-static {p2, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    const v1, 0x7f08063e

    .line 60
    .line 61
    .line 62
    invoke-direct/range {v0 .. v6}, Ly7/v;-><init>(IJJLjava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p2}, Lz0/n;->J()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    sget-object p0, LD7/g$b;->a:LD7/g$b;

    .line 70
    .line 71
    invoke-virtual {p1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_1

    .line 76
    .line 77
    const p0, -0x764912f2

    .line 78
    .line 79
    .line 80
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 81
    .line 82
    .line 83
    new-instance v0, Ly7/v;

    .line 84
    .line 85
    const p0, 0x7f060422

    .line 86
    .line 87
    .line 88
    invoke-static {p2, p0}, Lu1/a;->a(Lz0/n;I)J

    .line 89
    .line 90
    .line 91
    move-result-wide v2

    .line 92
    sget-wide v4, LV0/y;->e:J

    .line 93
    .line 94
    const p0, 0x7f1407d8

    .line 95
    .line 96
    .line 97
    invoke-static {p2, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    const v1, 0x7f080641

    .line 102
    .line 103
    .line 104
    invoke-direct/range {v0 .. v6}, Ly7/v;-><init>(IJJLjava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-interface {p2}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    :goto_0
    invoke-interface {p2}, Lz0/n;->J()V

    .line 111
    .line 112
    .line 113
    invoke-interface {p2}, Lz0/n;->J()V

    .line 114
    .line 115
    .line 116
    return-object v0

    .line 117
    :cond_1
    const p0, -0x76493a2c    # -4.4000943E-33f

    .line 118
    .line 119
    .line 120
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 121
    .line 122
    .line 123
    invoke-interface {p2}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    new-instance p0, Lai/n;

    .line 127
    .line 128
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 129
    .line 130
    .line 131
    throw p0
.end method
