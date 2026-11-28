.class public final synthetic Lcom/auraudio/music/Presenter/T1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lt5/C$b;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;Ljava/util/List;Lt5/C$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/T1;->a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/T1;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/T1;->c:Lt5/C$b;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/T1;->a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/T1;->b:Ljava/util/List;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/T1;->c:Lt5/C$b;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;->a(Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;Ljava/util/List;Lt5/C$b;)V

    return-void
.end method
