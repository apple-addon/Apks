.class public Ll9/h;
.super Ljavax/mail/internet/InternetAddress;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = -0x353b93d010f59e38L


# instance fields
.field public a:Z

.field public b:[Ljavax/mail/internet/InternetAddress;

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lj9/m;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/j;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljavax/mail/internet/InternetAddress;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Ll9/h;->a:Z

    .line 6
    .line 7
    invoke-virtual {p1}, Lj9/m;->C()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/16 v1, 0x28

    .line 15
    .line 16
    const-string v2, "ADDRESS parse error"

    .line 17
    .line 18
    if-ne v0, v1, :cond_9

    .line 19
    .line 20
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Ljavax/mail/internet/InternetAddress;->encodedPersonal:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1}, Lj9/m;->x()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {p1}, Lj9/m;->s()B

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/16 v4, 0x29

    .line 42
    .line 43
    if-ne v3, v4, :cond_8

    .line 44
    .line 45
    if-nez v1, :cond_4

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    iput-boolean v1, p0, Ll9/h;->a:Z

    .line 49
    .line 50
    iput-object v0, p0, Ll9/h;->c:Ljava/lang/String;

    .line 51
    .line 52
    if-nez v0, :cond_0

    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    new-instance v2, Ljava/lang/StringBuffer;

    .line 56
    .line 57
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Ll9/h;->c:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 63
    .line 64
    .line 65
    const/16 v0, 0x3a

    .line 66
    .line 67
    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 68
    .line 69
    .line 70
    new-instance v3, Ljava/util/Vector;

    .line 71
    .line 72
    invoke-direct {v3}, Ljava/util/Vector;-><init>()V

    .line 73
    .line 74
    .line 75
    :goto_0
    invoke-virtual {p1}, Lj9/m;->o()B

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-ne v0, v4, :cond_1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_1
    new-instance v0, Ll9/h;

    .line 83
    .line 84
    invoke-direct {v0, p1}, Ll9/h;-><init>(Lj9/m;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0}, Ll9/h;->a()Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    :goto_1
    const/16 p1, 0x3b

    .line 94
    .line 95
    invoke-virtual {v2, p1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    iput-object p1, p0, Ljavax/mail/internet/InternetAddress;->address:Ljava/lang/String;

    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    new-array p1, p1, [Ll9/h;

    .line 109
    .line 110
    iput-object p1, p0, Ll9/h;->b:[Ljavax/mail/internet/InternetAddress;

    .line 111
    .line 112
    invoke-virtual {v3, p1}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_2
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_3

    .line 121
    .line 122
    const/16 v1, 0x2c

    .line 123
    .line 124
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 125
    .line 126
    .line 127
    :cond_3
    invoke-virtual {v0}, Ljavax/mail/internet/InternetAddress;->toString()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3, v0}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    goto :goto_0

    .line 138
    :cond_4
    if-eqz v0, :cond_7

    .line 139
    .line 140
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-nez p1, :cond_5

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 148
    .line 149
    .line 150
    move-result p1

    .line 151
    if-nez p1, :cond_6

    .line 152
    .line 153
    iput-object v0, p0, Ljavax/mail/internet/InternetAddress;->address:Ljava/lang/String;

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_6
    new-instance p1, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const-string v0, "@"

    .line 162
    .line 163
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    iput-object p1, p0, Ljavax/mail/internet/InternetAddress;->address:Ljava/lang/String;

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_7
    :goto_2
    iput-object v1, p0, Ljavax/mail/internet/InternetAddress;->address:Ljava/lang/String;

    .line 177
    .line 178
    :goto_3
    return-void

    .line 179
    :cond_8
    new-instance p1, Lj9/j;

    .line 180
    .line 181
    invoke-direct {p1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw p1

    .line 185
    :cond_9
    new-instance p1, Lj9/j;

    .line 186
    .line 187
    invoke-direct {p1, v2}, Lj9/j;-><init>(Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    throw p1
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll9/h;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Ll9/h;->c:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public getGroup(Z)[Ljavax/mail/internet/InternetAddress;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/internet/AddressException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Ll9/h;->b:[Ljavax/mail/internet/InternetAddress;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    invoke-virtual {p1}, [Ljavax/mail/internet/InternetAddress;->clone()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, [Ljavax/mail/internet/InternetAddress;

    .line 12
    .line 13
    return-object p1
.end method

.method public isGroup()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll9/h;->a:Z

    .line 2
    .line 3
    return v0
.end method
