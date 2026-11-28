.class public final synthetic LJ4/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# instance fields
.field public final synthetic a:LJ4/e1;


# direct methods
.method public synthetic constructor <init>(LJ4/e1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/g0;->a:LJ4/e1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final binderDied()V
    .locals 3

    .line 1
    iget-object p0, p0, LJ4/g0;->a:LJ4/e1;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    new-instance v1, LJ4/m0;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p0, v2}, LJ4/m0;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LJ4/B;->p0(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
