.class Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiCollectionActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadedPageChangeListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiCollectionActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionActivity;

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
    .locals 3

    .line 1
    const v0, 0x7f0603eb

    .line 2
    .line 3
    .line 4
    const v1, 0x7f0603ea

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-eq p1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionActivity;

    .line 18
    .line 19
    invoke-static {v2}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->access$000(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)Landroid/widget/TextView;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {p1, v2, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionActivity;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)Landroid/widget/TextView;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionActivity;

    .line 45
    .line 46
    invoke-static {v2}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->access$000(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)Landroid/widget/TextView;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {p1, v2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 51
    .line 52
    .line 53
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiCollectionActivity$DownloadedPageChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiCollectionActivity;

    .line 58
    .line 59
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiCollectionActivity;->access$100(Lcom/auraudio/music/dingfang/HiFiCollectionActivity;)Landroid/widget/TextView;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void
.end method
