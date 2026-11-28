.class public final synthetic LJ4/U1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Executor;


# instance fields
.field public final synthetic a:LJ4/b2;


# direct methods
.method public synthetic constructor <init>(LJ4/b2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/U1;->a:LJ4/b2;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/U1;->a:LJ4/b2;

    .line 2
    .line 3
    invoke-static {p0, p1}, LJ4/b2;->D(LJ4/b2;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
