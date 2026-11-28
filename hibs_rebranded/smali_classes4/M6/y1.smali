.class public LM6/y1;
.super LM6/y;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "ValidFragment"
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ImageView;

.field public b:Landroid/widget/TextView;

.field public c:Lt5/I;

.field public d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public e:Lcom/auraudio/music/smartplayer/user/HibyUser;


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
    .locals 1

    .line 1
    const v0, 0x7f0a056a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    iput-object v0, p0, LM6/y1;->a:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a056c

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, LM6/y1;->b:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a056b

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 31
    .line 32
    iput-object p1, p0, LM6/y1;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->c:Landroid/widget/ImageView;

    .line 35
    .line 36
    const v0, 0x7f080297

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LM6/y1;->d:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 43
    .line 44
    new-instance v0, LM6/y1$a;

    .line 45
    .line 46
    invoke-direct {v0, p0}, LM6/y1$a;-><init>(LM6/y1;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p0}, LI2/l;->L(Landroidx/fragment/app/Fragment;)LI2/q;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    const v0, 0x7f08035d

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p1, v0}, LI2/q;->t(Ljava/lang/Integer;)LI2/g;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, LI2/g;->L0()LI2/k;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sget-object v0, LO2/c;->e:LO2/c;

    .line 72
    .line 73
    invoke-virtual {p1, v0}, LI2/j;->k0(LO2/c;)LI2/j;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget-object v0, p0, LM6/y1;->a:Landroid/widget/ImageView;

    .line 78
    .line 79
    invoke-virtual {p1, v0}, LI2/h;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public static synthetic t1(LM6/y1;)Lt5/I;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/y1;->c:Lt5/I;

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
    const p3, 0x7f0d0157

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    iput-object p2, p0, LM6/y1;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 18
    .line 19
    invoke-direct {p0, p1}, LM6/y1;->initUI(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    return-object p1
.end method

.method public u1(Lt5/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/y1;->c:Lt5/I;

    .line 2
    .line 3
    return-void
.end method
