.class public final synthetic LJ4/s2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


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
    iput-object p1, p0, LJ4/s2;->a:LJ4/G2;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, LJ4/s2;->a:LJ4/G2;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/G2;->v:LJ4/G2$d;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, LJ4/n4;->m(Lz3/F$c;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
