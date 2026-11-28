.class public final synthetic LSb/S1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LRb/q;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(LRb/q;Loi/l;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/S1;->a:LRb/q;

    .line 5
    .line 6
    iput-object p2, p0, LSb/S1;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, LSb/S1;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 9
    .line 10
    iput-object p4, p0, LSb/S1;->d:Loi/l;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Landroid/content/Context;

    .line 2
    .line 3
    const-string v0, "context"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Landroid/view/TextureView;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Landroid/view/TextureView;-><init>(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {v0, p1}, Landroid/view/TextureView;->setOpaque(Z)V

    .line 15
    .line 16
    .line 17
    new-instance p1, LSb/W1;

    .line 18
    .line 19
    iget-object v1, p0, LSb/S1;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 20
    .line 21
    iget-object v2, p0, LSb/S1;->d:Loi/l;

    .line 22
    .line 23
    iget-object v3, p0, LSb/S1;->a:LRb/q;

    .line 24
    .line 25
    iget-object p0, p0, LSb/S1;->b:Loi/l;

    .line 26
    .line 27
    invoke-direct {p1, v3, p0, v1, v2}, LSb/W1;-><init>(LRb/q;Loi/l;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;Loi/l;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method
