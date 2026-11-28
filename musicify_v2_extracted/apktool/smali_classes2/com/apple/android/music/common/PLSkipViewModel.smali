.class public Lcom/apple/android/music/common/PLSkipViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# instance fields
.field private skipEvent:Z


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/common/PLSkipViewModel;->skipEvent:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public isSkipEvent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/PLSkipViewModel;->skipEvent:Z

    .line 2
    .line 3
    return p0
.end method

.method public setSkipEvent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/PLSkipViewModel;->skipEvent:Z

    .line 2
    .line 3
    return-void
.end method
