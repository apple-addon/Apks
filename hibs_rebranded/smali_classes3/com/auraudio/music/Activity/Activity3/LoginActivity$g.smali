.class public Lcom/auraudio/music/Activity/Activity3/LoginActivity$g;
.super Landroid/text/style/ClickableSpan;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/LoginActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/LoginActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/LoginActivity;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$g;->b:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$g;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$g;->b:Lcom/auraudio/music/Activity/Activity3/LoginActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/LoginActivity;->E3(Lcom/auraudio/music/Activity/Activity3/LoginActivity;)Lt5/D;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/LoginActivity$g;->a:I

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lt5/D;->onClickUserArgumentPrivacy(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
