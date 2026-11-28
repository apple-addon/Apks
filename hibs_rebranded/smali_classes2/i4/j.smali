.class public Li4/j;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lo4/b;

.field public b:Lo4/d;

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Lo4/b;
    .locals 1

    .line 1
    iget-object v0, p0, Li4/j;->a:Lo4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Li4/j;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Li4/j;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public d()Lo4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Li4/j;->b:Lo4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Lo4/b;)Li4/j;
    .locals 0

    .line 1
    iput-object p1, p0, Li4/j;->a:Lo4/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(I)Li4/j;
    .locals 0

    .line 1
    iput p1, p0, Li4/j;->c:I

    .line 2
    .line 3
    return-object p0
.end method

.method public g(I)Li4/j;
    .locals 0

    .line 1
    iput p1, p0, Li4/j;->d:I

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Lo4/d;)Li4/j;
    .locals 0

    .line 1
    iput-object p1, p0, Li4/j;->b:Lo4/d;

    .line 2
    .line 3
    return-object p0
.end method
