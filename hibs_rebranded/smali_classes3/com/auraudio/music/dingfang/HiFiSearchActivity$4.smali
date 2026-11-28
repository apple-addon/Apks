.class Lcom/auraudio/music/dingfang/HiFiSearchActivity$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiSearchActivity;->initButtonListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiSearchActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiSearchActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x3

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiSearchActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiSearchActivity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiSearchActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiSearchActivity;)Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/HiFiSearchSongActivityPresenter;->onClickSearchButton()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method
