.class public final Lf9/h;
.super Lcom/apple/android/music/model/BaseCollectionItemView;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lf9/g;


# direct methods
.method public constructor <init>(Lf9/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf9/h;->a:Lf9/g;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseCollectionItemView;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getDescription()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->STOREFRONTID_US:Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface$StoreFrontID;->getStoreFrontId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object p0, p0, Lf9/h;->a:Lf9/g;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, Lf9/g;->d:Landroid/content/Context;

    .line 24
    .line 25
    const v0, 0x7f140621

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    iget-object p0, p0, Lf9/g;->d:Landroid/content/Context;

    .line 34
    .line 35
    const v0, 0x7f140620

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final getLabel()Ljava/lang/String;
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lja/a1;->H:LQj/y0;

    .line 8
    .line 9
    invoke-virtual {v1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, LO2/e;

    .line 14
    .line 15
    const-string v3, ""

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    sget-object v4, Lja/a1;->o:LO2/e$a;

    .line 20
    .line 21
    invoke-virtual {v2, v4}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Ljava/lang/String;

    .line 26
    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    :cond_0
    move-object v2, v3

    .line 30
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    const v2, 0x7f14040e

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    :cond_2
    invoke-static {}, Lja/a1;->d()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_6

    .line 48
    .line 49
    invoke-virtual {v1}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, LO2/e;

    .line 54
    .line 55
    if-eqz v1, :cond_4

    .line 56
    .line 57
    sget-object v2, Lja/a1;->p:LO2/e$a;

    .line 58
    .line 59
    invoke-virtual {v1, v2}, LO2/e;->c(LO2/e$a;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    check-cast v1, Ljava/lang/String;

    .line 64
    .line 65
    if-nez v1, :cond_3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    move-object v3, v1

    .line 69
    :cond_4
    :goto_0
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_5

    .line 74
    .line 75
    const v1, 0x7f14040d

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    goto :goto_1

    .line 83
    :cond_5
    move-object v2, v3

    .line 84
    :cond_6
    :goto_1
    iget-object p0, p0, Lf9/h;->a:Lf9/g;

    .line 85
    .line 86
    iget-boolean p0, p0, Lf9/g;->l:Z

    .line 87
    .line 88
    if-eqz p0, :cond_7

    .line 89
    .line 90
    const p0, 0x7f140a15

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :cond_7
    return-object v2
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lf9/h;->a:Lf9/g;

    .line 2
    .line 3
    iget-object p0, p0, Lf9/g;->d:Landroid/content/Context;

    .line 4
    .line 5
    const v0, 0x7f140622

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
