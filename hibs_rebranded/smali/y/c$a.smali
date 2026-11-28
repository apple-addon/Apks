.class public Ly/c$a;
.super Ly/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static p:D = 0.01

.field public static q:D = 1.0E-4


# instance fields
.field public l:D

.field public m:D

.field public n:D

.field public o:D


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(DDDD)V
    .locals 0

    .line 12
    invoke-direct {p0}, Ly/c;-><init>()V

    .line 13
    invoke-virtual/range {p0 .. p8}, Ly/c$a;->h(DDDD)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ly/c;-><init>()V

    .line 2
    iput-object p1, p0, Ly/c;->a:Ljava/lang/String;

    const/16 v0, 0x28

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    const/16 v1, 0x2c

    .line 4
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->indexOf(II)I

    move-result v2

    add-int/lit8 v0, v0, 0x1

    .line 5
    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v3

    iput-wide v3, p0, Ly/c$a;->l:D

    add-int/lit8 v2, v2, 0x1

    .line 6
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->indexOf(II)I

    move-result v0

    .line 7
    invoke-virtual {p1, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    iput-wide v2, p0, Ly/c$a;->m:D

    add-int/lit8 v0, v0, 0x1

    .line 8
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->indexOf(II)I

    move-result v1

    .line 9
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    iput-wide v2, p0, Ly/c$a;->n:D

    add-int/lit8 v1, v1, 0x1

    const/16 v0, 0x29

    .line 10
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->indexOf(II)I

    move-result v0

    .line 11
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    iput-wide v0, p0, Ly/c$a;->o:D

    return-void
.end method


# virtual methods
.method public a(D)D
    .locals 9

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmpg-double v2, p1, v0

    .line 4
    .line 5
    if-gtz v2, :cond_0

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 9
    .line 10
    cmpl-double v2, p1, v0

    .line 11
    .line 12
    if-ltz v2, :cond_1

    .line 13
    .line 14
    return-wide v0

    .line 15
    :cond_1
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 16
    .line 17
    move-wide v2, v0

    .line 18
    move-wide v4, v2

    .line 19
    :goto_0
    sget-wide v6, Ly/c$a;->p:D

    .line 20
    .line 21
    cmpl-double v8, v2, v6

    .line 22
    .line 23
    if-lez v8, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0, v4, v5}, Ly/c$a;->f(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v6

    .line 29
    mul-double v2, v2, v0

    .line 30
    .line 31
    cmpg-double v8, v6, p1

    .line 32
    .line 33
    if-gez v8, :cond_2

    .line 34
    .line 35
    add-double/2addr v4, v2

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    sub-double/2addr v4, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_3
    sub-double v0, v4, v2

    .line 40
    .line 41
    invoke-virtual {p0, v0, v1}, Ly/c$a;->f(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    add-double/2addr v4, v2

    .line 46
    invoke-virtual {p0, v4, v5}, Ly/c$a;->f(D)D

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    invoke-virtual {p0, v0, v1}, Ly/c$a;->g(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    invoke-virtual {p0, v4, v5}, Ly/c$a;->g(D)D

    .line 55
    .line 56
    .line 57
    move-result-wide v4

    .line 58
    sub-double/2addr v4, v0

    .line 59
    sub-double/2addr p1, v6

    .line 60
    mul-double v4, v4, p1

    .line 61
    .line 62
    sub-double/2addr v2, v6

    .line 63
    div-double/2addr v4, v2

    .line 64
    add-double/2addr v4, v0

    .line 65
    return-wide v4
.end method

.method public b(D)D
    .locals 9

    .line 1
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 2
    .line 3
    move-wide v2, v0

    .line 4
    move-wide v4, v2

    .line 5
    :goto_0
    sget-wide v6, Ly/c$a;->q:D

    .line 6
    .line 7
    cmpl-double v8, v2, v6

    .line 8
    .line 9
    if-lez v8, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, v4, v5}, Ly/c$a;->f(D)D

    .line 12
    .line 13
    .line 14
    move-result-wide v6

    .line 15
    mul-double v2, v2, v0

    .line 16
    .line 17
    cmpg-double v8, v6, p1

    .line 18
    .line 19
    if-gez v8, :cond_0

    .line 20
    .line 21
    add-double/2addr v4, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sub-double/2addr v4, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sub-double p1, v4, v2

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, Ly/c$a;->f(D)D

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    add-double/2addr v4, v2

    .line 32
    invoke-virtual {p0, v4, v5}, Ly/c$a;->f(D)D

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {p0, p1, p2}, Ly/c$a;->g(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide p1

    .line 40
    invoke-virtual {p0, v4, v5}, Ly/c$a;->g(D)D

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    sub-double/2addr v4, p1

    .line 45
    sub-double/2addr v2, v0

    .line 46
    div-double/2addr v4, v2

    .line 47
    return-wide v4
.end method

.method public final d(D)D
    .locals 12

    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    sub-double v2, v0, p1

    .line 4
    .line 5
    const-wide/high16 v4, 0x4008000000000000L    # 3.0

    .line 6
    .line 7
    mul-double v6, v2, v4

    .line 8
    .line 9
    mul-double v6, v6, v2

    .line 10
    .line 11
    iget-wide v8, p0, Ly/c$a;->l:D

    .line 12
    .line 13
    mul-double v6, v6, v8

    .line 14
    .line 15
    const-wide/high16 v10, 0x4018000000000000L    # 6.0

    .line 16
    .line 17
    mul-double v2, v2, v10

    .line 18
    .line 19
    mul-double v2, v2, p1

    .line 20
    .line 21
    iget-wide v10, p0, Ly/c$a;->n:D

    .line 22
    .line 23
    sub-double v8, v10, v8

    .line 24
    .line 25
    mul-double v2, v2, v8

    .line 26
    .line 27
    add-double/2addr v6, v2

    .line 28
    mul-double v4, v4, p1

    .line 29
    .line 30
    mul-double v4, v4, p1

    .line 31
    .line 32
    sub-double/2addr v0, v10

    .line 33
    mul-double v4, v4, v0

    .line 34
    .line 35
    add-double/2addr v6, v4

    .line 36
    return-wide v6
.end method

.method public final e(D)D
    .locals 12

    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    sub-double v2, v0, p1

    .line 4
    .line 5
    const-wide/high16 v4, 0x4008000000000000L    # 3.0

    .line 6
    .line 7
    mul-double v6, v2, v4

    .line 8
    .line 9
    mul-double v6, v6, v2

    .line 10
    .line 11
    iget-wide v8, p0, Ly/c$a;->m:D

    .line 12
    .line 13
    mul-double v6, v6, v8

    .line 14
    .line 15
    const-wide/high16 v10, 0x4018000000000000L    # 6.0

    .line 16
    .line 17
    mul-double v2, v2, v10

    .line 18
    .line 19
    mul-double v2, v2, p1

    .line 20
    .line 21
    iget-wide v10, p0, Ly/c$a;->o:D

    .line 22
    .line 23
    sub-double v8, v10, v8

    .line 24
    .line 25
    mul-double v2, v2, v8

    .line 26
    .line 27
    add-double/2addr v6, v2

    .line 28
    mul-double v4, v4, p1

    .line 29
    .line 30
    mul-double v4, v4, p1

    .line 31
    .line 32
    sub-double/2addr v0, v10

    .line 33
    mul-double v4, v4, v0

    .line 34
    .line 35
    add-double/2addr v6, v4

    .line 36
    return-wide v6
.end method

.method public final f(D)D
    .locals 6

    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    sub-double/2addr v0, p1

    .line 4
    const-wide/high16 v2, 0x4008000000000000L    # 3.0

    .line 5
    .line 6
    mul-double v2, v2, v0

    .line 7
    .line 8
    mul-double v0, v0, v2

    .line 9
    .line 10
    mul-double v0, v0, p1

    .line 11
    .line 12
    mul-double v2, v2, p1

    .line 13
    .line 14
    mul-double v2, v2, p1

    .line 15
    .line 16
    mul-double v4, p1, p1

    .line 17
    .line 18
    mul-double v4, v4, p1

    .line 19
    .line 20
    iget-wide p1, p0, Ly/c$a;->l:D

    .line 21
    .line 22
    mul-double p1, p1, v0

    .line 23
    .line 24
    iget-wide v0, p0, Ly/c$a;->n:D

    .line 25
    .line 26
    mul-double v0, v0, v2

    .line 27
    .line 28
    add-double/2addr p1, v0

    .line 29
    add-double/2addr p1, v4

    .line 30
    return-wide p1
.end method

.method public final g(D)D
    .locals 6

    .line 1
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 2
    .line 3
    sub-double/2addr v0, p1

    .line 4
    const-wide/high16 v2, 0x4008000000000000L    # 3.0

    .line 5
    .line 6
    mul-double v2, v2, v0

    .line 7
    .line 8
    mul-double v0, v0, v2

    .line 9
    .line 10
    mul-double v0, v0, p1

    .line 11
    .line 12
    mul-double v2, v2, p1

    .line 13
    .line 14
    mul-double v2, v2, p1

    .line 15
    .line 16
    mul-double v4, p1, p1

    .line 17
    .line 18
    mul-double v4, v4, p1

    .line 19
    .line 20
    iget-wide p1, p0, Ly/c$a;->m:D

    .line 21
    .line 22
    mul-double p1, p1, v0

    .line 23
    .line 24
    iget-wide v0, p0, Ly/c$a;->o:D

    .line 25
    .line 26
    mul-double v0, v0, v2

    .line 27
    .line 28
    add-double/2addr p1, v0

    .line 29
    add-double/2addr p1, v4

    .line 30
    return-wide p1
.end method

.method public h(DDDD)V
    .locals 0

    .line 1
    iput-wide p1, p0, Ly/c$a;->l:D

    .line 2
    .line 3
    iput-wide p3, p0, Ly/c$a;->m:D

    .line 4
    .line 5
    iput-wide p5, p0, Ly/c$a;->n:D

    .line 6
    .line 7
    iput-wide p7, p0, Ly/c$a;->o:D

    .line 8
    .line 9
    return-void
.end method
