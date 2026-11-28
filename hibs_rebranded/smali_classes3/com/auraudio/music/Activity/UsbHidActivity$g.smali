.class public Lcom/auraudio/music/Activity/UsbHidActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/Activity/UsbHidActivity$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/UsbHidActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public final synthetic b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

.field public final synthetic c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public final synthetic d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

.field public final synthetic e:Lcom/auraudio/music/Activity/UsbHidActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/UsbHidActivity;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic d(Lcom/auraudio/music/Activity/UsbHidActivity$g;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/UsbHidActivity$g;->h()V

    return-void
.end method

.method public static synthetic e(Lcom/auraudio/music/Activity/UsbHidActivity$g;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Z)V
    .locals 0

    .line 1
    invoke-virtual/range {p0 .. p5}, Lcom/auraudio/music/Activity/UsbHidActivity$g;->g(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Z)V

    return-void
.end method

.method public static synthetic f(Lcom/auraudio/music/Activity/UsbHidActivity$g;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity$g;->i(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Activity/u4;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Activity/u4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity$g;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public b(Z)V
    .locals 8

    .line 1
    iget-object v2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->c:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 6
    .line 7
    iget-object v5, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->d:Lcom/auraudio/music/ui/widgets/AdavabcedItem3;

    .line 8
    .line 9
    new-instance v7, Lcom/auraudio/music/Activity/t4;

    .line 10
    .line 11
    move-object v0, v7

    .line 12
    move-object v1, p0

    .line 13
    move v6, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/Activity/t4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity$g;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Z)V

    .line 15
    .line 16
    .line 17
    invoke-static {v7}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public c(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->M3(Lcom/auraudio/music/Activity/UsbHidActivity;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object p1, v0, Lcom/auraudio/music/Activity/UsbHidActivity$m;->a:Ljava/lang/String;

    .line 13
    .line 14
    new-instance p1, Lcom/auraudio/music/Activity/s4;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lcom/auraudio/music/Activity/s4;-><init>(Lcom/auraudio/music/Activity/UsbHidActivity$g;)V

    .line 17
    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final synthetic g(Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/UserInfoItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Lcom/auraudio/music/ui/widgets/AdavabcedItem3;Z)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget v1, v1, Lcom/auraudio/music/Activity/UsbHidActivity$m;->c:I

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/Activity3/UsbhidPowerModeActivity;->H3(Landroid/content/Context;I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    :try_start_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget v0, v0, Lcom/auraudio/music/Activity/UsbHidActivity$m;->f:I

    .line 28
    .line 29
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/UsbhidVolMeterModeActivity;->H3(Landroid/content/Context;I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :catchall_1
    move-exception p1

    .line 38
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :goto_1
    const/4 p1, 0x0

    .line 42
    const/4 p2, 0x1

    .line 43
    if-eqz p3, :cond_1

    .line 44
    .line 45
    invoke-virtual {p3}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget v0, v0, Lcom/auraudio/music/Activity/UsbHidActivity$m;->d:I

    .line 56
    .line 57
    if-ne v0, p2, :cond_0

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_0
    const/4 v0, 0x0

    .line 62
    :goto_2
    invoke-virtual {p3, v0}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 63
    .line 64
    .line 65
    :cond_1
    if-eqz p4, :cond_3

    .line 66
    .line 67
    iget-object p3, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 68
    .line 69
    invoke-static {p3, p2}, Lcom/auraudio/music/Activity/UsbHidActivity;->O3(Lcom/auraudio/music/Activity/UsbHidActivity;Z)Z

    .line 70
    .line 71
    .line 72
    invoke-virtual {p4}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 77
    .line 78
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->N3(Lcom/auraudio/music/Activity/UsbHidActivity;)Lcom/auraudio/music/Activity/UsbHidActivity$m;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iget v0, v0, Lcom/auraudio/music/Activity/UsbHidActivity$m;->e:I

    .line 83
    .line 84
    if-eqz v0, :cond_2

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_2
    const/4 p2, 0x0

    .line 88
    :goto_3
    invoke-virtual {p3, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setChecked(Z)V

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 92
    .line 93
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->O3(Lcom/auraudio/music/Activity/UsbHidActivity;Z)Z

    .line 94
    .line 95
    .line 96
    invoke-virtual {p4}, Lcom/auraudio/music/ui/widgets/AdavabcedItem3;->getCheckBox()Lcom/kyleduo/switchbutton/SwitchButton;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {p1, p5}, Landroid/view/View;->setEnabled(Z)V

    .line 101
    .line 102
    .line 103
    :cond_3
    return-void
.end method

.method public final synthetic h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    const v1, 0x7f0a0995

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/Activity/UsbHidActivity;->H3(Lcom/auraudio/music/Activity/UsbHidActivity;)LZ6/n;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, LZ6/n;->C0()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/Activity/UsbHidActivity;->Q3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final synthetic i(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 2
    .line 3
    const v1, 0x7f0a0996

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const-string v0, "HiBy FC4"

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 32
    .line 33
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/Activity/UsbHidActivity;->P3(Lcom/auraudio/music/Activity/UsbHidActivity;J)J

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/Activity/UsbHidActivity$g;->e:Lcom/auraudio/music/Activity/UsbHidActivity;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/Activity/UsbHidActivity;->Q3(Lcom/auraudio/music/Activity/UsbHidActivity;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method
