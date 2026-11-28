.class public LD7/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public b:I

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput v0, p0, LD7/a;->b:I

    const/16 v0, 0x1000

    .line 7
    iput v0, p0, LD7/a;->c:I

    .line 8
    sget v0, Lr7/G;->f:I

    iput v0, p0, LD7/a;->a:I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, LD7/a;->b:I

    const/16 v0, 0x1000

    .line 3
    iput v0, p0, LD7/a;->c:I

    .line 4
    iput p1, p0, LD7/a;->a:I

    return-void
.end method


# virtual methods
.method public a()Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget v0, p0, LD7/a;->b:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, LD7/a;->b(I)Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b(I)Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget v0, p0, LD7/a;->c:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget v0, p0, LD7/a;->a:I

    .line 8
    .line 9
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p1}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LD7/a;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LD7/a;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public e(I)V
    .locals 0

    .line 1
    iput p1, p0, LD7/a;->b:I

    .line 2
    .line 3
    return-void
.end method

.method public f(I)LD7/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, LD7/a;->c:I

    .line 7
    .line 8
    return-object p0
.end method

.method public g(J)V
    .locals 0

    .line 1
    long-to-int p2, p1

    .line 2
    mul-int/lit8 p2, p2, 0x2

    .line 3
    .line 4
    iput p2, p0, LD7/a;->b:I

    .line 5
    .line 6
    return-void
.end method
