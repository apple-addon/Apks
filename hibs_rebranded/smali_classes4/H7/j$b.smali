.class public LH7/j$b;
.super LH7/j;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH7/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public e:I


# direct methods
.method public constructor <init>(F)V
    .locals 0

    .line 6
    invoke-direct {p0}, LH7/j;-><init>()V

    .line 7
    iput p1, p0, LH7/j;->a:F

    .line 8
    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    iput-object p1, p0, LH7/j;->b:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(FI)V
    .locals 0

    .line 1
    invoke-direct {p0}, LH7/j;-><init>()V

    .line 2
    iput p1, p0, LH7/j;->a:F

    .line 3
    iput p2, p0, LH7/j$b;->e:I

    .line 4
    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    iput-object p1, p0, LH7/j;->b:Ljava/lang/Class;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, LH7/j;->d:Z

    return-void
.end method


# virtual methods
.method public bridge synthetic a()LH7/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, LH7/j$b;->q()LH7/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LH7/j$b;->q()LH7/j$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LH7/j$b;->e:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public o(Ljava/lang/Object;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Ljava/lang/Integer;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, LH7/j$b;->e:I

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, LH7/j;->d:Z

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public q()LH7/j$b;
    .locals 3

    .line 1
    new-instance v0, LH7/j$b;

    .line 2
    .line 3
    invoke-virtual {p0}, LH7/j;->b()F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget v2, p0, LH7/j$b;->e:I

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, LH7/j$b;-><init>(FI)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LH7/j;->c()Landroid/view/animation/Interpolator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, LH7/j;->n(Landroid/view/animation/Interpolator;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public r()I
    .locals 1

    .line 1
    iget v0, p0, LH7/j$b;->e:I

    .line 2
    .line 3
    return v0
.end method
