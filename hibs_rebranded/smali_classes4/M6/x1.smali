.class public LM6/x1;
.super LM6/y;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM6/x1$c;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public c:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field public d:LM6/x1$c;

.field public e:Lt5/I;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LM6/y;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initUI(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0567

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 9
    .line 10
    iput-object v0, p0, LM6/x1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 13
    .line 14
    const v1, 0x7f080297

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 18
    .line 19
    .line 20
    const v0, 0x7f0a0566

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroid/widget/ListView;

    .line 28
    .line 29
    iput-object p1, p0, LM6/x1;->a:Landroid/widget/ListView;

    .line 30
    .line 31
    iget-object p1, p0, LM6/x1;->d:LM6/x1$c;

    .line 32
    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    new-instance p1, LM6/x1$c;

    .line 36
    .line 37
    invoke-direct {p1, p0}, LM6/x1$c;-><init>(LM6/x1;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, LM6/x1;->d:LM6/x1$c;

    .line 41
    .line 42
    :cond_0
    iget-object p1, p0, LM6/x1;->a:Landroid/widget/ListView;

    .line 43
    .line 44
    iget-object v0, p0, LM6/x1;->d:LM6/x1$c;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LM6/x1;->a:Landroid/widget/ListView;

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LM6/x1;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 56
    .line 57
    new-instance v0, LM6/x1$a;

    .line 58
    .line 59
    invoke-direct {v0, p0}, LM6/x1$a;-><init>(LM6/x1;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public static synthetic t1(LM6/x1;)Lt5/I;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x1;->e:Lt5/I;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic u1(LM6/x1;)LM6/x1$c;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x1;->d:LM6/x1$c;

    .line 2
    .line 3
    return-object p0
.end method

.method private updateDatas()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, LM6/x1;->c:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    new-instance v1, LM6/x1$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, LM6/x1$b;-><init>(LM6/x1;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->updateMmqStatus(Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LM6/x1;->c:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getBindQualityAuthDevices()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, LM6/x1;->d:LM6/x1$c;

    .line 30
    .line 31
    iget-object v1, p0, LM6/x1;->c:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getBindQualityAuthDevices()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, LM6/x1$c;->a(Ljava/util/List;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public static synthetic w1(LM6/x1;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LM6/x1;->y1(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic x1(LM6/x1;)Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/x1;->c:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    const p3, 0x7f0d0156

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, LM6/x1;->initUI(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, LM6/x1;->updateDatas()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final y1(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    new-instance p1, Ljava/util/Date;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1}, Ljava/util/Date;-><init>(J)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 13
    .line 14
    const-string v1, "yyyy-MM-dd HH:mm:ss"

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return-object p1
.end method

.method public z1(Lt5/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/x1;->e:Lt5/I;

    .line 2
    .line 3
    return-void
.end method
