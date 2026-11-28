.class public Lcom/auraudio/music/Activity/BaseActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity;->r3(Landroid/content/Context;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;Landroid/content/Context;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$i;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity$i;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/BaseActivity$i;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$i;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$1000(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$i;->a:Landroid/content/Context;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$i;->b:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/Util;->setOnlineMusicSource(Landroid/content/Context;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$i;->c:Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
