.class public final LXb/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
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

.field public final synthetic c:I

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lz1/Q;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LH0/h;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lz1/X;ILoi/l;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXb/o;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LXb/o;->b:Lz1/X;

    .line 7
    .line 8
    iput p3, p0, LXb/o;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LXb/o;->d:Loi/l;

    .line 11
    .line 12
    iput-object p5, p0, LXb/o;->e:LH0/h;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LS/v;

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
    move-result p3

    .line 11
    const-string v0, "$this$BoxWithConstraints"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 v0, p3, 0x6

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v1

    .line 30
    :goto_0
    or-int/2addr p3, v0

    .line 31
    :cond_1
    and-int/lit8 p3, p3, 0x13

    .line 32
    .line 33
    const/16 v0, 0x12

    .line 34
    .line 35
    if-ne p3, v0, :cond_3

    .line 36
    .line 37
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    if-nez p3, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    :goto_1
    invoke-static {p2}, Lz1/U;->a(Lz0/n;)Lz1/T;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {p1}, LS/v;->c()J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    const p3, 0x2d46b46b

    .line 57
    .line 58
    .line 59
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    iget-object p3, p0, LXb/o;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    iget-object v0, p0, LXb/o;->b:Lz1/X;

    .line 69
    .line 70
    invoke-interface {p2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    or-int/2addr p3, v0

    .line 75
    invoke-interface {p2, v3, v4}, Lz0/n;->f(J)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    or-int/2addr p3, v0

    .line 80
    iget v0, p0, LXb/o;->c:I

    .line 81
    .line 82
    invoke-interface {p2, v0}, Lz0/n;->e(I)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    or-int/2addr p3, v0

    .line 87
    invoke-interface {p2, v1}, Lz0/n;->e(I)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    or-int/2addr p3, v0

    .line 92
    iget-object v0, p0, LXb/o;->d:Loi/l;

    .line 93
    .line 94
    invoke-interface {p2, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    or-int/2addr p3, v1

    .line 99
    invoke-interface {p2, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    or-int/2addr p3, v1

    .line 104
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    if-nez p3, :cond_4

    .line 109
    .line 110
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 111
    .line 112
    if-ne v1, p3, :cond_5

    .line 113
    .line 114
    :cond_4
    invoke-interface {p1}, LS/v;->c()J

    .line 115
    .line 116
    .line 117
    move-result-wide v6

    .line 118
    iget v5, p0, LXb/o;->c:I

    .line 119
    .line 120
    const/16 v8, 0x3c8

    .line 121
    .line 122
    iget-object v3, p0, LXb/o;->a:Ljava/lang/String;

    .line 123
    .line 124
    iget-object v4, p0, LXb/o;->b:Lz1/X;

    .line 125
    .line 126
    invoke-static/range {v2 .. v8}, Lz1/T;->a(Lz1/T;Ljava/lang/String;Lz1/X;IJI)Lz1/Q;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    move-object v1, p1

    .line 135
    check-cast v1, Ljava/lang/String;

    .line 136
    .line 137
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_5
    check-cast v1, Ljava/lang/String;

    .line 141
    .line 142
    invoke-interface {p2}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    const/4 p1, 0x0

    .line 146
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iget-object p0, p0, LXb/o;->e:LH0/h;

    .line 151
    .line 152
    invoke-virtual {p0, v1, p2, p1}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0
.end method
