.class public final synthetic Lcom/auraudio/music/Activity/Q3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StreamSearchActivity$c;

.field public final synthetic b:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/StreamSearchActivity$c;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/Q3;->a:Lcom/auraudio/music/Activity/StreamSearchActivity$c;

    iput-object p2, p0, Lcom/auraudio/music/Activity/Q3;->b:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Q3;->a:Lcom/auraudio/music/Activity/StreamSearchActivity$c;

    iget-object v1, p0, Lcom/auraudio/music/Activity/Q3;->b:Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/StreamSearchActivity$c;->m(Lcom/auraudio/music/Activity/StreamSearchActivity$c;Lcom/auraudio/music/Presenter/StreamSearchActivityPresenter$HisKeyword;Landroid/view/View;)V

    return-void
.end method
