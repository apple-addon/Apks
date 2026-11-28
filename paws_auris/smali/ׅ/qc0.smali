.class public Lׅ/qc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/p51;
.implements Lׅ/k0;
.implements Lׅ/ge0;
.implements Lׅ/f91;
.implements Lׅ/uq;
.implements Lׅ/ed1;


# static fields
.field public static final A:Lׅ/qc0;

.field public static final B:Lׅ/qc0;

.field public static final H:Lׅ/qc0;

.field public static final K:Lׅ/qc0;

.field public static final X:Lׅ/qc0;

.field public static final x:Lׅ/qc0;

.field public static final y:Lׅ/qc0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/qc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/qc0;->B:Lׅ/qc0;

    .line 7
    .line 8
    new-instance v0, Lׅ/qc0;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/qc0;->A:Lׅ/qc0;

    .line 14
    .line 15
    new-instance v0, Lׅ/qc0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/qc0;->X:Lׅ/qc0;

    .line 21
    .line 22
    new-instance v0, Lׅ/qc0;

    .line 23
    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lׅ/qc0;->x:Lׅ/qc0;

    .line 28
    .line 29
    new-instance v0, Lׅ/qc0;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lׅ/qc0;->y:Lׅ/qc0;

    .line 35
    .line 36
    new-instance v0, Lׅ/qc0;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lׅ/qc0;->K:Lׅ/qc0;

    .line 42
    .line 43
    new-instance v0, Lׅ/qc0;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lׅ/qc0;->H:Lׅ/qc0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public A()V
    .locals 0

    .line 1
    return-void
.end method

.method public B()V
    .locals 0

    .line 1
    return-void
.end method

.method public X(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature;
    .locals 1

    .line 1
    const/16 v0, 0x40

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 8
    .line 9
    return-object p1
.end method

.method public accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lׅ/ew2;

    .line 2
    .line 3
    check-cast p2, Lׅ/xz1;

    .line 4
    .line 5
    sget-object v0, Lׅ/ui2;->h:Lׅ/sn0;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 8
    .line 9
    sget-object v0, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, -0x1

    .line 16
    invoke-direct {v0, v3, v3, v1, v2}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lׅ/df2;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->у(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1}, Lׅ/vc2;->О()Landroid/os/Parcel;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1, v0}, Lׅ/jj2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 34
    .line 35
    .line 36
    const/16 v0, 0x13

    .line 37
    .line 38
    invoke-virtual {p1, v0, v1}, Lׅ/vc2;->h0(ILandroid/os/Parcel;)V

    .line 39
    .line 40
    .line 41
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Lׅ/xz1;->B(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public А(Ljava/lang/String;)Lׅ/cx0;
    .locals 0

    .line 1
    sget-object p1, Lׅ/ax0;->A:Lׅ/ax0;

    .line 2
    .line 3
    return-object p1
.end method

.method public В()V
    .locals 0

    .line 1
    return-void
.end method

.method public Х()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
.end method

.method public х(ILjava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method
