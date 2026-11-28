.class public Lcom/auraudio/music/ui/view/HeadViewLayout$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/HeadViewLayout;->a(Ljava/util/List;Landroidx/viewpager/widget/ViewPager;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/view/HeadViewLayout;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/HeadViewLayout;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/HeadViewLayout$a;->a:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 0

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/view/HeadViewLayout$a;->a:Lcom/auraudio/music/ui/view/HeadViewLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/view/HeadViewLayout;->setSelectTitle(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
