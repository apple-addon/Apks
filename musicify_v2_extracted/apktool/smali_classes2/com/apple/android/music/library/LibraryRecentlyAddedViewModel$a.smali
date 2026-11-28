.class public final Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->loadData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/results/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$a;->a:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel$a;->a:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->f(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    if-eqz p1, :cond_3

    .line 23
    .line 24
    new-instance v0, Lcom/apple/android/music/medialibrary/a;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/apple/android/medialibrary/results/l;->addObserver(LZ6/f$a;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->l(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;Lcom/apple/android/medialibrary/results/l;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-lez v0, :cond_1

    .line 40
    .line 41
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->d(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->g(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->d(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->k(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->e(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const v1, 0x7f140496

    .line 72
    .line 73
    .line 74
    invoke-static {p0, v1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->j(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->c(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const v1, 0x7f140495

    .line 86
    .line 87
    .line 88
    invoke-static {p0, v1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->j(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->e(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->i(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const v2, 0x7f14049b

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->c(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->i(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const v2, 0x7f140499

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 133
    .line 134
    .line 135
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->h(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :cond_3
    invoke-static {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->h(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;)V

    .line 140
    .line 141
    .line 142
    return-void
.end method
