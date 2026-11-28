.class public Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;,
        Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;
    }
.end annotation


# instance fields
.field public a:Landroid/widget/ListView;

.field public b:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

.field public c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public final d:Ljava/lang/String;

.field public e:Landroid/app/Dialog;

.field public f:Loa/c;

.field public g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public h:Landroid/widget/ImageButton;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    sget-object v1, Ljava/io/File;->separator:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, "AlbumArt"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->d:Ljava/lang/String;

    .line 40
    .line 41
    return-void
.end method

.method public static synthetic A3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->I3(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic B3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->b:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic C3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->J3()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic D3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Loa/c;)Loa/c;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->f:Loa/c;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic E3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Landroid/app/Dialog;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/app/Dialog;)Landroid/app/Dialog;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic G3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    return-object p0
.end method

.method private L3()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->h:Landroid/widget/ImageButton;

    .line 13
    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->setFoucsMove(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic M3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static Q3(Landroid/content/Context;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-class v1, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->P3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->lambda$onCreate$1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic w3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->lambda$onCreate$0(Z)V

    return-void
.end method

.method public static synthetic x3(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->M3(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic y3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Loa/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->N3(Loa/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic z3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->O3(Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public final I3(Landroid/content/Context;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x60

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const v2, 0x7f13025f

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iget-object v2, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 27
    .line 28
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 32
    .line 33
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;

    .line 34
    .line 35
    invoke-direct {v2, p0, p1, v0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/content/Context;LP6/A;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 42
    .line 43
    new-instance v1, LB4/N;

    .line 44
    .line 45
    invoke-direct {v1, v0}, LB4/N;-><init>(LP6/A;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, LP6/A;->show()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final J3()I
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->AUTO_MATCH:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableMobileData()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v2, 0x2

    .line 16
    :goto_0
    invoke-virtual {v0, v1, p0, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getIntShareprefence(Ljava/lang/String;Landroid/content/Context;I)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    return v0
.end method

.method public final K3()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableMobileData()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f13049a

    .line 6
    .line 7
    .line 8
    const v2, 0x7f1300af

    .line 9
    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const v0, 0x7f1300b0

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    filled-new-array {v0, v2, v1}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_0
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method

.method public final synthetic N3(Loa/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const p1, 0x7f1301f0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p0, p1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->e:Landroid/app/Dialog;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final synthetic O3(Ljava/lang/Boolean;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->e:Landroid/app/Dialog;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->e:Landroid/app/Dialog;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->e:Landroid/app/Dialog;

    .line 18
    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->d:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {p0, v0}, LO5/f;->i(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final synthetic P3(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {p0}, LO5/f;->f(Landroid/content/Context;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, LB4/O;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LB4/O;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, LB4/P;

    .line 31
    .line 32
    invoke-direct {v0, p0}, LB4/P;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V

    .line 33
    .line 34
    .line 35
    new-instance v1, LB4/Q;

    .line 36
    .line 37
    invoke-direct {v1}, LB4/Q;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->f:Loa/c;

    .line 45
    .line 46
    return-void
.end method

.method public final synthetic lambda$onCreate$1(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0024

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    new-instance v0, LB4/S;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LB4/S;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0a094a

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/TextView;

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v1, 0x7f1300ad

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const v0, 0x7f0a03e9

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/ImageButton;

    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->h:Landroid/widget/ImageButton;

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->h:Landroid/widget/ImageButton;

    .line 66
    .line 67
    const v1, 0x7f1300fa

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->h:Landroid/widget/ImageButton;

    .line 78
    .line 79
    new-instance v1, LB4/T;

    .line 80
    .line 81
    invoke-direct {v1, p0}, LB4/T;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    const v0, 0x7f0a04b2

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Landroid/widget/ListView;

    .line 95
    .line 96
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->a:Landroid/widget/ListView;

    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 100
    .line 101
    .line 102
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

    .line 103
    .line 104
    invoke-direct {v0, p0, p0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/content/Context;)V

    .line 105
    .line 106
    .line 107
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->b:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->K3()Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;->a(Ljava/util/List;)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->a:Landroid/widget/ListView;

    .line 117
    .line 118
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->b:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->a:Landroid/widget/ListView;

    .line 124
    .line 125
    new-instance v1, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;

    .line 126
    .line 127
    invoke-direct {v1, p0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 131
    .line 132
    .line 133
    const v0, 0x7f0a00cd

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 141
    .line 142
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 143
    .line 144
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->d:Ljava/lang/String;

    .line 145
    .line 146
    invoke-static {p0, v1}, LO5/f;->i(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    const v0, 0x7f0a018a

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 161
    .line 162
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 163
    .line 164
    const/4 v1, 0x0

    .line 165
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 166
    .line 167
    .line 168
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 169
    .line 170
    new-instance v2, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$a;

    .line 171
    .line 172
    invoke-direct {v2, p0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$a;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 176
    .line 177
    .line 178
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->c:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 179
    .line 180
    new-instance v2, LB4/U;

    .line 181
    .line 182
    invoke-direct {v2, p0}, LB4/U;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    if-eqz v0, :cond_0

    .line 193
    .line 194
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 195
    .line 196
    .line 197
    invoke-direct {p0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->L3()V

    .line 198
    .line 199
    .line 200
    :cond_0
    const p1, 0x7f0a01ec

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 204
    .line 205
    .line 206
    move-result-object p1

    .line 207
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->f:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->f:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->f:Loa/c;

    .line 18
    .line 19
    :cond_0
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onDestroy()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
