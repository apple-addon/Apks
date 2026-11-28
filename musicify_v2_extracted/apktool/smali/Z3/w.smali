.class public LZ3/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/F;


# instance fields
.field public final a:LZ3/F;


# direct methods
.method public constructor <init>(LZ3/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ3/w;->a:LZ3/F;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-object p0, p0, LZ3/w;->a:LZ3/F;

    .line 2
    .line 3
    invoke-interface {p0}, LZ3/F;->a()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getDurationUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LZ3/w;->a:LZ3/F;

    .line 2
    .line 3
    invoke-interface {p0}, LZ3/F;->getDurationUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public getSeekPoints(J)LZ3/F$a;
    .locals 0

    .line 1
    iget-object p0, p0, LZ3/w;->a:LZ3/F;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LZ3/F;->getSeekPoints(J)LZ3/F$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final isSeekable()Z
    .locals 0

    .line 1
    iget-object p0, p0, LZ3/w;->a:LZ3/F;

    .line 2
    .line 3
    invoke-interface {p0}, LZ3/F;->isSeekable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
