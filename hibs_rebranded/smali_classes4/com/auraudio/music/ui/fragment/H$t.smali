.class public Lcom/auraudio/music/ui/fragment/H$t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/ScrollView;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/H;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H;Landroid/widget/ScrollView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H$t;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/H$t;->a:Landroid/widget/ScrollView;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/H$t;->a:Landroid/widget/ScrollView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/H$t;->b:Lcom/auraudio/music/ui/fragment/H;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/H;->p2(Lcom/auraudio/music/ui/fragment/H;)Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/widget/ScrollView;->scrollTo(II)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
