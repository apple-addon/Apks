.class public final synthetic Li5/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/emby/activity/ServerListActivity$a;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/emby/activity/ServerListActivity$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li5/y;->a:Lcom/auraudio/music/emby/activity/ServerListActivity$a;

    .line 5
    .line 6
    iput p2, p0, Li5/y;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Li5/y;->a:Lcom/auraudio/music/emby/activity/ServerListActivity$a;

    .line 2
    .line 3
    iget v1, p0, Li5/y;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/emby/activity/ServerListActivity$a;->m(Lcom/auraudio/music/emby/activity/ServerListActivity$a;ILandroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
