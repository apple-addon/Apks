.class public Lcom/apple/android/music/commerce/activities/StoreBaseActivity;
.super Lcom/apple/android/music/commerce/activities/p;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/fragments/c;


# static fields
.field public static final synthetic n0:I


# instance fields
.field public j0:Lcom/apple/android/music/utils/J0;

.field public k0:Ljava/lang/String;

.field public final l0:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "LG7/a;",
            ">;"
        }
    .end annotation
.end field

.field public final m0:Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/activities/p;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$1;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$1;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0:Landroidx/lifecycle/K;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->m0:Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final Z()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "StorePageFragment"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/fragment/app/DialogFragment;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f0a02fe

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    instance-of v1, v0, Lcom/apple/android/music/commerce/fragments/p;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Landroidx/fragment/app/G;->Q()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    new-instance v1, Landroidx/fragment/app/a;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v0}, Landroidx/fragment/app/a;->m(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    invoke-virtual {v1, p0}, Landroidx/fragment/app/a;->h(Z)I

    .line 66
    .line 67
    .line 68
    :cond_2
    :goto_0
    return-void
.end method

.method public final a0(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V
    .locals 3

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->j()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 13
    .line 14
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Lcom/apple/android/music/commerce/activities/f;

    .line 27
    .line 28
    invoke-direct {v2, p0, p1, p2}, Lcom/apple/android/music/commerce/activities/f;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V

    .line 29
    .line 30
    .line 31
    new-instance p1, Lcom/apple/android/music/commerce/activities/g;

    .line 32
    .line 33
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/commerce/activities/g;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v2, p1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->awaitBagConfigWithTimeout(LNj/G;Loi/l;Loi/p;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance p1, LA3/a;

    .line 41
    .line 42
    const/4 v0, 0x3

    .line 43
    invoke-direct {p1, p2, v0}, LA3/a;-><init>(Ljava/lang/Object;I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public b0()[I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    filled-new-array {p0, p0, p0, p0}, [I

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public c0()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final d0()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "StorePageFragment"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "AccountCreationFragment"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    :cond_1
    const/4 p0, 0x1

    .line 54
    return p0

    .line 55
    :cond_2
    const/4 p0, 0x0

    .line 56
    return p0
.end method

.method public e0()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public f0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final finish()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0(Landroid/content/Intent;)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Landroid/app/Activity;->finish()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public g0(Lcom/apple/android/music/storeapi/model/Error;)V
    .locals 8
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiSharedPreferences$SV_MediaApi_release()Ls9/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "mediaApiSharedPreferences"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "MediaApiTokenProviderImpl"

    .line 13
    .line 14
    invoke-static {v0}, LGj/r;->h(Ljava/lang/String;)LNj/j0;

    .line 15
    .line 16
    .line 17
    const-string v0, "musicAndroid"

    .line 18
    .line 19
    const-string v1, ""

    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, Ls9/c;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    sget-object p1, LQb/a;->a:LQb/a;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-static {}, LQb/a;->k()Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    .line 39
    .line 40
    .line 41
    new-instance p1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string v0, "Show Login Dialog: Is Account Unlinked? "

    .line 44
    .line 45
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, LQb/a;->k()Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, " / "

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const-string v0, "StoreBaseActivity"

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    invoke-static {v0, p1, v1}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_0

    .line 82
    .line 83
    invoke-static {}, LQb/a;->k()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_0

    .line 88
    .line 89
    iget-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    const/4 v6, 0x0

    .line 95
    const/4 v7, 0x0

    .line 96
    const-string v3, "carrierAccountLinking"

    .line 97
    .line 98
    const-string v4, "upsell"

    .line 99
    .line 100
    const/4 v5, 0x0

    .line 101
    move-object v2, p0

    .line 102
    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    filled-new-array {p0}, [Landroid/content/Intent;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    new-instance p1, Lcom/apple/android/music/commerce/activities/e;

    .line 111
    .line 112
    const/16 v0, 0x3e9

    .line 113
    .line 114
    invoke-direct {p1, v2, p0, v0, v1}, Lcom/apple/android/music/commerce/activities/e;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;[Landroid/content/Intent;IZ)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v2, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->a0(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_0
    move-object v2, p0

    .line 122
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-nez p0, :cond_1

    .line 127
    .line 128
    new-instance p0, LO4/x;

    .line 129
    .line 130
    const/4 p1, 0x5

    .line 131
    invoke-direct {p0, p1}, LO4/x;-><init>(I)V

    .line 132
    .line 133
    .line 134
    invoke-static {v2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    new-instance v0, Lcom/apple/android/music/commerce/activities/n;

    .line 139
    .line 140
    const/4 v1, 0x0

    .line 141
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/commerce/activities/n;-><init>(LO4/x;Lkotlin/coroutines/Continuation;)V

    .line 142
    .line 143
    .line 144
    const/4 p0, 0x3

    .line 145
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 146
    .line 147
    .line 148
    :cond_1
    return-void
.end method

.method public h0(LI7/b;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final i0(LG7/a;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, LG7/a;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LG7/a;->c:Ljava/lang/String;

    .line 5
    .line 6
    iget-boolean v1, p1, LG7/a;->b:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/content/Intent;

    .line 11
    .line 12
    const-class v1, Lcom/apple/android/music/commerce/activities/ChromeTabsActivity;

    .line 13
    .line 14
    invoke-direct {p1, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "original_url"

    .line 18
    .line 19
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 20
    .line 21
    .line 22
    const/high16 v0, 0x20000000

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 25
    .line 26
    .line 27
    const/16 v0, 0x3ee

    .line 28
    .line 29
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x0

    .line 33
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    if-eqz v0, :cond_1

    .line 38
    .line 39
    const-string v1, "manageSubscriptions"

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    return-void

    .line 48
    :cond_1
    const/4 v1, 0x1

    .line 49
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 50
    .line 51
    .line 52
    new-instance v1, Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v2, "SOAPAction"

    .line 58
    .line 59
    const-string v3, "ValidateMobile"

    .line 60
    .line 61
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    const-string v2, "Content-Type"

    .line 65
    .line 66
    const-string v3, "text/xml; charset=utf-8"

    .line 67
    .line 68
    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    const-string v2, "url"

    .line 72
    .line 73
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    new-instance v2, Landroidx/car/app/m;

    .line 77
    .line 78
    invoke-direct {v2, v0, v1}, Landroidx/car/app/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    new-instance v1, LMh/a;

    .line 82
    .line 83
    invoke-direct {v1, v2}, LMh/a;-><init>(Lzh/p;)V

    .line 84
    .line 85
    .line 86
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {v1, v2}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    new-instance v2, Lcom/apple/android/music/commerce/activities/i;

    .line 95
    .line 96
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/commerce/activities/i;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    new-instance v3, Lcom/apple/android/music/common/D0;

    .line 100
    .line 101
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 102
    .line 103
    .line 104
    new-instance v4, LOd/k;

    .line 105
    .line 106
    const/4 v5, 0x2

    .line 107
    invoke-direct {v4, p0, p1, v0, v5}, LOd/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    iput-object v4, v3, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 111
    .line 112
    invoke-virtual {v3}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {v1, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 117
    .line 118
    .line 119
    return-void
.end method

.method public final j0(Landroid/content/Intent;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    :cond_0
    const-string v0, "finishEnterTransition"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    const-string v1, "finishExitTransition"

    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->b0()[I

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v0, 0x2

    .line 38
    aget v0, p1, v0

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->b0()[I

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    const/4 v1, 0x3

    .line 45
    aget p1, p1, v1

    .line 46
    .line 47
    :goto_0
    if-ltz v0, :cond_2

    .line 48
    .line 49
    if-ltz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method public final k0(Landroid/content/Intent;)V
    .locals 4

    .line 1
    const-string v0, "startEnterTransition"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const-string v1, "startExitTransition"

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const/4 v0, -0x1

    .line 34
    move p1, v0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->b0()[I

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    aget v0, p1, v2

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->b0()[I

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v1, 0x1

    .line 47
    aget p1, p1, v1

    .line 48
    .line 49
    :goto_0
    if-ltz v0, :cond_2

    .line 50
    .line 51
    if-ltz p1, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0, v0, p1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
.end method

.method public l0(Lcom/apple/android/music/commerce/fragments/b$c;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/fragments/b$c;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "b"

    .line 16
    .line 17
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final n0(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p2, v0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->d:Z

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final o0(Z)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$b;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 4

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const-string v0, "key_terms_result"

    .line 4
    .line 5
    invoke-virtual {p3, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string v0, "key_terms_result_details"

    .line 12
    .line 13
    invoke-virtual {p3, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/t;->onActivityResult(IILandroid/content/Intent;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/16 v0, 0x3eb

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    if-ne p1, v0, :cond_1

    .line 24
    .line 25
    const/4 v0, -0x1

    .line 26
    if-ne p2, v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    if-eqz p3, :cond_2

    .line 33
    .line 34
    const-string v0, "navigate_to_home"

    .line 35
    .line 36
    invoke-virtual {p3, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    new-instance v0, Landroid/content/Intent;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const-class v2, Lcom/apple/android/music/common/MainActivity;

    .line 49
    .line 50
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    new-instance v1, Landroid/os/Bundle;

    .line 54
    .line 55
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 56
    .line 57
    .line 58
    const-string v2, "intent_destination_id"

    .line 59
    .line 60
    const v3, 0x7f0a0b02

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    :goto_0
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/t;->onActivityResult(IILandroid/content/Intent;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/activities/p;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/utils/J0;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/apple/android/music/utils/J0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 10
    .line 11
    invoke-virtual {p0}, Le/i;->m0()Le/y;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->m0:Lcom/apple/android/music/commerce/activities/StoreBaseActivity$a;

    .line 16
    .line 17
    invoke-virtual {p1, p0, v0}, Le/y;->a(Landroidx/lifecycle/C;Le/t;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onStart()V
    .locals 3

    .line 1
    invoke-super {p0}, Lk/d;->onStart()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0:Landroidx/lifecycle/K;

    .line 7
    .line 8
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->c:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 12
    .line 13
    new-instance v1, Lcom/apple/android/music/commerce/activities/j;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/activities/j;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 20
    .line 21
    .line 22
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->g:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/commerce/activities/k;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/activities/k;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->b:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 33
    .line 34
    new-instance v1, Lcom/apple/android/music/commerce/activities/l;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/activities/l;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 41
    .line 42
    .line 43
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->h:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 44
    .line 45
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;-><init>(Ljava/lang/Object;I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p0, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onStop()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/fragment/app/G;->H()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroidx/fragment/app/G;->H()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/lit8 v1, v1, -0x1

    .line 30
    .line 31
    iget-object v0, v0, Landroidx/fragment/app/G;->d:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroidx/fragment/app/G$k;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-interface {v0}, Landroidx/fragment/app/G$k;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v2, ", "

    .line 54
    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-interface {v0}, Landroidx/fragment/app/G$k;->getId()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    const/4 v0, 0x0

    .line 71
    :goto_0
    :try_start_0
    invoke-super {p0}, Lk/d;->onStop()V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :catch_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v0, ": "

    .line 84
    .line 85
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    const/4 v1, 0x0

    .line 96
    const-string v2, "IllegalStateEx_OnStop"

    .line 97
    .line 98
    invoke-static {v2, v0, v1}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 99
    .line 100
    .line 101
    :goto_1
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->a(Landroidx/lifecycle/C;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

.method public final p0(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->k()Z

    .line 13
    .line 14
    .line 15
    sget-object v0, Lg7/b$a;->ORGANIC:Lg7/b$a;

    .line 16
    .line 17
    invoke-static {}, LQb/a;->k()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    sget-object v0, Lg7/b$a;->CARRIER:Lg7/b$a;

    .line 24
    .line 25
    :cond_0
    const-string v1, "dialogContext"

    .line 26
    .line 27
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    new-instance v1, Lcom/apple/android/music/commerce/activities/o;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-direct {v1, v0, p1, v2}, Lcom/apple/android/music/commerce/activities/o;-><init>(Lg7/b$a;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x3

    .line 44
    invoke-static {p0, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    :cond_1
    return-void
.end method

.method public q0(Lcom/apple/android/music/utils/K0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final r0(Ljava/lang/String;ZLjava/util/HashMap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->d:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance p0, LG7/a$b;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LG7/a$b;->a:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p3, p0, LG7/a$b;->b:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    const/4 p3, 0x0

    .line 29
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->o0(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    new-instance v0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v1, "startActivityForHtmlContent: storepage with url "

    .line 45
    .line 46
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v1, "StoreBaseActivity"

    .line 57
    .line 58
    invoke-static {v1, v0, p3}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 59
    .line 60
    .line 61
    new-instance p3, Landroid/os/Bundle;

    .line 62
    .line 63
    invoke-direct {p3}, Landroid/os/Bundle;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v0, "url"

    .line 67
    .line 68
    invoke-virtual {p3, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    if-eqz p2, :cond_1

    .line 72
    .line 73
    const-string p1, "head_error"

    .line 74
    .line 75
    const/4 p2, 0x1

    .line 76
    invoke-virtual {p3, p1, p2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 77
    .line 78
    .line 79
    :cond_1
    const-string p1, "fragment_requestcode"

    .line 80
    .line 81
    const/16 p2, 0x3eb

    .line 82
    .line 83
    invoke-virtual {p3, p1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    const p1, 0x7f0a0a5b

    .line 87
    .line 88
    .line 89
    invoke-static {p0, p1, p3}, LM9/p;->b(Landroid/content/Context;ILandroid/os/Bundle;)V

    .line 90
    .line 91
    .line 92
    :cond_2
    return-void
.end method

.method public final s0(Landroid/content/Intent;I)V
    .locals 2

    .line 1
    filled-new-array {p1}, [Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/apple/android/music/commerce/activities/e;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p0, p1, p2, v1}, Lcom/apple/android/music/commerce/activities/e;-><init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;[Landroid/content/Intent;IZ)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->a0(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final startActivity(Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0(Landroid/content/Intent;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public startActivityForResult(Landroid/content/Intent;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Le/i;->startActivityForResult(Landroid/content/Intent;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0(Landroid/content/Intent;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
