.class Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->onScanStart()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$2;->val$mDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$2;->val$mDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
