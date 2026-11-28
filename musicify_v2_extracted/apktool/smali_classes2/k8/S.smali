.class public final Lk8/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LN8/d;

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;


# direct methods
.method public constructor <init>(LN8/d;Ljava/util/List;Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/d;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Ljava/lang/String;",
            "I",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/S;->a:LN8/d;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/S;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/S;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lk8/S;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lk8/S;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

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
    const-string v0, "$this$item"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_0
    const p1, 0x435d3693

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lk8/S;->a:LN8/d;

    .line 40
    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    iget-object p3, p0, Lk8/S;->b:Ljava/util/List;

    .line 44
    .line 45
    check-cast p3, Ljava/util/Collection;

    .line 46
    .line 47
    if-eqz p3, :cond_5

    .line 48
    .line 49
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 50
    .line 51
    .line 52
    move-result p3

    .line 53
    if-eqz p3, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    const p3, 0x435d44f9

    .line 57
    .line 58
    .line 59
    invoke-interface {p2, p3}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    iget-object p3, p0, Lk8/S;->c:Ljava/lang/String;

    .line 63
    .line 64
    invoke-interface {p2, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iget v1, p0, Lk8/S;->d:I

    .line 69
    .line 70
    invoke-interface {p2, v1}, Lz0/n;->e(I)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    or-int/2addr v0, v1

    .line 75
    iget-object v4, p0, Lk8/S;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 76
    .line 77
    invoke-interface {p2, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    or-int/2addr v0, v1

    .line 82
    invoke-interface {p2, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    or-int/2addr p1, v0

    .line 87
    invoke-interface {p2}, Lz0/n;->A()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-nez p1, :cond_3

    .line 92
    .line 93
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 94
    .line 95
    if-ne v0, p1, :cond_4

    .line 96
    .line 97
    :cond_3
    new-instance v1, Lk8/Q;

    .line 98
    .line 99
    iget v3, p0, Lk8/S;->d:I

    .line 100
    .line 101
    const/4 v6, 0x0

    .line 102
    iget-object v2, p0, Lk8/S;->c:Ljava/lang/String;

    .line 103
    .line 104
    iget-object v5, p0, Lk8/S;->a:LN8/d;

    .line 105
    .line 106
    invoke-direct/range {v1 .. v6}, Lk8/Q;-><init>(Ljava/lang/String;ILcom/apple/android/music/mediaapi/models/internals/Relationship;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {p2, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    move-object v0, v1

    .line 113
    :cond_4
    check-cast v0, Loi/p;

    .line 114
    .line 115
    invoke-interface {p2}, Lz0/n;->J()V

    .line 116
    .line 117
    .line 118
    invoke-static {p3, v0, p2}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 119
    .line 120
    .line 121
    :cond_5
    :goto_1
    invoke-interface {p2}, Lz0/n;->J()V

    .line 122
    .line 123
    .line 124
    sget-object p0, LO0/i$a;->a:LO0/i$a;

    .line 125
    .line 126
    sget-object p1, LRb/n;->c:Lz0/E1;

    .line 127
    .line 128
    invoke-interface {p2, p1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    check-cast p1, Lbc/l;

    .line 133
    .line 134
    iget p1, p1, Lbc/l;->h:F

    .line 135
    .line 136
    invoke-static {p0, p1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    invoke-static {p0, p2}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 141
    .line 142
    .line 143
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0
.end method
