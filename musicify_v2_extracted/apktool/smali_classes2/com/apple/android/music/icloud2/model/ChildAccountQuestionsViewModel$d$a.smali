.class public final Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$d$a;->a:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;->getQuestions()Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p1, p2

    .line 12
    :goto_0
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 13
    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    move-object p1, v0

    .line 17
    :cond_1
    check-cast p1, Ljava/lang/Iterable;

    .line 18
    .line 19
    invoke-static {p1}, Lbi/v;->Z(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$d$a;->a:Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;

    .line 30
    .line 31
    invoke-static {p0}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel;)LQj/j0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    :cond_2
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    move-object v2, v1

    .line 40
    check-cast v2, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/4 v4, 0x0

    .line 47
    const/4 v5, 0x3

    .line 48
    if-eqz v3, :cond_3

    .line 49
    .line 50
    new-instance v3, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 53
    .line 54
    .line 55
    :goto_1
    if-ge v4, v5, :cond_7

    .line 56
    .line 57
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    add-int/lit8 v4, v4, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    div-int/2addr v3, v5

    .line 68
    if-nez v3, :cond_4

    .line 69
    .line 70
    new-instance v3, Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 73
    .line 74
    .line 75
    :goto_2
    if-ge v4, v5, :cond_7

    .line 76
    .line 77
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    add-int/lit8 v4, v4, 0x1

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_4
    new-instance v6, Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-direct {v6, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 86
    .line 87
    .line 88
    :goto_3
    if-ge v4, v5, :cond_6

    .line 89
    .line 90
    mul-int v7, v4, v3

    .line 91
    .line 92
    const/4 v8, 0x2

    .line 93
    if-ne v4, v8, :cond_5

    .line 94
    .line 95
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    goto :goto_4

    .line 100
    :cond_5
    add-int v8, v7, v3

    .line 101
    .line 102
    :goto_4
    invoke-virtual {p1, v7, v8}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    add-int/lit8 v4, v4, 0x1

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_6
    move-object v3, v6

    .line 113
    :cond_7
    const/4 v4, 0x6

    .line 114
    invoke-static {v2, v3, p2, p2, v4}, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->a(Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;I)Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-interface {p0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_2

    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0
.end method
