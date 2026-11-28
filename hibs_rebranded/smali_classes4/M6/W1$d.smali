.class public LM6/W1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/W1;->onClickOptionButton(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/W1;


# direct methods
.method public constructor <init>(LM6/W1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/W1$d;->a:LM6/W1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onLoad()V
    .locals 0

    .line 1
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 2
    .line 3
    iget-object p2, p0, LM6/W1$d;->a:LM6/W1;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/d;->N(Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
