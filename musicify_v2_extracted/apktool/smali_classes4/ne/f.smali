.class public final Lne/f;
.super Loe/a;
.source "MusicApp"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lne/f;",
            ">;"
        }
    .end annotation
.end field

.field public static final L:[Lcom/google/android/gms/common/api/Scope;

.field public static final M:[Lje/d;


# instance fields
.field public final H:Ljava/lang/String;

.field public final a:I

.field public final b:I

.field public final c:I

.field public d:Ljava/lang/String;

.field public e:Landroid/os/IBinder;

.field public f:[Lcom/google/android/gms/common/api/Scope;

.field public g:Landroid/os/Bundle;

.field public h:Landroid/accounts/Account;

.field public j:[Lje/d;

.field public k:[Lje/d;

.field public final l:Z

.field public final x:I

.field public y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lne/b0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lne/f;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v1, v0, [Lcom/google/android/gms/common/api/Scope;

    .line 10
    .line 11
    sput-object v1, Lne/f;->L:[Lcom/google/android/gms/common/api/Scope;

    .line 12
    .line 13
    new-array v0, v0, [Lje/d;

    .line 14
    .line 15
    sput-object v0, Lne/f;->M:[Lje/d;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[Lje/d;[Lje/d;ZIZLjava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Loe/a;-><init>()V

    .line 2
    .line 3
    .line 4
    if-nez p6, :cond_0

    .line 5
    .line 6
    sget-object p6, Lne/f;->L:[Lcom/google/android/gms/common/api/Scope;

    .line 7
    .line 8
    :cond_0
    if-nez p7, :cond_1

    .line 9
    .line 10
    new-instance p7, Landroid/os/Bundle;

    .line 11
    .line 12
    invoke-direct {p7}, Landroid/os/Bundle;-><init>()V

    .line 13
    .line 14
    .line 15
    :cond_1
    sget-object v0, Lne/f;->M:[Lje/d;

    .line 16
    .line 17
    if-nez p9, :cond_2

    .line 18
    .line 19
    move-object p9, v0

    .line 20
    :cond_2
    if-nez p10, :cond_3

    .line 21
    .line 22
    move-object p10, v0

    .line 23
    :cond_3
    iput p1, p0, Lne/f;->a:I

    .line 24
    .line 25
    iput p2, p0, Lne/f;->b:I

    .line 26
    .line 27
    iput p3, p0, Lne/f;->c:I

    .line 28
    .line 29
    const-string p2, "com.google.android.gms"

    .line 30
    .line 31
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-eqz p3, :cond_4

    .line 36
    .line 37
    iput-object p2, p0, Lne/f;->d:Ljava/lang/String;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_4
    iput-object p4, p0, Lne/f;->d:Ljava/lang/String;

    .line 41
    .line 42
    :goto_0
    const/4 p2, 0x2

    .line 43
    if-ge p1, p2, :cond_7

    .line 44
    .line 45
    const/4 p1, 0x0

    .line 46
    if-eqz p5, :cond_6

    .line 47
    .line 48
    sget p2, Lne/i$a;->f:I

    .line 49
    .line 50
    const-string p2, "com.google.android.gms.common.internal.IAccountAccessor"

    .line 51
    .line 52
    invoke-interface {p5, p2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    instance-of p4, p3, Lne/i;

    .line 57
    .line 58
    if-eqz p4, :cond_5

    .line 59
    .line 60
    check-cast p3, Lne/i;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_5
    new-instance p3, Lne/i0;

    .line 64
    .line 65
    invoke-direct {p3, p5, p2}, LIe/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :goto_1
    sget p2, Lne/a;->g:I

    .line 69
    .line 70
    if-eqz p3, :cond_6

    .line 71
    .line 72
    invoke-static {}, Landroid/os/Binder;->clearCallingIdentity()J

    .line 73
    .line 74
    .line 75
    move-result-wide p4

    .line 76
    :try_start_0
    invoke-interface {p3}, Lne/i;->b()Landroid/accounts/Account;

    .line 77
    .line 78
    .line 79
    move-result-object p1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 80
    goto :goto_2

    .line 81
    :catchall_0
    move-exception p0

    .line 82
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 83
    .line 84
    .line 85
    throw p0

    .line 86
    :catch_0
    :goto_2
    invoke-static {p4, p5}, Landroid/os/Binder;->restoreCallingIdentity(J)V

    .line 87
    .line 88
    .line 89
    :cond_6
    iput-object p1, p0, Lne/f;->h:Landroid/accounts/Account;

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_7
    iput-object p5, p0, Lne/f;->e:Landroid/os/IBinder;

    .line 93
    .line 94
    iput-object p8, p0, Lne/f;->h:Landroid/accounts/Account;

    .line 95
    .line 96
    :goto_3
    iput-object p6, p0, Lne/f;->f:[Lcom/google/android/gms/common/api/Scope;

    .line 97
    .line 98
    iput-object p7, p0, Lne/f;->g:Landroid/os/Bundle;

    .line 99
    .line 100
    iput-object p9, p0, Lne/f;->j:[Lje/d;

    .line 101
    .line 102
    iput-object p10, p0, Lne/f;->k:[Lje/d;

    .line 103
    .line 104
    iput-boolean p11, p0, Lne/f;->l:Z

    .line 105
    .line 106
    iput p12, p0, Lne/f;->x:I

    .line 107
    .line 108
    iput-boolean p13, p0, Lne/f;->y:Z

    .line 109
    .line 110
    iput-object p14, p0, Lne/f;->H:Ljava/lang/String;

    .line 111
    .line 112
    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lne/b0;->a(Lne/f;Landroid/os/Parcel;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
