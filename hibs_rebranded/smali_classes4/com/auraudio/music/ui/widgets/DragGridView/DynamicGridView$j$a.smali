.class public Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnPreDrawListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# static fields
.field public static final synthetic d:Z


# instance fields
.field public final a:I

.field public final b:I

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->a:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->b:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onPreDraw()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->b(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-static {v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->w(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 24
    .line 25
    iget-object v1, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v1, v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->x(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;I)I

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 37
    .line 38
    iget v1, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->a:I

    .line 39
    .line 40
    iget v2, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->b:I

    .line 41
    .line 42
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->e(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;II)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 46
    .line 47
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 48
    .line 49
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->y(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const/4 v1, 0x0

    .line 54
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 58
    .line 59
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->A(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->Q(J)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->z(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;Landroid/view/View;)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j$a;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;

    .line 73
    .line 74
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView$j;->c:Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;

    .line 75
    .line 76
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;->y(Lcom/auraudio/music/ui/widgets/DragGridView/DynamicGridView;)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    const/4 v1, 0x4

    .line 81
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 82
    .line 83
    .line 84
    const/4 v0, 0x1

    .line 85
    return v0
.end method
