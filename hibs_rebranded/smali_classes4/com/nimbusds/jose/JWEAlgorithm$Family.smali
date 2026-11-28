.class public final Lcom/nimbusds/jose/JWEAlgorithm$Family;
.super Lcom/nimbusds/jose/AlgorithmFamily;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/nimbusds/jose/JWEAlgorithm;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Family"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/nimbusds/jose/AlgorithmFamily<",
        "Lcom/nimbusds/jose/JWEAlgorithm;",
        ">;"
    }
.end annotation


# static fields
.field public static final AES_GCM_KW:Lcom/nimbusds/jose/JWEAlgorithm$Family;

.field public static final AES_KW:Lcom/nimbusds/jose/JWEAlgorithm$Family;

.field public static final ASYMMETRIC:Lcom/nimbusds/jose/JWEAlgorithm$Family;

.field public static final ECDH_ES:Lcom/nimbusds/jose/JWEAlgorithm$Family;

.field public static final PBES2:Lcom/nimbusds/jose/JWEAlgorithm$Family;

.field public static final RSA:Lcom/nimbusds/jose/JWEAlgorithm$Family;

.field public static final SYMMETRIC:Lcom/nimbusds/jose/JWEAlgorithm$Family;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    new-array v2, v1, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 5
    .line 6
    sget-object v3, Lcom/nimbusds/jose/JWEAlgorithm;->RSA1_5:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    aput-object v3, v2, v4

    .line 10
    .line 11
    sget-object v3, Lcom/nimbusds/jose/JWEAlgorithm;->RSA_OAEP:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    aput-object v3, v2, v5

    .line 15
    .line 16
    sget-object v3, Lcom/nimbusds/jose/JWEAlgorithm;->RSA_OAEP_256:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 17
    .line 18
    const/4 v6, 0x2

    .line 19
    aput-object v3, v2, v6

    .line 20
    .line 21
    invoke-direct {v0, v2}, Lcom/nimbusds/jose/JWEAlgorithm$Family;-><init>([Lcom/nimbusds/jose/JWEAlgorithm;)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lcom/nimbusds/jose/JWEAlgorithm$Family;->RSA:Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 25
    .line 26
    new-instance v2, Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 27
    .line 28
    new-array v3, v1, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 29
    .line 30
    sget-object v7, Lcom/nimbusds/jose/JWEAlgorithm;->A128KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 31
    .line 32
    aput-object v7, v3, v4

    .line 33
    .line 34
    sget-object v7, Lcom/nimbusds/jose/JWEAlgorithm;->A192KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 35
    .line 36
    aput-object v7, v3, v5

    .line 37
    .line 38
    sget-object v7, Lcom/nimbusds/jose/JWEAlgorithm;->A256KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 39
    .line 40
    aput-object v7, v3, v6

    .line 41
    .line 42
    invoke-direct {v2, v3}, Lcom/nimbusds/jose/JWEAlgorithm$Family;-><init>([Lcom/nimbusds/jose/JWEAlgorithm;)V

    .line 43
    .line 44
    .line 45
    sput-object v2, Lcom/nimbusds/jose/JWEAlgorithm$Family;->AES_KW:Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 46
    .line 47
    new-instance v3, Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 48
    .line 49
    const/4 v7, 0x4

    .line 50
    new-array v7, v7, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 51
    .line 52
    sget-object v8, Lcom/nimbusds/jose/JWEAlgorithm;->ECDH_ES:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 53
    .line 54
    aput-object v8, v7, v4

    .line 55
    .line 56
    sget-object v8, Lcom/nimbusds/jose/JWEAlgorithm;->ECDH_ES_A128KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 57
    .line 58
    aput-object v8, v7, v5

    .line 59
    .line 60
    sget-object v8, Lcom/nimbusds/jose/JWEAlgorithm;->ECDH_ES_A192KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 61
    .line 62
    aput-object v8, v7, v6

    .line 63
    .line 64
    sget-object v8, Lcom/nimbusds/jose/JWEAlgorithm;->ECDH_ES_A256KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 65
    .line 66
    aput-object v8, v7, v1

    .line 67
    .line 68
    invoke-direct {v3, v7}, Lcom/nimbusds/jose/JWEAlgorithm$Family;-><init>([Lcom/nimbusds/jose/JWEAlgorithm;)V

    .line 69
    .line 70
    .line 71
    sput-object v3, Lcom/nimbusds/jose/JWEAlgorithm$Family;->ECDH_ES:Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 72
    .line 73
    new-instance v7, Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 74
    .line 75
    new-array v8, v1, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 76
    .line 77
    sget-object v9, Lcom/nimbusds/jose/JWEAlgorithm;->A128GCMKW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 78
    .line 79
    aput-object v9, v8, v4

    .line 80
    .line 81
    sget-object v9, Lcom/nimbusds/jose/JWEAlgorithm;->A192GCMKW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 82
    .line 83
    aput-object v9, v8, v5

    .line 84
    .line 85
    sget-object v9, Lcom/nimbusds/jose/JWEAlgorithm;->A256GCMKW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 86
    .line 87
    aput-object v9, v8, v6

    .line 88
    .line 89
    invoke-direct {v7, v8}, Lcom/nimbusds/jose/JWEAlgorithm$Family;-><init>([Lcom/nimbusds/jose/JWEAlgorithm;)V

    .line 90
    .line 91
    .line 92
    sput-object v7, Lcom/nimbusds/jose/JWEAlgorithm$Family;->AES_GCM_KW:Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 93
    .line 94
    new-instance v8, Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 95
    .line 96
    new-array v1, v1, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 97
    .line 98
    sget-object v9, Lcom/nimbusds/jose/JWEAlgorithm;->PBES2_HS256_A128KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 99
    .line 100
    aput-object v9, v1, v4

    .line 101
    .line 102
    sget-object v9, Lcom/nimbusds/jose/JWEAlgorithm;->PBES2_HS384_A192KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 103
    .line 104
    aput-object v9, v1, v5

    .line 105
    .line 106
    sget-object v9, Lcom/nimbusds/jose/JWEAlgorithm;->PBES2_HS512_A256KW:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 107
    .line 108
    aput-object v9, v1, v6

    .line 109
    .line 110
    invoke-direct {v8, v1}, Lcom/nimbusds/jose/JWEAlgorithm$Family;-><init>([Lcom/nimbusds/jose/JWEAlgorithm;)V

    .line 111
    .line 112
    .line 113
    sput-object v8, Lcom/nimbusds/jose/JWEAlgorithm$Family;->PBES2:Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 114
    .line 115
    new-instance v1, Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 116
    .line 117
    new-array v8, v4, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 118
    .line 119
    invoke-virtual {v0, v8}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    new-array v8, v4, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 124
    .line 125
    invoke-virtual {v3, v8}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    check-cast v3, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 130
    .line 131
    new-array v8, v5, [[Lcom/nimbusds/jose/JWEAlgorithm;

    .line 132
    .line 133
    aput-object v3, v8, v4

    .line 134
    .line 135
    invoke-static {v0, v8}, Lcom/nimbusds/jose/util/ArrayUtils;->concat([Ljava/lang/Object;[[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    check-cast v0, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 140
    .line 141
    invoke-direct {v1, v0}, Lcom/nimbusds/jose/JWEAlgorithm$Family;-><init>([Lcom/nimbusds/jose/JWEAlgorithm;)V

    .line 142
    .line 143
    .line 144
    sput-object v1, Lcom/nimbusds/jose/JWEAlgorithm$Family;->ASYMMETRIC:Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 145
    .line 146
    new-instance v0, Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 147
    .line 148
    new-array v1, v4, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 149
    .line 150
    invoke-virtual {v2, v1}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    new-array v2, v4, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 155
    .line 156
    invoke-virtual {v7, v2}, Ljava/util/AbstractCollection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    check-cast v2, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 161
    .line 162
    new-array v3, v5, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 163
    .line 164
    sget-object v7, Lcom/nimbusds/jose/JWEAlgorithm;->DIR:Lcom/nimbusds/jose/JWEAlgorithm;

    .line 165
    .line 166
    aput-object v7, v3, v4

    .line 167
    .line 168
    new-array v6, v6, [[Lcom/nimbusds/jose/JWEAlgorithm;

    .line 169
    .line 170
    aput-object v2, v6, v4

    .line 171
    .line 172
    aput-object v3, v6, v5

    .line 173
    .line 174
    invoke-static {v1, v6}, Lcom/nimbusds/jose/util/ArrayUtils;->concat([Ljava/lang/Object;[[Ljava/lang/Object;)[Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    check-cast v1, [Lcom/nimbusds/jose/JWEAlgorithm;

    .line 179
    .line 180
    invoke-direct {v0, v1}, Lcom/nimbusds/jose/JWEAlgorithm$Family;-><init>([Lcom/nimbusds/jose/JWEAlgorithm;)V

    .line 181
    .line 182
    .line 183
    sput-object v0, Lcom/nimbusds/jose/JWEAlgorithm$Family;->SYMMETRIC:Lcom/nimbusds/jose/JWEAlgorithm$Family;

    .line 184
    .line 185
    return-void
.end method

.method public varargs constructor <init>([Lcom/nimbusds/jose/JWEAlgorithm;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/nimbusds/jose/AlgorithmFamily;-><init>([Lcom/nimbusds/jose/Algorithm;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic addAll(Ljava/util/Collection;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/nimbusds/jose/AlgorithmFamily;->addAll(Ljava/util/Collection;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic remove(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/nimbusds/jose/AlgorithmFamily;->remove(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic removeAll(Ljava/util/Collection;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/nimbusds/jose/AlgorithmFamily;->removeAll(Ljava/util/Collection;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public bridge synthetic retainAll(Ljava/util/Collection;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/nimbusds/jose/AlgorithmFamily;->retainAll(Ljava/util/Collection;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
