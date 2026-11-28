.class public Ll9/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:[Ljava/lang/String;

.field public static b:Ljava/util/Calendar;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v10, "Nov"

    .line 2
    .line 3
    const-string v11, "Dec"

    .line 4
    .line 5
    const-string v0, "Jan"

    .line 6
    .line 7
    const-string v1, "Feb"

    .line 8
    .line 9
    const-string v2, "Mar"

    .line 10
    .line 11
    const-string v3, "Apr"

    .line 12
    .line 13
    const-string v4, "May"

    .line 14
    .line 15
    const-string v5, "Jun"

    .line 16
    .line 17
    const-string v6, "Jul"

    .line 18
    .line 19
    const-string v7, "Aug"

    .line 20
    .line 21
    const-string v8, "Sep"

    .line 22
    .line 23
    const-string v9, "Oct"

    .line 24
    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Ll9/u;->a:[Ljava/lang/String;

    .line 30
    .line 31
    new-instance v0, Ljava/util/GregorianCalendar;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/GregorianCalendar;-><init>()V

    .line 34
    .line 35
    .line 36
    sput-object v0, Ll9/u;->b:Ljava/util/Calendar;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljavax/mail/search/AndTerm;Ljava/lang/String;)Lj9/b;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljavax/mail/search/AndTerm;->getTerms()[Ljavax/mail/search/SearchTerm;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    aget-object v0, p0, v0

    .line 7
    .line 8
    invoke-static {v0, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    :goto_0
    array-length v2, p0

    .line 14
    if-lt v1, v2, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    aget-object v2, p0, v1

    .line 18
    .line 19
    invoke-static {v2, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0, v2}, Lj9/b;->a(Lj9/b;)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    goto :goto_0
.end method

.method public static b(Ljavax/mail/search/BodyTerm;Ljava/lang/String;)Lj9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "BODY"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljavax/mail/search/StringTerm;->getPattern()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0, p1}, Lj9/b;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public static c(Ljavax/mail/search/FlagTerm;)Lj9/b;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljavax/mail/search/FlagTerm;->getTestSet()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, Lj9/b;

    .line 6
    .line 7
    invoke-direct {v1}, Lj9/b;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Ljavax/mail/search/FlagTerm;->getFlags()Ljavax/mail/Flags;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljavax/mail/Flags;->getSystemFlags()[Ljavax/mail/Flags$Flag;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p0}, Ljavax/mail/Flags;->getUserFlags()[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    array-length v3, v2

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    array-length v3, p0

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p0, Ljavax/mail/search/SearchException;

    .line 30
    .line 31
    const-string v0, "Invalid FlagTerm"

    .line 32
    .line 33
    invoke-direct {p0, v0}, Ljavax/mail/search/SearchException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p0

    .line 37
    :cond_1
    :goto_0
    const/4 v3, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    :goto_1
    array-length v5, v2

    .line 40
    if-lt v4, v5, :cond_4

    .line 41
    .line 42
    :goto_2
    array-length v2, p0

    .line 43
    if-lt v3, v2, :cond_2

    .line 44
    .line 45
    return-object v1

    .line 46
    :cond_2
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const-string v2, "KEYWORD"

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const-string v2, "UNKEYWORD"

    .line 52
    .line 53
    :goto_3
    invoke-virtual {v1, v2}, Lj9/b;->i(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    aget-object v2, p0, v3

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Lj9/b;->i(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    add-int/lit8 v3, v3, 0x1

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    aget-object v5, v2, v4

    .line 65
    .line 66
    sget-object v6, Ljavax/mail/Flags$Flag;->DELETED:Ljavax/mail/Flags$Flag;

    .line 67
    .line 68
    if-ne v5, v6, :cond_6

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    const-string v5, "DELETED"

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_5
    const-string v5, "UNDELETED"

    .line 76
    .line 77
    :goto_4
    invoke-virtual {v1, v5}, Lj9/b;->i(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_a

    .line 81
    :cond_6
    sget-object v6, Ljavax/mail/Flags$Flag;->ANSWERED:Ljavax/mail/Flags$Flag;

    .line 82
    .line 83
    if-ne v5, v6, :cond_8

    .line 84
    .line 85
    if-eqz v0, :cond_7

    .line 86
    .line 87
    const-string v5, "ANSWERED"

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_7
    const-string v5, "UNANSWERED"

    .line 91
    .line 92
    :goto_5
    invoke-virtual {v1, v5}, Lj9/b;->i(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    goto :goto_a

    .line 96
    :cond_8
    sget-object v6, Ljavax/mail/Flags$Flag;->DRAFT:Ljavax/mail/Flags$Flag;

    .line 97
    .line 98
    if-ne v5, v6, :cond_a

    .line 99
    .line 100
    if-eqz v0, :cond_9

    .line 101
    .line 102
    const-string v5, "DRAFT"

    .line 103
    .line 104
    goto :goto_6

    .line 105
    :cond_9
    const-string v5, "UNDRAFT"

    .line 106
    .line 107
    :goto_6
    invoke-virtual {v1, v5}, Lj9/b;->i(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    goto :goto_a

    .line 111
    :cond_a
    sget-object v6, Ljavax/mail/Flags$Flag;->FLAGGED:Ljavax/mail/Flags$Flag;

    .line 112
    .line 113
    if-ne v5, v6, :cond_c

    .line 114
    .line 115
    if-eqz v0, :cond_b

    .line 116
    .line 117
    const-string v5, "FLAGGED"

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_b
    const-string v5, "UNFLAGGED"

    .line 121
    .line 122
    :goto_7
    invoke-virtual {v1, v5}, Lj9/b;->i(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_a

    .line 126
    :cond_c
    sget-object v6, Ljavax/mail/Flags$Flag;->RECENT:Ljavax/mail/Flags$Flag;

    .line 127
    .line 128
    if-ne v5, v6, :cond_e

    .line 129
    .line 130
    if-eqz v0, :cond_d

    .line 131
    .line 132
    const-string v5, "RECENT"

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_d
    const-string v5, "OLD"

    .line 136
    .line 137
    :goto_8
    invoke-virtual {v1, v5}, Lj9/b;->i(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    goto :goto_a

    .line 141
    :cond_e
    sget-object v6, Ljavax/mail/Flags$Flag;->SEEN:Ljavax/mail/Flags$Flag;

    .line 142
    .line 143
    if-ne v5, v6, :cond_10

    .line 144
    .line 145
    if-eqz v0, :cond_f

    .line 146
    .line 147
    const-string v5, "SEEN"

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_f
    const-string v5, "UNSEEN"

    .line 151
    .line 152
    :goto_9
    invoke-virtual {v1, v5}, Lj9/b;->i(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_10
    :goto_a
    add-int/lit8 v4, v4, 0x1

    .line 156
    .line 157
    goto :goto_1
.end method

.method public static d(Ljava/lang/String;Ljava/lang/String;)Lj9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "FROM"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p0, p1}, Lj9/b;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p0, Ljavax/mail/search/AndTerm;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Ljavax/mail/search/AndTerm;

    .line 6
    .line 7
    invoke-static {p0, p1}, Ll9/u;->a(Ljavax/mail/search/AndTerm;Ljava/lang/String;)Lj9/b;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    instance-of v0, p0, Ljavax/mail/search/OrTerm;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    check-cast p0, Ljavax/mail/search/OrTerm;

    .line 17
    .line 18
    invoke-static {p0, p1}, Ll9/u;->k(Ljavax/mail/search/OrTerm;Ljava/lang/String;)Lj9/b;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    instance-of v0, p0, Ljavax/mail/search/NotTerm;

    .line 24
    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    check-cast p0, Ljavax/mail/search/NotTerm;

    .line 28
    .line 29
    invoke-static {p0, p1}, Ll9/u;->j(Ljavax/mail/search/NotTerm;Ljava/lang/String;)Lj9/b;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_2
    instance-of v0, p0, Ljavax/mail/search/HeaderTerm;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    check-cast p0, Ljavax/mail/search/HeaderTerm;

    .line 39
    .line 40
    invoke-static {p0, p1}, Ll9/u;->f(Ljavax/mail/search/HeaderTerm;Ljava/lang/String;)Lj9/b;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_3
    instance-of v0, p0, Ljavax/mail/search/FlagTerm;

    .line 46
    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    check-cast p0, Ljavax/mail/search/FlagTerm;

    .line 50
    .line 51
    invoke-static {p0}, Ll9/u;->c(Ljavax/mail/search/FlagTerm;)Lj9/b;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_4
    instance-of v0, p0, Ljavax/mail/search/FromTerm;

    .line 57
    .line 58
    if-eqz v0, :cond_5

    .line 59
    .line 60
    check-cast p0, Ljavax/mail/search/FromTerm;

    .line 61
    .line 62
    invoke-virtual {p0}, Ljavax/mail/search/AddressTerm;->getAddress()Ljavax/mail/Address;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Ljavax/mail/Address;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0, p1}, Ll9/u;->d(Ljava/lang/String;Ljava/lang/String;)Lj9/b;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_5
    instance-of v0, p0, Ljavax/mail/search/FromStringTerm;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    check-cast p0, Ljavax/mail/search/FromStringTerm;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljavax/mail/search/StringTerm;->getPattern()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-static {p0, p1}, Ll9/u;->d(Ljava/lang/String;Ljava/lang/String;)Lj9/b;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0

    .line 90
    :cond_6
    instance-of v0, p0, Ljavax/mail/search/RecipientTerm;

    .line 91
    .line 92
    if-eqz v0, :cond_7

    .line 93
    .line 94
    check-cast p0, Ljavax/mail/search/RecipientTerm;

    .line 95
    .line 96
    invoke-virtual {p0}, Ljavax/mail/search/RecipientTerm;->getRecipientType()Ljavax/mail/Message$RecipientType;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p0}, Ljavax/mail/search/AddressTerm;->getAddress()Ljavax/mail/Address;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0}, Ljavax/mail/Address;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    invoke-static {v0, p0, p1}, Ll9/u;->m(Ljavax/mail/Message$RecipientType;Ljava/lang/String;Ljava/lang/String;)Lj9/b;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :cond_7
    instance-of v0, p0, Ljavax/mail/search/RecipientStringTerm;

    .line 114
    .line 115
    if-eqz v0, :cond_8

    .line 116
    .line 117
    check-cast p0, Ljavax/mail/search/RecipientStringTerm;

    .line 118
    .line 119
    invoke-virtual {p0}, Ljavax/mail/search/RecipientStringTerm;->getRecipientType()Ljavax/mail/Message$RecipientType;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p0}, Ljavax/mail/search/StringTerm;->getPattern()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-static {v0, p0, p1}, Ll9/u;->m(Ljavax/mail/Message$RecipientType;Ljava/lang/String;Ljava/lang/String;)Lj9/b;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :cond_8
    instance-of v0, p0, Ljavax/mail/search/SubjectTerm;

    .line 133
    .line 134
    if-eqz v0, :cond_9

    .line 135
    .line 136
    check-cast p0, Ljavax/mail/search/SubjectTerm;

    .line 137
    .line 138
    invoke-static {p0, p1}, Ll9/u;->p(Ljavax/mail/search/SubjectTerm;Ljava/lang/String;)Lj9/b;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :cond_9
    instance-of v0, p0, Ljavax/mail/search/BodyTerm;

    .line 144
    .line 145
    if-eqz v0, :cond_a

    .line 146
    .line 147
    check-cast p0, Ljavax/mail/search/BodyTerm;

    .line 148
    .line 149
    invoke-static {p0, p1}, Ll9/u;->b(Ljavax/mail/search/BodyTerm;Ljava/lang/String;)Lj9/b;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0

    .line 154
    :cond_a
    instance-of v0, p0, Ljavax/mail/search/SizeTerm;

    .line 155
    .line 156
    if-eqz v0, :cond_b

    .line 157
    .line 158
    check-cast p0, Ljavax/mail/search/SizeTerm;

    .line 159
    .line 160
    invoke-static {p0}, Ll9/u;->o(Ljavax/mail/search/SizeTerm;)Lj9/b;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    return-object p0

    .line 165
    :cond_b
    instance-of v0, p0, Ljavax/mail/search/SentDateTerm;

    .line 166
    .line 167
    if-eqz v0, :cond_c

    .line 168
    .line 169
    check-cast p0, Ljavax/mail/search/SentDateTerm;

    .line 170
    .line 171
    invoke-static {p0}, Ll9/u;->n(Ljavax/mail/search/DateTerm;)Lj9/b;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    return-object p0

    .line 176
    :cond_c
    instance-of v0, p0, Ljavax/mail/search/ReceivedDateTerm;

    .line 177
    .line 178
    if-eqz v0, :cond_d

    .line 179
    .line 180
    check-cast p0, Ljavax/mail/search/ReceivedDateTerm;

    .line 181
    .line 182
    invoke-static {p0}, Ll9/u;->l(Ljavax/mail/search/DateTerm;)Lj9/b;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    return-object p0

    .line 187
    :cond_d
    instance-of v0, p0, Ljavax/mail/search/MessageIDTerm;

    .line 188
    .line 189
    if-eqz v0, :cond_e

    .line 190
    .line 191
    check-cast p0, Ljavax/mail/search/MessageIDTerm;

    .line 192
    .line 193
    invoke-static {p0, p1}, Ll9/u;->i(Ljavax/mail/search/MessageIDTerm;Ljava/lang/String;)Lj9/b;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    return-object p0

    .line 198
    :cond_e
    new-instance p0, Ljavax/mail/search/SearchException;

    .line 199
    .line 200
    const-string p1, "Search too complex"

    .line 201
    .line 202
    invoke-direct {p0, p1}, Ljavax/mail/search/SearchException;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    throw p0
.end method

.method public static f(Ljavax/mail/search/HeaderTerm;Ljava/lang/String;)Lj9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "HEADER"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljavax/mail/search/HeaderTerm;->getHeaderName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ljavax/mail/search/StringTerm;->getPattern()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0, p1}, Lj9/b;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-object v0
.end method

.method public static g(Ljava/lang/String;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-lt v2, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/16 v4, 0x7f

    .line 16
    .line 17
    if-le v3, v4, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0
.end method

.method public static h(Ljavax/mail/search/SearchTerm;)Z
    .locals 3

    .line 1
    instance-of v0, p0, Ljavax/mail/search/AndTerm;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    instance-of v1, p0, Ljavax/mail/search/OrTerm;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    instance-of v0, p0, Ljavax/mail/search/NotTerm;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    check-cast p0, Ljavax/mail/search/NotTerm;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljavax/mail/search/NotTerm;->getTerm()Ljavax/mail/search/SearchTerm;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-static {p0}, Ll9/u;->h(Ljavax/mail/search/SearchTerm;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_1
    instance-of v0, p0, Ljavax/mail/search/StringTerm;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    check-cast p0, Ljavax/mail/search/StringTerm;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljavax/mail/search/StringTerm;->getPattern()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Ll9/u;->g(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0

    .line 40
    :cond_2
    instance-of v0, p0, Ljavax/mail/search/AddressTerm;

    .line 41
    .line 42
    if-eqz v0, :cond_5

    .line 43
    .line 44
    check-cast p0, Ljavax/mail/search/AddressTerm;

    .line 45
    .line 46
    invoke-virtual {p0}, Ljavax/mail/search/AddressTerm;->getAddress()Ljavax/mail/Address;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-virtual {p0}, Ljavax/mail/Address;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-static {p0}, Ll9/u;->g(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    return p0

    .line 59
    :cond_3
    :goto_0
    if-eqz v0, :cond_4

    .line 60
    .line 61
    check-cast p0, Ljavax/mail/search/AndTerm;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljavax/mail/search/AndTerm;->getTerms()[Ljavax/mail/search/SearchTerm;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    goto :goto_1

    .line 68
    :cond_4
    check-cast p0, Ljavax/mail/search/OrTerm;

    .line 69
    .line 70
    invoke-virtual {p0}, Ljavax/mail/search/OrTerm;->getTerms()[Ljavax/mail/search/SearchTerm;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    :goto_1
    const/4 v0, 0x0

    .line 75
    const/4 v1, 0x0

    .line 76
    :goto_2
    array-length v2, p0

    .line 77
    if-lt v1, v2, :cond_6

    .line 78
    .line 79
    :cond_5
    const/4 p0, 0x1

    .line 80
    return p0

    .line 81
    :cond_6
    aget-object v2, p0, v1

    .line 82
    .line 83
    invoke-static {v2}, Ll9/u;->h(Ljavax/mail/search/SearchTerm;)Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-nez v2, :cond_7

    .line 88
    .line 89
    return v0

    .line 90
    :cond_7
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_2
.end method

.method public static i(Ljavax/mail/search/MessageIDTerm;Ljava/lang/String;)Lj9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "HEADER"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v1, "Message-ID"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lj9/b;->o(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Ljavax/mail/search/StringTerm;->getPattern()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {v0, p0, p1}, Lj9/b;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public static j(Ljavax/mail/search/NotTerm;Ljava/lang/String;)Lj9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "NOT"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljavax/mail/search/NotTerm;->getTerm()Ljavax/mail/search/SearchTerm;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    instance-of v1, p0, Ljavax/mail/search/AndTerm;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    instance-of v1, p0, Ljavax/mail/search/FlagTerm;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {p0, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v0, p0}, Lj9/b;->a(Lj9/b;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    :goto_0
    invoke-static {p0, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Lj9/b;->h(Lj9/b;)V

    .line 37
    .line 38
    .line 39
    :goto_1
    return-object v0
.end method

.method public static k(Ljavax/mail/search/OrTerm;Ljava/lang/String;)Lj9/b;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljavax/mail/search/OrTerm;->getTerms()[Ljavax/mail/search/SearchTerm;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, 0x2

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-le v0, v1, :cond_1

    .line 10
    .line 11
    aget-object v0, p0, v2

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    :goto_0
    array-length v4, p0

    .line 15
    if-lt v1, v4, :cond_0

    .line 16
    .line 17
    check-cast v0, Ljavax/mail/search/OrTerm;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljavax/mail/search/OrTerm;->getTerms()[Ljavax/mail/search/SearchTerm;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance v4, Ljavax/mail/search/OrTerm;

    .line 25
    .line 26
    aget-object v5, p0, v1

    .line 27
    .line 28
    invoke-direct {v4, v0, v5}, Ljavax/mail/search/OrTerm;-><init>(Ljavax/mail/search/SearchTerm;Ljavax/mail/search/SearchTerm;)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 32
    .line 33
    move-object v0, v4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    :goto_1
    new-instance v0, Lj9/b;

    .line 36
    .line 37
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 38
    .line 39
    .line 40
    array-length v1, p0

    .line 41
    if-le v1, v3, :cond_2

    .line 42
    .line 43
    const-string v1, "OR"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    aget-object v1, p0, v2

    .line 49
    .line 50
    instance-of v2, v1, Ljavax/mail/search/AndTerm;

    .line 51
    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    instance-of v2, v1, Ljavax/mail/search/FlagTerm;

    .line 55
    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_3
    invoke-static {v1, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v0, v1}, Lj9/b;->a(Lj9/b;)V

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_4
    :goto_2
    invoke-static {v1, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Lj9/b;->h(Lj9/b;)V

    .line 72
    .line 73
    .line 74
    :goto_3
    array-length v1, p0

    .line 75
    if-le v1, v3, :cond_7

    .line 76
    .line 77
    aget-object p0, p0, v3

    .line 78
    .line 79
    instance-of v1, p0, Ljavax/mail/search/AndTerm;

    .line 80
    .line 81
    if-nez v1, :cond_6

    .line 82
    .line 83
    instance-of v1, p0, Ljavax/mail/search/FlagTerm;

    .line 84
    .line 85
    if-eqz v1, :cond_5

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_5
    invoke-static {p0, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-virtual {v0, p0}, Lj9/b;->a(Lj9/b;)V

    .line 93
    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_6
    :goto_4
    invoke-static {p0, p1}, Ll9/u;->e(Ljavax/mail/search/SearchTerm;Ljava/lang/String;)Lj9/b;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {v0, p0}, Lj9/b;->h(Lj9/b;)V

    .line 101
    .line 102
    .line 103
    :cond_7
    :goto_5
    return-object v0
.end method

.method public static l(Ljavax/mail/search/DateTerm;)Lj9/b;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljavax/mail/search/DateTerm;->getDate()Ljava/util/Date;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v1}, Ll9/u;->q(Ljava/util/Date;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0}, Ljavax/mail/search/DateTerm;->getComparison()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const-string v2, " ON "

    .line 19
    .line 20
    packed-switch p0, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    new-instance p0, Ljavax/mail/search/SearchException;

    .line 24
    .line 25
    const-string v0, "Cannot handle Date Comparison"

    .line 26
    .line 27
    invoke-direct {p0, v0}, Ljavax/mail/search/SearchException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :pswitch_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v3, "OR SINCE "

    .line 34
    .line 35
    invoke-direct {p0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v2, "SINCE "

    .line 58
    .line 59
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v2, "NOT ON "

    .line 76
    .line 77
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :pswitch_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string v2, "ON "

    .line 94
    .line 95
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :pswitch_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v2, "BEFORE "

    .line 112
    .line 113
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :pswitch_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v3, "OR BEFORE "

    .line 130
    .line 131
    invoke-direct {p0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :goto_0
    return-object v0

    .line 151
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static m(Ljavax/mail/Message$RecipientType;Ljava/lang/String;Ljava/lang/String;)Lj9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljavax/mail/Message$RecipientType;->TO:Ljavax/mail/Message$RecipientType;

    .line 7
    .line 8
    if-ne p0, v1, :cond_0

    .line 9
    .line 10
    const-string p0, "TO"

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Ljavax/mail/Message$RecipientType;->CC:Ljavax/mail/Message$RecipientType;

    .line 17
    .line 18
    if-ne p0, v1, :cond_1

    .line 19
    .line 20
    const-string p0, "CC"

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    sget-object v1, Ljavax/mail/Message$RecipientType;->BCC:Ljavax/mail/Message$RecipientType;

    .line 27
    .line 28
    if-ne p0, v1, :cond_2

    .line 29
    .line 30
    const-string p0, "BCC"

    .line 31
    .line 32
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-virtual {v0, p1, p2}, Lj9/b;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_2
    new-instance p0, Ljavax/mail/search/SearchException;

    .line 40
    .line 41
    const-string p1, "Illegal Recipient type"

    .line 42
    .line 43
    invoke-direct {p0, p1}, Ljavax/mail/search/SearchException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0
.end method

.method public static n(Ljavax/mail/search/DateTerm;)Lj9/b;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljavax/mail/search/DateTerm;->getDate()Ljava/util/Date;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-static {v1}, Ll9/u;->q(Ljava/util/Date;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0}, Ljavax/mail/search/DateTerm;->getComparison()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    const-string v2, " SENTON "

    .line 19
    .line 20
    packed-switch p0, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    new-instance p0, Ljavax/mail/search/SearchException;

    .line 24
    .line 25
    const-string v0, "Cannot handle Date Comparison"

    .line 26
    .line 27
    invoke-direct {p0, v0}, Ljavax/mail/search/SearchException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :pswitch_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    const-string v3, "OR SENTSINCE "

    .line 34
    .line 35
    invoke-direct {p0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    const-string v2, "SENTSINCE "

    .line 58
    .line 59
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :pswitch_2
    new-instance p0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v2, "NOT SENTON "

    .line 76
    .line 77
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :pswitch_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string v2, "SENTON "

    .line 94
    .line 95
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :pswitch_4
    new-instance p0, Ljava/lang/StringBuilder;

    .line 110
    .line 111
    const-string v2, "SENTBEFORE "

    .line 112
    .line 113
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :pswitch_5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v3, "OR SENTBEFORE "

    .line 130
    .line 131
    invoke-direct {p0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-virtual {v0, p0}, Lj9/b;->i(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :goto_0
    return-object v0

    .line 151
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static o(Ljavax/mail/search/SizeTerm;)Lj9/b;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljavax/mail/search/IntegerComparisonTerm;->getComparison()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x2

    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    const/4 v2, 0x5

    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    const-string v1, "LARGER"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljavax/mail/search/SearchException;

    .line 23
    .line 24
    const-string v0, "Cannot handle Comparison"

    .line 25
    .line 26
    invoke-direct {p0, v0}, Ljavax/mail/search/SearchException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    const-string v1, "SMALLER"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-virtual {p0}, Ljavax/mail/search/IntegerComparisonTerm;->getNumber()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-virtual {v0, p0}, Lj9/b;->m(I)V

    .line 40
    .line 41
    .line 42
    return-object v0
.end method

.method public static p(Ljavax/mail/search/SubjectTerm;Ljava/lang/String;)Lj9/b;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/search/SearchException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lj9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lj9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SUBJECT"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lj9/b;->i(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljavax/mail/search/StringTerm;->getPattern()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {v0, p0, p1}, Lj9/b;->p(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public static q(Ljava/util/Date;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ll9/u;->b:Ljava/util/Calendar;

    .line 7
    .line 8
    invoke-virtual {v1, p0}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Ll9/u;->b:Ljava/util/Calendar;

    .line 12
    .line 13
    const/4 v1, 0x5

    .line 14
    invoke-virtual {p0, v1}, Ljava/util/Calendar;->get(I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 19
    .line 20
    .line 21
    const-string p0, "-"

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 24
    .line 25
    .line 26
    sget-object p0, Ll9/u;->a:[Ljava/lang/String;

    .line 27
    .line 28
    sget-object v1, Ll9/u;->b:Ljava/util/Calendar;

    .line 29
    .line 30
    const/4 v2, 0x2

    .line 31
    invoke-virtual {v1, v2}, Ljava/util/Calendar;->get(I)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    aget-object p0, p0, v1

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 38
    .line 39
    .line 40
    const/16 p0, 0x2d

    .line 41
    .line 42
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 43
    .line 44
    .line 45
    sget-object p0, Ll9/u;->b:Ljava/util/Calendar;

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    invoke-virtual {p0, v1}, Ljava/util/Calendar;->get(I)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(I)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method
