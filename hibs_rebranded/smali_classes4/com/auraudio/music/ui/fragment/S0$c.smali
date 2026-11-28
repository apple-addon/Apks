.class public Lcom/auraudio/music/ui/fragment/S0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/S0;->u2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/S0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/S0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$c;->a:Lcom/auraudio/music/ui/fragment/S0;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$c;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/S0;->j:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/io/File;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0$c;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 18
    .line 19
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/fragment/S0;->V1(Lcom/auraudio/music/ui/fragment/S0;Ljava/io/File;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/S0$c;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 24
    .line 25
    invoke-static {p2, p1, p3}, Lcom/auraudio/music/ui/fragment/S0;->W1(Lcom/auraudio/music/ui/fragment/S0;Ljava/io/File;I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method
