.class public Ljavax/ws/rs/core/NewCookie;
.super Ljavax/ws/rs/core/Cookie;
.source "SourceFile"


# static fields
.field public static final DEFAULT_MAX_AGE:I = -0x1

.field private static final delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate<",
            "Ljavax/ws/rs/core/NewCookie;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private comment:Ljava/lang/String;

.field private maxAge:I

.field private secure:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, Ljavax/ws/rs/ext/RuntimeDelegate;->getInstance()Ljavax/ws/rs/ext/RuntimeDelegate;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Ljavax/ws/rs/core/NewCookie;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljavax/ws/rs/ext/RuntimeDelegate;->createHeaderDelegate(Ljava/lang/Class;)Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Ljavax/ws/rs/core/NewCookie;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljavax/ws/rs/core/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    const/4 p1, -0x1

    .line 3
    iput p1, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZ)V
    .locals 0

    .line 9
    invoke-direct/range {p0 .. p5}, Ljavax/ws/rs/core/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 10
    iput-object p6, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    .line 11
    iput p7, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    .line 12
    iput-boolean p8, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Ljavax/ws/rs/core/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iput-object p5, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    .line 7
    iput p6, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    .line 8
    iput-boolean p7, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/core/Cookie;)V
    .locals 8

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object v3, v0

    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    move-result-object v1

    move-object v3, v1

    :goto_0
    if-nez p1, :cond_1

    move-object v4, v0

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    move-result-object v1

    move-object v4, v1

    :goto_1
    if-nez p1, :cond_2

    move-object v5, v0

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    move-result-object v1

    move-object v5, v1

    :goto_2
    if-nez p1, :cond_3

    move-object v6, v0

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    move-result-object v1

    move-object v6, v1

    :goto_3
    if-nez p1, :cond_4

    const/4 p1, 0x1

    const/4 v7, 0x1

    goto :goto_4

    :cond_4
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getVersion()I

    move-result p1

    move v7, p1

    :goto_4
    move-object v2, p0

    invoke-direct/range {v2 .. v7}, Ljavax/ws/rs/core/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 14
    iput-object v0, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    const/4 p1, -0x1

    .line 15
    iput p1, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/core/Cookie;Ljava/lang/String;IZ)V
    .locals 0

    .line 17
    invoke-direct {p0, p1}, Ljavax/ws/rs/core/NewCookie;-><init>(Ljavax/ws/rs/core/Cookie;)V

    .line 18
    iput-object p2, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    .line 19
    iput p3, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    .line 20
    iput-boolean p4, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget-object v0, Ljavax/ws/rs/core/NewCookie;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->fromString(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljavax/ws/rs/core/NewCookie;

    .line 8
    .line 9
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    check-cast p1, Ljavax/ws/rs/core/NewCookie;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eq v1, v2, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    :cond_2
    return v0

    .line 49
    :cond_3
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    if-eq v1, v2, :cond_5

    .line 58
    .line 59
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-nez v1, :cond_5

    .line 78
    .line 79
    :cond_4
    return v0

    .line 80
    :cond_5
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getVersion()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getVersion()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eq v1, v2, :cond_6

    .line 89
    .line 90
    return v0

    .line 91
    :cond_6
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    if-eq v1, v2, :cond_8

    .line 100
    .line 101
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    if-eqz v1, :cond_7

    .line 106
    .line 107
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-nez v1, :cond_8

    .line 120
    .line 121
    :cond_7
    return v0

    .line 122
    :cond_8
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    if-eq v1, v2, :cond_a

    .line 131
    .line 132
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-eqz v1, :cond_9

    .line 137
    .line 138
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {p1}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-nez v1, :cond_a

    .line 151
    .line 152
    :cond_9
    return v0

    .line 153
    :cond_a
    iget-object v1, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    .line 154
    .line 155
    iget-object v2, p1, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    .line 156
    .line 157
    if-eq v1, v2, :cond_c

    .line 158
    .line 159
    if-eqz v1, :cond_b

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-nez v1, :cond_c

    .line 166
    .line 167
    :cond_b
    return v0

    .line 168
    :cond_c
    iget v1, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    .line 169
    .line 170
    iget v2, p1, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    .line 171
    .line 172
    if-eq v1, v2, :cond_d

    .line 173
    .line 174
    return v0

    .line 175
    :cond_d
    iget-boolean v1, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    .line 176
    .line 177
    iget-boolean p1, p1, Ljavax/ws/rs/core/NewCookie;->secure:Z

    .line 178
    .line 179
    if-eq v1, p1, :cond_e

    .line 180
    .line 181
    return v0

    .line 182
    :cond_e
    const/4 p1, 0x1

    .line 183
    return p1
.end method

.method public getComment()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMaxAge()I
    .locals 1

    .line 1
    iget v0, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    .line 2
    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .line 1
    invoke-super {p0}, Ljavax/ws/rs/core/Cookie;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v0, v0, 0x3b

    .line 6
    .line 7
    iget-object v1, p0, Ljavax/ws/rs/core/NewCookie;->comment:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    add-int/2addr v0, v1

    .line 18
    mul-int/lit8 v0, v0, 0x3b

    .line 19
    .line 20
    iget v1, p0, Ljavax/ws/rs/core/NewCookie;->maxAge:I

    .line 21
    .line 22
    add-int/2addr v0, v1

    .line 23
    mul-int/lit8 v0, v0, 0x3b

    .line 24
    .line 25
    iget-boolean v1, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    .line 26
    .line 27
    add-int/2addr v0, v1

    .line 28
    return v0
.end method

.method public isSecure()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ljavax/ws/rs/core/NewCookie;->secure:Z

    .line 2
    .line 3
    return v0
.end method

.method public toCookie()Ljavax/ws/rs/core/Cookie;
    .locals 7

    .line 1
    new-instance v6, Ljavax/ws/rs/core/Cookie;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getValue()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getPath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getDomain()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-virtual {p0}, Ljavax/ws/rs/core/Cookie;->getVersion()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    move-object v0, v6

    .line 24
    invoke-direct/range {v0 .. v5}, Ljavax/ws/rs/core/Cookie;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    return-object v6
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Ljavax/ws/rs/core/NewCookie;->delegate:Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljavax/ws/rs/ext/RuntimeDelegate$HeaderDelegate;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
