.class public final Li1/F$b;
.super LI/Q0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li1/F;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public b:Li1/F$a;

.field public c:Li1/o;

.field public final synthetic d:Li1/F;


# direct methods
.method public constructor <init>(Li1/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li1/F$b;->d:Li1/F;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    invoke-direct {p0, p1}, LI/Q0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object p1, Li1/F$a;->Unknown:Li1/F$a;

    .line 8
    .line 9
    iput-object p1, p0, Li1/F$b;->b:Li1/F$a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final C(Li1/o;Z)V
    .locals 7

    .line 1
    iget-object v0, p1, Li1/o;->a:Ljava/lang/Object;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Ljava/util/Collection;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    const/4 v3, 0x0

    .line 11
    move v4, v3

    .line 12
    :goto_0
    if-ge v4, v2, :cond_1

    .line 13
    .line 14
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v5

    .line 18
    check-cast v5, Li1/x;

    .line 19
    .line 20
    invoke-virtual {v5}, Li1/x;->b()Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Li1/F$b;->F(Li1/o;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iget-object v2, p0, LI/Q0;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Lm1/A;

    .line 36
    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    const-wide/16 v4, 0x0

    .line 40
    .line 41
    invoke-interface {v2, v4, v5}, Lm1/A;->I(J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v4

    .line 45
    new-instance v2, Li1/F$b$a;

    .line 46
    .line 47
    iget-object v6, p0, Li1/F$b;->d:Li1/F;

    .line 48
    .line 49
    invoke-direct {v2, p0, v6}, Li1/F$b$a;-><init>(Li1/F$b;Li1/F;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1, v4, v5, v2, v3}, LG/b;->n(Li1/o;JLoi/l;Z)V

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, Li1/F$b;->b:Li1/F$a;

    .line 56
    .line 57
    sget-object v2, Li1/F$a;->Dispatching:Li1/F$a;

    .line 58
    .line 59
    if-ne p0, v2, :cond_3

    .line 60
    .line 61
    if-eqz p2, :cond_2

    .line 62
    .line 63
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    :goto_1
    if-ge v3, p0, :cond_2

    .line 68
    .line 69
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    check-cast p2, Li1/x;

    .line 74
    .line 75
    invoke-virtual {p2}, Li1/x;->a()V

    .line 76
    .line 77
    .line 78
    add-int/lit8 v3, v3, 0x1

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    iget-object p0, p1, Li1/o;->b:Li1/j;

    .line 82
    .line 83
    if-eqz p0, :cond_3

    .line 84
    .line 85
    iget-boolean p1, v6, Li1/F;->c:Z

    .line 86
    .line 87
    xor-int/lit8 p1, p1, 0x1

    .line 88
    .line 89
    iput-boolean p1, p0, Li1/j;->c:Z

    .line 90
    .line 91
    :cond_3
    return-void

    .line 92
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 93
    .line 94
    const-string p1, "layoutCoordinates not set"

    .line 95
    .line 96
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw p0
.end method

.method public final F(Li1/o;)V
    .locals 4

    .line 1
    iget-object v0, p0, Li1/F$b;->b:Li1/F$a;

    .line 2
    .line 3
    sget-object v1, Li1/F$a;->Dispatching:Li1/F$a;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LI/Q0;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lm1/A;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    invoke-interface {v0, v1, v2}, Lm1/A;->I(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    new-instance v2, Li1/F$b$b;

    .line 20
    .line 21
    iget-object v3, p0, Li1/F$b;->d:Li1/F;

    .line 22
    .line 23
    invoke-direct {v2, v3}, Li1/F$b$b;-><init>(Li1/F;)V

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    invoke-static {p1, v0, v1, v2, v3}, LG/b;->n(Li1/o;JLoi/l;Z)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string p1, "layoutCoordinates not set"

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    :goto_0
    sget-object p1, Li1/F$a;->NotDispatching:Li1/F$a;

    .line 40
    .line 41
    iput-object p1, p0, Li1/F$b;->b:Li1/F$a;

    .line 42
    .line 43
    return-void
.end method
