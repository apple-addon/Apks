.class public final Lhb/q$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lhb/q;->a(Lcom/apple/android/music/songcredits2/viewmodel/a;Loi/a;Loi/p;Loi/p;Loi/a;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lib/c;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lib/b$c;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lib/b$c;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LN8/d;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lib/c;Ljava/util/ArrayList;Loi/p;Loi/p;LN8/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhb/q$d;->a:Lib/c;

    .line 5
    .line 6
    iput-object p2, p0, Lhb/q$d;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lhb/q$d;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lhb/q$d;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lhb/q$d;->e:LN8/d;

    .line 13
    .line 14
    iput p6, p0, Lhb/q$d;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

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
    const-string p3, "$this$item"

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lhb/q$d;->a:Lib/c;

    .line 35
    .line 36
    iget-object v2, p0, Lhb/q$d;->b:Ljava/util/ArrayList;

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    iget-object v0, p1, Lib/c;->a:Ljava/lang/String;

    .line 40
    .line 41
    iget-object v1, p1, Lib/c;->b:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p0, Lhb/q$d;->c:Loi/p;

    .line 44
    .line 45
    iget-object v4, p0, Lhb/q$d;->d:Loi/p;

    .line 46
    .line 47
    invoke-static/range {v0 .. v6}, Lhb/j;->b(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Loi/p;Loi/p;Lz0/n;I)V

    .line 48
    .line 49
    .line 50
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 51
    .line 52
    sget-object p3, LRb/n;->c:Lz0/E1;

    .line 53
    .line 54
    invoke-interface {v5, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    check-cast p3, Lbc/l;

    .line 59
    .line 60
    iget p3, p3, Lbc/l;->h:F

    .line 61
    .line 62
    invoke-static {p2, p3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p2, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 67
    .line 68
    .line 69
    iget-object p2, p0, Lhb/q$d;->e:LN8/d;

    .line 70
    .line 71
    if-eqz p2, :cond_4

    .line 72
    .line 73
    const p3, 0x71af429d

    .line 74
    .line 75
    .line 76
    invoke-interface {v5, p3}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {v5, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result p3

    .line 83
    iget p0, p0, Lhb/q$d;->f:I

    .line 84
    .line 85
    invoke-interface {v5, p0}, Lz0/n;->e(I)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    or-int/2addr p3, v0

    .line 90
    invoke-interface {v5, p2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    or-int/2addr p3, v0

    .line 95
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-nez p3, :cond_2

    .line 100
    .line 101
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 102
    .line 103
    if-ne v0, p3, :cond_3

    .line 104
    .line 105
    :cond_2
    new-instance v0, Lhb/r;

    .line 106
    .line 107
    const/4 p3, 0x0

    .line 108
    invoke-direct {v0, p1, p0, p2, p3}, Lhb/r;-><init>(Lib/c;ILN8/d;Lkotlin/coroutines/Continuation;)V

    .line 109
    .line 110
    .line 111
    invoke-interface {v5, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    check-cast v0, Loi/p;

    .line 115
    .line 116
    invoke-interface {v5}, Lz0/n;->J()V

    .line 117
    .line 118
    .line 119
    iget-object p0, p1, Lib/c;->a:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {p0, v0, v5}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method
