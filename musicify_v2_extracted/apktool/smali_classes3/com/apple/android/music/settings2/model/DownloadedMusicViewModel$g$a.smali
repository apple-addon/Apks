.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2$didRun$1"
    f = "DownloadedMusicViewModel.kt"
    l = {
        0x23b,
        0x23e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;ZLjava/util/ArrayList;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->d:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->e:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->d:Z

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;ZLjava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->e:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->a:Landroid/content/Context;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    move-object v5, p0

    .line 21
    goto :goto_2

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->a:Landroid/content/Context;

    .line 31
    .line 32
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-nez p1, :cond_3

    .line 44
    .line 45
    invoke-static {}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 49
    .line 50
    return-object p0

    .line 51
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->c:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 52
    .line 53
    invoke-virtual {v1}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    :try_start_2
    iget-boolean v5, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->d:Z

    .line 62
    .line 63
    if-eqz v5, :cond_5

    .line 64
    .line 65
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->W()Lzh/m;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->a:Landroid/content/Context;

    .line 72
    .line 73
    iput v4, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->b:I

    .line 74
    .line 75
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v0, :cond_4

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    move-object p0, v1

    .line 83
    :goto_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p0}, Ls8/j;->a(Landroid/content/Context;)V

    .line 87
    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_5
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 91
    .line 92
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/library/a;->X(Ljava/util/ArrayList;)Lzh/m;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iput-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->a:Landroid/content/Context;

    .line 97
    .line 98
    iput v3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;->b:I

    .line 99
    .line 100
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    if-ne p0, v0, :cond_6

    .line 105
    .line 106
    :goto_1
    return-object v0

    .line 107
    :cond_6
    move-object v5, v1

    .line 108
    :goto_2
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_7

    .line 117
    .line 118
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 123
    .line 124
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 128
    .line 129
    .line 130
    move-result-wide v6

    .line 131
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    const-string v9, "deleteLocalFilesForSelectedItems"

    .line 136
    .line 137
    const/4 v10, 0x0

    .line 138
    invoke-static/range {v5 .. v10}, Ls8/j;->b(Landroid/content/Context;JILjava/lang/String;LD9/n;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 139
    .line 140
    .line 141
    goto :goto_3

    .line 142
    :catch_0
    invoke-static {}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    const/4 v4, 0x0

    .line 146
    :cond_7
    :goto_4
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    return-object p0

    .line 151
    :catch_1
    move-exception v0

    .line 152
    move-object p0, v0

    .line 153
    throw p0
.end method
