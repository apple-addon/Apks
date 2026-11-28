.class public Lcom/auraudio/music/ui/fragment/N0$f$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/N0$f;->onStartFail()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/N0$f;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/N0$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$f$c;->a:Lcom/auraudio/music/ui/fragment/N0$f;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$f$c;->a:Lcom/auraudio/music/ui/fragment/N0$f;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$f;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0$f$c;->a:Lcom/auraudio/music/ui/fragment/N0$f;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/N0$f;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const v2, 0x7f130041

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
