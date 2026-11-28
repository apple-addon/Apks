.class public final Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->onSearchQueryChange(Ljava/lang/String;)V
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
    c = "com.apple.android.music.widget.charts.ChartsWidgetConfigViewModel$onSearchQueryChange$1"
    f = "ChartsWidgetConfigViewModel.kt"
    l = {
        0x78,
        0x79
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->d:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->b:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput v3, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->b:I

    .line 35
    .line 36
    const-wide/16 v3, 0xfa

    .line 37
    .line 38
    invoke-static {v3, v4, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->d:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p1}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_4

    .line 60
    .line 61
    const/4 p1, 0x0

    .line 62
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->c:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 63
    .line 64
    iput-object v1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 65
    .line 66
    iput v2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;->b:I

    .line 67
    .line 68
    invoke-static {v1, p1, p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->access$queryChartSections(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_5

    .line 73
    .line 74
    :goto_1
    return-object v0

    .line 75
    :cond_5
    move-object p0, v1

    .line 76
    :goto_2
    check-cast p1, Ljava/util/List;

    .line 77
    .line 78
    invoke-static {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->access$setChartSections(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/util/List;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
