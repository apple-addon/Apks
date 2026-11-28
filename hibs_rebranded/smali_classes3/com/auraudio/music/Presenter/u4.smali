.class public final synthetic Lcom/auraudio/music/Presenter/u4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/subsonicapi/entity/Artist;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/Artist;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/u4;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/u4;->b:Lcom/auraudio/subsonicapi/entity/Artist;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/u4;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/u4;->b:Lcom/auraudio/subsonicapi/entity/Artist;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/StreamArtistsFragmentPresenter;->w(Landroid/content/Context;Lcom/auraudio/subsonicapi/entity/Artist;)V

    return-void
.end method
