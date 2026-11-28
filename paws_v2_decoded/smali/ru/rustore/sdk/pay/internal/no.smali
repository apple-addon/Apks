.class public final Lru/rustore/sdk/pay/internal/no;
.super Lׅ/wa1;
.source "_"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I


# direct methods
.method public constructor <init>(III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lru/rustore/sdk/pay/internal/no;->a:I

    .line 5
    .line 6
    iput p2, p0, Lru/rustore/sdk/pay/internal/no;->b:I

    .line 7
    .line 8
    iput p3, p0, Lru/rustore/sdk/pay/internal/no;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final getItemOffsets(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Lׅ/eb1;)V
    .locals 1

    .line 1
    const-string v0, "outRect"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "view"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "parent"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p3, "state"

    .line 17
    .line 18
    invoke-static {p4, p3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const/4 p3, -0x1

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p2}, Lׅ/gb1;->getAbsoluteAdapterPosition()I

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p2, -0x1

    .line 34
    :goto_0
    if-ne p2, p3, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    if-nez p2, :cond_2

    .line 38
    .line 39
    iget p3, p0, Lru/rustore/sdk/pay/internal/no;->a:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    iget p3, p0, Lru/rustore/sdk/pay/internal/no;->b:I

    .line 43
    .line 44
    :goto_1
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 45
    .line 46
    invoke-virtual {p4}, Lׅ/eb1;->B()I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    add-int/lit8 p3, p3, -0x1

    .line 51
    .line 52
    if-ne p2, p3, :cond_3

    .line 53
    .line 54
    iget p2, p0, Lru/rustore/sdk/pay/internal/no;->c:I

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    const/4 p2, 0x0

    .line 58
    :goto_2
    iput p2, p1, Landroid/graphics/Rect;->right:I

    .line 59
    .line 60
    return-void
.end method
