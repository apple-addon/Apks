.class public final LU1/f$a;
.super Lri/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU1/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lri/a<",
        "LU1/v;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:LU1/f;


# direct methods
.method public constructor <init>(LU1/f;LU1/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU1/f$a;->b:LU1/f;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lri/a;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lvi/l;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p2, LU1/v;

    .line 2
    .line 3
    check-cast p3, LU1/v;

    .line 4
    .line 5
    iget-object p0, p0, LU1/f$a;->b:LU1/f;

    .line 6
    .line 7
    iget-object p0, p0, LU1/f;->b:LY1/f;

    .line 8
    .line 9
    invoke-interface {p1}, Lvi/c;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription"

    .line 14
    .line 15
    invoke-static {p3, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    check-cast p3, LU1/w;

    .line 19
    .line 20
    iget-object p2, p3, LU1/w;->b:LJi/d;

    .line 21
    .line 22
    iget-object v0, p2, LJi/d;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Ljava/lang/String;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move v0, v1

    .line 32
    :goto_0
    iget-object v2, p3, LU1/w;->a:LJi/d;

    .line 33
    .line 34
    iget-object p3, p3, LU1/w;->c:LJi/d;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget-object v0, p3, LJi/d;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Ljava/lang/String;

    .line 41
    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-virtual {v2}, LJi/d;->c()LY1/c;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    goto :goto_3

    .line 49
    :cond_1
    new-instance v0, LY1/f;

    .line 50
    .line 51
    new-array v1, v1, [C

    .line 52
    .line 53
    invoke-direct {v0, v1}, LY1/b;-><init>([C)V

    .line 54
    .line 55
    .line 56
    iget-object v1, p2, LJi/d;->a:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v1, Ljava/lang/String;

    .line 59
    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    invoke-virtual {p2}, LJi/d;->c()LY1/c;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    const-string v1, "min"

    .line 68
    .line 69
    invoke-virtual {v0, v1, p2}, LY1/b;->P(Ljava/lang/String;LY1/c;)V

    .line 70
    .line 71
    .line 72
    :goto_1
    iget-object p2, p3, LJi/d;->a:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p2, Ljava/lang/String;

    .line 75
    .line 76
    if-nez p2, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    invoke-virtual {p3}, LJi/d;->c()LY1/c;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    const-string p3, "max"

    .line 84
    .line 85
    invoke-virtual {v0, p3, p2}, LY1/b;->P(Ljava/lang/String;LY1/c;)V

    .line 86
    .line 87
    .line 88
    :goto_2
    invoke-virtual {v2}, LJi/d;->c()LY1/c;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    const-string p3, "value"

    .line 93
    .line 94
    invoke-virtual {v0, p3, p2}, LY1/b;->P(Ljava/lang/String;LY1/c;)V

    .line 95
    .line 96
    .line 97
    move-object p2, v0

    .line 98
    :goto_3
    invoke-virtual {p0, p1, p2}, LY1/b;->P(Ljava/lang/String;LY1/c;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method
