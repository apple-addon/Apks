.class public Lcom/auraudio/music/ui/fragment/N0$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/N0$g;->onTimeout()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/N0$g;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/N0$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$g$a;->a:Lcom/auraudio/music/ui/fragment/N0$g;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$g$a;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$g$a;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$g$a;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, LP6/A;->cancel()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$g$a;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 37
    .line 38
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0$g$a;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 45
    .line 46
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 47
    .line 48
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const v2, 0x7f1306d6

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method
