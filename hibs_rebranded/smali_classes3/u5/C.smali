.class public final synthetic Lu5/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

.field public final synthetic b:Landroid/widget/EditText;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/jellyfin/activity/SearchActivity;Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu5/C;->a:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lu5/C;->b:Landroid/widget/EditText;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lu5/C;->a:Lcom/auraudio/music/jellyfin/activity/SearchActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lu5/C;->b:Landroid/widget/EditText;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/jellyfin/activity/SearchActivity;->A3(Lcom/auraudio/music/jellyfin/activity/SearchActivity;Landroid/widget/EditText;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
