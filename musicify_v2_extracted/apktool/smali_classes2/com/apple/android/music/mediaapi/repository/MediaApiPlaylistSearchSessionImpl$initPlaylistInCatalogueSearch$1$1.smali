.class final Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1$WhenMappings;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LA9/a;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1"
    f = "MediaApiPlaylistSearchSessionImpl.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LA9/a;",
        "kotlin.jvm.PlatformType",
        "it",
        "",
        "<anonymous>",
        "(LA9/a;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $$this$launch:LNj/G;

.field synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;LNj/G;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->$$this$launch:LNj/G;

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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->$$this$launch:LNj/G;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;LNj/G;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(LA9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA9/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA9/a;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->invoke(LA9/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_8

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p1, LA9/a;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    iget-object v0, p1, LA9/a;->a:LA9/b;

    .line 20
    .line 21
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 25
    .line 26
    iget-object p1, p1, LA9/a;->a:LA9/b;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    aget v0, v0, v1

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    if-eq v0, v1, :cond_1

    .line 36
    .line 37
    const/4 v1, 0x2

    .line 38
    if-eq v0, v1, :cond_1

    .line 39
    .line 40
    const/4 p1, 0x3

    .line 41
    if-eq v0, p1, :cond_7

    .line 42
    .line 43
    const/4 p1, 0x4

    .line 44
    if-ne v0, p1, :cond_0

    .line 45
    .line 46
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 47
    .line 48
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string p1, " There has been an error while paginating "

    .line 53
    .line 54
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    invoke-static {p0}, LNj/K;->c(I)V

    .line 59
    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_0
    new-instance p0, Lai/n;

    .line 63
    .line 64
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getLastSearchedTerm$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    sget-object v1, LA9/b;->ON_PAGE_LOADED:LA9/b;

    .line 84
    .line 85
    if-ne p1, v1, :cond_4

    .line 86
    .line 87
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItems(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    const-string v0, "SearchTerm is null or Pagination OFF "

    .line 100
    .line 101
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    invoke-static {p1}, LNj/K;->c(I)V

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 109
    .line 110
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 114
    .line 115
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getLoadAllPaginationJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)LNj/r0;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-eqz p1, :cond_5

    .line 120
    .line 121
    invoke-interface {p1}, LNj/r0;->isActive()Z

    .line 122
    .line 123
    .line 124
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 125
    .line 126
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getLoadAllPaginationJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)LNj/r0;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    if-eqz p1, :cond_6

    .line 131
    .line 132
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 133
    .line 134
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$getLoadAllPaginationJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)LNj/r0;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_7

    .line 139
    .line 140
    invoke-interface {p1}, LNj/r0;->isActive()Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-nez p1, :cond_7

    .line 145
    .line 146
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 147
    .line 148
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1;->$$this$launch:LNj/G;

    .line 149
    .line 150
    invoke-static {p1, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->access$loadAllSearchInPlaylistCatalogue(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;LNj/G;)V

    .line 151
    .line 152
    .line 153
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0

    .line 156
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 157
    .line 158
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 159
    .line 160
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    throw p0
.end method
