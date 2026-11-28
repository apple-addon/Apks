.class public Lcom/auraudio/music/ui/fragment/g1$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/g1$c;->onSizeChange(Ljava/lang/String;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/g1$c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/g1$c;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->c:Lcom/auraudio/music/ui/fragment/g1$c;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->a:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->a:I

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->b:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->c:Lcom/auraudio/music/ui/fragment/g1$c;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1$c;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->f:Landroid/widget/ProgressBar;

    .line 12
    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->c:Lcom/auraudio/music/ui/fragment/g1$c;

    .line 20
    .line 21
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1$c;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->f:Landroid/widget/ProgressBar;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/g1$c$a;->c:Lcom/auraudio/music/ui/fragment/g1$c;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1$c;->a:Lcom/auraudio/music/ui/fragment/g1;

    .line 32
    .line 33
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/g1;->q:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
.end method
