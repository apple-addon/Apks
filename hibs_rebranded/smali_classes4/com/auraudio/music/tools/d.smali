.class public final synthetic Lcom/auraudio/music/tools/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/MmqStateTools$OnMmqStateListener;


# instance fields
.field public final synthetic a:[J


# direct methods
.method public synthetic constructor <init>([J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/d;->a:[J

    return-void
.end method


# virtual methods
.method public final onState(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/d;->a:[J

    invoke-static {v0, p1}, Lcom/auraudio/music/tools/APPSettingTool;->e([JZ)V

    return-void
.end method
