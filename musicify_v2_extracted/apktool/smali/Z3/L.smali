.class public final LZ3/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/p;


# instance fields
.field public final a:J

.field public final b:LZ3/p;


# direct methods
.method public constructor <init>(JLZ3/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LZ3/L;->a:J

    .line 5
    .line 6
    iput-object p3, p0, LZ3/L;->b:LZ3/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(LZ3/F;)V
    .locals 1

    .line 1
    new-instance v0, LZ3/L$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p1}, LZ3/L$a;-><init>(LZ3/L;LZ3/F;LZ3/F;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LZ3/L;->b:LZ3/p;

    .line 7
    .line 8
    invoke-interface {p0, v0}, LZ3/p;->b(LZ3/F;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final endTracks()V
    .locals 0

    .line 1
    iget-object p0, p0, LZ3/L;->b:LZ3/p;

    .line 2
    .line 3
    invoke-interface {p0}, LZ3/p;->endTracks()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final track(II)LZ3/M;
    .locals 0

    .line 1
    iget-object p0, p0, LZ3/L;->b:LZ3/p;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LZ3/p;->track(II)LZ3/M;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
