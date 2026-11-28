.class public final synthetic Lcom/auraudio/music/Presenter/n1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/n1;->a:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/n1;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/n1;->c:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/Presenter/n1;->d:Ljava/lang/String;

    iput-object p5, p0, Lcom/auraudio/music/Presenter/n1;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/n1;->a:Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/n1;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/n1;->c:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/n1;->d:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/n1;->e:Ljava/lang/Object;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;->a(Lcom/auraudio/music/Presenter/Cloud189ActivityPresenter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method
