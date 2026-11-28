.class public final synthetic Lcom/auraudio/music/Activity/U3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StreamSearchActivity$f;

.field public final synthetic b:Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/StreamSearchActivity$f;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/U3;->a:Lcom/auraudio/music/Activity/StreamSearchActivity$f;

    iput-object p2, p0, Lcom/auraudio/music/Activity/U3;->b:Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/U3;->a:Lcom/auraudio/music/Activity/StreamSearchActivity$f;

    iget-object v1, p0, Lcom/auraudio/music/Activity/U3;->b:Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/StreamSearchActivity$f;->m(Lcom/auraudio/music/Activity/StreamSearchActivity$f;Lcom/auraudio/subsonicapi/entity/MusicDirectoryChild;Landroid/view/View;)V

    return-void
.end method
