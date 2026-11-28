.class public final LTa/j0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTa/j0;->b(LTa/q;LTa/m;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTa/j0$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LTa/e;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "LO1/f;",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:LTa/q;

.field public final synthetic c:LTa/m;


# direct methods
.method public constructor <init>(Lkotlin/Pair;LTa/q;LTa/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "LO1/f;",
            "LO1/f;",
            ">;",
            "LTa/q;",
            "LTa/m;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTa/j0$b;->a:Lkotlin/Pair;

    .line 5
    .line 6
    iput-object p2, p0, LTa/j0$b;->b:LTa/q;

    .line 7
    .line 8
    iput-object p3, p0, LTa/j0$b;->c:LTa/m;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LTa/e;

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
    const-string v0, "state"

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
    const/4 v2, 0x4

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    move v0, v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v0, v1

    .line 31
    :goto_0
    or-int/2addr p3, v0

    .line 32
    :cond_1
    and-int/lit8 p3, p3, 0x13

    .line 33
    .line 34
    const/16 v0, 0x12

    .line 35
    .line 36
    if-ne p3, v0, :cond_3

    .line 37
    .line 38
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 39
    .line 40
    .line 41
    move-result p3

    .line 42
    if-nez p3, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :goto_1
    sget-object p3, LTa/j0$b$a;->a:[I

    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    aget p1, p3, p1

    .line 56
    .line 57
    iget-object p3, p0, LTa/j0$b;->a:Lkotlin/Pair;

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    const/4 v3, 0x0

    .line 61
    if-eq p1, v0, :cond_6

    .line 62
    .line 63
    if-eq p1, v1, :cond_5

    .line 64
    .line 65
    const/4 v0, 0x3

    .line 66
    if-eq p1, v0, :cond_5

    .line 67
    .line 68
    if-ne p1, v2, :cond_4

    .line 69
    .line 70
    const p0, 0x55c81d10

    .line 71
    .line 72
    .line 73
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p2}, Lz0/n;->J()V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    const p0, 0x5558c58b

    .line 81
    .line 82
    .line 83
    invoke-interface {p2, p0}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    invoke-interface {p2}, Lz0/n;->J()V

    .line 87
    .line 88
    .line 89
    new-instance p0, Lai/n;

    .line 90
    .line 91
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw p0

    .line 95
    :cond_5
    const p1, 0x55c4bbd9

    .line 96
    .line 97
    .line 98
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 99
    .line 100
    .line 101
    iget-object p0, p0, LTa/j0$b;->c:LTa/m;

    .line 102
    .line 103
    invoke-static {p3, p0, p2, v3}, LUa/B;->c(Lkotlin/Pair;LTa/m;Lz0/n;I)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p2}, Lz0/n;->J()V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_6
    const p1, 0x55c09885

    .line 111
    .line 112
    .line 113
    invoke-interface {p2, p1}, Lz0/n;->P(I)V

    .line 114
    .line 115
    .line 116
    iget-object p0, p0, LTa/j0$b;->b:LTa/q;

    .line 117
    .line 118
    invoke-static {p3, p0, p2, v3}, LUa/B;->d(Lkotlin/Pair;LTa/q;Lz0/n;I)V

    .line 119
    .line 120
    .line 121
    invoke-interface {p2}, Lz0/n;->J()V

    .line 122
    .line 123
    .line 124
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method
