.class public final Lu4/h$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lu4/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu4/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# virtual methods
.method public final a(LZ3/j;)J
    .locals 0

    .line 1
    const-wide/16 p0, -0x1

    .line 2
    .line 3
    return-wide p0
.end method

.method public final createSeekMap()LZ3/F;
    .locals 2

    .line 1
    new-instance p0, LZ3/F$b;

    .line 2
    .line 3
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    invoke-direct {p0, v0, v1}, LZ3/F$b;-><init>(J)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final startSeek(J)V
    .locals 0

    .line 1
    return-void
.end method
