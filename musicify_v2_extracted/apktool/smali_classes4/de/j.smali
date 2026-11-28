.class public final Lde/j;
.super Lde/D;
.source "MusicApp"


# instance fields
.field public final synthetic q:Lde/h;


# direct methods
.method public constructor <init>(Lde/h;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lde/j;->q:Lde/h;

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, Lde/D;-><init>(Lde/h;Z)V

    .line 8
    .line 9
    .line 10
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
    iget-object v0, p0, Lde/j;->q:Lde/h;

    .line 2
    .line 3
    iget-object v0, v0, Lde/h;->c:Lge/q;

    .line 4
    .line 5
    invoke-virtual {p0}, Lde/D;->m()Lge/r;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, -0x1

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v0, p0, v1, v2, v3}, Lge/q;->d(Lge/r;IILjava/lang/Integer;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
