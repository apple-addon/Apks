.class public final synthetic Lcom/auraudio/music/tools/G0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Lcom/hiby/music/smartlink/source/Address;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/G0;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    iput-object p2, p0, Lcom/auraudio/music/tools/G0;->b:Landroid/view/View;

    iput-object p3, p0, Lcom/auraudio/music/tools/G0;->c:Lcom/hiby/music/smartlink/source/Address;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/G0;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/G0;->b:Landroid/view/View;

    iget-object v2, p0, Lcom/auraudio/music/tools/G0;->c:Lcom/hiby/music/smartlink/source/Address;

    check-cast p1, Ljava/lang/Boolean;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->r(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Landroid/view/View;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V

    return-void
.end method
