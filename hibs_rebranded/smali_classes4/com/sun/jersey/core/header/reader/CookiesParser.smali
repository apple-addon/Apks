.class Lcom/sun/jersey/core/header/reader/CookiesParser;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;,
        Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static parseCookie(Ljava/lang/String;)Ljavax/ws/rs/core/Cookie;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/header/reader/CookiesParser;->parseCookies(Ljava/lang/String;)Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Ljava/util/Map$Entry;

    .line 18
    .line 19
    invoke-interface {p0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljavax/ws/rs/core/Cookie;

    .line 24
    .line 25
    return-object p0
.end method

.method public static parseCookies(Ljava/lang/String;)Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljavax/ws/rs/core/Cookie;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "[;,]"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    array-length v1, p0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    :goto_0
    if-ge v4, v1, :cond_8

    .line 18
    .line 19
    aget-object v6, p0, v4

    .line 20
    .line 21
    const-string v7, "="

    .line 22
    .line 23
    const/4 v8, 0x2

    .line 24
    invoke-virtual {v6, v7, v8}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    array-length v7, v6

    .line 29
    const-string v8, ""

    .line 30
    .line 31
    if-lez v7, :cond_0

    .line 32
    .line 33
    aget-object v7, v6, v2

    .line 34
    .line 35
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    move-object v7, v8

    .line 41
    :goto_1
    array-length v9, v6

    .line 42
    const/4 v10, 0x1

    .line 43
    if-le v9, v10, :cond_1

    .line 44
    .line 45
    aget-object v6, v6, v10

    .line 46
    .line 47
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    :cond_1
    const-string v6, "\""

    .line 52
    .line 53
    invoke-virtual {v8, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    if-eqz v9, :cond_2

    .line 58
    .line 59
    invoke-virtual {v8, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_2

    .line 64
    .line 65
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-le v6, v10, :cond_2

    .line 70
    .line 71
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    sub-int/2addr v6, v10

    .line 76
    invoke-virtual {v8, v10, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    :cond_2
    const-string v6, "$"

    .line 81
    .line 82
    invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v6

    .line 86
    if-nez v6, :cond_4

    .line 87
    .line 88
    if-eqz v3, :cond_3

    .line 89
    .line 90
    iget-object v6, v3, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->name:Ljava/lang/String;

    .line 91
    .line 92
    invoke-virtual {v3}, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->getImmutableCookie()Ljavax/ws/rs/core/Cookie;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-interface {v0, v6, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    :cond_3
    new-instance v3, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;

    .line 100
    .line 101
    invoke-direct {v3, v7, v8}, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iput v5, v3, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->version:I

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    const-string v6, "$Version"

    .line 108
    .line 109
    invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    if-eqz v6, :cond_5

    .line 114
    .line 115
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    goto :goto_2

    .line 120
    :cond_5
    const-string v6, "$Path"

    .line 121
    .line 122
    invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_6

    .line 127
    .line 128
    if-eqz v3, :cond_6

    .line 129
    .line 130
    iput-object v8, v3, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->path:Ljava/lang/String;

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_6
    const-string v6, "$Domain"

    .line 134
    .line 135
    invoke-virtual {v7, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    if-eqz v6, :cond_7

    .line 140
    .line 141
    if-eqz v3, :cond_7

    .line 142
    .line 143
    iput-object v8, v3, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->domain:Ljava/lang/String;

    .line 144
    .line 145
    :cond_7
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 146
    .line 147
    goto/16 :goto_0

    .line 148
    .line 149
    :cond_8
    if-eqz v3, :cond_9

    .line 150
    .line 151
    iget-object p0, v3, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->name:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {v3}, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableCookie;->getImmutableCookie()Ljavax/ws/rs/core/Cookie;

    .line 154
    .line 155
    .line 156
    move-result-object v1

    .line 157
    invoke-interface {v0, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    :cond_9
    return-object v0
.end method

.method public static parseNewCookie(Ljava/lang/String;)Ljavax/ws/rs/core/NewCookie;
    .locals 9

    .line 1
    const-string v0, "[;,]"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    array-length v0, p0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v0, :cond_b

    .line 12
    .line 13
    aget-object v4, p0, v3

    .line 14
    .line 15
    const-string v5, "="

    .line 16
    .line 17
    const/4 v6, 0x2

    .line 18
    invoke-virtual {v4, v5, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    array-length v5, v4

    .line 23
    const-string v6, ""

    .line 24
    .line 25
    if-lez v5, :cond_0

    .line 26
    .line 27
    aget-object v5, v4, v2

    .line 28
    .line 29
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    move-object v5, v6

    .line 35
    :goto_1
    array-length v7, v4

    .line 36
    const/4 v8, 0x1

    .line 37
    if-le v7, v8, :cond_1

    .line 38
    .line 39
    aget-object v4, v4, v8

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    :cond_1
    const-string v4, "\""

    .line 46
    .line 47
    invoke-virtual {v6, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_2

    .line 52
    .line 53
    invoke-virtual {v6, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    if-eqz v4, :cond_2

    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-le v4, v8, :cond_2

    .line 64
    .line 65
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    sub-int/2addr v4, v8

    .line 70
    invoke-virtual {v6, v8, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    :cond_2
    if-nez v1, :cond_3

    .line 75
    .line 76
    new-instance v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;

    .line 77
    .line 78
    invoke-direct {v1, v5, v6}, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    const-string v4, "Comment"

    .line 83
    .line 84
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    iput-object v6, v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->comment:Ljava/lang/String;

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    const-string v4, "Domain"

    .line 94
    .line 95
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v7

    .line 99
    if-eqz v7, :cond_5

    .line 100
    .line 101
    iput-object v6, v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->domain:Ljava/lang/String;

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_5
    const-string v7, "Max-Age"

    .line 105
    .line 106
    invoke-virtual {v5, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-eqz v7, :cond_6

    .line 111
    .line 112
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    iput v4, v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->maxAge:I

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_6
    const-string v7, "Path"

    .line 120
    .line 121
    invoke-virtual {v5, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    if-eqz v7, :cond_7

    .line 126
    .line 127
    iput-object v6, v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->path:Ljava/lang/String;

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_7
    const-string v7, "Secure"

    .line 131
    .line 132
    invoke-virtual {v5, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    if-eqz v7, :cond_8

    .line 137
    .line 138
    iput-boolean v8, v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->secure:Z

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_8
    const-string v7, "Version"

    .line 142
    .line 143
    invoke-virtual {v5, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    if-eqz v7, :cond_9

    .line 148
    .line 149
    invoke-static {v6}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    iput v4, v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->version:I

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_9
    invoke-virtual {v5, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    if-eqz v4, :cond_a

    .line 161
    .line 162
    iput-object v6, v1, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->domain:Ljava/lang/String;

    .line 163
    .line 164
    :cond_a
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 165
    .line 166
    goto/16 :goto_0

    .line 167
    .line 168
    :cond_b
    invoke-virtual {v1}, Lcom/sun/jersey/core/header/reader/CookiesParser$MutableNewCookie;->getImmutableNewCookie()Ljavax/ws/rs/core/NewCookie;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    return-object p0
.end method
