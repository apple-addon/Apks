.class public LO6/k$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/k;->y(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:LO6/k;


# direct methods
.method public constructor <init>(LO6/k;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LO6/k$c;->c:LO6/k;

    .line 2
    .line 3
    iput p2, p0, LO6/k$c;->a:I

    .line 4
    .line 5
    iput p3, p0, LO6/k$c;->b:I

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
    .locals 4

    .line 1
    iget-object v0, p0, LO6/k$c;->c:LO6/k;

    .line 2
    .line 3
    invoke-static {v0}, LO6/k;->p(LO6/k;)Landroid/widget/ListView;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, LO6/k$c;->a:I

    .line 8
    .line 9
    iget v2, p0, LO6/k$c;->b:I

    .line 10
    .line 11
    sub-int/2addr v1, v2

    .line 12
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, LO6/k$c;->c:LO6/k;

    .line 17
    .line 18
    invoke-static {v1}, LO6/k;->l(LO6/k;)Lcom/auraudio/music/ui/adapters3/m;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget v2, p0, LO6/k$c;->a:I

    .line 23
    .line 24
    iget-object v3, p0, LO6/k$c;->c:LO6/k;

    .line 25
    .line 26
    invoke-static {v3}, LO6/k;->p(LO6/k;)Landroid/widget/ListView;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/ui/adapters3/m;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    return-void
.end method
