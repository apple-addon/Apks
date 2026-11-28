.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->showUnbindDialog()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

.field final synthetic val$bind_device_dialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$12;->val$bind_device_dialog:LP6/A;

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
    if-ne p1, p2, :cond_0

    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$12;->val$bind_device_dialog:LP6/A;

    .line 9
    .line 10
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
.end method
