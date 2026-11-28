.class public Lcom/auraudio/music/Activity/BaseActivity$p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity;->s3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$p;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$p;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$000(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$p;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$100(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p1, 0x1

    .line 19
    return p1
.end method
