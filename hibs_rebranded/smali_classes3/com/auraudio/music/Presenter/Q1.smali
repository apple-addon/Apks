.class public final synthetic Lcom/auraudio/music/Presenter/Q1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/C$b;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/Q1;->a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    return-void
.end method


# virtual methods
.method public final onCompleted()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/Q1;->a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->c(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V

    return-void
.end method
