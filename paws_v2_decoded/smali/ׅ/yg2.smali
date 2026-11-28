.class public final synthetic Lׅ/yg2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/sb1;


# instance fields
.field public final synthetic A:D

.field public final synthetic B:Lׅ/hi2;


# direct methods
.method public synthetic constructor <init>(Lׅ/hi2;D)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/yg2;->B:Lׅ/hi2;

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/yg2;->A:D

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Lׅ/rv2;

    .line 2
    .line 3
    check-cast p2, Lׅ/b02;

    .line 4
    .line 5
    sget-object v0, Lׅ/hi2;->h:Lׅ/zm0;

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
    check-cast p1, Lׅ/pe2;

    .line 24
    .line 25
    iget-object v1, p0, Lׅ/yg2;->B:Lׅ/hi2;

    .line 26
    .line 27
    iget-wide v2, v1, Lׅ/hi2;->o:D

    .line 28
    .line 29
    iget-boolean v1, v1, Lׅ/hi2;->C:Z

    .line 30
    .line 31
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    iget-wide v5, p0, Lׅ/yg2;->A:D

    .line 40
    .line 41
    invoke-virtual {v4, v5, v6}, Landroid/os/Parcel;->writeDouble(D)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v4, v2, v3}, Landroid/os/Parcel;->writeDouble(D)V

    .line 45
    .line 46
    .line 47
    sget v2, Lׅ/wi2;->В:I

    .line 48
    .line 49
    invoke-virtual {v4, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 50
    .line 51
    .line 52
    invoke-static {v4, v0}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 53
    .line 54
    .line 55
    const/4 v0, 0x7

    .line 56
    invoke-virtual {p1, v0, v4}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-virtual {p2, p1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method
