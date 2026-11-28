.class Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->createDelecteAlbumDialog(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

.field final synthetic val$albumName:Ljava/lang/String;

.field final synthetic val$exitAppDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;Ljava/lang/String;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->val$albumName:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->val$exitAppDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->val$albumName:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3$1;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3$1;-><init>(Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/tools/AudioItemUtil;->deleteAlbum(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/tools/AudioItemUtil$DeleteCallback;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumFragmentPresenter$3;->val$exitAppDialog:LP6/A;

    .line 16
    .line 17
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
