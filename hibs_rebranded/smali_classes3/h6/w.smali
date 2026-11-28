.class public final synthetic Lh6/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:I

.field public final synthetic c:LP6/A;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;ILP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lh6/w;->a:Landroid/app/Activity;

    .line 5
    .line 6
    iput p2, p0, Lh6/w;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lh6/w;->c:LP6/A;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lh6/w;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iget v1, p0, Lh6/w;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lh6/w;->c:LP6/A;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/onlinesource/sonyhires/c;->b(Landroid/app/Activity;ILP6/A;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
