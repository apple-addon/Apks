.class public final synthetic Lcom/auraudio/music/tools/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/BiConsumer;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    check-cast p2, Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AdapterTaskItemTool;->a(Ljava/lang/Integer;Lcom/auraudio/music/tools/AdapterTaskItemTool$ITaskItem;)V

    return-void
.end method
