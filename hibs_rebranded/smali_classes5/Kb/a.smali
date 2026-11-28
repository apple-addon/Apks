.class public LKb/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:B

.field public b:LKb/h;


# direct methods
.method public constructor <init>([B[Ljavax/security/auth/kerberos/KerberosKey;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LJb/b;
        }
    .end annotation

    .line 1
    const-string v0, "Malformed Kerberos Ticket"

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p1

    .line 7
    if-lez v1, :cond_9

    .line 8
    .line 9
    :try_start_0
    new-instance v1, Lorg/bouncycastle/asn1/ASN1InputStream;

    .line 10
    .line 11
    new-instance v2, Ljava/io/ByteArrayInputStream;

    .line 12
    .line 13
    invoke-direct {v2, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 14
    .line 15
    .line 16
    invoke-direct {v1, v2}, Lorg/bouncycastle/asn1/ASN1InputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    :try_start_1
    const-class p1, Lorg/bouncycastle/asn1/DLSequence;

    .line 20
    .line 21
    invoke-static {p1, v1}, LJb/a;->c(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1InputStream;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lorg/bouncycastle/asn1/DLSequence;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    .line 27
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lorg/bouncycastle/asn1/ASN1Sequence;->getObjects()Ljava/util/Enumeration;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    :goto_0
    invoke-interface {p1}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_8

    .line 39
    .line 40
    const-class v1, Lorg/bouncycastle/asn1/ASN1TaggedObject;

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v1, v2}, LJb/a;->a(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lorg/bouncycastle/asn1/ASN1TaggedObject;

    .line 51
    .line 52
    invoke-virtual {v1}, Lorg/bouncycastle/asn1/ASN1TaggedObject;->getTagNo()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    const-class v3, Lorg/bouncycastle/asn1/ASN1Integer;

    .line 57
    .line 58
    if-eqz v2, :cond_6

    .line 59
    .line 60
    const/4 v4, 0x1

    .line 61
    if-eq v2, v4, :cond_4

    .line 62
    .line 63
    const/4 v3, 0x2

    .line 64
    if-eq v2, v3, :cond_3

    .line 65
    .line 66
    const/4 v3, 0x3

    .line 67
    if-eq v2, v3, :cond_1

    .line 68
    .line 69
    const/4 v1, 0x4

    .line 70
    if-ne v2, v1, :cond_0

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    new-instance p1, LJb/b;

    .line 74
    .line 75
    const-string p2, "Invalid field in kerberos ticket"

    .line 76
    .line 77
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    throw p1

    .line 81
    :cond_1
    const-class v2, Lorg/bouncycastle/asn1/DERApplicationSpecific;

    .line 82
    .line 83
    invoke-static {v2, v1}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lorg/bouncycastle/asn1/DERApplicationSpecific;

    .line 88
    .line 89
    invoke-virtual {v1}, Lorg/bouncycastle/asn1/ASN1ApplicationSpecific;->isConstructed()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_2

    .line 94
    .line 95
    new-instance v2, LKb/h;

    .line 96
    .line 97
    invoke-virtual {v1}, Lorg/bouncycastle/asn1/ASN1ApplicationSpecific;->getContents()[B

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iget-byte v3, p0, LKb/a;->a:B

    .line 102
    .line 103
    invoke-direct {v2, v1, v3, p2}, LKb/h;-><init>([BB[Ljavax/security/auth/kerberos/KerberosKey;)V

    .line 104
    .line 105
    .line 106
    iput-object v2, p0, LKb/a;->b:LKb/h;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_2
    new-instance p1, LJb/b;

    .line 110
    .line 111
    invoke-direct {p1, v0}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p1

    .line 115
    :cond_3
    const-class v2, Lorg/bouncycastle/asn1/DERBitString;

    .line 116
    .line 117
    invoke-static {v2, v1}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    check-cast v1, Lorg/bouncycastle/asn1/DERBitString;

    .line 122
    .line 123
    invoke-virtual {v1}, Lorg/bouncycastle/asn1/ASN1BitString;->getBytes()[B

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    const/4 v2, 0x0

    .line 128
    aget-byte v1, v1, v2

    .line 129
    .line 130
    iput-byte v1, p0, LKb/a;->a:B

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_4
    invoke-static {v3, v1}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Lorg/bouncycastle/asn1/ASN1Integer;

    .line 138
    .line 139
    invoke-virtual {v1}, Lorg/bouncycastle/asn1/ASN1Integer;->getValue()Ljava/math/BigInteger;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    new-instance v2, Ljava/math/BigInteger;

    .line 144
    .line 145
    const-string v3, "14"

    .line 146
    .line 147
    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v2}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    if-eqz v1, :cond_5

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_5
    new-instance p1, LJb/b;

    .line 158
    .line 159
    const-string p2, "Invalid kerberos request"

    .line 160
    .line 161
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    throw p1

    .line 165
    :cond_6
    invoke-static {v3, v1}, LJb/a;->d(Ljava/lang/Class;Lorg/bouncycastle/asn1/ASN1TaggedObject;)Lorg/bouncycastle/asn1/ASN1Primitive;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    check-cast v1, Lorg/bouncycastle/asn1/ASN1Integer;

    .line 170
    .line 171
    invoke-virtual {v1}, Lorg/bouncycastle/asn1/ASN1Integer;->getValue()Ljava/math/BigInteger;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    new-instance v2, Ljava/math/BigInteger;

    .line 176
    .line 177
    const-string v3, "5"

    .line 178
    .line 179
    invoke-direct {v2, v3}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1, v2}, Ljava/math/BigInteger;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v1

    .line 186
    if-eqz v1, :cond_7

    .line 187
    .line 188
    goto/16 :goto_0

    .line 189
    .line 190
    :cond_7
    new-instance p1, LJb/b;

    .line 191
    .line 192
    const-string p2, "Invalid kerberos version"

    .line 193
    .line 194
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p1

    .line 198
    :cond_8
    return-void

    .line 199
    :catch_0
    move-exception p1

    .line 200
    goto :goto_2

    .line 201
    :catchall_0
    move-exception p1

    .line 202
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 203
    :catchall_1
    move-exception p2

    .line 204
    :try_start_4
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 205
    .line 206
    .line 207
    goto :goto_1

    .line 208
    :catchall_2
    move-exception v1

    .line 209
    :try_start_5
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 210
    .line 211
    .line 212
    :goto_1
    throw p2
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    .line 213
    :goto_2
    new-instance p2, LJb/b;

    .line 214
    .line 215
    invoke-direct {p2, v0, p1}, LJb/b;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    throw p2

    .line 219
    :cond_9
    new-instance p1, LJb/b;

    .line 220
    .line 221
    const-string p2, "Empty kerberos ApReq"

    .line 222
    .line 223
    invoke-direct {p1, p2}, LJb/b;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw p1
.end method


# virtual methods
.method public a()B
    .locals 1

    .line 1
    iget-byte v0, p0, LKb/a;->a:B

    .line 2
    .line 3
    return v0
.end method

.method public b()LKb/h;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/a;->b:LKb/h;

    .line 2
    .line 3
    return-object v0
.end method
