.class Lcom/auraudio/music/dingfang/MultiCardViewPager$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/MultiCardViewPager;->initViewPager()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/MultiCardViewPager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 6
    .annotation build Landroid/annotation/TargetApi;
        value = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$200(Lcom/auraudio/music/dingfang/MultiCardViewPager;)I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    int-to-float v1, v1

    .line 8
    iget-object v2, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 9
    .line 10
    invoke-static {v2}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$300(Lcom/auraudio/music/dingfang/MultiCardViewPager;)Lg1/a;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-virtual {v2, v3}, Lg1/a;->getPageWidth(I)F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    mul-float v1, v1, v2

    .line 20
    .line 21
    float-to-int v1, v1

    .line 22
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$102(Lcom/auraudio/music/dingfang/MultiCardViewPager;I)I

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$200(Lcom/auraudio/music/dingfang/MultiCardViewPager;)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-float v1, v1

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 33
    .line 34
    invoke-static {v2}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$300(Lcom/auraudio/music/dingfang/MultiCardViewPager;)Lg1/a;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2, v3}, Lg1/a;->getPageWidth(I)F

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    const/high16 v3, 0x40000000    # 2.0f

    .line 43
    .line 44
    mul-float v2, v2, v3

    .line 45
    .line 46
    iget-object v3, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 47
    .line 48
    invoke-static {v3}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$300(Lcom/auraudio/music/dingfang/MultiCardViewPager;)Lg1/a;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Lg1/a;->getCount()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    add-int/lit8 v3, v3, -0x2

    .line 57
    .line 58
    int-to-float v3, v3

    .line 59
    iget-object v4, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 60
    .line 61
    invoke-static {v4}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$300(Lcom/auraudio/music/dingfang/MultiCardViewPager;)Lg1/a;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const/4 v5, 0x1

    .line 66
    invoke-virtual {v4, v5}, Lg1/a;->getPageWidth(I)F

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    mul-float v3, v3, v4

    .line 71
    .line 72
    add-float/2addr v2, v3

    .line 73
    const/high16 v3, 0x3f800000    # 1.0f

    .line 74
    .line 75
    sub-float/2addr v2, v3

    .line 76
    const/4 v3, 0x0

    .line 77
    add-float/2addr v2, v3

    .line 78
    mul-float v1, v1, v2

    .line 79
    .line 80
    float-to-int v1, v1

    .line 81
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$402(Lcom/auraudio/music/dingfang/MultiCardViewPager;I)I

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 85
    .line 86
    invoke-static {v0}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$200(Lcom/auraudio/music/dingfang/MultiCardViewPager;)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    neg-int v1, v1

    .line 91
    int-to-float v1, v1

    .line 92
    mul-float v1, v1, v3

    .line 93
    .line 94
    float-to-int v1, v1

    .line 95
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/MultiCardViewPager;->access$502(Lcom/auraudio/music/dingfang/MultiCardViewPager;I)I

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MultiCardViewPager$4;->this$0:Lcom/auraudio/music/dingfang/MultiCardViewPager;

    .line 99
    .line 100
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 105
    .line 106
    .line 107
    return-void
.end method
