.class public abstract LS3/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS3/e;


# instance fields
.field public final b:J

.field public c:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LS3/a;->b:J

    .line 5
    .line 6
    const-wide/16 p1, -0x1

    .line 7
    .line 8
    iput-wide p1, p0, LS3/a;->c:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final next()Z
    .locals 4

    .line 1
    iget-wide v0, p0, LS3/a;->c:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v0, v2

    .line 6
    iput-wide v0, p0, LS3/a;->c:J

    .line 7
    .line 8
    iget-wide v2, p0, LS3/a;->b:J

    .line 9
    .line 10
    cmp-long p0, v0, v2

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    if-lez p0, :cond_0

    .line 14
    .line 15
    move p0, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    :goto_0
    xor-int/2addr p0, v0

    .line 19
    return p0
.end method
