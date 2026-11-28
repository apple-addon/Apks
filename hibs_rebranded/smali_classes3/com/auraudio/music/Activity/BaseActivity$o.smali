.class public Lcom/auraudio/music/Activity/BaseActivity$o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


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
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$o;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$o;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$000(Lcom/auraudio/music/Activity/BaseActivity;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$o;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$100(Lcom/auraudio/music/Activity/BaseActivity;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
