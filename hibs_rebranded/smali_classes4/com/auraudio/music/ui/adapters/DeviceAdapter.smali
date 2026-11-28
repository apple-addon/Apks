.class public Lcom/auraudio/music/ui/adapters/DeviceAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;,
        Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;
    }
.end annotation


# instance fields
.field private audioDeviceList:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation
.end field

.field private context:Landroid/content/Context;

.field private isheadset:Z

.field public list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 10
    .line 11
    iput-boolean p2, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->isheadset:Z

    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->context:Landroid/content/Context;

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    if-eqz p2, :cond_3

    .line 26
    .line 27
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getAudioDeviceList()Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->audioDeviceList:Ljava/util/Set;

    .line 32
    .line 33
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;

    .line 48
    .line 49
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;->type:Ljava/lang/Integer;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/4 v2, 0x3

    .line 56
    if-ne v1, v2, :cond_0

    .line 57
    .line 58
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/UserBaseinfo;->getmHibyUserBaseInfo()Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    if-eqz p2, :cond_3

    .line 73
    .line 74
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/userlogin/HibyUserBaseInfo;->getAudioDeviceList()Ljava/util/Set;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->audioDeviceList:Ljava/util/Set;

    .line 79
    .line 80
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    :cond_2
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;

    .line 95
    .line 96
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;->type:Ljava/lang/Integer;

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    const/4 v2, 0x1

    .line 103
    if-ne v1, v2, :cond_2

    .line 104
    .line 105
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 106
    .line 107
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    check-cast p1, Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 112
    .line 113
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 114
    .line 115
    invoke-virtual {p1, p2}, Lcom/auraudio/music/Activity/DeviceInfoActivity;->x3(Ljava/util/List;)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->isheadset:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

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

.method public getData()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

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
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    check-cast p3, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p3, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;

    .line 11
    .line 12
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/DeviceAdapter;)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->context:Landroid/content/Context;

    .line 16
    .line 17
    const v0, 0x7f0d00ad

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-static {p2, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    const v0, 0x7f0a024c

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/TextView;

    .line 33
    .line 34
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;->device_item_text:Landroid/widget/TextView;

    .line 35
    .line 36
    const v0, 0x7f0a0250

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/ImageButton;

    .line 44
    .line 45
    iput-object v0, p3, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;->device_tiem_delete:Landroid/widget/ImageButton;

    .line 46
    .line 47
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->isheadset:Z

    .line 51
    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;->device_item_text:Landroid/widget/TextView;

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;

    .line 63
    .line 64
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoEarphone;->model:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;->device_item_text:Landroid/widget/TextView;

    .line 71
    .line 72
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;

    .line 79
    .line 80
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoDAC;->productName:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 83
    .line 84
    .line 85
    :goto_1
    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/DeviceAdapter$ViewHolder;->device_tiem_delete:Landroid/widget/ImageButton;

    .line 86
    .line 87
    new-instance v0, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;

    .line 88
    .line 89
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/adapters/DeviceAdapter$DeleteListener;-><init>(Lcom/auraudio/music/ui/adapters/DeviceAdapter;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    return-object p2
.end method

.method public setdata(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/userlogin/model/ClientInfoAudioDevice;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DeviceAdapter;->list:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
