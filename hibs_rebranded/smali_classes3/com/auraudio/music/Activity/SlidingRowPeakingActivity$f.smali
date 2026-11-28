.class public Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->Q3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$f;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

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
    .locals 1

    .line 1
    new-instance p1, LP6/l0;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$f;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 4
    .line 5
    invoke-direct {p1, v0}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$f;->a:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, LP6/l0;->W(Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
