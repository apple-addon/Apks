.class public final LAj/r;
.super LAj/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LAj/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Luj/U;

.field public final b:I


# direct methods
.method public constructor <init>(ILuj/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LAj/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LAj/r;->a:Luj/U;

    .line 5
    .line 6
    iput p1, p0, LAj/r;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final e(ILuj/U;)V
    .locals 0

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TT;"
        }
    .end annotation

    .line 1
    iget v0, p0, LAj/r;->b:I

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LAj/r;->a:Luj/U;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LAj/r$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LAj/r$a;-><init>(LAj/r;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
