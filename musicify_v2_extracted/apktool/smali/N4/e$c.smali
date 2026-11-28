.class public final LN4/e$c;
.super Landroid/media/MediaRouter2$ControllerCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:LN4/e;


# direct methods
.method public constructor <init>(LN4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/e$c;->a:LN4/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/media/MediaRouter2$ControllerCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onControllerUpdated(Landroid/media/MediaRouter2$RoutingController;)V
    .locals 0

    .line 1
    iget-object p0, p0, LN4/e$c;->a:LN4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN4/e;->j(Landroid/media/MediaRouter2$RoutingController;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
