.class public final LEe/l;
.super Lke/f;
.source "MusicApp"


# static fields
.field public static final m:Lke/a;


# instance fields
.field public final l:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lke/a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LEe/h;

    .line 7
    .line 8
    invoke-direct {v1}, Lke/a$a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Lke/a;

    .line 12
    .line 13
    const-string v3, "Auth.Api.Identity.SignIn.API"

    .line 14
    .line 15
    invoke-direct {v2, v3, v1, v0}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 16
    .line 17
    .line 18
    sput-object v2, LEe/l;->m:Lke/a;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;LXd/s;)V
    .locals 6

    .line 1
    sget-object v5, Lke/f$a;->c:Lke/f$a;

    .line 2
    sget-object v3, LEe/l;->m:Lke/a;

    move-object v2, p1

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    invoke-direct/range {v0 .. v5}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 3
    invoke-static {}, LEe/o;->a()Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, LEe/l;->l:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LXd/s;)V
    .locals 6

    .line 4
    sget-object v5, Lke/f$a;->c:Lke/f$a;

    const/4 v2, 0x0

    .line 5
    sget-object v3, LEe/l;->m:Lke/a;

    move-object v0, p0

    move-object v1, p1

    move-object v4, p2

    invoke-direct/range {v0 .. v5}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 6
    invoke-static {}, LEe/o;->a()Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, LEe/l;->l:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final e(Landroid/content/Intent;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lke/b;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    sget-object p0, Lcom/google/android/gms/common/api/Status;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 4
    .line 5
    const-string v0, "status"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getByteArrayExtra(Ljava/lang/String;)[B

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-static {p0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    array-length v2, v0

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-virtual {v1, v0, v3, v2}, Landroid/os/Parcel;->unmarshall([BII)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v3}, Landroid/os/Parcel;->setDataPosition(I)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p0, v1}, Landroid/os/Parcelable$Creator;->createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, Loe/c;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/os/Parcel;->recycle()V

    .line 37
    .line 38
    .line 39
    :goto_0
    check-cast p0, Lcom/google/android/gms/common/api/Status;

    .line 40
    .line 41
    if-eqz p0, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/google/android/gms/common/api/Status;->a0()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    const-string p0, "phone_number_hint_result"

    .line 50
    .line 51
    invoke-virtual {p1, p0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    if-eqz p0, :cond_1

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_1
    new-instance p0, Lke/b;

    .line 59
    .line 60
    sget-object p1, Lcom/google/android/gms/common/api/Status;->g:Lcom/google/android/gms/common/api/Status;

    .line 61
    .line 62
    invoke-direct {p0, p1}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 63
    .line 64
    .line 65
    throw p0

    .line 66
    :cond_2
    new-instance p1, Lke/b;

    .line 67
    .line 68
    invoke-direct {p1, p0}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_3
    new-instance p0, Lke/b;

    .line 73
    .line 74
    sget-object p1, Lcom/google/android/gms/common/api/Status;->j:Lcom/google/android/gms/common/api/Status;

    .line 75
    .line 76
    invoke-direct {p0, p1}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_4
    new-instance p0, Lke/b;

    .line 81
    .line 82
    sget-object p1, Lcom/google/android/gms/common/api/Status;->g:Lcom/google/android/gms/common/api/Status;

    .line 83
    .line 84
    invoke-direct {p0, p1}, Lke/b;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 85
    .line 86
    .line 87
    throw p0
.end method
