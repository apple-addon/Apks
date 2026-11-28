.class Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;
.super Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/ErrorPlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ToastDialog"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/ErrorPlay;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;->this$0:Lcom/auraudio/music/smartplayer/ErrorPlay;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;-><init>(Lcom/auraudio/music/smartplayer/ErrorPlay;Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public init()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->init()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/ErrorPlay$ToastDialog;->initUI()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public initUI()V
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/smartplayer/R$layout;->toast_layout:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 4
    .line 5
    .line 6
    sget v0, Lcom/auraudio/music/smartplayer/R$id;->toast_text2:I

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/TextView;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/ErrorPlay$DialogImpl;->mToastTv:Landroid/widget/TextView;

    .line 15
    .line 16
    return-void
.end method
