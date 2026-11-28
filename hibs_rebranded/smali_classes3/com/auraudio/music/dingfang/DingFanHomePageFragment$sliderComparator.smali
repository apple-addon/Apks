.class Lcom/auraudio/music/dingfang/DingFanHomePageFragment$sliderComparator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/DingFanHomePageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "sliderComparator"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$sliderComparator;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->displayOrder()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->displayOrder()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->displayOrder()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-virtual {p2}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->displayOrder()I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    if-le p1, p2, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, -0x1

    .line 30
    :goto_0
    return p1
.end method
