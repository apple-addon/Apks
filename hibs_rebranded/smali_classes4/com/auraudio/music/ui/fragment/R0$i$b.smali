.class public Lcom/auraudio/music/ui/fragment/R0$i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/R0$i;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Lcom/auraudio/music/ui/fragment/R0$i;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/R0$i;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$b;->b:Lcom/auraudio/music/ui/fragment/R0$i;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/R0$i$b;->a:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/R0$i$b;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
