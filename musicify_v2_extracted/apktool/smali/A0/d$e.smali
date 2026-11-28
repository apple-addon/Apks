.class public final LA0/d$e;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# static fields
.field public static final c:LA0/d$e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LA0/d$e;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v3, v1, v2}, LA0/d;-><init>(III)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LA0/d$e;->c:LA0/d$e;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 8

    .line 1
    const/4 p0, 0x2

    .line 2
    invoke-virtual {p1, p0}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    check-cast p0, Lz0/p0;

    .line 7
    .line 8
    const/4 p2, 0x3

    .line 9
    invoke-virtual {p1, p2}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Lz0/p0;

    .line 14
    .line 15
    const/4 p4, 0x1

    .line 16
    invoke-virtual {p1, p4}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p5

    .line 20
    check-cast p5, Lz0/x;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {p1, v1}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lz0/o0;

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p5, p0}, Lz0/x;->o(Lz0/p0;)Lz0/o0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-string p0, "Could not resolve state for movable content"

    .line 39
    .line 40
    invoke-static {p0}, Lz0/v;->b(Ljava/lang/String;)Ljava/lang/Void;

    .line 41
    .line 42
    .line 43
    new-instance p0, Lai/h;

    .line 44
    .line 45
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_1
    :goto_0
    iget p0, p3, Lz0/o1;->n:I

    .line 50
    .line 51
    if-gtz p0, :cond_2

    .line 52
    .line 53
    iget p0, p3, Lz0/o1;->t:I

    .line 54
    .line 55
    add-int/2addr p0, p4

    .line 56
    invoke-virtual {p3, p0}, Lz0/o1;->u(I)I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-ne p0, p4, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    const-string p0, "Check failed"

    .line 64
    .line 65
    invoke-static {p0}, Lz0/v;->a(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :goto_1
    iget p0, p3, Lz0/o1;->t:I

    .line 69
    .line 70
    iget p5, p3, Lz0/o1;->i:I

    .line 71
    .line 72
    iget v0, p3, Lz0/o1;->j:I

    .line 73
    .line 74
    invoke-virtual {p3, p4}, Lz0/o1;->a(I)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p3}, Lz0/o1;->R()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p3}, Lz0/o1;->d()V

    .line 81
    .line 82
    .line 83
    iget-object p1, p1, Lz0/o0;->a:Lz0/l1;

    .line 84
    .line 85
    invoke-virtual {p1}, Lz0/l1;->g()Lz0/o1;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    const/4 v3, 0x2

    .line 90
    const/4 v7, 0x1

    .line 91
    const/4 v5, 0x0

    .line 92
    const/4 v6, 0x1

    .line 93
    move-object v4, p3

    .line 94
    :try_start_0
    invoke-static/range {v2 .. v7}, Lz0/o1$a;->a(Lz0/o1;ILz0/o1;ZZZ)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    invoke-virtual {v2, p4}, Lz0/o1;->e(Z)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4}, Lz0/o1;->k()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v4}, Lz0/o1;->j()V

    .line 105
    .line 106
    .line 107
    iput p0, v4, Lz0/o1;->t:I

    .line 108
    .line 109
    iput p5, v4, Lz0/o1;->i:I

    .line 110
    .line 111
    iput v0, v4, Lz0/o1;->j:I

    .line 112
    .line 113
    iget-object p0, p2, Lz0/p0;->c:Lz0/L;

    .line 114
    .line 115
    const-string p2, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner"

    .line 116
    .line 117
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    check-cast p0, Lz0/T0;

    .line 121
    .line 122
    invoke-static {v4, p1, p0}, Lz0/S0$a;->a(Lz0/o1;Ljava/util/List;Lz0/T0;)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :catchall_0
    move-exception v0

    .line 127
    move-object p0, v0

    .line 128
    invoke-virtual {v2, v1}, Lz0/o1;->e(Z)V

    .line 129
    .line 130
    .line 131
    throw p0
.end method
