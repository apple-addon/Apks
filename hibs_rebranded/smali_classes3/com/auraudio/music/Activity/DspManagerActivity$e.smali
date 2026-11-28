.class public Lcom/auraudio/music/Activity/DspManagerActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/DspManagerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/DspManagerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DspManagerActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object v1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 2
    .line 3
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f130249

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Activity/DspManagerActivity$e;->a:Lcom/auraudio/music/Activity/DspManagerActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Activity/DspManagerActivity;->G3(Lcom/auraudio/music/Activity/DspManagerActivity;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    new-instance v4, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;

    .line 21
    .line 22
    invoke-direct {v4, p0}, Lcom/auraudio/music/Activity/DspManagerActivity$e$a;-><init>(Lcom/auraudio/music/Activity/DspManagerActivity$e;)V

    .line 23
    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    const/4 v6, 0x1

    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/tools/ListDialogUtils;->showDialog(ZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;Landroid/widget/AdapterView$OnItemClickListener;ZZ)LP6/A;

    .line 29
    .line 30
    .line 31
    return-void
.end method
