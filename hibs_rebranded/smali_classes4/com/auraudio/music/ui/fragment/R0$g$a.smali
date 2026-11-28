.class public Lcom/auraudio/music/ui/fragment/R0$g$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/R0$g;->UpdateDate(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/R0$g;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0$g;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->b:Lcom/auraudio/music/ui/fragment/R0$g;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->b:Lcom/auraudio/music/ui/fragment/R0$g;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0$g;->b:Lcom/auraudio/music/ui/fragment/R0;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->a:Ljava/util/List;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->b:Lcom/auraudio/music/ui/fragment/R0$g;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0$g;->b:Lcom/auraudio/music/ui/fragment/R0;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/R0;->y1(Lcom/auraudio/music/ui/fragment/R0;)Ljava/util/HashMap;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->b:Lcom/auraudio/music/ui/fragment/R0$g;

    .line 21
    .line 22
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/R0$g;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LH4/p;

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->b:Lcom/auraudio/music/ui/fragment/R0$g;

    .line 33
    .line 34
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/R0$g;->b:Lcom/auraudio/music/ui/fragment/R0;

    .line 35
    .line 36
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 37
    .line 38
    iget v2, v0, LH4/p;->a:I

    .line 39
    .line 40
    iget v0, v0, LH4/p;->b:I

    .line 41
    .line 42
    invoke-virtual {v1, v2, v0}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->b:Lcom/auraudio/music/ui/fragment/R0$g;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0$g;->b:Lcom/auraudio/music/ui/fragment/R0;

    .line 49
    .line 50
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0;->b:Landroid/widget/ListView;

    .line 51
    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-virtual {v0, v1, v1}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 54
    .line 55
    .line 56
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/R0$g$a;->b:Lcom/auraudio/music/ui/fragment/R0$g;

    .line 57
    .line 58
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/R0$g;->b:Lcom/auraudio/music/ui/fragment/R0;

    .line 59
    .line 60
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/R0;->g2(Lcom/auraudio/music/ui/fragment/R0;)Landroid/widget/ProgressBar;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const/4 v1, 0x4

    .line 65
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    return-void
.end method
