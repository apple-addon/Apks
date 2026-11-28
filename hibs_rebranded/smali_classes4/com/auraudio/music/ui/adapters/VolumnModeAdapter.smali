.class public Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;
    }
.end annotation


# instance fields
.field private commanDialog:LP6/A;

.field private context:Landroid/content/Context;

.field private modeItem:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field private renderer:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

.field public selectPosition:I

.field private volumeMode_dialog:LP6/A;

.field private volumnMode:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;LP6/A;Lcom/auraudio/music/ui/widgets/UserInfoItem3;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->selectPosition:I

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const v1, 0x7f130791

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const v2, 0x7f130794

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const v3, 0x7f130792

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    filled-new-array {v1, v2, p1}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumnMode:[Ljava/lang/String;

    .line 39
    .line 40
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->commanDialog:LP6/A;

    .line 41
    .line 42
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->modeItem:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 43
    .line 44
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->renderer:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 53
    .line 54
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->renderer:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 59
    .line 60
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->getForceUseVolCtl(Lcom/hiby/music/sdk/MediaPlayer$MediaRender;)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    const/4 p2, 0x2

    .line 67
    const/4 p3, 0x1

    .line 68
    if-eq p1, p3, :cond_1

    .line 69
    .line 70
    if-eq p1, p2, :cond_0

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    iput p3, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->selectPosition:I

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    iput p2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->selectPosition:I

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    iput v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->selectPosition:I

    .line 80
    .line 81
    :goto_0
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->lambda$getConfirmationDialog$1(Landroid/view/View$OnClickListener;Landroid/view/View;)V

    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->modeItem:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->getVolumnName(I)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->lambda$getConfirmationDialog$0(Landroid/view/View$OnClickListener;Landroid/view/View;)V

    return-void
.end method

.method private getConfirmationDialog(ILandroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 20
    .line 21
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 24
    .line 25
    const v3, 0x7f1306da

    .line 26
    .line 27
    .line 28
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Landroid/widget/TextView;

    .line 36
    .line 37
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 38
    .line 39
    invoke-direct {v0, v2}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(I)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 46
    .line 47
    const/high16 v2, 0x41200000    # 10.0f

    .line 48
    .line 49
    invoke-static {p1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    invoke-virtual {v0, p1, p1, p1, p1}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 57
    .line 58
    .line 59
    const/high16 p1, 0x41700000    # 15.0f

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 62
    .line 63
    .line 64
    const p1, -0x777778

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, LP6/A;->p(Landroid/view/View;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 76
    .line 77
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 78
    .line 79
    new-instance v0, Lcom/auraudio/music/ui/adapters/t;

    .line 80
    .line 81
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/ui/adapters/t;-><init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;Landroid/view/View$OnClickListener;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 88
    .line 89
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 90
    .line 91
    new-instance p2, Lcom/auraudio/music/ui/adapters/u;

    .line 92
    .line 93
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/ui/adapters/u;-><init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;Landroid/view/View$OnClickListener;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 100
    .line 101
    invoke-virtual {p1}, LP6/A;->show()V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 105
    .line 106
    new-instance p2, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$3;

    .line 107
    .line 108
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$3;-><init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;Landroid/view/View$OnClickListener;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)V

    .line 112
    .line 113
    .line 114
    return-void
.end method

.method private getVolumnName(I)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f130791

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasHwVolCtrl()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    const v1, 0x7f130792

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const v1, 0x7f130794

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, "("

    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p1, ")"

    .line 64
    .line 65
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumnMode:[Ljava/lang/String;

    .line 74
    .line 75
    aget-object p1, v0, p1

    .line 76
    .line 77
    :goto_1
    return-object p1
.end method

.method private synthetic lambda$getConfirmationDialog$0(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$getConfirmationDialog$1(Landroid/view/View$OnClickListener;Landroid/view/View;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p1, p2}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumeMode_dialog:LP6/A;

    .line 7
    .line 8
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumnMode:[Ljava/lang/String;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumnMode:[Ljava/lang/String;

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
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    new-instance p2, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;

    .line 4
    .line 5
    invoke-direct {p2, p0}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)V

    .line 6
    .line 7
    .line 8
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->context:Landroid/content/Context;

    .line 9
    .line 10
    const v0, 0x7f0d0122

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-static {p3, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    const v0, 0x7f0a0758

    .line 19
    .line 20
    .line 21
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-static {p2, v0}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$002(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;Landroid/widget/TextView;)Landroid/widget/TextView;

    .line 28
    .line 29
    .line 30
    const v0, 0x7f0a016a

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/CheckBox;

    .line 38
    .line 39
    invoke-static {p2, v0}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$102(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;Landroid/widget/CheckBox;)Landroid/widget/CheckBox;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p3, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    new-instance v0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$1;

    .line 52
    .line 53
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;

    .line 65
    .line 66
    move-object v3, p3

    .line 67
    move-object p3, p2

    .line 68
    move-object p2, v3

    .line 69
    :cond_1
    :goto_0
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$000(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/TextView;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->volumnMode:[Ljava/lang/String;

    .line 74
    .line 75
    aget-object v1, v1, p1

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 78
    .line 79
    .line 80
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$100(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/CheckBox;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    const v2, 0x7f0804c5

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 92
    .line 93
    .line 94
    iget v0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->selectPosition:I

    .line 95
    .line 96
    if-ne v0, p1, :cond_2

    .line 97
    .line 98
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$100(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/CheckBox;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/4 v1, 0x1

    .line 103
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_2
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$100(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/CheckBox;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-virtual {v0, v1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 113
    .line 114
    .line 115
    :goto_1
    const/4 v0, 0x2

    .line 116
    if-ne p1, v0, :cond_3

    .line 117
    .line 118
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->renderer:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasHwVolCtrl()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-nez p1, :cond_3

    .line 125
    .line 126
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$000(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/TextView;

    .line 131
    .line 132
    .line 133
    move-result-object p2

    .line 134
    const v0, 0x7f0603e3

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-static {p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->access$000(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/TextView;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    const v0, 0x7f0603e2

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 153
    .line 154
    .line 155
    :goto_2
    return-object p3
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    const/4 p1, 0x2

    .line 2
    const/4 p2, 0x1

    .line 3
    const/4 p4, 0x0

    .line 4
    if-eqz p3, :cond_3

    .line 5
    .line 6
    if-eq p3, p2, :cond_2

    .line 7
    .line 8
    if-eq p3, p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->renderer:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 12
    .line 13
    invoke-virtual {p4}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasHwVolCtrl()Z

    .line 14
    .line 15
    .line 16
    move-result p4

    .line 17
    if-eqz p4, :cond_1

    .line 18
    .line 19
    const/4 p4, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void

    .line 22
    :cond_2
    const/4 p4, 0x2

    .line 23
    :cond_3
    :goto_0
    iget p5, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->selectPosition:I

    .line 24
    .line 25
    if-ne p5, p2, :cond_4

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->renderer:Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->hasHwVolCtrl()Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_4

    .line 34
    .line 35
    if-eq p4, p1, :cond_4

    .line 36
    .line 37
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/16 p2, 0x80

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lcom/hiby/music/sdk/MediaPlayer;->getDefEmuVolume(I)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-ge p1, p2, :cond_4

    .line 48
    .line 49
    new-instance p1, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;

    .line 50
    .line 51
    invoke-direct {p1, p0, p3, p4}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;II)V

    .line 52
    .line 53
    .line 54
    const/4 p2, 0x0

    .line 55
    const p3, 0x7f13025c

    .line 56
    .line 57
    .line 58
    invoke-direct {p0, p3, p1, p2}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->getConfirmationDialog(ILandroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->modeItem:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 63
    .line 64
    if-eqz p1, :cond_5

    .line 65
    .line 66
    invoke-direct {p0, p3}, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->getVolumnName(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1, p4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setForceUseVolCtl(I)V

    .line 78
    .line 79
    .line 80
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;->commanDialog:LP6/A;

    .line 81
    .line 82
    if-eqz p1, :cond_6

    .line 83
    .line 84
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 85
    .line 86
    .line 87
    :cond_6
    return-void
.end method
