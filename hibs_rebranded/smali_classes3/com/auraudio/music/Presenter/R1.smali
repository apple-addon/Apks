.class public final synthetic Lcom/auraudio/music/Presenter/R1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/C$b;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

.field public final synthetic b:LH4/D;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;LH4/D;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/R1;->a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/R1;->b:LH4/D;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCompleted()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/R1;->a:Lcom/auraudio/music/Presenter/LocalFragmentPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/R1;->b:LH4/D;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->b(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;LH4/D;)V

    return-void
.end method
