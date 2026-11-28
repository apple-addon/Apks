.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;-><init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/r<",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Ljava/lang/Boolean;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "LTa/n0;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$shaderState$1"
    f = "PlaylistEditViewModel.kt"
    l = {
        0x9b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Z

.field public synthetic c:Z

.field public synthetic d:Z

.field public final synthetic e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 2
    .line 3
    const/4 p1, 0x4

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    check-cast p3, Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    check-cast p4, Lkotlin/coroutines/Continuation;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 24
    .line 25
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    iput-boolean p1, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->b:Z

    .line 29
    .line 30
    iput-boolean p2, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->c:Z

    .line 31
    .line 32
    iput-boolean p3, v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->d:Z

    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->a:I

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
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->d:Z

    .line 11
    .line 12
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->c:Z

    .line 13
    .line 14
    iget-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->b:Z

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->b:Z

    .line 32
    .line 33
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->c:Z

    .line 34
    .line 35
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->d:Z

    .line 36
    .line 37
    sget-object v4, Lja/B;->a:Lja/B;

    .line 38
    .line 39
    iput-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->b:Z

    .line 40
    .line 41
    iput-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->c:Z

    .line 42
    .line 43
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->d:Z

    .line 44
    .line 45
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->a:I

    .line 46
    .line 47
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 52
    .line 53
    sget-object v6, Lja/B;->i:LO2/e$a;

    .line 54
    .line 55
    invoke-virtual {v4, v6, v5, p0}, Lja/E0;->e(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-ne v4, v0, :cond_2

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_2
    move v0, p1

    .line 63
    move-object p1, v4

    .line 64
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 71
    .line 72
    const/16 v5, 0x1f

    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    if-lt v4, v5, :cond_3

    .line 76
    .line 77
    move v4, v2

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    move v4, v6

    .line 80
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$q;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getApp()Landroid/app/Application;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    const-string v5, "getApplicationContext(...)"

    .line 91
    .line 92
    invoke-static {p0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sget-object v5, LRb/I;->a:Ljava/util/List;

    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    const-string v5, "batterymanager"

    .line 102
    .line 103
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    instance-of v5, p0, Landroid/os/BatteryManager;

    .line 108
    .line 109
    if-eqz v5, :cond_4

    .line 110
    .line 111
    check-cast p0, Landroid/os/BatteryManager;

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_4
    const/4 p0, 0x0

    .line 115
    :goto_2
    if-nez p0, :cond_6

    .line 116
    .line 117
    :cond_5
    :goto_3
    move v2, v6

    .line 118
    goto :goto_4

    .line 119
    :cond_6
    const/4 v5, 0x4

    .line 120
    invoke-virtual {p0, v5}, Landroid/os/BatteryManager;->getIntProperty(I)I

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    const/high16 v5, -0x80000000

    .line 125
    .line 126
    if-ne p0, v5, :cond_7

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_7
    const/16 v5, 0xf

    .line 130
    .line 131
    if-gt p0, v5, :cond_5

    .line 132
    .line 133
    :goto_4
    if-eqz v1, :cond_b

    .line 134
    .line 135
    if-eqz v3, :cond_8

    .line 136
    .line 137
    goto :goto_6

    .line 138
    :cond_8
    if-eqz v4, :cond_a

    .line 139
    .line 140
    if-nez v0, :cond_a

    .line 141
    .line 142
    if-nez v2, :cond_a

    .line 143
    .line 144
    if-eqz p1, :cond_9

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_9
    sget-object p0, LTa/n0$b;->a:LTa/n0$b;

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_a
    :goto_5
    sget-object p0, LTa/n0$a;->a:LTa/n0$a;

    .line 151
    .line 152
    goto :goto_7

    .line 153
    :cond_b
    :goto_6
    sget-object p0, LTa/n0$c;->a:LTa/n0$c;

    .line 154
    .line 155
    :goto_7
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    return-object p0
.end method
