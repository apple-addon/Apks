.class public LG2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/q;


# static fields
.field public static final e:I = 0x9c4

.field public static final f:I = 0x1

.field public static final g:F = 1.0f


# instance fields
.field public a:I

.field public b:I

.field public final c:I

.field public final d:F


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    const/high16 v1, 0x3f800000    # 1.0f

    const/16 v2, 0x9c4

    .line 2
    invoke-direct {p0, v2, v0, v1}, LG2/e;-><init>(IIF)V

    return-void
.end method

.method public constructor <init>(IIF)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, LG2/e;->a:I

    .line 5
    iput p2, p0, LG2/e;->c:I

    .line 6
    iput p3, p0, LG2/e;->d:F

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LG2/e;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public b(LG2/t;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG2/t;
        }
    .end annotation

    .line 1
    iget v0, p0, LG2/e;->b:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, LG2/e;->b:I

    .line 6
    .line 7
    iget v0, p0, LG2/e;->a:I

    .line 8
    .line 9
    int-to-float v1, v0

    .line 10
    int-to-float v0, v0

    .line 11
    iget v2, p0, LG2/e;->d:F

    .line 12
    .line 13
    mul-float v0, v0, v2

    .line 14
    .line 15
    add-float/2addr v1, v0

    .line 16
    float-to-int v0, v1

    .line 17
    iput v0, p0, LG2/e;->a:I

    .line 18
    .line 19
    invoke-virtual {p0}, LG2/e;->f()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    throw p1
.end method

.method public c(I)V
    .locals 0

    .line 1
    iput p1, p0, LG2/e;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LG2/e;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public e()F
    .locals 1

    .line 1
    iget v0, p0, LG2/e;->d:F

    .line 2
    .line 3
    return v0
.end method

.method public f()Z
    .locals 2

    .line 1
    iget v0, p0, LG2/e;->b:I

    .line 2
    .line 3
    iget v1, p0, LG2/e;->c:I

    .line 4
    .line 5
    if-gt v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method
