.class public LP2/k$b;
.super LP2/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP2/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP2/b<",
        "LP2/k$a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LP2/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a()LP2/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/k$b;->d()LP2/k$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()LP2/k$a;
    .locals 1

    .line 1
    new-instance v0, LP2/k$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP2/k$a;-><init>(LP2/k$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public e(I)LP2/k$a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/b;->b()LP2/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LP2/k$a;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, LP2/k$a;->c(I)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
