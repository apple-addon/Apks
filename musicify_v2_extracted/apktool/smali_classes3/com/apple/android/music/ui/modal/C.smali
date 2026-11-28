.class public final Lcom/apple/android/music/ui/modal/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/ui/modal/b1;

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/e1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/ui/modal/b1;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/ui/modal/b1;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/ui/modal/e1;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/C;->a:Lcom/apple/android/music/ui/modal/b1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/C;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Lz0/n;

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
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_0
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/C;->a:Lcom/apple/android/music/ui/modal/b1;

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    const v3, -0x7efadcaf

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 37
    .line 38
    .line 39
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 40
    .line 41
    invoke-interface {p1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    check-cast v3, Lbc/l;

    .line 46
    .line 47
    iget v3, v3, Lbc/l;->g:F

    .line 48
    .line 49
    sget v4, Lcom/apple/android/music/ui/modal/H;->a:F

    .line 50
    .line 51
    invoke-static {p2, v3, v4}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-static {p2, v1, p1, v2}, Lcom/apple/android/music/ui/modal/D;->b(LO0/i;Lcom/apple/android/music/ui/modal/b1;Lz0/n;I)V

    .line 56
    .line 57
    .line 58
    invoke-static {v0, p1, v2}, Lcom/apple/android/music/ui/modal/J;->a(LO0/i$a;Lz0/n;I)V

    .line 59
    .line 60
    .line 61
    iget-object p2, v1, Lcom/apple/android/music/ui/modal/b1;->c:Lcom/apple/android/music/ui/modal/X;

    .line 62
    .line 63
    if-eqz p2, :cond_2

    .line 64
    .line 65
    invoke-static {p2, p1, v2}, Lcom/apple/android/music/ui/modal/D;->c(Lcom/apple/android/music/ui/modal/X;Lz0/n;I)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0, p1, v2}, Lcom/apple/android/music/ui/modal/J;->a(LO0/i$a;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    :cond_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    const v1, -0x7ef0db30

    .line 76
    .line 77
    .line 78
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 79
    .line 80
    .line 81
    sget v1, Lcom/apple/android/music/ui/modal/H;->i:F

    .line 82
    .line 83
    invoke-static {p2, v1}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    invoke-static {p2, p1}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 88
    .line 89
    .line 90
    invoke-interface {p1}, Lz0/n;->J()V

    .line 91
    .line 92
    .line 93
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/C;->b:Ljava/util/List;

    .line 94
    .line 95
    move-object p2, p0

    .line 96
    check-cast p2, Ljava/util/Collection;

    .line 97
    .line 98
    if-eqz p2, :cond_5

    .line 99
    .line 100
    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    .line 101
    .line 102
    .line 103
    move-result p2

    .line 104
    if-eqz p2, :cond_4

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    invoke-static {p0, p1, v2}, LSb/P2;->a(Ljava/util/List;Lz0/n;I)V

    .line 108
    .line 109
    .line 110
    invoke-static {v0, p1, v2}, Lcom/apple/android/music/ui/modal/J;->a(LO0/i$a;Lz0/n;I)V

    .line 111
    .line 112
    .line 113
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0
.end method
