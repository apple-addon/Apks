.class public final synthetic Lcom/auraudio/music/Presenter/K4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/auraudio/subsonicapi/entity/Genre;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/K4;->a:Landroid/app/Activity;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/K4;->b:Lcom/auraudio/subsonicapi/entity/Genre;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/K4;->a:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/K4;->b:Lcom/auraudio/subsonicapi/entity/Genre;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->g(Landroid/app/Activity;Lcom/auraudio/subsonicapi/entity/Genre;)V

    return-void
.end method
