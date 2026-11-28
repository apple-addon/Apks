.class public Lcom/auraudio/music/ui/fragment/R0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/R0;->p2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/R0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$f;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onResponse()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$f;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/R0;->n2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->getRecorderFileLocation(Landroid/content/Context;)LH4/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0$f;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 14
    .line 15
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 16
    .line 17
    iget v2, v0, LH4/p;->a:I

    .line 18
    .line 19
    iget v0, v0, LH4/p;->b:I

    .line 20
    .line 21
    invoke-virtual {v1, v2, v0}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$f;->a:Lcom/auraudio/music/ui/fragment/R0;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-virtual {v0, v1, v1}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method
