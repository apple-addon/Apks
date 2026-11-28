.class public Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->b:Ljava/util/List;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->a:Landroid/content/Context;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->c(ILandroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final b(Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->y3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->b:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/CharSequence;

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    if-ne p4, v0, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x4

    .line 26
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->A3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;)[I

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    const p1, 0x7f080546

    .line 38
    .line 39
    .line 40
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 41
    .line 42
    .line 43
    new-instance p1, LB4/f5;

    .line 44
    .line 45
    invoke-direct {p1, p0, p4}, LB4/f5;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/16 p1, 0x8

    .line 53
    .line 54
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    :goto_1
    return-void
.end method

.method public final synthetic c(ILandroid/view/View;)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 2
    .line 3
    invoke-static {p2, p2, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->B3(Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;Landroid/content/Context;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->b:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f0d01b2

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_0

    .line 22
    .line 23
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p3, p2, v0}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 27
    .line 28
    .line 29
    :cond_0
    const p3, 0x7f0a095b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    check-cast p3, Landroid/widget/TextView;

    .line 37
    .line 38
    const v0, 0x7f0a03fa

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    check-cast v0, Landroid/widget/ImageView;

    .line 46
    .line 47
    const v1, 0x7f0a0296

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Landroid/widget/ImageView;

    .line 55
    .line 56
    invoke-virtual {p0, p3, v0, v1, p1}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity$b;->b(Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V

    .line 57
    .line 58
    .line 59
    return-object p2
.end method
