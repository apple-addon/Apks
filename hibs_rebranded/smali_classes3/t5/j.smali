.class public interface abstract Lt5/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt5/j$a;
    }
.end annotation


# virtual methods
.method public abstract getAlbumImageLoaderOptions()LS7/c;
.end method

.method public abstract getState()I
.end method

.method public abstract getView(Lt5/j$a;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
.end method

.method public abstract moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
.end method

.method public abstract onActivityResult(IILandroid/content/Intent;)V
.end method

.method public abstract onClickBackButton()V
.end method

.method public abstract onClickBatchModeButton()V
.end method

.method public abstract onClickChangeSortButton()V
.end method

.method public abstract onClickPlayAllMusicButton()V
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

.method public abstract onItemLongClick(Landroid/view/View;I)V
.end method

.method public abstract onResume()V
.end method

.method public abstract onStart()V
.end method

.method public abstract onStop()V
.end method
