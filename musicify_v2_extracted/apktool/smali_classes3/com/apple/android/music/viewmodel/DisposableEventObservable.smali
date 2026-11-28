.class public Lcom/apple/android/music/viewmodel/DisposableEventObservable;
.super Landroidx/lifecycle/MutableLiveData;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/lifecycle/MutableLiveData<",
        "TT;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/C;",
            "Landroidx/lifecycle/K<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/viewmodel/DisposableEventObservable$1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/viewmodel/DisposableEventObservable$1;-><init>(Lcom/apple/android/music/viewmodel/DisposableEventObservable;Landroidx/lifecycle/K;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
