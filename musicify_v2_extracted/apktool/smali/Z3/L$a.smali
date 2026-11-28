.class public final LZ3/L$a;
.super LZ3/w;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ3/L;->b(LZ3/F;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:LZ3/F;

.field public final synthetic c:LZ3/L;


# direct methods
.method public constructor <init>(LZ3/L;LZ3/F;LZ3/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ3/L$a;->c:LZ3/L;

    .line 2
    .line 3
    iput-object p3, p0, LZ3/L$a;->b:LZ3/F;

    .line 4
    .line 5
    invoke-direct {p0, p2}, LZ3/w;-><init>(LZ3/F;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getSeekPoints(J)LZ3/F$a;
    .locals 8

    .line 1
    iget-object v0, p0, LZ3/L$a;->b:LZ3/F;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, LZ3/F;->getSeekPoints(J)LZ3/F$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance p2, LZ3/F$a;

    .line 8
    .line 9
    new-instance v0, LZ3/G;

    .line 10
    .line 11
    iget-object v1, p1, LZ3/F$a;->a:LZ3/G;

    .line 12
    .line 13
    iget-wide v2, v1, LZ3/G;->a:J

    .line 14
    .line 15
    iget-object p0, p0, LZ3/L$a;->c:LZ3/L;

    .line 16
    .line 17
    iget-wide v4, p0, LZ3/L;->a:J

    .line 18
    .line 19
    iget-wide v6, v1, LZ3/G;->b:J

    .line 20
    .line 21
    add-long/2addr v6, v4

    .line 22
    invoke-direct {v0, v2, v3, v6, v7}, LZ3/G;-><init>(JJ)V

    .line 23
    .line 24
    .line 25
    new-instance p0, LZ3/G;

    .line 26
    .line 27
    iget-object p1, p1, LZ3/F$a;->b:LZ3/G;

    .line 28
    .line 29
    iget-wide v1, p1, LZ3/G;->a:J

    .line 30
    .line 31
    iget-wide v6, p1, LZ3/G;->b:J

    .line 32
    .line 33
    add-long/2addr v6, v4

    .line 34
    invoke-direct {p0, v1, v2, v6, v7}, LZ3/G;-><init>(JJ)V

    .line 35
    .line 36
    .line 37
    invoke-direct {p2, v0, p0}, LZ3/F$a;-><init>(LZ3/G;LZ3/G;)V

    .line 38
    .line 39
    .line 40
    return-object p2
.end method
