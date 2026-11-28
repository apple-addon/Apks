.class public final synthetic Lcom/auraudio/music/Presenter/v4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/subsonicapi/entity/Artist;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/subsonicapi/entity/Artist;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/v4;->a:Lcom/auraudio/subsonicapi/entity/Artist;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/v4;->b:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/v4;->a:Lcom/auraudio/subsonicapi/entity/Artist;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/v4;->b:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->z(Lcom/auraudio/subsonicapi/entity/Artist;Landroid/content/Context;)V

    return-void
.end method
