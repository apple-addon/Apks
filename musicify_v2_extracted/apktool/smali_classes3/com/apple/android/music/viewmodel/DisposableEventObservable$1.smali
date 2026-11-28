.class Lcom/apple/android/music/viewmodel/DisposableEventObservable$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/viewmodel/DisposableEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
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
.field final synthetic this$0:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

.field final synthetic val$originalObserver:Landroidx/lifecycle/K;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/DisposableEventObservable;Landroidx/lifecycle/K;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/DisposableEventObservable$1;->this$0:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/viewmodel/DisposableEventObservable$1;->val$originalObserver:Landroidx/lifecycle/K;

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
    iget-object v0, p0, Lcom/apple/android/music/viewmodel/DisposableEventObservable$1;->val$originalObserver:Landroidx/lifecycle/K;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroidx/lifecycle/K;->onChanged(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/viewmodel/DisposableEventObservable$1;->this$0:Lcom/apple/android/music/viewmodel/DisposableEventObservable;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
