.class public final synthetic Lcom/auraudio/music/tools/N0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/HibyPayTool;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/HibyPayTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/N0;->a:Lcom/auraudio/music/tools/HibyPayTool;

    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/N0;->a:Lcom/auraudio/music/tools/HibyPayTool;

    invoke-static {v0, p1}, Lcom/auraudio/music/tools/HibyPayTool;->b(Lcom/auraudio/music/tools/HibyPayTool;Landroid/content/DialogInterface;)V

    return-void
.end method
