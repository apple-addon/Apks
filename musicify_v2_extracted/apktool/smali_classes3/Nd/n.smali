.class public final synthetic LNd/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LNd/o;


# direct methods
.method public synthetic constructor <init>(LNd/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNd/n;->a:LNd/o;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, LNd/n;->a:LNd/o;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, LJ4/L;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LJ4/L;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LNd/o;->d:LPd/b;

    .line 12
    .line 13
    invoke-interface {p0, v0}, LPd/b;->b(LPd/b$a;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method
