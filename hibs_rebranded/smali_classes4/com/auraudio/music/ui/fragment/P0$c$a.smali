.class public Lcom/auraudio/music/ui/fragment/P0$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/P0$c;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field public final synthetic c:LP6/A;

.field public final synthetic d:Lcom/auraudio/music/ui/fragment/P0$c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/P0$c;ILcom/auraudio/music/tools/DspPluginItemInfo;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->d:Lcom/auraudio/music/ui/fragment/P0$c;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->a:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->b:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->c:LP6/A;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->d:Lcom/auraudio/music/ui/fragment/P0$c;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->a:I

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/P0;->y1(Lcom/auraudio/music/ui/fragment/P0;I)I

    .line 8
    .line 9
    .line 10
    new-instance p1, Ljava/lang/Thread;

    .line 11
    .line 12
    new-instance v0, Lcom/auraudio/music/ui/fragment/P0$a;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->d:Lcom/auraudio/music/ui/fragment/P0$c;

    .line 15
    .line 16
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/P0$c;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->b:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/fragment/P0$a;-><init>(Lcom/auraudio/music/ui/fragment/P0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$c$a;->c:LP6/A;

    .line 30
    .line 31
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
