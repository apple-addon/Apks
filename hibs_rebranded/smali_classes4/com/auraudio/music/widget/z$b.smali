.class public Lcom/auraudio/music/widget/z$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/z;->e()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/z$b;->a:Lcom/auraudio/music/widget/z;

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
    iget-object p1, p0, Lcom/auraudio/music/widget/z$b;->a:Lcom/auraudio/music/widget/z;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/z;->c(Lcom/auraudio/music/widget/z;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/widget/z$b;->a:Lcom/auraudio/music/widget/z;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/widget/z;->c(Lcom/auraudio/music/widget/z;)LP6/A;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
