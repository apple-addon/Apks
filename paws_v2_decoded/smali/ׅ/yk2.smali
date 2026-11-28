.class public final synthetic Lׅ/yk2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/sb1;


# instance fields
.field public final synthetic A:[Ljava/lang/String;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/jd2;[Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/yk2;->B:I

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/yk2;->A:[Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/yk2;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yk2;->A:[Ljava/lang/String;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    check-cast p1, Lׅ/xp2;

    .line 9
    .line 10
    check-cast p2, Lׅ/b02;

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    new-instance v0, Lׅ/gp2;

    .line 16
    .line 17
    const/4 v5, 0x2

    .line 18
    invoke-direct {v0, v5, p2}, Lׅ/gp2;-><init>(ILׅ/b02;)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 22
    .line 23
    sget-object p2, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 24
    .line 25
    new-instance p2, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 26
    .line 27
    invoke-direct {p2, v2, v2, v4, v3}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lׅ/ff2;

    .line 35
    .line 36
    invoke-static {p2}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-static {v2, v0}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v2, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 51
    .line 52
    .line 53
    const/4 p2, 0x7

    .line 54
    invoke-virtual {p1, p2, v2}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :pswitch_0
    new-instance v0, Lׅ/gp2;

    .line 59
    .line 60
    invoke-direct {v0, v4, p2}, Lׅ/gp2;-><init>(ILׅ/b02;)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 64
    .line 65
    sget-object p2, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 66
    .line 67
    new-instance p2, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 68
    .line 69
    invoke-direct {p2, v2, v2, v4, v3}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Lׅ/ff2;

    .line 77
    .line 78
    invoke-static {p2}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    invoke-static {v2, v0}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v2, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 93
    .line 94
    .line 95
    const/4 p2, 0x5

    .line 96
    invoke-virtual {p1, p2, v2}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :pswitch_1
    new-instance v0, Lׅ/gp2;

    .line 101
    .line 102
    invoke-direct {v0, v3, p2}, Lׅ/gp2;-><init>(ILׅ/b02;)V

    .line 103
    .line 104
    .line 105
    iget-object p2, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 106
    .line 107
    sget-object p2, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 108
    .line 109
    new-instance p2, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 110
    .line 111
    invoke-direct {p2, v2, v2, v4, v3}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lׅ/ff2;

    .line 119
    .line 120
    invoke-static {p2}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-static {v2, v0}, Lׅ/wi2;->A(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, v1}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-static {v2, p2}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 135
    .line 136
    .line 137
    const/4 p2, 0x6

    .line 138
    invoke-virtual {p1, p2, v2}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
