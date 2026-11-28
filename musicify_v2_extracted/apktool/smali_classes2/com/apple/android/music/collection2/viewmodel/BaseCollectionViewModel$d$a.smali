.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field public final synthetic a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$d$a;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, LP9/c;

    .line 2
    .line 3
    iget-object p2, p1, LP9/c;->a:Lcom/apple/android/music/common/v0;

    .line 4
    .line 5
    iget-object p2, p2, Lcom/apple/android/music/common/v0;->a:Ljava/lang/String;

    .line 6
    .line 7
    if-eqz p2, :cond_b

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$d$a;->a:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getLibraryStateMachine$p(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LF7/x;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    iget-object p1, p1, LP9/c;->a:Lcom/apple/android/music/common/v0;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 21
    .line 22
    invoke-interface {v0, p2}, LF7/q;->isCurrentCollection(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget p1, p1, Lcom/apple/android/music/common/v0;->b:I

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v3, 0x1

    .line 30
    const/4 v4, 0x2

    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-interface {v0}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    if-eqz p2, :cond_0

    .line 44
    .line 45
    invoke-virtual {p2, p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setLikeState(I)V

    .line 46
    .line 47
    .line 48
    :cond_0
    invoke-interface {v0}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    if-eqz p2, :cond_1

    .line 53
    .line 54
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    if-ne p1, v4, :cond_2

    .line 60
    .line 61
    move v2, v3

    .line 62
    :cond_2
    :goto_0
    invoke-virtual {p0, v2}, LF7/x;->i(Z)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, p1}, LF7/q;->onContainerFavoriteUpdated(I)V

    .line 66
    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_3
    invoke-interface {v0, p2}, LF7/q;->getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    const/4 v1, 0x0

    .line 81
    :goto_1
    if-eqz v1, :cond_5

    .line 82
    .line 83
    invoke-virtual {v1, p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->setLikeState(I)V

    .line 84
    .line 85
    .line 86
    :cond_5
    if-ne p1, v4, :cond_6

    .line 87
    .line 88
    move v9, v3

    .line 89
    goto :goto_2

    .line 90
    :cond_6
    move v9, v2

    .line 91
    :goto_2
    if-eqz v0, :cond_7

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    :cond_7
    iget-object p0, p0, LF7/x;->e:LF7/K;

    .line 97
    .line 98
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    iget-object p0, p0, LF7/K;->a:LQj/y0;

    .line 102
    .line 103
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, LJj/a;

    .line 108
    .line 109
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, LD7/u$a;

    .line 114
    .line 115
    if-nez p1, :cond_8

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_8
    invoke-virtual {p0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    move-object v0, p1

    .line 123
    check-cast v0, LJj/a;

    .line 124
    .line 125
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    move-object v5, v1

    .line 130
    check-cast v5, LD7/u$a;

    .line 131
    .line 132
    if-nez v5, :cond_9

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_9
    const/4 v8, 0x0

    .line 136
    const/16 v12, 0x37

    .line 137
    .line 138
    const/4 v6, 0x0

    .line 139
    const/4 v7, 0x0

    .line 140
    const/4 v10, 0x0

    .line 141
    const/4 v11, 0x0

    .line 142
    invoke-static/range {v5 .. v12}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_a

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_a
    invoke-interface {v0, p2, v1}, LJj/a;->S(Ljava/lang/String;LD7/u$a;)LJj/a;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    :goto_3
    invoke-virtual {p0, p1, v0}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_8

    .line 162
    .line 163
    :cond_b
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0
.end method
