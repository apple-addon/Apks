.class public Lcom/auraudio/music/ui/fragment/h1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/h1;->initListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/h1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/h1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1$a;->a:Lcom/auraudio/music/ui/fragment/h1;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/h1$a;->a:Lcom/auraudio/music/ui/fragment/h1;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/h1;->y1(Lcom/auraudio/music/ui/fragment/h1;)Lt5/Y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p1}, Lt5/Y;->onClickBackButton(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
