.class public Lcom/auraudio/music/ui/fragment/Q0$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Q0$e;->Success()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Q0$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Q0$e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$e$a;->a:Lcom/auraudio/music/ui/fragment/Q0$e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$e$a;->a:Lcom/auraudio/music/ui/fragment/Q0$e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/Q0$e;->b:Lcom/auraudio/music/ui/fragment/Q0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->G1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/widget/ProgressBar;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$e$a;->a:Lcom/auraudio/music/ui/fragment/Q0$e;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/Q0$e;->b:Lcom/auraudio/music/ui/fragment/Q0;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->F1(Lcom/auraudio/music/ui/fragment/Q0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$e$a;->a:Lcom/auraudio/music/ui/fragment/Q0$e;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/Q0$e;->b:Lcom/auraudio/music/ui/fragment/Q0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Q0;->B1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0$e$a;->a:Lcom/auraudio/music/ui/fragment/Q0$e;

    .line 38
    .line 39
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/Q0$e;->b:Lcom/auraudio/music/ui/fragment/Q0;

    .line 40
    .line 41
    const v2, 0x7f130545

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
