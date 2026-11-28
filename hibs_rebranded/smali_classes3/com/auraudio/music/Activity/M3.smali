.class public final synthetic Lcom/auraudio/music/Activity/M3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/StreamSearchActivity;

.field public final synthetic b:Landroid/widget/EditText;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/StreamSearchActivity;Landroid/widget/EditText;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/M3;->a:Lcom/auraudio/music/Activity/StreamSearchActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/M3;->b:Landroid/widget/EditText;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/M3;->a:Lcom/auraudio/music/Activity/StreamSearchActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/M3;->b:Landroid/widget/EditText;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Activity/StreamSearchActivity;->y3(Lcom/auraudio/music/Activity/StreamSearchActivity;Landroid/widget/EditText;Landroid/view/View;)V

    return-void
.end method
