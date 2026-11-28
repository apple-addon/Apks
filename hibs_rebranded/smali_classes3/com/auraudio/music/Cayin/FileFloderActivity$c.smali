.class public Lcom/auraudio/music/Cayin/FileFloderActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/FileFloderActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/FileFloderActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/FileFloderActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$c;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$c;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Cayin/FileFloderActivity;->u3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-gt p1, p3, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$c;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Cayin/FileFloderActivity;->u3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Lcom/auraudio/music/tools/StorageModel;

    .line 25
    .line 26
    invoke-static {p1, p2}, Lcom/auraudio/music/Cayin/FileFloderActivity;->w3(Lcom/auraudio/music/Cayin/FileFloderActivity;Lcom/auraudio/music/tools/StorageModel;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
