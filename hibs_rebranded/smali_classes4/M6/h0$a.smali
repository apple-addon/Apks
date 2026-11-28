.class public LM6/h0$a;
.super Landroidx/viewpager/widget/ViewPager$m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/h0;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/h0;


# direct methods
.method public constructor <init>(LM6/h0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/h0$a;->a:LM6/h0;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/viewpager/widget/ViewPager$m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageSelected(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/h0$a;->a:LM6/h0;

    .line 2
    .line 3
    invoke-static {v0}, LM6/h0;->E1(LM6/h0;)Lcom/auraudio/music/ui/adapters/CustomLrcPagerAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v0, p0, LM6/h0$a;->a:LM6/h0;

    .line 11
    .line 12
    invoke-static {v0, p1}, LM6/h0;->F1(LM6/h0;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
