.class public final Lׅ/g90;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/g90;

.field public static volatile А:Lׅ/c20;

.field public static В:Lׅ/g90;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/g90;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/g90;->B:Lׅ/g90;

    .line 7
    .line 8
    return-void
.end method

.method public static B([Ljava/lang/String;Ljava/security/MessageDigest;)Ljava/lang/String;
    .locals 4

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/security/MessageDigest;->reset()V

    .line 7
    .line 8
    .line 9
    move-object v0, p0

    .line 10
    check-cast v0, [Ljava/lang/Comparable;

    .line 11
    .line 12
    array-length v1, v0

    .line 13
    const/4 v2, 0x1

    .line 14
    if-le v1, v2, :cond_1

    .line 15
    .line 16
    invoke-static {v0}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    array-length v0, p0

    .line 20
    const/4 v1, 0x0

    .line 21
    :goto_0
    if-ge v1, v0, :cond_2

    .line 22
    .line 23
    aget-object v2, p0, v1

    .line 24
    .line 25
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p1, v2}, Ljava/security/MessageDigest;->update([B)V

    .line 32
    .line 33
    .line 34
    const/16 v2, 0x2b

    .line 35
    .line 36
    invoke-virtual {p1, v2}, Ljava/security/MessageDigest;->update(B)V

    .line 37
    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-virtual {p1}, Ljava/security/MessageDigest;->digest()[B

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, Lׅ/g90;->x([B)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public static final X(Landroid/content/Context;Ljava/lang/String;)Lׅ/ka1;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_f

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_5

    .line 11
    .line 12
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string v1, "SHA-256"

    .line 17
    .line 18
    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    const/16 v3, 0x1c

    .line 25
    .line 26
    if-lt v2, v3, :cond_a

    .line 27
    .line 28
    const/high16 v2, 0x8000000

    .line 29
    .line 30
    invoke-virtual {p0, p1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lׅ/kw0;->B(Landroid/content/pm/PackageInfo;)Landroid/content/pm/SigningInfo;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    goto/16 :goto_4

    .line 43
    .line 44
    :cond_1
    move-object p0, v0

    .line 45
    :goto_0
    if-nez p0, :cond_2

    .line 46
    .line 47
    goto/16 :goto_5

    .line 48
    .line 49
    :cond_2
    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->hasMultipleSigners()Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_7

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2, v1}, Lׅ/g90;->х([Landroid/content/pm/Signature;Ljava/security/MessageDigest;)[Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const/4 v3, 0x0

    .line 64
    if-eqz v2, :cond_4

    .line 65
    .line 66
    array-length v4, v2

    .line 67
    if-nez v4, :cond_3

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    aget-object p0, v2, v3

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_4
    :goto_1
    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getApkContentsSigners()[Landroid/content/pm/Signature;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p0, v1}, Lׅ/g90;->х([Landroid/content/pm/Signature;Ljava/security/MessageDigest;)[Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    if-nez v2, :cond_5

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_5
    array-length p0, v2

    .line 85
    if-nez p0, :cond_6

    .line 86
    .line 87
    goto :goto_5

    .line 88
    :cond_6
    aget-object p0, v2, v3

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_7
    invoke-virtual {p0}, Landroid/content/pm/SigningInfo;->getApkContentsSigners()[Landroid/content/pm/Signature;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-static {p0, v1}, Lׅ/g90;->х([Landroid/content/pm/Signature;Ljava/security/MessageDigest;)[Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    if-nez v2, :cond_8

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_8
    array-length p0, v2

    .line 103
    if-nez p0, :cond_9

    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_9
    invoke-static {v2, v1}, Lׅ/g90;->B([Ljava/lang/String;Ljava/security/MessageDigest;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    if-nez p0, :cond_e

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_a
    const/16 v2, 0x40

    .line 114
    .line 115
    invoke-virtual {p0, p1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-eqz p0, :cond_b

    .line 120
    .line 121
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_b
    move-object p0, v0

    .line 125
    :goto_2
    invoke-static {p0, v1}, Lׅ/g90;->х([Landroid/content/pm/Signature;Ljava/security/MessageDigest;)[Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    if-nez v2, :cond_c

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_c
    array-length p0, v2

    .line 133
    if-nez p0, :cond_d

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_d
    invoke-static {v2, v1}, Lׅ/g90;->B([Ljava/lang/String;Ljava/security/MessageDigest;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-nez p0, :cond_e

    .line 141
    .line 142
    goto :goto_5

    .line 143
    :cond_e
    :goto_3
    new-instance v1, Lׅ/ka1;

    .line 144
    .line 145
    const/4 v3, 0x7

    .line 146
    invoke-direct {v1, v2, v3, p0}, Lׅ/ka1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    .line 148
    .line 149
    return-object v1

    .line 150
    :goto_4
    const-string v1, "resolveSigners pak="

    .line 151
    .line 152
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    const-string v1, "SkinVerification"

    .line 157
    .line 158
    invoke-static {v1, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 159
    .line 160
    .line 161
    :catch_0
    :cond_f
    :goto_5
    return-object v0
.end method

.method public static x([B)Ljava/lang/String;
    .locals 7

    .line 1
    array-length v0, p0

    .line 2
    mul-int/lit8 v0, v0, 0x2

    .line 3
    .line 4
    new-array v0, v0, [C

    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    aget-byte v3, p0, v2

    .line 11
    .line 12
    and-int/lit16 v4, v3, 0xff

    .line 13
    .line 14
    mul-int/lit8 v5, v2, 0x2

    .line 15
    .line 16
    ushr-int/lit8 v4, v4, 0x4

    .line 17
    .line 18
    const-string v6, "0123456789abcdef"

    .line 19
    .line 20
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    aput-char v4, v0, v5

    .line 25
    .line 26
    add-int/lit8 v5, v5, 0x1

    .line 27
    .line 28
    and-int/lit8 v3, v3, 0xf

    .line 29
    .line 30
    invoke-virtual {v6, v3}, Ljava/lang/String;->charAt(I)C

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    aput-char v3, v0, v5

    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance p0, Ljava/lang/String;

    .line 40
    .line 41
    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([C)V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public static y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "@"

    .line 2
    .line 3
    invoke-static {p0, v0, p1, p2}, Lׅ/cz0;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static А(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {p0}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const-class v0, Lׅ/g90;

    .line 5
    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    sget-object v1, Lׅ/g90;->В:Lׅ/g90;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Lׅ/yp2;->В(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance v1, Lׅ/g90;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    sput-object v1, Lׅ/g90;->В:Lׅ/g90;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception p0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    :goto_0
    monitor-exit v0

    .line 28
    return-void

    .line 29
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    throw p0
.end method

.method public static varargs К(Landroid/content/pm/PackageInfo;[Lׅ/to2;)Lׅ/to2;
    .locals 3

    .line 1
    iget-object v0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    array-length v0, v0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eq v0, v2, :cond_1

    .line 10
    .line 11
    const-string p0, "GoogleSignatureVerifier"

    .line 12
    .line 13
    const-string p1, "Package has more than one signature."

    .line 14
    .line 15
    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_1
    new-instance v0, Lׅ/hp2;

    .line 20
    .line 21
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    aget-object p0, p0, v2

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-direct {v0, p0}, Lׅ/hp2;-><init>([B)V

    .line 31
    .line 32
    .line 33
    :goto_0
    array-length p0, p1

    .line 34
    if-ge v2, p0, :cond_3

    .line 35
    .line 36
    aget-object p0, p1, v2

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lׅ/to2;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    aget-object p0, p1, v2

    .line 45
    .line 46
    return-object p0

    .line 47
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    :goto_1
    return-object v1
.end method

.method public static final Х(JLjava/lang/String;Ljava/lang/String;)J
    .locals 6

    .line 1
    const-string v0, ".t"

    .line 2
    .line 3
    invoke-static {p2, p3, v0}, Lׅ/g90;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    sget-object p3, Lׅ/g90;->B:Lׅ/g90;

    .line 8
    .line 9
    invoke-virtual {p3}, Lׅ/g90;->A()Lׅ/c20;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    iget-boolean v0, p3, Lׅ/l20;->А:Z

    .line 14
    .line 15
    const-wide/16 v1, 0x0

    .line 16
    .line 17
    invoke-virtual {p3, p2, v1, v2}, Lׅ/l20;->getLong(Ljava/lang/String;J)J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    cmp-long v5, v3, v1

    .line 22
    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    return-wide v3

    .line 26
    :cond_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 27
    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    new-instance v1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x0

    .line 38
    :goto_0
    if-nez p2, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {p3, p2, p0, p1}, Lׅ/l20;->X(Ljava/lang/String;J)Lׅ/h20;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    if-eqz v2, :cond_3

    .line 48
    .line 49
    if-eqz v1, :cond_3

    .line 50
    .line 51
    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    :cond_3
    :goto_1
    invoke-virtual {p3}, Lׅ/l20;->Н()V

    .line 55
    .line 56
    .line 57
    return-wide p0
.end method

.method public static final у(Landroid/content/pm/PackageInfo;)Z
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    goto/16 :goto_e

    .line 5
    .line 6
    :cond_0
    iget-object v1, p0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, "com.android.vending"

    .line 9
    .line 10
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    iget-object v1, p0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    .line 18
    .line 19
    const-string v3, "com.google.android.gms"

    .line 20
    .line 21
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 29
    goto :goto_2

    .line 30
    :cond_2
    :goto_1
    iget-object v1, p0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    .line 31
    .line 32
    if-nez v1, :cond_4

    .line 33
    .line 34
    :cond_3
    const/4 v1, 0x0

    .line 35
    goto :goto_2

    .line 36
    :cond_4
    iget v1, v1, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 37
    .line 38
    and-int/lit16 v1, v1, 0x81

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :goto_2
    if-eqz v1, :cond_5

    .line 44
    .line 45
    :try_start_0
    sget-object v3, Lׅ/up2;->А:Lׅ/jf2;

    .line 46
    .line 47
    goto :goto_3

    .line 48
    :catch_0
    nop

    .line 49
    goto/16 :goto_b

    .line 50
    .line 51
    :cond_5
    sget-object v3, Lׅ/up2;->B:Lׅ/jf2;

    .line 52
    .line 53
    :goto_3
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 54
    .line 55
    const/16 v5, 0x1c

    .line 56
    .line 57
    if-ge v4, v5, :cond_8

    .line 58
    .line 59
    iget-object v4, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 60
    .line 61
    const/4 v5, 0x0

    .line 62
    if-eqz v4, :cond_6

    .line 63
    .line 64
    array-length v6, v4

    .line 65
    if-ne v6, v2, :cond_6

    .line 66
    .line 67
    aget-object v4, v4, v0

    .line 68
    .line 69
    invoke-virtual {v4}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    :cond_6
    if-eqz v5, :cond_7

    .line 74
    .line 75
    sget-object v4, Lׅ/cf2;->x:Lׅ/le2;

    .line 76
    .line 77
    new-array v4, v2, [Ljava/lang/Object;

    .line 78
    .line 79
    aput-object v5, v4, v0

    .line 80
    .line 81
    invoke-static {v2, v4}, Lׅ/lz1;->Н(I[Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance v5, Lׅ/jf2;

    .line 85
    .line 86
    invoke-direct {v5, v2, v4}, Lׅ/jf2;-><init>(I[Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    goto/16 :goto_9

    .line 90
    .line 91
    :cond_7
    sget-object v4, Lׅ/cf2;->x:Lׅ/le2;

    .line 92
    .line 93
    sget-object v5, Lׅ/jf2;->H:Lׅ/jf2;

    .line 94
    .line 95
    goto/16 :goto_9

    .line 96
    .line 97
    :cond_8
    if-lt v4, v5, :cond_15

    .line 98
    .line 99
    iget-object v4, p0, Landroid/content/pm/PackageInfo;->signingInfo:Landroid/content/pm/SigningInfo;

    .line 100
    .line 101
    if-eqz v4, :cond_11

    .line 102
    .line 103
    invoke-virtual {v4}, Landroid/content/pm/SigningInfo;->hasMultipleSigners()Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-nez v5, :cond_11

    .line 108
    .line 109
    invoke-virtual {v4}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    if-nez v5, :cond_9

    .line 114
    .line 115
    goto :goto_8

    .line 116
    :cond_9
    sget-object v5, Lׅ/cf2;->x:Lׅ/le2;

    .line 117
    .line 118
    const/4 v5, 0x4

    .line 119
    new-array v5, v5, [Ljava/lang/Object;

    .line 120
    .line 121
    invoke-virtual {v4}, Landroid/content/pm/SigningInfo;->getSigningCertificateHistory()[Landroid/content/pm/Signature;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    array-length v6, v4

    .line 126
    const/4 v7, 0x0

    .line 127
    const/4 v8, 0x0

    .line 128
    :goto_4
    if-ge v7, v6, :cond_f

    .line 129
    .line 130
    aget-object v9, v4, v7

    .line 131
    .line 132
    invoke-virtual {v9}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 133
    .line 134
    .line 135
    move-result-object v9

    .line 136
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    array-length v10, v5

    .line 140
    add-int/lit8 v11, v8, 0x1

    .line 141
    .line 142
    if-ltz v11, :cond_e

    .line 143
    .line 144
    if-gt v11, v10, :cond_a

    .line 145
    .line 146
    move v12, v10

    .line 147
    goto :goto_5

    .line 148
    :cond_a
    shr-int/lit8 v12, v10, 0x1

    .line 149
    .line 150
    add-int/2addr v12, v10

    .line 151
    add-int/2addr v12, v2

    .line 152
    if-ge v12, v11, :cond_b

    .line 153
    .line 154
    invoke-static {v8}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    add-int/2addr v12, v12

    .line 159
    :cond_b
    if-gez v12, :cond_c

    .line 160
    .line 161
    const v12, 0x7fffffff

    .line 162
    .line 163
    .line 164
    :cond_c
    :goto_5
    if-gt v12, v10, :cond_d

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_d
    invoke-static {v5, v12}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    :goto_6
    aput-object v9, v5, v8

    .line 172
    .line 173
    add-int/lit8 v7, v7, 0x1

    .line 174
    .line 175
    move v8, v11

    .line 176
    goto :goto_4

    .line 177
    :cond_e
    new-instance v3, Ljava/lang/IllegalArgumentException;

    .line 178
    .line 179
    const-string v4, "cannot store more than Integer.MAX_VALUE elements"

    .line 180
    .line 181
    invoke-direct {v3, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v3

    .line 185
    :cond_f
    if-nez v8, :cond_10

    .line 186
    .line 187
    sget-object v4, Lׅ/jf2;->H:Lׅ/jf2;

    .line 188
    .line 189
    :goto_7
    move-object v5, v4

    .line 190
    goto :goto_9

    .line 191
    :cond_10
    new-instance v4, Lׅ/jf2;

    .line 192
    .line 193
    invoke-direct {v4, v8, v5}, Lׅ/jf2;-><init>(I[Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    goto :goto_7

    .line 197
    :cond_11
    :goto_8
    sget-object v4, Lׅ/cf2;->x:Lׅ/le2;

    .line 198
    .line 199
    sget-object v5, Lׅ/jf2;->H:Lׅ/jf2;

    .line 200
    .line 201
    :goto_9
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    if-nez v4, :cond_14

    .line 206
    .line 207
    invoke-virtual {v5}, Lׅ/cf2;->y()Lׅ/cf2;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    const/4 v6, 0x0

    .line 216
    :goto_a
    if-ge v6, v5, :cond_17

    .line 217
    .line 218
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    check-cast v7, [B

    .line 223
    .line 224
    invoke-virtual {v3, v0}, Lׅ/cf2;->К(I)Lׅ/le2;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    :cond_12
    invoke-virtual {v8}, Lׅ/le2;->hasNext()Z

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    add-int/lit8 v10, v6, 0x1

    .line 233
    .line 234
    if-eqz v9, :cond_13

    .line 235
    .line 236
    invoke-virtual {v8}, Lׅ/le2;->next()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    check-cast v9, [B

    .line 241
    .line 242
    invoke-static {v7, v9}, Ljava/util/Arrays;->equals([B[B)Z

    .line 243
    .line 244
    .line 245
    move-result v9

    .line 246
    if-eqz v9, :cond_12

    .line 247
    .line 248
    goto :goto_d

    .line 249
    :cond_13
    move v6, v10

    .line 250
    goto :goto_a

    .line 251
    :cond_14
    const-string v3, "Unable to obtain package certificate history."

    .line 252
    .line 253
    new-instance v4, Ljava/lang/IllegalArgumentException;

    .line 254
    .line 255
    invoke-direct {v4, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    throw v4

    .line 259
    :cond_15
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 260
    .line 261
    invoke-direct {v3}, Ljava/lang/IllegalStateException;-><init>()V

    .line 262
    .line 263
    .line 264
    throw v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 265
    :goto_b
    const-string v3, "GoogleSignatureVerifier"

    .line 266
    .line 267
    const-string v4, "package info is not set correctly"

    .line 268
    .line 269
    invoke-static {v3, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 270
    .line 271
    .line 272
    if-eqz v1, :cond_16

    .line 273
    .line 274
    sget-object v1, Lׅ/up2;->В:[Lׅ/to2;

    .line 275
    .line 276
    invoke-static {p0, v1}, Lׅ/g90;->К(Landroid/content/pm/PackageInfo;[Lׅ/to2;)Lׅ/to2;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    goto :goto_c

    .line 281
    :cond_16
    sget-object v1, Lׅ/up2;->В:[Lׅ/to2;

    .line 282
    .line 283
    aget-object v1, v1, v0

    .line 284
    .line 285
    new-array v3, v2, [Lׅ/to2;

    .line 286
    .line 287
    aput-object v1, v3, v0

    .line 288
    .line 289
    invoke-static {p0, v3}, Lׅ/g90;->К(Landroid/content/pm/PackageInfo;[Lׅ/to2;)Lׅ/to2;

    .line 290
    .line 291
    .line 292
    move-result-object p0

    .line 293
    :goto_c
    if-eqz p0, :cond_17

    .line 294
    .line 295
    :goto_d
    return v2

    .line 296
    :cond_17
    :goto_e
    return v0
.end method

.method public static х([Landroid/content/pm/Signature;Ljava/security/MessageDigest;)[Ljava/lang/String;
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    array-length v0, p0

    .line 6
    new-array v1, v0, [Ljava/lang/String;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v0, :cond_1

    .line 10
    .line 11
    aget-object v3, p0, v2

    .line 12
    .line 13
    invoke-virtual {v3}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p1, v3}, Ljava/security/MessageDigest;->digest([B)[B

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v3}, Lׅ/g90;->x([B)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    aput-object v3, v1, v2

    .line 26
    .line 27
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-object v1
.end method


# virtual methods
.method public A()Lׅ/c20;
    .locals 4

    .line 1
    sget-object v0, Lׅ/g90;->А:Lׅ/c20;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    sget-object v0, Lׅ/g90;->А:Lׅ/c20;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    new-instance v0, Lׅ/c20;

    .line 12
    .line 13
    const-string v1, "skin_verification"

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v0, v1, v2, v3}, Lׅ/c20;-><init>(Ljava/lang/String;Lׅ/ot0;Z)V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/g90;->А:Lׅ/c20;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :goto_1
    monitor-exit p0

    .line 28
    throw v0
.end method

.method public В(Ljava/lang/String;ZLׅ/ka1;Z)I
    .locals 1

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    if-eqz p2, :cond_3

    .line 5
    .line 6
    iget-object p2, p3, Lׅ/ka1;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/String;

    .line 9
    .line 10
    const/4 p3, 0x0

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-virtual {p0}, Lׅ/g90;->A()Lׅ/c20;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    const-string v0, ".v"

    .line 21
    .line 22
    invoke-static {p1, p2, v0}, Lׅ/g90;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p4, p1, p3}, Lׅ/l20;->getBoolean(Ljava/lang/String;Z)Z

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    :cond_2
    :goto_0
    if-nez p3, :cond_3

    .line 31
    .line 32
    :goto_1
    const/4 p1, 0x2

    .line 33
    return p1

    .line 34
    :cond_3
    const/4 p1, 0x1

    .line 35
    return p1
.end method
