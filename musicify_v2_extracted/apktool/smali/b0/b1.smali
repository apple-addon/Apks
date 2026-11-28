.class public final Lb0/b1;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {}, LB0/b;->b()LF/K;

    move-result-object v0

    iput-object v0, p0, Lb0/b1;->a:Ljava/lang/Object;

    .line 7
    invoke-static {}, LB0/b;->b()LF/K;

    move-result-object v0

    iput-object v0, p0, Lb0/b1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lb0/e1;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lb0/b1;->a:Ljava/lang/Object;

    .line 3
    new-instance p1, Lz0/A0;

    const/4 v0, -0x1

    invoke-direct {p1, v0}, Lz0/A0;-><init>(I)V

    .line 4
    iput-object p1, p0, Lb0/b1;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Lw1/L;)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/b1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lz0/q1;->f(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c(Lz0/p0;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lb0/b1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, LF/K;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    instance-of v1, v0, LF/H;

    .line 12
    .line 13
    iget-object p0, p0, Lb0/b1;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LF/K;

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    check-cast v0, LF/P;

    .line 20
    .line 21
    iget-object v1, v0, LF/P;->a:[Ljava/lang/Object;

    .line 22
    .line 23
    iget v0, v0, LF/P;->b:I

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, v0, :cond_1

    .line 27
    .line 28
    aget-object v3, v1, v2

    .line 29
    .line 30
    const-string v4, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap"

    .line 31
    .line 32
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v3, Lz0/n0;

    .line 36
    .line 37
    new-instance v4, LCk/W;

    .line 38
    .line 39
    const/16 v5, 0x9

    .line 40
    .line 41
    invoke-direct {v4, p1, v5}, LCk/W;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v3, v4}, LB0/b;->d(LF/K;Lz0/n0;Loi/l;)V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    check-cast v0, Lz0/n0;

    .line 51
    .line 52
    new-instance v1, LCk/W;

    .line 53
    .line 54
    const/16 v2, 0x9

    .line 55
    .line 56
    invoke-direct {v1, p1, v2}, LCk/W;-><init>(Ljava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    invoke-static {p0, v0, v1}, LB0/b;->d(LF/K;Lz0/n0;Loi/l;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    return-void
.end method
