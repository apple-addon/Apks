.class public Lcom/auraudio/music/Activity/EqActivity$r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/EqActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "r"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$r;->a:Lcom/auraudio/music/Activity/EqActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/EqActivity$r;->a:Lcom/auraudio/music/Activity/EqActivity;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/Activity/e2;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Lcom/auraudio/music/Activity/e2;-><init>(Lcom/auraudio/music/Activity/EqActivity;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p1, v0}, Lcom/auraudio/music/Activity/EqActivity;->l6(Landroid/content/Context;Lcom/auraudio/music/Activity/EqActivity$p;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
