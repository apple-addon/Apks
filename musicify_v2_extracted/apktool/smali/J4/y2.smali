.class public final synthetic LJ4/y2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic a:LJ4/G2;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/y2;->a:LJ4/G2;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/y2;->a:LJ4/G2;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/G2;->l:Landroid/os/Handler;

    .line 4
    .line 5
    invoke-static {p0, p1}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
