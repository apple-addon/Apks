.class public final synthetic LK3/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LK3/q;

.field public final synthetic b:I

.field public final synthetic c:J

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(LK3/q;IJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/j;->a:LK3/q;

    .line 5
    .line 6
    iput p2, p0, LK3/j;->b:I

    .line 7
    .line 8
    iput-wide p3, p0, LK3/j;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, LK3/j;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LK3/j;->a:LK3/q;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget v1, LC3/d0;->a:I

    .line 7
    .line 8
    iget-object v0, v0, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 9
    .line 10
    iget-object v0, v0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 11
    .line 12
    iget-object v1, v0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 13
    .line 14
    iget v2, p0, LK3/j;->b:I

    .line 15
    .line 16
    iget-wide v3, p0, LK3/j;->c:J

    .line 17
    .line 18
    iget-wide v5, p0, LK3/j;->d:J

    .line 19
    .line 20
    invoke-interface/range {v1 .. v6}, LJ3/a;->C(IJJ)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
