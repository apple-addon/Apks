.class public Lcom/auraudio/music/onlinesource/tidal/c$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/tidal/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/onlinesource/tidal/c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/c$b;->b:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/c$b;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/c$b;->b:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/c$b;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/tidal/c;->b(Lcom/auraudio/music/onlinesource/tidal/c;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/c$b;->b:Lcom/auraudio/music/onlinesource/tidal/c;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/tidal/c;->a:Lcom/auraudio/music/onlinesource/tidal/a$a;

    .line 12
    .line 13
    invoke-interface {v0}, Lcom/auraudio/music/onlinesource/tidal/a$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
