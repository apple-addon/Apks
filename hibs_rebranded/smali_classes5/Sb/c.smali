.class public LSb/c;
.super LSb/e;
.source "SourceFile"


# instance fields
.field public j:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, LSb/e;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LSb/c;->j:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LSb/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LSb/a;->d()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, LSb/c;->j:J

    .line 6
    .line 7
    return-void
.end method

.method public b(LSb/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LSb/b;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LSb/c;->j:J

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, LSb/a;->j(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
