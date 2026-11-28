.class public LH4/h;
.super LH4/f;
.source "SourceFile"


# instance fields
.field public b:Ljava/lang/Object;

.field public c:I

.field public d:Z


# direct methods
.method public constructor <init>(IILjava/lang/Object;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LH4/f;-><init>(I)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LH4/h;->d:Z

    .line 6
    .line 7
    iput p1, p0, LH4/f;->a:I

    .line 8
    .line 9
    iput p2, p0, LH4/h;->c:I

    .line 10
    .line 11
    iput-object p3, p0, LH4/h;->b:Ljava/lang/Object;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public c()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LH4/h;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LH4/h;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LH4/h;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public f(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH4/h;->b:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public g(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LH4/h;->d:Z

    .line 2
    .line 3
    return-void
.end method
