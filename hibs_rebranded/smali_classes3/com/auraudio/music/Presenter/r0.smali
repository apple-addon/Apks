.class public final synthetic Lcom/auraudio/music/Presenter/r0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Presenter/AudioUnitProcessor$OnDataChangedListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

.field public final synthetic b:Landroid/widget/LinearLayout;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/r0;->a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/r0;->b:Landroid/widget/LinearLayout;

    return-void
.end method


# virtual methods
.method public final onUpdated(Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/r0;->a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/r0;->b:Landroid/widget/LinearLayout;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->q(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Landroid/widget/LinearLayout;Ljava/util/List;)V

    return-void
.end method
