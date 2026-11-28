.class public final LBa/I;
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
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/I;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput-object p2, p0, LBa/I;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v7, p2

    .line 4
    check-cast v7, Lz0/n;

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
    const-string p3, "$this$AppleMaterialDropdownMenu"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v7}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v7}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, LBa/I;->a:Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    if-eqz p2, :cond_4

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    check-cast p2, LBa/C$d;

    .line 51
    .line 52
    new-instance p3, LBa/G;

    .line 53
    .line 54
    invoke-direct {p3, p2}, LBa/G;-><init>(LBa/C$d;)V

    .line 55
    .line 56
    .line 57
    const v0, 0x73b3c01b

    .line 58
    .line 59
    .line 60
    const/4 v1, 0x1

    .line 61
    invoke-static {v0, v1, p3, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const p3, -0x71f301a9

    .line 66
    .line 67
    .line 68
    invoke-interface {v7, p3}, Lz0/n;->P(I)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v7, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    iget-object v2, p0, LBa/I;->b:Lz0/t0;

    .line 76
    .line 77
    invoke-interface {v7, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    or-int/2addr p3, v3

    .line 82
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    if-nez p3, :cond_2

    .line 87
    .line 88
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 89
    .line 90
    if-ne v3, p3, :cond_3

    .line 91
    .line 92
    :cond_2
    new-instance v3, LBa/F;

    .line 93
    .line 94
    const/4 p3, 0x0

    .line 95
    invoke-direct {v3, p2, p3, v2}, LBa/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v7, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_3
    check-cast v3, Loi/a;

    .line 102
    .line 103
    invoke-interface {v7}, Lz0/n;->J()V

    .line 104
    .line 105
    .line 106
    new-instance p3, LBa/H;

    .line 107
    .line 108
    invoke-direct {p3, p2}, LBa/H;-><init>(LBa/C$d;)V

    .line 109
    .line 110
    .line 111
    const p2, 0x4dbdbf78    # 3.9793024E8f

    .line 112
    .line 113
    .line 114
    invoke-static {p2, v1, p3, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    const/16 v8, 0xc06

    .line 119
    .line 120
    const/16 v9, 0x1f4

    .line 121
    .line 122
    const/4 v2, 0x0

    .line 123
    const/4 v4, 0x0

    .line 124
    const/4 v5, 0x0

    .line 125
    const/4 v6, 0x0

    .line 126
    move-object v1, v3

    .line 127
    move-object v3, p2

    .line 128
    invoke-static/range {v0 .. v9}, Lw0/r;->b(LH0/h;Loi/a;LO0/i$a;LH0/h;ZLw0/b2;LS/T0;Lz0/n;II)V

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0
.end method
