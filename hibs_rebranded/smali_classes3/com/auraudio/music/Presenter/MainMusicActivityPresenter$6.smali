.class Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->initViewPager()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field private isTouch:Z

.field final synthetic this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->isTouch:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->isTouch:Z

    .line 5
    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->isTouch:Z

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$1100(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    sget-object v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 27
    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v2, "onPageScrollStateChanged"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Lt5/F$a;->C1(Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->mView:Lt5/F$a;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-interface {v0, v1}, Lt5/F$a;->C1(Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 29
    .line 30
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$800(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;I)V

    .line 31
    .line 32
    .line 33
    sget-object v0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->logger:Lorg/apache/log4j/Logger;

    .line 34
    .line 35
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "onPageSelected:"

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-ne p1, v0, :cond_2

    .line 62
    .line 63
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->isTouch:Z

    .line 64
    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    .line 68
    .line 69
    const/4 v0, 0x2

    .line 70
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;I)V

    .line 71
    .line 72
    .line 73
    :cond_2
    return-void
.end method
