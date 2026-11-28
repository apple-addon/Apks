.class public LSb/f;
.super LSb/e;
.source "SourceFile"


# instance fields
.field public j:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LSb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    and-int/lit16 p1, p1, 0xff

    .line 5
    .line 6
    iput p1, p0, LSb/f;->j:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(LSb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LSb/a;->f()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iput p1, p0, LSb/f;->j:I

    .line 6
    .line 7
    return-void
.end method

.method public b(LSb/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    iget v0, p0, LSb/f;->j:I

    .line 2
    .line 3
    invoke-virtual {p1, v0}, LSb/a;->m(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
