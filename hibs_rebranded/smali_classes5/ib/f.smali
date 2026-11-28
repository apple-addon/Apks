.class public Lib/f;
.super Lib/e;
.source "SourceFile"


# instance fields
.field public a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lib/e;-><init>()V

    .line 2
    .line 3
    .line 4
    and-int/lit16 p1, p1, 0xff

    .line 5
    .line 6
    iput p1, p0, Lib/f;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public k(Lib/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lib/a;->f()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, Lib/f;->a:I

    .line 6
    .line 7
    return-void
.end method

.method public m(Lib/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    iget v0, p0, Lib/f;->a:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lib/a;->m(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
