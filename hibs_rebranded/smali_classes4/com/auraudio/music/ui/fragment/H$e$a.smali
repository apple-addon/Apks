.class public Lcom/auraudio/music/ui/fragment/H$e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H$e;->a(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/H$e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H$e;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$e$a;->b:Lcom/auraudio/music/ui/fragment/H$e;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H$e$a;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$e$a;->b:Lcom/auraudio/music/ui/fragment/H$e;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/H$e;->c:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$e$a;->b:Lcom/auraudio/music/ui/fragment/H$e;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/H$e;->c:Landroid/app/Activity;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$e$a;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
