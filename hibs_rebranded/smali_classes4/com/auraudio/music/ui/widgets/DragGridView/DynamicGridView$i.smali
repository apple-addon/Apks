.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;
    }
.end annotation


# static fields
.field public static final synthetic d:Z


# instance fields
.field public a:I

.field public b:I

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->b:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->a:I

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->b:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public a(II)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 10
    .line 11
    invoke-static {v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->y(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, p0, v2, p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i$a;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;Landroid/view/View;II)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$i;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-static {p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->z(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    return-void
.end method
