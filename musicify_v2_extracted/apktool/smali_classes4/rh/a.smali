.class public final Lrh/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:Ljava/nio/charset/Charset;


# instance fields
.field public final a:Lrh/g;

.field public final b:Lth/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lth/g<",
            "[B",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "US-ASCII"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lrh/a;->c:Ljava/nio/charset/Charset;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Loh/h;Ljava/security/Key;Lth/g;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loh/h;",
            "Ljava/security/Key;",
            "Lth/g<",
            "[B",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "Base64Url Encoder cannot be null."

    .line 5
    .line 6
    invoke-static {p3, v0}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, Lrh/a;->b:Lth/g;

    .line 10
    .line 11
    const-string p3, "SignatureAlgorithm cannot be null."

    .line 12
    .line 13
    invoke-static {p1, p3}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p3, "Signing Key cannot be null."

    .line 17
    .line 18
    invoke-static {p2, p3}, LE1/M;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object p3, Lrh/b;->a:[I

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    aget p3, p3, v0

    .line 28
    .line 29
    packed-switch p3, :pswitch_data_0

    .line 30
    .line 31
    .line 32
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 33
    .line 34
    new-instance p2, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    const-string p3, "The \'"

    .line 37
    .line 38
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, "\' algorithm cannot be used for signing."

    .line 49
    .line 50
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :pswitch_0
    new-instance p3, Lrh/d;

    .line 62
    .line 63
    invoke-direct {p3, p2, p1}, Lrh/g;-><init>(Ljava/security/Key;Loh/h;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Loh/h;->p()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    const-string v0, "SignatureAlgorithm must be an Elliptic Curve algorithm."

    .line 71
    .line 72
    invoke-static {v0, p1}, LE1/M;->m(Ljava/lang/String;Z)V

    .line 73
    .line 74
    .line 75
    instance-of p1, p2, Ljava/security/PrivateKey;

    .line 76
    .line 77
    if-eqz p1, :cond_0

    .line 78
    .line 79
    instance-of p1, p2, Ljava/security/interfaces/ECKey;

    .line 80
    .line 81
    if-eqz p1, :cond_0

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string p1, "Elliptic Curve signatures must be computed using an EC PrivateKey.  The specified key of type "

    .line 87
    .line 88
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    const-string p1, " is not an EC PrivateKey."

    .line 103
    .line 104
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 112
    .line 113
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    throw p1

    .line 117
    :pswitch_1
    new-instance p3, Lrh/f;

    .line 118
    .line 119
    invoke-direct {p3, p2, p1}, Lrh/g;-><init>(Ljava/security/Key;Loh/h;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p1}, Loh/h;->s()Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    const-string v0, "SignatureAlgorithm must be an RSASSA or RSASSA-PSS algorithm."

    .line 127
    .line 128
    invoke-static {v0, p1}, LE1/M;->m(Ljava/lang/String;Z)V

    .line 129
    .line 130
    .line 131
    instance-of p1, p2, Ljava/security/PrivateKey;

    .line 132
    .line 133
    if-eqz p1, :cond_1

    .line 134
    .line 135
    instance-of p1, p2, Ljava/security/interfaces/RSAKey;

    .line 136
    .line 137
    if-eqz p1, :cond_1

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 141
    .line 142
    const-string p1, "RSA signatures must be computed using an RSA PrivateKey.  The specified key of type "

    .line 143
    .line 144
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    const-string p1, " is not an RSA PrivateKey."

    .line 159
    .line 160
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 168
    .line 169
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    throw p1

    .line 173
    :pswitch_2
    new-instance p3, Lrh/e;

    .line 174
    .line 175
    invoke-direct {p3, p2, p1}, Lrh/g;-><init>(Ljava/security/Key;Loh/h;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1}, Loh/h;->q()Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    const-string v1, "SignatureAlgorithm must be a HMAC SHA algorithm."

    .line 183
    .line 184
    invoke-static {v1, v0}, LE1/M;->m(Ljava/lang/String;Z)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p1}, Loh/h;->q()Z

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    const-string v0, "The MacSigner only supports HMAC signature algorithms."

    .line 192
    .line 193
    invoke-static {v0, p1}, LE1/M;->m(Ljava/lang/String;Z)V

    .line 194
    .line 195
    .line 196
    instance-of p1, p2, Ljavax/crypto/SecretKey;

    .line 197
    .line 198
    if-eqz p1, :cond_2

    .line 199
    .line 200
    :goto_0
    iput-object p3, p0, Lrh/a;->a:Lrh/g;

    .line 201
    .line 202
    return-void

    .line 203
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    const-string p1, "MAC signatures must be computed and verified using a SecretKey.  The specified key of type "

    .line 206
    .line 207
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    const-string p1, " is not a SecretKey."

    .line 222
    .line 223
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 231
    .line 232
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw p1

    .line 236
    nop

    .line 237
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
