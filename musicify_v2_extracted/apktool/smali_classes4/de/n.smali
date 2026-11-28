.class public final Lde/n;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:I

.field public final synthetic r:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;I)V
    .locals 0

    .line 1
    iput p2, p0, Lde/n;->q:I

    .line 2
    .line 3
    iput-object p1, p0, Lde/n;->r:Lde/h;

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-direct {p0, p1, p2}, Lde/D;-><init>(Lde/h;Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final l()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lge/p;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lde/n;->r:Lde/h;

    .line 2
    .line 3
    iget-object v0, v0, Lde/h;->c:Lge/q;

    .line 4
    .line 5
    invoke-virtual {p0}, Lde/D;->m()Lge/r;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget p0, p0, Lde/n;->q:I

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v0, v1, p0, v2, v3}, Lge/q;->d(Lge/r;IILjava/lang/Integer;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
