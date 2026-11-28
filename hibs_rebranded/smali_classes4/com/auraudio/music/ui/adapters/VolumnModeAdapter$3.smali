.class Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->getConfirmationDialog(ILandroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

.field final synthetic val$cancelClickListener:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;Landroid/view/View$OnClickListener;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$3;->val$cancelClickListener:Landroid/view/View$OnClickListener;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 p2, 0x4

    .line 6
    if-ne p1, p2, :cond_1

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$3;->val$cancelClickListener:Landroid/view/View$OnClickListener;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-interface {p1, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$3;->this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->access$400(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)LP6/A;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method
