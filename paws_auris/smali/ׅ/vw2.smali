.class public final Lׅ/vw2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/wj;


# direct methods
.method public constructor <init>(Lׅ/wj;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/vw2;->В:Lׅ/wj;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/vw2;->В:Lׅ/wj;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/wj;->х:Lׅ/dg2;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_3

    .line 8
    :cond_0
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x1

    .line 10
    :try_start_0
    iget-object v4, v0, Lׅ/wj;->у:Lׅ/hd1;

    .line 11
    .line 12
    if-eqz v4, :cond_1

    .line 13
    .line 14
    invoke-virtual {v4}, Lׅ/hd1;->O()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    check-cast v1, Lׅ/vf2;

    .line 21
    .line 22
    invoke-virtual {v1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    sget v5, Lׅ/jj2;->В:I

    .line 27
    .line 28
    invoke-virtual {v4, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v3, v4}, Lׅ/vc2;->E(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :goto_1
    sget-object v4, Lׅ/wj;->Н:Lׅ/sn0;

    .line 36
    .line 37
    const-class v5, Lׅ/dg2;

    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    const/4 v6, 0x2

    .line 44
    new-array v6, v6, [Ljava/lang/Object;

    .line 45
    .line 46
    const-string v7, "onConnected"

    .line 47
    .line 48
    aput-object v7, v6, v2

    .line 49
    .line 50
    aput-object v5, v6, v3

    .line 51
    .line 52
    const-string v2, "Unable to call %s on %s."

    .line 53
    .line 54
    invoke-virtual {v4, v1, v2, v6}, Lׅ/sn0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :goto_2
    iget-object v0, v0, Lׅ/wj;->K:Lׅ/gt2;

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    new-instance v1, Lׅ/e7;

    .line 62
    .line 63
    const/4 v2, 0x3

    .line 64
    invoke-direct {v1, v2}, Lׅ/e7;-><init>(I)V

    .line 65
    .line 66
    .line 67
    new-instance v2, Lׅ/oj2;

    .line 68
    .line 69
    invoke-direct {v2, v1}, Lׅ/oj2;-><init>(Lׅ/e7;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, v0, Lׅ/gt2;->B:Lׅ/dn;

    .line 73
    .line 74
    invoke-static {v0, v2}, Lׅ/dn;->x(Lׅ/dn;Lׅ/oj2;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_3
    return-void
.end method
