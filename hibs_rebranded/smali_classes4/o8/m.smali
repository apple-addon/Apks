.class public Lo8/m;
.super Lg8/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lg8/f<",
        "Lg8/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:I


# direct methods
.method public constructor <init>(SI)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lg8/f;-><init>(S)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lo8/m;->b:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ld8/e;->u()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lo8/m;->b:I

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public bridge synthetic f()Lg8/g;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo8/m;->i()Lg8/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lo8/m;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public i()Lg8/d;
    .locals 1

    .line 1
    new-instance v0, Lg8/d;

    .line 2
    .line 3
    invoke-direct {v0}, Lg8/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
