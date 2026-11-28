.class public final synthetic Lcom/auraudio/music/tools/E0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

.field public final synthetic b:Lcom/hiby/music/smartlink/source/Address;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/E0;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    iput-object p2, p0, Lcom/auraudio/music/tools/E0;->b:Lcom/hiby/music/smartlink/source/Address;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/E0;->a:Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    iget-object v1, p0, Lcom/auraudio/music/tools/E0;->b:Lcom/hiby/music/smartlink/source/Address;

    check-cast p1, Ljava/lang/Boolean;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->n(Lcom/auraudio/music/tools/HiByLinkDeviceTool;Lcom/hiby/music/smartlink/source/Address;Ljava/lang/Boolean;)V

    return-void
.end method
