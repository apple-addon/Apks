.class Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->doUpdateDatas(Lt5/C$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

.field final synthetic val$updateDatasCallback:Lt5/C$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Lt5/C$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->val$updateDatasCallback:Lt5/C$b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;Ljava/util/List;Lt5/C$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->lambda$callback$0(Ljava/util/List;Lt5/C$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$callback$0(Ljava/util/List;Lt5/C$b;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 10
    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$002(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/util/List;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/MenuListTool;->saveLocalMenuStringList(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/MenuListTool;->stringList2IntegerList(Ljava/util/List;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {p1, v1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$102(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/util/List;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1, v0}, Lcom/auraudio/music/tools/MenuListTool;->stringList2BooleanList(Ljava/util/List;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {p1, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$202(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/util/List;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 58
    .line 59
    iget-object v0, p1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 60
    .line 61
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 66
    .line 67
    invoke-static {v1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$200(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v0, p1, v1}, Lt5/C$a;->l0(Ljava/util/List;Ljava/util/List;)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 75
    .line 76
    invoke-static {p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->access$300(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V

    .line 77
    .line 78
    .line 79
    if-eqz p2, :cond_1

    .line 80
    .line 81
    invoke-interface {p2}, Lt5/C$b;->onCompleted()V

    .line 82
    .line 83
    .line 84
    :cond_1
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->val$updateDatasCallback:Lt5/C$b;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/T1;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, v0}, Lcom/auraudio/music/Presenter/T1;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;Ljava/util/List;Lt5/C$b;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
