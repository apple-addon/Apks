.class public Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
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

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->c:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->b:Ljava/util/List;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->a:Landroid/content/Context;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/CharSequence;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->isBulkRender()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    if-ne p4, v1, :cond_0

    .line 28
    .line 29
    const v1, 0x7f0603e3

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const v1, 0x7f0603e2

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->c:Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity;)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-ne p4, p1, :cond_1

    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    const/4 p1, 0x4

    .line 53
    invoke-virtual {p2, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    :goto_1
    const p1, 0x7f080546

    .line 57
    .line 58
    .line 59
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 60
    .line 61
    .line 62
    new-instance p1, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d$a;

    .line 63
    .line 64
    invoke-direct {p1, p0, p4}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d$a;-><init>(Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p3, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 68
    .line 69
    .line 70
    return-void
.end method

.method public b(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->b:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->b:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->b:Ljava/util/List;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->a:Landroid/content/Context;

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
    :cond_0
    const p3, 0x7f0a095b

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    check-cast p3, Landroid/widget/TextView;

    .line 25
    .line 26
    const v0, 0x7f0a03fa

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    const v1, 0x7f0a0296

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    check-cast v1, Landroid/widget/ImageView;

    .line 43
    .line 44
    invoke-virtual {p0, p3, v0, v1, p1}, Lcom/auraudio/music/Activity/Activity3/UsbAudioLockSettingActivity$d;->a(Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V

    .line 45
    .line 46
    .line 47
    return-object p2
.end method
