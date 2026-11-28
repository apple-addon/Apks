.class public Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$c;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 2
    .line 3
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 10
    .line 11
    const v0, 0x7f130158

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity$c;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
