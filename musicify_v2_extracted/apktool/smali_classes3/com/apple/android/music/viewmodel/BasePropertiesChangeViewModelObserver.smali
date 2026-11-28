.class public abstract Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final owner:Landroidx/lifecycle/C;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;->owner:Landroidx/lifecycle/C;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getOwner()Landroidx/lifecycle/C;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;->owner:Landroidx/lifecycle/C;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onChanged(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;->onUpdate(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public abstract onUpdate(Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation
.end method
