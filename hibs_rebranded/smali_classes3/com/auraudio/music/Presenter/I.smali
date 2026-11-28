.class public final synthetic Lcom/auraudio/music/Presenter/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/w;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AliyunpanActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AliyunpanActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/I;->a:Lcom/auraudio/music/Presenter/AliyunpanActivityPresenter;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/I;->a:Lcom/auraudio/music/Presenter/AliyunpanActivityPresenter;

    check-cast p1, Ly1/z;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/AliyunpanActivityPresenter;->d(Lcom/auraudio/music/Presenter/AliyunpanActivityPresenter;Ly1/z;)V

    return-void
.end method
