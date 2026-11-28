.class public interface abstract Lt5/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt5/M$a;
    }
.end annotation


# virtual methods
.method public abstract getView(Lt5/M$a;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
.end method

.method public abstract moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
.end method

.method public abstract onClickBatchModeButton()V
.end method

.method public abstract onClickChangeShowButton()V
.end method

.method public abstract onClickPlayAllButton()V
.end method

.method public abstract onClickPlayRandomButton()V
.end method

.method public abstract onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation
.end method

.method public abstract onResume()V
.end method

.method public abstract onStart()V
.end method

.method public abstract onStop()V
.end method
