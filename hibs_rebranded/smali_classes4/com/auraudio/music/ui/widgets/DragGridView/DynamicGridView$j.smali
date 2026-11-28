.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;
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
    name = "j"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;
    }
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->b:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->a:I

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->a:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->b:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public a(II)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;-><init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;II)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
