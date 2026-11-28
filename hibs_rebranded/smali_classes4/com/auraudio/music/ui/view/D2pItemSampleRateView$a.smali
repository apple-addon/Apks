.class public Lcom/auraudio/music/ui/view/D2pItemSampleRateView$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->d(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$a;->a:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$a;->a:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->a(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)Landroid/widget/Spinner;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/Spinner;->performClick()Z

    .line 8
    .line 9
    .line 10
    return-void
.end method
