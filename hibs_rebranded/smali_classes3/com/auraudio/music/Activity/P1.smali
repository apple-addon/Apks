.class public final synthetic Lcom/auraudio/music/Activity/P1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/MyHofizontalScrollView$a;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/EqActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/P1;->a:Lcom/auraudio/music/Activity/EqActivity;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;IIII)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/P1;->a:Lcom/auraudio/music/Activity/EqActivity;

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/Activity/EqActivity;->a4(Lcom/auraudio/music/Activity/EqActivity;Landroid/view/View;IIII)V

    return-void
.end method
