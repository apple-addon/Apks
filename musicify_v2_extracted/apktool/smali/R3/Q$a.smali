.class public final LR3/Q$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/J;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/Q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LR3/J;

.field public final b:J


# direct methods
.method public constructor <init>(LR3/J;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/Q$a;->a:LR3/J;

    .line 5
    .line 6
    iput-wide p2, p0, LR3/Q$a;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LI3/b0;LH3/f;I)I
    .locals 4

    .line 1
    iget-object v0, p0, LR3/Q$a;->a:LR3/J;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2, p3}, LR3/J;->a(LI3/b0;LH3/f;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 p3, -0x4

    .line 8
    if-ne p1, p3, :cond_0

    .line 9
    .line 10
    iget-wide v0, p2, LH3/f;->f:J

    .line 11
    .line 12
    iget-wide v2, p0, LR3/Q$a;->b:J

    .line 13
    .line 14
    add-long/2addr v0, v2

    .line 15
    iput-wide v0, p2, LH3/f;->f:J

    .line 16
    .line 17
    :cond_0
    return p1
.end method

.method public final isReady()Z
    .locals 0

    .line 1
    iget-object p0, p0, LR3/Q$a;->a:LR3/J;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/J;->isReady()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final maybeThrowError()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR3/Q$a;->a:LR3/J;

    .line 2
    .line 3
    invoke-interface {p0}, LR3/J;->maybeThrowError()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final skipData(J)I
    .locals 2

    .line 1
    iget-wide v0, p0, LR3/Q$a;->b:J

    .line 2
    .line 3
    sub-long/2addr p1, v0

    .line 4
    iget-object p0, p0, LR3/Q$a;->a:LR3/J;

    .line 5
    .line 6
    invoke-interface {p0, p1, p2}, LR3/J;->skipData(J)I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method
