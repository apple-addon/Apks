.class public Lcom/auraudio/music/ui/adapters3/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters3/m;-><init>(Landroid/widget/ListView;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters3/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters3/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/m$a;->a:Lcom/auraudio/music/ui/adapters3/m;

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
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/ui/adapters3/m$e;

    .line 6
    .line 7
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters3/m$a;->a:Lcom/auraudio/music/ui/adapters3/m;

    .line 8
    .line 9
    const/4 p4, 0x0

    .line 10
    invoke-static {p2, p1, p3, p4}, Lcom/auraudio/music/ui/adapters3/m;->b(Lcom/auraudio/music/ui/adapters3/m;Lcom/auraudio/music/ui/adapters3/m$e;IZ)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
