.class public Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:[I

.field public c:[Ljava/lang/String;

.field public final synthetic d:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;Landroid/content/Context;)V
    .locals 3

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->d:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x4

    .line 7
    new-array v0, v0, [I

    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->b:[I

    .line 10
    .line 11
    const v0, 0x7f130656

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const-string v0, "24 bits"

    .line 19
    .line 20
    const-string v1, "32 bits"

    .line 21
    .line 22
    const-string v2, "16 bits"

    .line 23
    .line 24
    filled-new-array {p1, v2, v0, v1}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->c:[Ljava/lang/String;

    .line 29
    .line 30
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->a:Landroid/content/Context;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final a(Landroid/widget/TextView;Landroid/widget/ImageView;I)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceAsColor"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->d:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->b:[I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;->y3(Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;[I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->c:[Ljava/lang/String;

    .line 10
    .line 11
    aget-object v1, v1, p3

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->b:[I

    .line 21
    .line 22
    aget v2, v2, p3

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    if-ne v2, v3, :cond_0

    .line 26
    .line 27
    const v2, 0x7f0603e2

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const v2, 0x7f0603e3

    .line 32
    .line 33
    .line 34
    :goto_0
    invoke-virtual {v1, p1, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 35
    .line 36
    .line 37
    if-ne p3, v0, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/4 p1, 0x4

    .line 45
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-void
.end method

.method public b([I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->b:[I

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->c:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->c:[Ljava/lang/String;

    .line 2
    .line 3
    aget-object p1, v0, p1

    .line 4
    .line 5
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->a:Landroid/content/Context;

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
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->d:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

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
    const/16 v2, 0x8

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p3, v0, p1}, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;->a(Landroid/widget/TextView;Landroid/widget/ImageView;I)V

    .line 62
    .line 63
    .line 64
    return-object p2
.end method
