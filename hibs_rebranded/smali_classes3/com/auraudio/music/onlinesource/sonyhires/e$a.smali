.class public Lcom/auraudio/music/onlinesource/sonyhires/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/e;->initAdapter()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$a;->a:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 9
    .line 10
    invoke-static {p1, p3}, Lcom/auraudio/music/onlinesource/sonyhires/e;->y1(Lcom/auraudio/music/onlinesource/sonyhires/e;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
