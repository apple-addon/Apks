.class Lcom/auraudio/music/Presenter/LoginActivityPresenter$12;
.super Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/LoginActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$BaseUiListener;-><init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public doComplete(Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$600(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$12;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 7
    .line 8
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$700(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lorg/json/JSONObject;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
