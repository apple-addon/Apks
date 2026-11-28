.class Lcom/apple/android/music/viewmodel/SingleLiveEventObservable$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

.field final synthetic val$originalObserver:Landroidx/lifecycle/K;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;Landroidx/lifecycle/K;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable$1;->this$0:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable$1;->val$originalObserver:Landroidx/lifecycle/K;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable$1;->this$0:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->EMPTY_INSTANCE:Ljava/lang/Object;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable$1;->val$originalObserver:Landroidx/lifecycle/K;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Landroidx/lifecycle/K;->onChanged(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable$1;->this$0:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 14
    .line 15
    iget-object p1, p0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->EMPTY_INSTANCE:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
