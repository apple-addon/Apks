.class public final Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->loadChartSections()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$loadChartSections$1"
    f = "ChartsWidgetConfigViewModel.kt"
    l = {
        0x62
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 30
    .line 31
    iput v2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;->b:I

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->access$queryChartSections(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-ne p0, v0, :cond_2

    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_2
    move-object v3, p1

    .line 42
    move-object p1, p0

    .line 43
    move-object p0, v3

    .line 44
    :goto_0
    check-cast p1, Ljava/util/List;

    .line 45
    .line 46
    invoke-static {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->access$setChartSections(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method
