.class public final synthetic Lׅ/dh2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/sb1;


# instance fields
.field public final synthetic A:Lׅ/hi2;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/String;

.field public final synthetic x:Lׅ/oj;


# direct methods
.method public synthetic constructor <init>(Lׅ/hi2;Ljava/lang/String;Lׅ/oj;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/dh2;->B:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/dh2;->A:Lׅ/hi2;

    iput-object p2, p0, Lׅ/dh2;->X:Ljava/lang/String;

    iput-object p3, p0, Lׅ/dh2;->x:Lׅ/oj;

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/hi2;Lׅ/oj;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/dh2;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/dh2;->A:Lׅ/hi2;

    iput-object p2, p0, Lׅ/dh2;->x:Lׅ/oj;

    iput-object p3, p0, Lׅ/dh2;->X:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/dh2;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/16 v2, 0xc

    .line 5
    .line 6
    const/4 v3, -0x1

    .line 7
    const-string v4, "Not active connection"

    .line 8
    .line 9
    const/4 v5, 0x1

    .line 10
    iget-object v6, p0, Lׅ/dh2;->x:Lׅ/oj;

    .line 11
    .line 12
    iget-object v7, p0, Lׅ/dh2;->X:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v8, p0, Lׅ/dh2;->A:Lׅ/hi2;

    .line 15
    .line 16
    const/4 v9, 0x0

    .line 17
    check-cast p1, Lׅ/rv2;

    .line 18
    .line 19
    check-cast p2, Lׅ/b02;

    .line 20
    .line 21
    packed-switch v0, :pswitch_data_0

    .line 22
    .line 23
    .line 24
    iget v0, v8, Lׅ/hi2;->g:I

    .line 25
    .line 26
    if-eq v0, v5, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    invoke-static {v4, v0}, Lׅ/vp0;->Н(Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 35
    .line 36
    sget-object v0, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 37
    .line 38
    new-instance v0, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 39
    .line 40
    invoke-direct {v0, v3, v3, v9, v5}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, Lׅ/pe2;

    .line 52
    .line 53
    invoke-virtual {v3}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v4, v7}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v4, v0}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v2, v4}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 64
    .line 65
    .line 66
    if-eqz v6, :cond_1

    .line 67
    .line 68
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lׅ/pe2;

    .line 73
    .line 74
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v2, v7}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v2, v0}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 82
    .line 83
    .line 84
    const/16 v0, 0xb

    .line 85
    .line 86
    invoke-virtual {p1, v0, v2}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 87
    .line 88
    .line 89
    :cond_1
    invoke-virtual {p2, v1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_0
    iget v0, v8, Lׅ/hi2;->g:I

    .line 94
    .line 95
    if-eq v0, v5, :cond_2

    .line 96
    .line 97
    const/4 v0, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_2
    const/4 v0, 0x0

    .line 100
    :goto_1
    invoke-static {v4, v0}, Lׅ/vp0;->Н(Ljava/lang/String;Z)V

    .line 101
    .line 102
    .line 103
    if-eqz v6, :cond_3

    .line 104
    .line 105
    iget-object v0, p1, Lׅ/ed;->А:Landroid/content/Context;

    .line 106
    .line 107
    sget-object v0, Lcom/google/android/gms/common/api/ComplianceOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 108
    .line 109
    new-instance v0, Lcom/google/android/gms/common/api/ComplianceOptions;

    .line 110
    .line 111
    invoke-direct {v0, v3, v3, v9, v5}, Lcom/google/android/gms/common/api/ComplianceOptions;-><init>(IIIZ)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p1}, Lׅ/ed;->у()Landroid/os/IInterface;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Lׅ/pe2;

    .line 119
    .line 120
    invoke-static {v0}, Lcom/google/android/gms/common/api/ApiMetadata;->В(Lcom/google/android/gms/common/api/ComplianceOptions;)Lcom/google/android/gms/common/api/ApiMetadata;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p1}, Lׅ/kc2;->О()Landroid/os/Parcel;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v3, v7}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v3, v0}, Lׅ/wi2;->А(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p1, v2, v3}, Lׅ/kc2;->k0(ILandroid/os/Parcel;)V

    .line 135
    .line 136
    .line 137
    :cond_3
    invoke-virtual {p2, v1}, Lׅ/b02;->B(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
