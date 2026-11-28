.class public final synthetic Le6/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

.field public final synthetic d:LP6/A;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le6/s;->a:Landroid/widget/EditText;

    .line 5
    .line 6
    iput-object p2, p0, Le6/s;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Le6/s;->c:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 9
    .line 10
    iput-object p4, p0, Le6/s;->d:LP6/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Le6/s;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    iget-object v1, p0, Le6/s;->b:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Le6/s;->c:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;

    .line 6
    .line 7
    iget-object v3, p0, Le6/s;->d:LP6/A;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Le6/x;->a(Landroid/widget/EditText;Landroid/content/Context;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;LP6/A;Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
