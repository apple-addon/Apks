.class public final Lcom/apple/android/music/widget/WidgetConfigViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/widget/WidgetConfigViewModel;-><init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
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
    c = "com.apple.android.music.widget.WidgetConfigViewModel$2"
    f = "WidgetConfigViewModel.kt"
    l = {
        0x43,
        0x47,
        0x51
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/widget/WidgetConfigViewModel;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/widget/WidgetConfigViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/widget/WidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/widget/WidgetConfigViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/widget/WidgetConfigViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->d:Lcom/apple/android/music/widget/WidgetConfigViewModel;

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
    new-instance v0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->d:Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;-><init>(Lcom/apple/android/music/widget/WidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->d:Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    if-eq v1, v6, :cond_2

    .line 14
    .line 15
    if-eq v1, v5, :cond_1

    .line 16
    .line 17
    if-ne v1, v3, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LNj/r0;

    .line 22
    .line 23
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    goto/16 :goto_3

    .line 27
    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 34
    .line 35
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0

    .line 39
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->a:Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 40
    .line 41
    iget-object v5, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v5, LNj/G;

    .line 44
    .line 45
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->a:Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 50
    .line 51
    iget-object v7, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v7, LNj/G;

    .line 54
    .line 55
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, LNj/G;

    .line 65
    .line 66
    sget-object v1, Lja/h1;->a:LO2/e$a;

    .line 67
    .line 68
    iput-object p1, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 69
    .line 70
    iput-object v2, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->a:Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 71
    .line 72
    iput v6, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->b:I

    .line 73
    .line 74
    invoke-static {}, Lja/h1;->c()Lja/E0;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    sget-object v7, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 79
    .line 80
    sget-object v8, Lja/h1;->b:LO2/e$a;

    .line 81
    .line 82
    invoke-virtual {v1, v8, v7}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-static {v1, p0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    if-ne v1, v0, :cond_4

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    move-object v7, p1

    .line 94
    move-object p1, v1

    .line 95
    move-object v1, v2

    .line 96
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {v1, p1}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setUseDeviceTheme(Z)V

    .line 103
    .line 104
    .line 105
    invoke-static {}, Lja/h1;->a()LQj/b0;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iput-object v7, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 110
    .line 111
    iput-object v2, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->a:Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 112
    .line 113
    iput v5, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->b:I

    .line 114
    .line 115
    invoke-static {p1, p0}, Lcom/apple/android/music/library3/Q0;->v(LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v0, :cond_5

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    move-object v1, v2

    .line 123
    move-object v5, v7

    .line 124
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    invoke-virtual {v1, p1}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setVibrantBackgroundAllowed(Z)V

    .line 131
    .line 132
    .line 133
    new-instance p1, Lcom/apple/android/music/widget/WidgetConfigViewModel$a$a;

    .line 134
    .line 135
    invoke-direct {p1, v2, v4}, Lcom/apple/android/music/widget/WidgetConfigViewModel$a$a;-><init>(Lcom/apple/android/music/widget/WidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 136
    .line 137
    .line 138
    invoke-static {v5, v4, v4, p1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    :try_start_1
    iput-object p1, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->c:Ljava/lang/Object;

    .line 143
    .line 144
    iput-object v4, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->a:Lcom/apple/android/music/widget/WidgetConfigViewModel;

    .line 145
    .line 146
    iput v3, p0, Lcom/apple/android/music/widget/WidgetConfigViewModel$a;->b:I

    .line 147
    .line 148
    invoke-virtual {v2, p0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->loadPreview(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 152
    if-ne p0, v0, :cond_6

    .line 153
    .line 154
    :goto_2
    return-object v0

    .line 155
    :cond_6
    move-object p0, p1

    .line 156
    :goto_3
    invoke-interface {p0, v4}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2, v6}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setPreviewReady(Z)V

    .line 160
    .line 161
    .line 162
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    .line 164
    return-object p0

    .line 165
    :catchall_1
    move-exception p0

    .line 166
    move-object v9, p1

    .line 167
    move-object p1, p0

    .line 168
    move-object p0, v9

    .line 169
    :goto_4
    invoke-interface {p0, v4}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v2, v6}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setPreviewReady(Z)V

    .line 173
    .line 174
    .line 175
    throw p1
.end method
