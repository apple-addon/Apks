.class public Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LH6/d$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->A3(IILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;->d()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;

    .line 2
    .line 3
    new-instance p2, LB4/r4;

    .line 4
    .line 5
    invoke-direct {p2, p0}, LB4/r4;-><init>(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->x3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)Landroid/animation/ObjectAnimator;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    new-instance v2, LB4/s4;

    .line 11
    .line 12
    invoke-direct {v2, v1}, LB4/s4;-><init>(Landroid/animation/ObjectAnimator;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->y3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;Z)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final synthetic d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;->z3(Lcom/auraudio/music/Activity/Activity3/StreamServerListDiscoveryActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
