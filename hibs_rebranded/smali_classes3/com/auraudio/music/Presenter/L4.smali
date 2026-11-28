.class public final synthetic Lcom/auraudio/music/Presenter/L4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/subsonicapi/entity/Genre;

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/subsonicapi/entity/Genre;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/L4;->a:Lcom/auraudio/subsonicapi/entity/Genre;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/L4;->b:Landroid/app/Activity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/L4;->a:Lcom/auraudio/subsonicapi/entity/Genre;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/L4;->b:Landroid/app/Activity;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/StreamGenresFragmentPresenter;->w(Lcom/auraudio/subsonicapi/entity/Genre;Landroid/app/Activity;)V

    return-void
.end method
