.class Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->updateProgress()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

.field final synthetic val$currentPosition:Ljava/math/BigInteger;

.field final synthetic val$finalProgress:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;ILjava/math/BigInteger;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;->val$finalProgress:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;->val$currentPosition:Ljava/math/BigInteger;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 4
    .line 5
    iget v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;->val$finalProgress:I

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lt5/l$a;->P(I)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;->this$0:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->mView:Lt5/l$a;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter$10;->val$currentPosition:Ljava/math/BigInteger;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/math/BigInteger;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-long v1, v1

    .line 21
    invoke-static {v1, v2}, Lcom/auraudio/music/helpers/lastfm/MusicUtils;->makeTimeString(J)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v0, v1}, Lt5/l$a;->R(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
