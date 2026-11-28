.class public Lib/c;
.super Lib/e;
.source "SourceFile"


# instance fields
.field public a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lib/e;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lib/c;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public k(Lib/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lib/a;->d()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Lib/c;->a:J

    .line 6
    .line 7
    return-void
.end method

.method public m(Lib/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lib/b;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lib/c;->a:J

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Lib/a;->j(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
