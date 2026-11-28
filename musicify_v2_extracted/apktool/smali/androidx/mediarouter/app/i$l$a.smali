.class public final Landroidx/mediarouter/app/i$l$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/i$l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/i$l;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/i$l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/i$l$a;->a:Landroidx/mediarouter/app/i$l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/i$l$a;->a:Landroidx/mediarouter/app/i$l;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/mediarouter/app/i$l;->b:Landroidx/mediarouter/app/i;

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/mediarouter/app/i;->o0:LN4/m$g;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Landroidx/mediarouter/app/i;->o0:LN4/m$g;

    .line 11
    .line 12
    iget-boolean v0, p0, Landroidx/mediarouter/app/i;->E0:Z

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-boolean v0, p0, Landroidx/mediarouter/app/i;->F0:Z

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroidx/mediarouter/app/i;->q(Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
