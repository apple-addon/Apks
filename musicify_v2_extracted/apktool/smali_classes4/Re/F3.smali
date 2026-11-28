.class public final LRe/F3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:J

.field public final b:J

.field public final synthetic c:LRe/C3;


# direct methods
.method public constructor <init>(LRe/C3;JJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRe/F3;->c:LRe/C3;

    .line 5
    .line 6
    iput-wide p2, p0, LRe/F3;->a:J

    .line 7
    .line 8
    iput-wide p4, p0, LRe/F3;->b:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/F3;->c:LRe/C3;

    .line 2
    .line 3
    iget-object v0, v0, LRe/C3;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LRe/B3;

    .line 6
    .line 7
    invoke-virtual {v0}, LRe/u1;->k()LRe/O0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, LRe/E3;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p0, v1, LRe/E3;->a:LRe/F3;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LRe/O0;->r(Ljava/lang/Runnable;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
