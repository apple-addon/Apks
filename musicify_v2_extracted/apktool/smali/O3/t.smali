.class public final synthetic LO3/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LO3/u;

.field public final synthetic b:LI3/b0;


# direct methods
.method public synthetic constructor <init>(LO3/u;LI3/b0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/t;->a:LO3/u;

    .line 5
    .line 6
    iput-object p2, p0, LO3/t;->b:LI3/b0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LO3/t;->a:LO3/u;

    .line 2
    .line 3
    iget-object v1, v0, LO3/u;->f0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 4
    .line 5
    iget-object v2, v0, LO3/u;->Z:LH3/f;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object p0, p0, LO3/t;->b:LI3/b0;

    .line 9
    .line 10
    invoke-virtual {v0, p0, v2, v3}, Landroidx/media3/exoplayer/a;->y(LI3/b0;LH3/f;I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-virtual {v1, p0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
