.class public Lcom/auraudio/music/ui/fragment/O0$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/O0;->k2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/O0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/O0;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$e;->b:Lcom/auraudio/music/ui/fragment/O0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/O0$e;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public UpdateDate(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$e;->b:Lcom/auraudio/music/ui/fragment/O0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0;->d:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$e;->b:Lcom/auraudio/music/ui/fragment/O0;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->a2(Lcom/auraudio/music/ui/fragment/O0;)Ljava/util/HashMap;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$e;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/auraudio/music/ui/fragment/O0$i;

    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/O0$e;->b:Lcom/auraudio/music/ui/fragment/O0;

    .line 25
    .line 26
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 27
    .line 28
    iget v1, p1, Lcom/auraudio/music/ui/fragment/O0$i;->a:I

    .line 29
    .line 30
    iget p1, p1, Lcom/auraudio/music/ui/fragment/O0$i;->b:I

    .line 31
    .line 32
    invoke-virtual {v0, v1, p1}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$e;->b:Lcom/auraudio/music/ui/fragment/O0;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/O0;->b:Landroid/widget/ListView;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p1, v0, v0}, Landroid/widget/AbsListView;->setSelectionFromTop(II)V

    .line 42
    .line 43
    .line 44
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/O0$e;->b:Lcom/auraudio/music/ui/fragment/O0;

    .line 45
    .line 46
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/O0;->s1(Lcom/auraudio/music/ui/fragment/O0;)Landroid/widget/ProgressBar;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/4 v0, 0x4

    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
