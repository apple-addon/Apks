.class public final synthetic Lz5/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lz5/v$a;

.field public final synthetic b:Ly4/r;

.field public final synthetic c:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;


# direct methods
.method public synthetic constructor <init>(Lz5/v$a;Ly4/r;Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz5/u;->a:Lz5/v$a;

    .line 5
    .line 6
    iput-object p2, p0, Lz5/u;->b:Ly4/r;

    .line 7
    .line 8
    iput-object p3, p0, Lz5/u;->c:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz5/u;->a:Lz5/v$a;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/u;->b:Ly4/r;

    .line 4
    .line 5
    iget-object v2, p0, Lz5/u;->c:Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lz5/v$a;->b(Lz5/v$a;Ly4/r;Lcom/auraudio/music/jellyfin/activity/AlbumInfoActivity$f;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
