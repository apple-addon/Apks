.class public final LO0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO0/c$a;
    }
.end annotation


# static fields
.field public static final A:LO0/c;

.field public static final B:LO0/c;

.field public static final C:LO0/c;

.field public static final D:LO0/c;

.field public static final e:F = 0.26f

.field public static final f:F = 0.45f

.field public static final g:F = 0.55f

.field public static final h:F = 0.74f

.field public static final i:F = 0.3f

.field public static final j:F = 0.5f

.field public static final k:F = 0.7f

.field public static final l:F = 0.3f

.field public static final m:F = 0.4f

.field public static final n:F = 1.0f

.field public static final o:F = 0.35f

.field public static final p:F = 0.24f

.field public static final q:F = 0.52f

.field public static final r:F = 0.24f

.field public static final s:I = 0x0

.field public static final t:I = 0x1

.field public static final u:I = 0x2

.field public static final v:I = 0x0

.field public static final w:I = 0x1

.field public static final x:I = 0x2

.field public static final y:LO0/c;

.field public static final z:LO0/c;


# instance fields
.field public final a:[F

.field public final b:[F

.field public final c:[F

.field public d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO0/c;

    .line 2
    .line 3
    invoke-direct {v0}, LO0/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO0/c;->y:LO0/c;

    .line 7
    .line 8
    invoke-static {v0}, LO0/c;->m(LO0/c;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, LO0/c;->p(LO0/c;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, LO0/c;

    .line 15
    .line 16
    invoke-direct {v0}, LO0/c;-><init>()V

    .line 17
    .line 18
    .line 19
    sput-object v0, LO0/c;->z:LO0/c;

    .line 20
    .line 21
    invoke-static {v0}, LO0/c;->o(LO0/c;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v0}, LO0/c;->p(LO0/c;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, LO0/c;

    .line 28
    .line 29
    invoke-direct {v0}, LO0/c;-><init>()V

    .line 30
    .line 31
    .line 32
    sput-object v0, LO0/c;->A:LO0/c;

    .line 33
    .line 34
    invoke-static {v0}, LO0/c;->l(LO0/c;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v0}, LO0/c;->p(LO0/c;)V

    .line 38
    .line 39
    .line 40
    new-instance v0, LO0/c;

    .line 41
    .line 42
    invoke-direct {v0}, LO0/c;-><init>()V

    .line 43
    .line 44
    .line 45
    sput-object v0, LO0/c;->B:LO0/c;

    .line 46
    .line 47
    invoke-static {v0}, LO0/c;->m(LO0/c;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v0}, LO0/c;->n(LO0/c;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, LO0/c;

    .line 54
    .line 55
    invoke-direct {v0}, LO0/c;-><init>()V

    .line 56
    .line 57
    .line 58
    sput-object v0, LO0/c;->C:LO0/c;

    .line 59
    .line 60
    invoke-static {v0}, LO0/c;->o(LO0/c;)V

    .line 61
    .line 62
    .line 63
    invoke-static {v0}, LO0/c;->n(LO0/c;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, LO0/c;

    .line 67
    .line 68
    invoke-direct {v0}, LO0/c;-><init>()V

    .line 69
    .line 70
    .line 71
    sput-object v0, LO0/c;->D:LO0/c;

    .line 72
    .line 73
    invoke-static {v0}, LO0/c;->l(LO0/c;)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0}, LO0/c;->n(LO0/c;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x3

    .line 2
    new-array v1, v0, [F

    iput-object v1, p0, LO0/c;->a:[F

    .line 3
    new-array v2, v0, [F

    iput-object v2, p0, LO0/c;->b:[F

    .line 4
    new-array v0, v0, [F

    iput-object v0, p0, LO0/c;->c:[F

    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LO0/c;->d:Z

    .line 6
    invoke-static {v1}, LO0/c;->r([F)V

    .line 7
    invoke-static {v2}, LO0/c;->r([F)V

    .line 8
    invoke-virtual {p0}, LO0/c;->q()V

    return-void
.end method

.method public constructor <init>(LO0/c;)V
    .locals 6
    .param p1    # LO0/c;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x3

    .line 10
    new-array v1, v0, [F

    iput-object v1, p0, LO0/c;->a:[F

    .line 11
    new-array v2, v0, [F

    iput-object v2, p0, LO0/c;->b:[F

    .line 12
    new-array v0, v0, [F

    iput-object v0, p0, LO0/c;->c:[F

    const/4 v3, 0x1

    .line 13
    iput-boolean v3, p0, LO0/c;->d:Z

    .line 14
    iget-object v3, p1, LO0/c;->a:[F

    array-length v4, v1

    const/4 v5, 0x0

    invoke-static {v3, v5, v1, v5, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 15
    iget-object v1, p1, LO0/c;->b:[F

    array-length v3, v2

    invoke-static {v1, v5, v2, v5, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 16
    iget-object p1, p1, LO0/c;->c:[F

    array-length v1, v0

    invoke-static {p1, v5, v0, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method

.method public static l(LO0/c;)V
    .locals 2

    .line 1
    iget-object p0, p0, LO0/c;->b:[F

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const v1, 0x3e851eb8    # 0.26f

    .line 5
    .line 6
    .line 7
    aput v1, p0, v0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    const v1, 0x3ee66666    # 0.45f

    .line 11
    .line 12
    .line 13
    aput v1, p0, v0

    .line 14
    .line 15
    return-void
.end method

.method public static m(LO0/c;)V
    .locals 2

    .line 1
    iget-object p0, p0, LO0/c;->b:[F

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const v1, 0x3f0ccccd    # 0.55f

    .line 5
    .line 6
    .line 7
    aput v1, p0, v0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const v1, 0x3f3d70a4    # 0.74f

    .line 11
    .line 12
    .line 13
    aput v1, p0, v0

    .line 14
    .line 15
    return-void
.end method

.method public static n(LO0/c;)V
    .locals 2

    .line 1
    iget-object p0, p0, LO0/c;->a:[F

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const v1, 0x3e99999a    # 0.3f

    .line 5
    .line 6
    .line 7
    aput v1, p0, v0

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    const v1, 0x3ecccccd    # 0.4f

    .line 11
    .line 12
    .line 13
    aput v1, p0, v0

    .line 14
    .line 15
    return-void
.end method

.method public static o(LO0/c;)V
    .locals 2

    .line 1
    iget-object p0, p0, LO0/c;->b:[F

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const v1, 0x3e99999a    # 0.3f

    .line 5
    .line 6
    .line 7
    aput v1, p0, v0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/high16 v1, 0x3f000000    # 0.5f

    .line 11
    .line 12
    aput v1, p0, v0

    .line 13
    .line 14
    const/4 v0, 0x2

    .line 15
    const v1, 0x3f333333    # 0.7f

    .line 16
    .line 17
    .line 18
    aput v1, p0, v0

    .line 19
    .line 20
    return-void
.end method

.method public static p(LO0/c;)V
    .locals 2

    .line 1
    iget-object p0, p0, LO0/c;->a:[F

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const v1, 0x3eb33333    # 0.35f

    .line 5
    .line 6
    .line 7
    aput v1, p0, v0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/high16 v1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    aput v1, p0, v0

    .line 13
    .line 14
    return-void
.end method

.method public static r([F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    aput v1, p0, v0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    .line 8
    aput v1, p0, v0

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    const/high16 v1, 0x3f800000    # 1.0f

    .line 12
    .line 13
    aput v1, p0, v0

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public a()F
    .locals 2

    .line 1
    iget-object v0, p0, LO0/c;->c:[F

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public b()F
    .locals 2
    .annotation build Lf/x;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c;->b:[F

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public c()F
    .locals 2
    .annotation build Lf/x;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c;->a:[F

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public d()F
    .locals 2
    .annotation build Lf/x;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c;->b:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public e()F
    .locals 2
    .annotation build Lf/x;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c;->a:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public f()F
    .locals 2

    .line 1
    iget-object v0, p0, LO0/c;->c:[F

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public g()F
    .locals 2

    .line 1
    iget-object v0, p0, LO0/c;->c:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public h()F
    .locals 2
    .annotation build Lf/x;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c;->b:[F

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public i()F
    .locals 2
    .annotation build Lf/x;
        from = 0.0
        to = 1.0
    .end annotation

    .line 1
    iget-object v0, p0, LO0/c;->a:[F

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    aget v0, v0, v1

    .line 5
    .line 6
    return v0
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO0/c;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public k()V
    .locals 7

    .line 1
    iget-object v0, p0, LO0/c;->c:[F

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    :goto_0
    if-ge v3, v0, :cond_1

    .line 9
    .line 10
    iget-object v5, p0, LO0/c;->c:[F

    .line 11
    .line 12
    aget v5, v5, v3

    .line 13
    .line 14
    cmpl-float v6, v5, v1

    .line 15
    .line 16
    if-lez v6, :cond_0

    .line 17
    .line 18
    add-float/2addr v4, v5

    .line 19
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    cmpl-float v0, v4, v1

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    iget-object v0, p0, LO0/c;->c:[F

    .line 27
    .line 28
    array-length v0, v0

    .line 29
    :goto_1
    if-ge v2, v0, :cond_3

    .line 30
    .line 31
    iget-object v3, p0, LO0/c;->c:[F

    .line 32
    .line 33
    aget v5, v3, v2

    .line 34
    .line 35
    cmpl-float v6, v5, v1

    .line 36
    .line 37
    if-lez v6, :cond_2

    .line 38
    .line 39
    div-float/2addr v5, v4

    .line 40
    aput v5, v3, v2

    .line 41
    .line 42
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    return-void
.end method

.method public final q()V
    .locals 4

    .line 1
    iget-object v0, p0, LO0/c;->c:[F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const v2, 0x3e75c28f    # 0.24f

    .line 5
    .line 6
    .line 7
    aput v2, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const v3, 0x3f051eb8    # 0.52f

    .line 11
    .line 12
    .line 13
    aput v3, v0, v1

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    aput v2, v0, v1

    .line 17
    .line 18
    return-void
.end method
