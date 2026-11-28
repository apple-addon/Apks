.class public final synthetic Lcom/auraudio/music/tools/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/hiby/music/smartlink/source/Address;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/o0;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/o0;->b:LP6/A;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/tools/o0;->c:Lcom/hiby/music/smartlink/source/Address;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/o0;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/o0;->b:LP6/A;

    iget-object v2, p0, Lcom/auraudio/music/tools/o0;->c:Lcom/hiby/music/smartlink/source/Address;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->o(Lcom/auraudio/music/tools/HiByLinkDeviceTool;LP6/A;Lcom/hiby/music/smartlink/source/Address;Landroid/view/View;)V

    return-void
.end method
