.class public final synthetic Lh6/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/c;

.field public final synthetic b:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh6/u;->a:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 5
    .line 6
    iput-object p2, p0, Lh6/u;->b:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lh6/u;->a:Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 2
    .line 3
    iget-object v1, p0, Lh6/u;->b:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->c(Lcom/auraudio/music/onlinesource/sonyhires/c;Landroid/content/Context;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
