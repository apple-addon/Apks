.class public Lk9/g;
.super Ljavax/mail/internet/MimeMessage;
.source "SourceFile"


# static fields
.field public static n:Ljava/lang/String; = "ENVELOPE INTERNALDATE RFC822.SIZE"


# instance fields
.field public a:Ll9/d;

.field public b:Ll9/e;

.field public c:Ljava/util/Date;

.field public d:I

.field public e:Z

.field public f:I

.field public g:J

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Z

.field public m:Ljava/util/Hashtable;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ljavax/mail/Session;)V
    .locals 2

    .line 7
    invoke-direct {p0, p1}, Ljavax/mail/internet/MimeMessage;-><init>(Ljavax/mail/Session;)V

    const/4 p1, -0x1

    .line 8
    iput p1, p0, Lk9/g;->d:I

    const-wide/16 v0, -0x1

    .line 9
    iput-wide v0, p0, Lk9/g;->g:J

    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lk9/g;->l:Z

    return-void
.end method

.method public constructor <init>(Lk9/e;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljavax/mail/internet/MimeMessage;-><init>(Ljavax/mail/Folder;I)V

    const/4 p1, -0x1

    .line 2
    iput p1, p0, Lk9/g;->d:I

    const-wide/16 p1, -0x1

    .line 3
    iput-wide p1, p0, Lk9/g;->g:J

    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lk9/g;->l:Z

    .line 5
    iput p3, p0, Lk9/g;->f:I

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Ljavax/mail/internet/MimeMessage;->flags:Ljavax/mail/Flags;

    return-void
.end method

.method private declared-synchronized E()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/g;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 13
    :try_start_2
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ll9/i;->j0()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const-string v3, "HEADER"

    .line 31
    .line 32
    invoke-virtual {p0, v3}, Lk9/g;->K(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v1, v2, v3}, Ll9/i;->v0(ILjava/lang/String;)Ll9/c;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    invoke-virtual {v1}, Ll9/c;->b()Ljava/io/ByteArrayInputStream;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v1

    .line 48
    goto :goto_3

    .line 49
    :catch_0
    move-exception v1

    .line 50
    goto :goto_1

    .line 51
    :catch_1
    move-exception v1

    .line 52
    goto :goto_2

    .line 53
    :cond_1
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    const-string v3, "HEADER"

    .line 58
    .line 59
    invoke-virtual {v1, v2, v3}, Ll9/i;->U(ILjava/lang/String;)Ll9/r;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    invoke-virtual {v1}, Ll9/r;->b()Ljava/io/ByteArrayInputStream;

    .line 66
    .line 67
    .line 68
    move-result-object v1
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    const/4 v1, 0x0

    .line 71
    :goto_0
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    :try_start_4
    new-instance v0, Ljavax/mail/internet/InternetHeaders;

    .line 75
    .line 76
    invoke-direct {v0, v1}, Ljavax/mail/internet/InternetHeaders;-><init>(Ljava/io/InputStream;)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 80
    .line 81
    const/4 v0, 0x1

    .line 82
    iput-boolean v0, p0, Lk9/g;->l:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 83
    .line 84
    monitor-exit p0

    .line 85
    return-void

    .line 86
    :catchall_1
    move-exception v0

    .line 87
    goto :goto_4

    .line 88
    :cond_3
    :try_start_5
    new-instance v0, Ljavax/mail/MessagingException;

    .line 89
    .line 90
    const-string v1, "Cannot load header"

    .line 91
    .line 92
    invoke-direct {v0, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 96
    :goto_1
    :try_start_6
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 97
    .line 98
    .line 99
    new-instance v2, Ljavax/mail/MessagingException;

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 106
    .line 107
    .line 108
    throw v2

    .line 109
    :goto_2
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 110
    .line 111
    iget-object v3, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-direct {v2, v3, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw v2

    .line 121
    :goto_3
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 122
    :try_start_7
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 123
    :goto_4
    monitor-exit p0

    .line 124
    throw v0
.end method

.method public static synthetic g(Lk9/g;)Ll9/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk9/g;->b()Ll9/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lk9/g;)Ljavax/mail/Flags;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk9/g;->c()Ljavax/mail/Flags;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lk9/g;)Ll9/d;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk9/g;->a()Ll9/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lk9/g;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lk9/g;->m()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic k(Lk9/g;)I
    .locals 0

    .line 1
    iget p0, p0, Lk9/g;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic l(Lk9/g;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lk9/g;->z(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static o(Ll9/i;[Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Ll9/i;->j0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    const-string v1, "BODY.PEEK[HEADER.FIELDS ("

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/StringBuffer;

    .line 16
    .line 17
    const-string v1, "RFC822.HEADER.LINES ("

    .line 18
    .line 19
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    const/4 v1, 0x0

    .line 23
    :goto_1
    array-length v2, p1

    .line 24
    if-lt v1, v2, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Ll9/i;->j0()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    const-string p0, ")]"

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :cond_1
    const-string p0, ")"

    .line 39
    .line 40
    invoke-virtual {v0, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 41
    .line 42
    .line 43
    :goto_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_2
    if-lez v1, :cond_3

    .line 49
    .line 50
    const-string v2, " "

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 53
    .line 54
    .line 55
    :cond_3
    aget-object v2, p1, v1

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 58
    .line 59
    .line 60
    add-int/lit8 v1, v1, 0x1

    .line 61
    .line 62
    goto :goto_1
.end method

.method public static p(Lk9/e;[Ljavax/mail/Message;Ljavax/mail/FetchProfile;)V
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p2

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuffer;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuffer;-><init>()V

    .line 8
    .line 9
    .line 10
    sget-object v3, Ljavax/mail/FetchProfile$Item;->ENVELOPE:Ljavax/mail/FetchProfile$Item;

    .line 11
    .line 12
    invoke-virtual {v0, v3}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    sget-object v3, Lk9/g;->n:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 21
    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v3, 0x1

    .line 26
    :goto_0
    sget-object v6, Ljavax/mail/FetchProfile$Item;->FLAGS:Ljavax/mail/FetchProfile$Item;

    .line 27
    .line 28
    invoke-virtual {v0, v6}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-eqz v6, :cond_2

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    const-string v3, "FLAGS"

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const-string v3, " FLAGS"

    .line 40
    .line 41
    :goto_1
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    :cond_2
    sget-object v6, Ljavax/mail/FetchProfile$Item;->CONTENT_INFO:Ljavax/mail/FetchProfile$Item;

    .line 46
    .line 47
    invoke-virtual {v0, v6}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    const-string v3, "BODYSTRUCTURE"

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    const-string v3, " BODYSTRUCTURE"

    .line 59
    .line 60
    :goto_2
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 61
    .line 62
    .line 63
    const/4 v3, 0x0

    .line 64
    :cond_4
    sget-object v6, Ljavax/mail/UIDFolder$FetchProfileItem;->UID:Ljavax/mail/UIDFolder$FetchProfileItem;

    .line 65
    .line 66
    invoke-virtual {v0, v6}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eqz v6, :cond_6

    .line 71
    .line 72
    if-eqz v3, :cond_5

    .line 73
    .line 74
    const-string v3, "UID"

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_5
    const-string v3, " UID"

    .line 78
    .line 79
    :goto_3
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 80
    .line 81
    .line 82
    const/4 v3, 0x0

    .line 83
    :cond_6
    sget-object v6, Lk9/e$t;->a:Lk9/e$t;

    .line 84
    .line 85
    invoke-virtual {v0, v6}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_a

    .line 90
    .line 91
    iget-object v6, v1, Lk9/e;->j:Ll9/i;

    .line 92
    .line 93
    invoke-virtual {v6}, Ll9/i;->j0()Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_8

    .line 98
    .line 99
    if-eqz v3, :cond_7

    .line 100
    .line 101
    const-string v3, "BODY.PEEK[HEADER]"

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_7
    const-string v3, " BODY.PEEK[HEADER]"

    .line 105
    .line 106
    :goto_4
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 107
    .line 108
    .line 109
    goto :goto_6

    .line 110
    :cond_8
    if-eqz v3, :cond_9

    .line 111
    .line 112
    const-string v3, "RFC822.HEADER"

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_9
    const-string v3, " RFC822.HEADER"

    .line 116
    .line 117
    :goto_5
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 118
    .line 119
    .line 120
    :goto_6
    const/4 v3, 0x0

    .line 121
    const/4 v6, 0x1

    .line 122
    goto :goto_7

    .line 123
    :cond_a
    const/4 v6, 0x0

    .line 124
    :goto_7
    sget-object v7, Lk9/e$t;->b:Lk9/e$t;

    .line 125
    .line 126
    invoke-virtual {v0, v7}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 127
    .line 128
    .line 129
    move-result v7

    .line 130
    if-eqz v7, :cond_c

    .line 131
    .line 132
    if-eqz v3, :cond_b

    .line 133
    .line 134
    const-string v3, "RFC822.SIZE"

    .line 135
    .line 136
    goto :goto_8

    .line 137
    :cond_b
    const-string v3, " RFC822.SIZE"

    .line 138
    .line 139
    :goto_8
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 140
    .line 141
    .line 142
    const/4 v3, 0x0

    .line 143
    :cond_c
    const/4 v7, 0x0

    .line 144
    if-nez v6, :cond_e

    .line 145
    .line 146
    invoke-virtual/range {p2 .. p2}, Ljavax/mail/FetchProfile;->getHeaderNames()[Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    array-length v9, v8

    .line 151
    if-lez v9, :cond_f

    .line 152
    .line 153
    if-nez v3, :cond_d

    .line 154
    .line 155
    const-string v3, " "

    .line 156
    .line 157
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 158
    .line 159
    .line 160
    :cond_d
    iget-object v3, v1, Lk9/e;->j:Ll9/i;

    .line 161
    .line 162
    invoke-static {v3, v8}, Lk9/g;->o(Ll9/i;[Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    invoke-virtual {v2, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 167
    .line 168
    .line 169
    goto :goto_9

    .line 170
    :cond_e
    move-object v8, v7

    .line 171
    :cond_f
    :goto_9
    new-instance v3, Lk9/g$a;

    .line 172
    .line 173
    invoke-direct {v3, v0}, Lk9/g$a;-><init>(Ljavax/mail/FetchProfile;)V

    .line 174
    .line 175
    .line 176
    iget-object v9, v1, Lk9/e;->l:Ljava/lang/Object;

    .line 177
    .line 178
    monitor-enter v9

    .line 179
    move-object/from16 v10, p1

    .line 180
    .line 181
    :try_start_0
    invoke-static {v10, v3}, Lk9/o;->a([Ljavax/mail/Message;Lk9/o$a;)[Ll9/p;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    if-nez v3, :cond_10

    .line 186
    .line 187
    monitor-exit v9

    .line 188
    return-void

    .line 189
    :catchall_0
    move-exception v0

    .line 190
    goto/16 :goto_19

    .line 191
    .line 192
    :cond_10
    new-instance v10, Ljava/util/Vector;

    .line 193
    .line 194
    invoke-direct {v10}, Ljava/util/Vector;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 195
    .line 196
    .line 197
    :try_start_1
    iget-object v11, v1, Lk9/e;->j:Ll9/i;

    .line 198
    .line 199
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v11, v3, v2}, Ll9/i;->M([Ll9/p;Ljava/lang/String;)[Lj9/m;

    .line 204
    .line 205
    .line 206
    move-result-object v7
    :try_end_1
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lj9/f; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 207
    goto :goto_b

    .line 208
    :catch_0
    move-exception v0

    .line 209
    goto :goto_a

    .line 210
    :catch_1
    nop

    .line 211
    goto :goto_b

    .line 212
    :catch_2
    move-exception v0

    .line 213
    goto/16 :goto_18

    .line 214
    .line 215
    :goto_a
    :try_start_2
    new-instance v1, Ljavax/mail/MessagingException;

    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-direct {v1, v2, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 222
    .line 223
    .line 224
    throw v1

    .line 225
    :goto_b
    if-nez v7, :cond_11

    .line 226
    .line 227
    monitor-exit v9

    .line 228
    return-void

    .line 229
    :cond_11
    const/4 v2, 0x0

    .line 230
    :goto_c
    array-length v3, v7

    .line 231
    if-lt v2, v3, :cond_13

    .line 232
    .line 233
    invoke-virtual {v10}, Ljava/util/Vector;->size()I

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_12

    .line 238
    .line 239
    new-array v0, v0, [Lj9/m;

    .line 240
    .line 241
    invoke-virtual {v10, v0}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, v0}, Lk9/e;->F([Lj9/m;)V

    .line 245
    .line 246
    .line 247
    :cond_12
    monitor-exit v9

    .line 248
    return-void

    .line 249
    :cond_13
    aget-object v3, v7, v2

    .line 250
    .line 251
    if-nez v3, :cond_14

    .line 252
    .line 253
    goto :goto_e

    .line 254
    :cond_14
    instance-of v11, v3, Ll9/g;

    .line 255
    .line 256
    if-nez v11, :cond_15

    .line 257
    .line 258
    invoke-virtual {v10, v3}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    goto :goto_e

    .line 262
    :cond_15
    check-cast v3, Ll9/g;

    .line 263
    .line 264
    invoke-virtual {v3}, Ll9/j;->F()I

    .line 265
    .line 266
    .line 267
    move-result v11

    .line 268
    invoke-virtual {v1, v11}, Lk9/e;->z(I)Lk9/g;

    .line 269
    .line 270
    .line 271
    move-result-object v11

    .line 272
    invoke-virtual {v3}, Ll9/g;->M()I

    .line 273
    .line 274
    .line 275
    move-result v12

    .line 276
    const/4 v13, 0x0

    .line 277
    const/4 v14, 0x0

    .line 278
    :goto_d
    if-lt v13, v12, :cond_17

    .line 279
    .line 280
    if-eqz v14, :cond_16

    .line 281
    .line 282
    invoke-virtual {v10, v3}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 283
    .line 284
    .line 285
    :cond_16
    :goto_e
    add-int/lit8 v2, v2, 0x1

    .line 286
    .line 287
    goto :goto_c

    .line 288
    :cond_17
    invoke-virtual {v3, v13}, Ll9/g;->J(I)Ll9/m;

    .line 289
    .line 290
    .line 291
    move-result-object v15

    .line 292
    instance-of v5, v15, Ljavax/mail/Flags;

    .line 293
    .line 294
    if-eqz v5, :cond_1b

    .line 295
    .line 296
    sget-object v5, Ljavax/mail/FetchProfile$Item;->FLAGS:Ljavax/mail/FetchProfile$Item;

    .line 297
    .line 298
    invoke-virtual {v0, v5}, Ljavax/mail/FetchProfile;->contains(Ljavax/mail/FetchProfile$Item;)Z

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    if-eqz v5, :cond_1a

    .line 303
    .line 304
    if-nez v11, :cond_18

    .line 305
    .line 306
    goto :goto_11

    .line 307
    :cond_18
    check-cast v15, Ljavax/mail/Flags;

    .line 308
    .line 309
    iput-object v15, v11, Ljavax/mail/internet/MimeMessage;->flags:Ljavax/mail/Flags;

    .line 310
    .line 311
    :goto_f
    move/from16 p1, v2

    .line 312
    .line 313
    move-object/from16 v16, v3

    .line 314
    .line 315
    :cond_19
    :goto_10
    const/4 v2, 0x1

    .line 316
    goto/16 :goto_17

    .line 317
    .line 318
    :cond_1a
    :goto_11
    move/from16 p1, v2

    .line 319
    .line 320
    move-object/from16 v16, v3

    .line 321
    .line 322
    const/4 v2, 0x1

    .line 323
    const/4 v14, 0x1

    .line 324
    goto/16 :goto_17

    .line 325
    .line 326
    :cond_1b
    instance-of v5, v15, Ll9/e;

    .line 327
    .line 328
    if-eqz v5, :cond_1c

    .line 329
    .line 330
    check-cast v15, Ll9/e;

    .line 331
    .line 332
    iput-object v15, v11, Lk9/g;->b:Ll9/e;

    .line 333
    .line 334
    goto :goto_f

    .line 335
    :cond_1c
    instance-of v5, v15, Ll9/l;

    .line 336
    .line 337
    if-eqz v5, :cond_1d

    .line 338
    .line 339
    check-cast v15, Ll9/l;

    .line 340
    .line 341
    invoke-virtual {v15}, Ll9/l;->b()Ljava/util/Date;

    .line 342
    .line 343
    .line 344
    move-result-object v5

    .line 345
    iput-object v5, v11, Lk9/g;->c:Ljava/util/Date;

    .line 346
    .line 347
    goto :goto_f

    .line 348
    :cond_1d
    instance-of v5, v15, Ll9/s;

    .line 349
    .line 350
    if-eqz v5, :cond_1e

    .line 351
    .line 352
    check-cast v15, Ll9/s;

    .line 353
    .line 354
    iget v5, v15, Ll9/s;->b:I

    .line 355
    .line 356
    iput v5, v11, Lk9/g;->d:I

    .line 357
    .line 358
    goto :goto_f

    .line 359
    :cond_1e
    instance-of v5, v15, Ll9/d;

    .line 360
    .line 361
    if-eqz v5, :cond_1f

    .line 362
    .line 363
    check-cast v15, Ll9/d;

    .line 364
    .line 365
    iput-object v15, v11, Lk9/g;->a:Ll9/d;

    .line 366
    .line 367
    goto :goto_f

    .line 368
    :cond_1f
    instance-of v5, v15, Ll9/w;

    .line 369
    .line 370
    if-eqz v5, :cond_21

    .line 371
    .line 372
    check-cast v15, Ll9/w;

    .line 373
    .line 374
    iget-wide v4, v15, Ll9/w;->b:J

    .line 375
    .line 376
    iput-wide v4, v11, Lk9/g;->g:J

    .line 377
    .line 378
    iget-object v4, v1, Lk9/e;->m:Ljava/util/Hashtable;

    .line 379
    .line 380
    if-nez v4, :cond_20

    .line 381
    .line 382
    new-instance v4, Ljava/util/Hashtable;

    .line 383
    .line 384
    invoke-direct {v4}, Ljava/util/Hashtable;-><init>()V

    .line 385
    .line 386
    .line 387
    iput-object v4, v1, Lk9/e;->m:Ljava/util/Hashtable;

    .line 388
    .line 389
    :cond_20
    iget-object v4, v1, Lk9/e;->m:Ljava/util/Hashtable;

    .line 390
    .line 391
    new-instance v5, Ljava/lang/Long;

    .line 392
    .line 393
    move/from16 p1, v2

    .line 394
    .line 395
    move-object/from16 v16, v3

    .line 396
    .line 397
    iget-wide v2, v15, Ll9/w;->b:J

    .line 398
    .line 399
    invoke-direct {v5, v2, v3}, Ljava/lang/Long;-><init>(J)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v4, v5, v11}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    goto :goto_10

    .line 406
    :cond_21
    move/from16 p1, v2

    .line 407
    .line 408
    move-object/from16 v16, v3

    .line 409
    .line 410
    instance-of v2, v15, Ll9/r;

    .line 411
    .line 412
    if-nez v2, :cond_22

    .line 413
    .line 414
    instance-of v2, v15, Ll9/c;

    .line 415
    .line 416
    if-eqz v2, :cond_19

    .line 417
    .line 418
    :cond_22
    instance-of v2, v15, Ll9/r;

    .line 419
    .line 420
    if-eqz v2, :cond_23

    .line 421
    .line 422
    check-cast v15, Ll9/r;

    .line 423
    .line 424
    invoke-virtual {v15}, Ll9/r;->b()Ljava/io/ByteArrayInputStream;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    goto :goto_12

    .line 429
    :cond_23
    check-cast v15, Ll9/c;

    .line 430
    .line 431
    invoke-virtual {v15}, Ll9/c;->b()Ljava/io/ByteArrayInputStream;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    :goto_12
    new-instance v3, Ljavax/mail/internet/InternetHeaders;

    .line 436
    .line 437
    invoke-direct {v3}, Ljavax/mail/internet/InternetHeaders;-><init>()V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v3, v2}, Ljavax/mail/internet/InternetHeaders;->load(Ljava/io/InputStream;)V

    .line 441
    .line 442
    .line 443
    iget-object v2, v11, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 444
    .line 445
    if-eqz v2, :cond_27

    .line 446
    .line 447
    if-eqz v6, :cond_24

    .line 448
    .line 449
    goto :goto_14

    .line 450
    :cond_24
    invoke-virtual {v3}, Ljavax/mail/internet/InternetHeaders;->getAllHeaders()Ljava/util/Enumeration;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    :cond_25
    :goto_13
    invoke-interface {v2}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 455
    .line 456
    .line 457
    move-result v3

    .line 458
    if-nez v3, :cond_26

    .line 459
    .line 460
    goto :goto_15

    .line 461
    :cond_26
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 462
    .line 463
    .line 464
    move-result-object v3

    .line 465
    check-cast v3, Ljavax/mail/Header;

    .line 466
    .line 467
    invoke-virtual {v3}, Ljavax/mail/Header;->getName()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v4

    .line 471
    invoke-virtual {v11, v4}, Lk9/g;->z(Ljava/lang/String;)Z

    .line 472
    .line 473
    .line 474
    move-result v4

    .line 475
    if-nez v4, :cond_25

    .line 476
    .line 477
    iget-object v4, v11, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 478
    .line 479
    invoke-virtual {v3}, Ljavax/mail/Header;->getName()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v5

    .line 483
    invoke-virtual {v3}, Ljavax/mail/Header;->getValue()Ljava/lang/String;

    .line 484
    .line 485
    .line 486
    move-result-object v3

    .line 487
    invoke-virtual {v4, v5, v3}, Ljavax/mail/internet/InternetHeaders;->addHeader(Ljava/lang/String;Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    goto :goto_13

    .line 491
    :cond_27
    :goto_14
    iput-object v3, v11, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 492
    .line 493
    :goto_15
    if-eqz v6, :cond_28

    .line 494
    .line 495
    const/4 v2, 0x1

    .line 496
    invoke-virtual {v11, v2}, Lk9/g;->G(Z)V

    .line 497
    .line 498
    .line 499
    goto :goto_17

    .line 500
    :cond_28
    const/4 v2, 0x1

    .line 501
    const/4 v3, 0x0

    .line 502
    :goto_16
    array-length v4, v8

    .line 503
    if-lt v3, v4, :cond_29

    .line 504
    .line 505
    :goto_17
    add-int/lit8 v13, v13, 0x1

    .line 506
    .line 507
    move/from16 v2, p1

    .line 508
    .line 509
    move-object/from16 v3, v16

    .line 510
    .line 511
    goto/16 :goto_d

    .line 512
    .line 513
    :cond_29
    aget-object v4, v8, v3

    .line 514
    .line 515
    invoke-virtual {v11, v4}, Lk9/g;->F(Ljava/lang/String;)V

    .line 516
    .line 517
    .line 518
    add-int/lit8 v3, v3, 0x1

    .line 519
    .line 520
    goto :goto_16

    .line 521
    :goto_18
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 522
    .line 523
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    invoke-direct {v2, v1, v0}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    throw v2

    .line 531
    :goto_19
    monitor-exit v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 532
    throw v0
.end method


# virtual methods
.method public A()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/FolderClosedException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 2
    .line 3
    check-cast v0, Lk9/e;

    .line 4
    .line 5
    iget-object v0, v0, Lk9/e;->j:Ll9/i;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ll9/i;->j0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 15
    .line 16
    iget-object v1, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public final declared-synchronized B()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/g;->a:Ll9/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 13
    :try_start_2
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v1, v2}, Ll9/i;->S(I)Ll9/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Lk9/g;->a:Ll9/d;
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 33
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :catchall_0
    move-exception v1

    .line 36
    goto :goto_2

    .line 37
    :cond_1
    :try_start_4
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 38
    .line 39
    .line 40
    new-instance v1, Ljavax/mail/MessagingException;

    .line 41
    .line 42
    const-string v2, "Unable to load BODYSTRUCTURE"

    .line 43
    .line 44
    invoke-direct {v1, v2}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v1

    .line 48
    :catch_0
    move-exception v1

    .line 49
    goto :goto_0

    .line 50
    :catch_1
    move-exception v1

    .line 51
    goto :goto_1

    .line 52
    :goto_0
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 53
    .line 54
    .line 55
    new-instance v2, Ljavax/mail/MessagingException;

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 62
    .line 63
    .line 64
    throw v2

    .line 65
    :goto_1
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 66
    .line 67
    iget-object v3, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-direct {v2, v3, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v2

    .line 77
    :goto_2
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 78
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 79
    :catchall_1
    move-exception v0

    .line 80
    monitor-exit p0

    .line 81
    throw v0
.end method

.method public final declared-synchronized C()V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/g;->b:Ll9/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    :try_start_2
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    sget-object v3, Lk9/g;->n:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v1, v2, v3}, Ll9/i;->K(ILjava/lang/String;)[Lj9/m;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    :goto_0
    array-length v6, v3

    .line 33
    if-lt v5, v6, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Lj9/k;->j([Lj9/m;)V

    .line 36
    .line 37
    .line 38
    array-length v2, v3

    .line 39
    add-int/lit8 v2, v2, -0x1

    .line 40
    .line 41
    aget-object v2, v3, v2

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Lj9/k;->h(Lj9/m;)V
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 44
    .line 45
    .line 46
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 47
    :try_start_4
    iget-object v0, p0, Lk9/g;->b:Ll9/e;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 48
    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return-void

    .line 53
    :cond_1
    :try_start_5
    new-instance v0, Ljavax/mail/MessagingException;

    .line 54
    .line 55
    const-string v1, "Failed to load IMAP envelope"

    .line 56
    .line 57
    invoke-direct {v0, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 61
    :catchall_0
    move-exception v0

    .line 62
    goto/16 :goto_7

    .line 63
    .line 64
    :catchall_1
    move-exception v1

    .line 65
    goto :goto_6

    .line 66
    :catch_0
    move-exception v1

    .line 67
    goto :goto_4

    .line 68
    :catch_1
    move-exception v1

    .line 69
    goto :goto_5

    .line 70
    :cond_2
    :try_start_6
    aget-object v6, v3, v5

    .line 71
    .line 72
    if-eqz v6, :cond_8

    .line 73
    .line 74
    instance-of v7, v6, Ll9/g;

    .line 75
    .line 76
    if-eqz v7, :cond_8

    .line 77
    .line 78
    check-cast v6, Ll9/g;

    .line 79
    .line 80
    invoke-virtual {v6}, Ll9/j;->F()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eq v6, v2, :cond_3

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_3
    aget-object v6, v3, v5

    .line 88
    .line 89
    check-cast v6, Ll9/g;

    .line 90
    .line 91
    invoke-virtual {v6}, Ll9/g;->M()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    const/4 v8, 0x0

    .line 96
    :goto_1
    if-lt v8, v7, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    invoke-virtual {v6, v8}, Ll9/g;->J(I)Ll9/m;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    instance-of v10, v9, Ll9/e;

    .line 104
    .line 105
    if-eqz v10, :cond_5

    .line 106
    .line 107
    check-cast v9, Ll9/e;

    .line 108
    .line 109
    iput-object v9, p0, Lk9/g;->b:Ll9/e;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_5
    instance-of v10, v9, Ll9/l;

    .line 113
    .line 114
    if-eqz v10, :cond_6

    .line 115
    .line 116
    check-cast v9, Ll9/l;

    .line 117
    .line 118
    invoke-virtual {v9}, Ll9/l;->b()Ljava/util/Date;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    iput-object v9, p0, Lk9/g;->c:Ljava/util/Date;

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_6
    instance-of v10, v9, Ll9/s;

    .line 126
    .line 127
    if-eqz v10, :cond_7

    .line 128
    .line 129
    check-cast v9, Ll9/s;

    .line 130
    .line 131
    iget v9, v9, Ll9/s;->b:I

    .line 132
    .line 133
    iput v9, p0, Lk9/g;->d:I
    :try_end_6
    .catch Lj9/g; {:try_start_6 .. :try_end_6} :catch_1
    .catch Lj9/l; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 134
    .line 135
    :cond_7
    :goto_2
    add-int/lit8 v8, v8, 0x1

    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_8
    :goto_3
    add-int/lit8 v5, v5, 0x1

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :goto_4
    :try_start_7
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 142
    .line 143
    .line 144
    new-instance v2, Ljavax/mail/MessagingException;

    .line 145
    .line 146
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 151
    .line 152
    .line 153
    throw v2

    .line 154
    :goto_5
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 155
    .line 156
    iget-object v3, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-direct {v2, v3, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw v2

    .line 166
    :goto_6
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 167
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 168
    :goto_7
    monitor-exit p0

    .line 169
    throw v0
.end method

.method public final declared-synchronized D()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->flags:Ljavax/mail/Flags;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 13
    :try_start_2
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v1, v2}, Ll9/i;->T(I)Ljavax/mail/Flags;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iput-object v1, p0, Ljavax/mail/internet/MimeMessage;->flags:Ljavax/mail/Flags;
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 29
    .line 30
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 31
    monitor-exit p0

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v1

    .line 34
    goto :goto_2

    .line 35
    :catch_0
    move-exception v1

    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception v1

    .line 38
    goto :goto_1

    .line 39
    :goto_0
    :try_start_4
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 40
    .line 41
    .line 42
    new-instance v2, Ljavax/mail/MessagingException;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-direct {v2, v3, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 49
    .line 50
    .line 51
    throw v2

    .line 52
    :goto_1
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 53
    .line 54
    iget-object v3, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 55
    .line 56
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-direct {v2, v3, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw v2

    .line 64
    :goto_2
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 65
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 66
    :catchall_1
    move-exception v0

    .line 67
    monitor-exit p0

    .line 68
    throw v0
.end method

.method public final declared-synchronized F(Ljava/lang/String;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lk9/g;->m:Ljava/util/Hashtable;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Ljava/util/Hashtable;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, v1}, Ljava/util/Hashtable;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lk9/g;->m:Ljava/util/Hashtable;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    :goto_0
    iget-object v0, p0, Lk9/g;->m:Ljava/util/Hashtable;

    .line 18
    .line 19
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1, p1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :goto_1
    monitor-exit p0

    .line 31
    throw p1
.end method

.method public final declared-synchronized G(Z)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Lk9/g;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method

.method public declared-synchronized H(Z)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-boolean p1, p0, Lk9/g;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0

    .line 8
    throw p1
.end method

.method public I(I)V
    .locals 0

    .line 1
    iput p1, p0, Lk9/g;->f:I

    .line 2
    .line 3
    return-void
.end method

.method public J(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lk9/g;->g:J

    .line 2
    .line 3
    return-void
.end method

.method public final K(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lk9/g;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "."

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public final a()Ll9/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public addFrom([Ljavax/mail/Address;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public addHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public addHeaderLine(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public addRecipients(Ljavax/mail/Message$RecipientType;[Ljavax/mail/Address;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public final b()Ll9/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljavax/mail/Flags;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->flags:Ljavax/mail/Flags;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljavax/mail/Session;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Message;->session:Ljavax/mail/Session;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Ljavax/mail/Flags;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljavax/mail/internet/MimeMessage;->flags:Ljavax/mail/Flags;

    .line 2
    .line 3
    return-void
.end method

.method public final f([Ljavax/mail/internet/InternetAddress;)[Ljavax/mail/internet/InternetAddress;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, [Ljavax/mail/internet/InternetAddress;->clone()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, [Ljavax/mail/internet/InternetAddress;

    .line 10
    .line 11
    return-object p1
.end method

.method public getAllHeaderLines()Ljava/util/Enumeration;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lk9/g;->E()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Ljavax/mail/internet/MimeMessage;->getAllHeaderLines()Ljava/util/Enumeration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public getAllHeaders()Ljava/util/Enumeration;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lk9/g;->E()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0}, Ljavax/mail/internet/MimeMessage;->getAllHeaders()Ljava/util/Enumeration;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public getContentID()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/d;->h:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public getContentLanguage()[Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/d;->n:[Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [Ljava/lang/String;

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public getContentMD5()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/d;->j:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public getContentStream()Ljava/io/InputStream;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2}, Ll9/i;->j0()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lk9/g;->r()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v4, -0x1

    .line 28
    if-eq v3, v4, :cond_1

    .line 29
    .line 30
    new-instance v2, Lk9/f;

    .line 31
    .line 32
    const-string v3, "TEXT"

    .line 33
    .line 34
    invoke-virtual {p0, v3}, Lk9/g;->K(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget-object v5, p0, Lk9/g;->a:Ll9/d;

    .line 39
    .line 40
    if-eqz v5, :cond_0

    .line 41
    .line 42
    iget v4, v5, Ll9/d;->f:I

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catchall_0
    move-exception v0

    .line 46
    goto :goto_5

    .line 47
    :catch_0
    move-exception v0

    .line 48
    goto :goto_3

    .line 49
    :catch_1
    move-exception v0

    .line 50
    goto :goto_4

    .line 51
    :cond_0
    :goto_0
    invoke-direct {v2, p0, v3, v4, v0}, Lk9/f;-><init>(Lk9/g;Ljava/lang/String;IZ)V
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
    return-object v2

    .line 56
    :cond_1
    :try_start_2
    invoke-virtual {v2}, Ll9/i;->j0()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_3

    .line 61
    .line 62
    if-eqz v0, :cond_2

    .line 63
    .line 64
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const-string v3, "TEXT"

    .line 69
    .line 70
    invoke-virtual {p0, v3}, Lk9/g;->K(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-virtual {v2, v0, v3}, Ll9/i;->v0(ILjava/lang/String;)Ll9/c;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    const-string v3, "TEXT"

    .line 84
    .line 85
    invoke-virtual {p0, v3}, Lk9/g;->K(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v2, v0, v3}, Ll9/i;->N(ILjava/lang/String;)Ll9/c;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_1
    if-eqz v0, :cond_4

    .line 94
    .line 95
    invoke-virtual {v0}, Ll9/c;->b()Ljava/io/ByteArrayInputStream;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    goto :goto_2

    .line 100
    :cond_3
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    const-string v3, "TEXT"

    .line 105
    .line 106
    invoke-virtual {v2, v0, v3}, Ll9/i;->U(ILjava/lang/String;)Ll9/r;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_4

    .line 111
    .line 112
    invoke-virtual {v0}, Ll9/r;->b()Ljava/io/ByteArrayInputStream;

    .line 113
    .line 114
    .line 115
    move-result-object v0
    :try_end_2
    .catch Lj9/g; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lj9/l; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 116
    goto :goto_2

    .line 117
    :cond_4
    const/4 v0, 0x0

    .line 118
    :goto_2
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 119
    if-eqz v0, :cond_5

    .line 120
    .line 121
    return-object v0

    .line 122
    :cond_5
    new-instance v0, Ljavax/mail/MessagingException;

    .line 123
    .line 124
    const-string v1, "No content"

    .line 125
    .line 126
    invoke-direct {v0, v1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw v0

    .line 130
    :goto_3
    :try_start_4
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 131
    .line 132
    .line 133
    new-instance v2, Ljavax/mail/MessagingException;

    .line 134
    .line 135
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-direct {v2, v3, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 140
    .line 141
    .line 142
    throw v2

    .line 143
    :goto_4
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 144
    .line 145
    iget-object v3, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 146
    .line 147
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-direct {v2, v3, v0}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    throw v2

    .line 155
    :goto_5
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 156
    throw v0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lk9/g;->i:Ljava/lang/String;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljavax/mail/internet/ContentType;

    .line 12
    .line 13
    iget-object v1, p0, Lk9/g;->a:Ll9/d;

    .line 14
    .line 15
    iget-object v2, v1, Ll9/d;->b:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v3, v1, Ll9/d;->c:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v1, v1, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 20
    .line 21
    invoke-direct {v0, v2, v3, v1}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;Ljava/lang/String;Ljavax/mail/internet/ParameterList;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljavax/mail/internet/ContentType;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lk9/g;->i:Ljava/lang/String;

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lk9/g;->i:Ljava/lang/String;

    .line 31
    .line 32
    return-object v0
.end method

.method public declared-synchronized getDataHandler()Ljavax/activation/DataHandler;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->dh:Ljavax/activation/DataHandler;

    .line 6
    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lk9/g;->i:Ljava/lang/String;

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    new-instance v0, Ljavax/mail/internet/ContentType;

    .line 17
    .line 18
    iget-object v1, p0, Lk9/g;->a:Ll9/d;

    .line 19
    .line 20
    iget-object v2, v1, Ll9/d;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v3, v1, Ll9/d;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, v1, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 25
    .line 26
    invoke-direct {v0, v2, v3, v1}, Ljavax/mail/internet/ContentType;-><init>(Ljava/lang/String;Ljava/lang/String;Ljavax/mail/internet/ParameterList;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljavax/mail/internet/ContentType;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lk9/g;->i:Ljava/lang/String;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    goto :goto_3

    .line 38
    :cond_0
    :goto_0
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 39
    .line 40
    invoke-virtual {v0}, Ll9/d;->a()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    new-instance v0, Ljavax/activation/DataHandler;

    .line 47
    .line 48
    new-instance v1, Lk9/h;

    .line 49
    .line 50
    iget-object v2, p0, Lk9/g;->a:Ll9/d;

    .line 51
    .line 52
    iget-object v2, v2, Ll9/d;->o:[Ll9/d;

    .line 53
    .line 54
    iget-object v3, p0, Lk9/g;->h:Ljava/lang/String;

    .line 55
    .line 56
    invoke-direct {v1, p0, v2, v3, p0}, Lk9/h;-><init>(Ljavax/mail/internet/MimePart;[Ll9/d;Ljava/lang/String;Lk9/g;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {v0, v1}, Ljavax/activation/DataHandler;-><init>(Ljavax/activation/DataSource;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Ljavax/mail/internet/MimeMessage;->dh:Ljavax/activation/DataHandler;

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_1
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 66
    .line 67
    invoke-virtual {v0}, Ll9/d;->b()Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0}, Lk9/g;->A()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    new-instance v0, Ljavax/activation/DataHandler;

    .line 80
    .line 81
    new-instance v1, Lk9/i;

    .line 82
    .line 83
    iget-object v2, p0, Lk9/g;->a:Ll9/d;

    .line 84
    .line 85
    iget-object v3, v2, Ll9/d;->o:[Ll9/d;

    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    aget-object v3, v3, v4

    .line 89
    .line 90
    iget-object v2, v2, Ll9/d;->p:Ll9/e;

    .line 91
    .line 92
    iget-object v4, p0, Lk9/g;->h:Ljava/lang/String;

    .line 93
    .line 94
    if-nez v4, :cond_2

    .line 95
    .line 96
    const-string v4, "1"

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    new-instance v5, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string v4, ".1"

    .line 109
    .line 110
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    :goto_1
    invoke-direct {v1, p0, v3, v2, v4}, Lk9/i;-><init>(Lk9/g;Ll9/d;Ll9/e;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iget-object v2, p0, Lk9/g;->i:Ljava/lang/String;

    .line 121
    .line 122
    invoke-direct {v0, v1, v2}, Ljavax/activation/DataHandler;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    iput-object v0, p0, Ljavax/mail/internet/MimeMessage;->dh:Ljavax/activation/DataHandler;

    .line 126
    .line 127
    :cond_3
    :goto_2
    invoke-super {p0}, Ljavax/mail/internet/MimeMessage;->getDataHandler()Ljavax/activation/DataHandler;

    .line 128
    .line 129
    .line 130
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 131
    monitor-exit p0

    .line 132
    return-object v0

    .line 133
    :goto_3
    monitor-exit p0

    .line 134
    throw v0
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lk9/g;->k:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 13
    .line 14
    iget-object v0, v0, Ll9/d;->i:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    return-object v0

    .line 20
    :cond_1
    :try_start_0
    invoke-static {v0}, Ljavax/mail/internet/MimeUtility;->decodeText(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lk9/g;->k:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 28
    .line 29
    iget-object v0, v0, Ll9/d;->i:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lk9/g;->k:Ljava/lang/String;

    .line 32
    .line 33
    :goto_0
    iget-object v0, p0, Lk9/g;->k:Ljava/lang/String;

    .line 34
    .line 35
    return-object v0
.end method

.method public getDisposition()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/d;->g:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public getEncoding()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/d;->d:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/d;->m:Ljavax/mail/internet/ParameterList;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v1, "filename"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljavax/mail/internet/ParameterList;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-nez v0, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lk9/g;->a:Ll9/d;

    .line 24
    .line 25
    iget-object v1, v1, Ll9/d;->l:Ljavax/mail/internet/ParameterList;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const-string v0, "name"

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljavax/mail/internet/ParameterList;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    :cond_1
    return-object v0
.end method

.method public declared-synchronized getFlags()Ljavax/mail/Flags;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/g;->D()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0}, Ljavax/mail/internet/MimeMessage;->getFlags()Ljavax/mail/Flags;

    .line 9
    .line 10
    .line 11
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit p0

    .line 13
    return-object v0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    monitor-exit p0

    .line 16
    throw v0
.end method

.method public getFrom()[Ljavax/mail/Address;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/e;->d:[Ljavax/mail/internet/InternetAddress;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lk9/g;->f([Ljavax/mail/internet/InternetAddress;)[Ljavax/mail/internet/InternetAddress;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public getHeader(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 26
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 27
    invoke-virtual {p0, p1}, Lk9/g;->getHeader(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 28
    :cond_0
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    invoke-virtual {v0, p1, p2}, Ljavax/mail/internet/InternetHeaders;->getHeader(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public getHeader(Ljava/lang/String;)[Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    invoke-virtual {p0, p1}, Lk9/g;->z(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    invoke-virtual {v0, p1}, Ljavax/mail/internet/InternetHeaders;->getHeader(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 4
    :cond_0
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    move-result-object v1

    .line 6
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 7
    invoke-virtual {v1}, Ll9/i;->j0()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    .line 8
    invoke-virtual {p0}, Lk9/g;->w()I

    move-result v2

    .line 9
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "HEADER.FIELDS ("

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ")"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Lk9/g;->K(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 10
    invoke-virtual {v1, v2, v4}, Ll9/i;->v0(ILjava/lang/String;)Ll9/c;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 11
    invoke-virtual {v1}, Ll9/c;->b()Ljava/io/ByteArrayInputStream;

    move-result-object v1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    .line 12
    :cond_1
    invoke-virtual {p0}, Lk9/g;->w()I

    move-result v2

    .line 13
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "HEADER.LINES ("

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ")"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 14
    invoke-virtual {v1, v2, v4}, Ll9/i;->U(ILjava/lang/String;)Ll9/r;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 15
    invoke-virtual {v1}, Ll9/r;->b()Ljava/io/ByteArrayInputStream;

    move-result-object v1
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_2
    move-object v1, v3

    .line 16
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_3

    return-object v3

    .line 17
    :cond_3
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    if-nez v0, :cond_4

    .line 18
    new-instance v0, Ljavax/mail/internet/InternetHeaders;

    invoke-direct {v0}, Ljavax/mail/internet/InternetHeaders;-><init>()V

    iput-object v0, p0, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    .line 19
    :cond_4
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    invoke-virtual {v0, v1}, Ljavax/mail/internet/InternetHeaders;->load(Ljava/io/InputStream;)V

    .line 20
    invoke-virtual {p0, p1}, Lk9/g;->F(Ljava/lang/String;)V

    .line 21
    iget-object v0, p0, Ljavax/mail/internet/MimeMessage;->headers:Ljavax/mail/internet/InternetHeaders;

    invoke-virtual {v0, p1}, Ljavax/mail/internet/InternetHeaders;->getHeader(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 22
    :goto_1
    :try_start_2
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 23
    new-instance v1, Ljavax/mail/MessagingException;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    throw v1

    .line 24
    :goto_2
    new-instance v1, Ljavax/mail/FolderClosedException;

    iget-object v2, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    throw v1

    .line 25
    :goto_3
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public getLineCount()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->B()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 8
    .line 9
    iget v0, v0, Ll9/d;->e:I

    .line 10
    .line 11
    return v0
.end method

.method public getMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lk9/g;->E()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeMessage;->getMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lk9/g;->E()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeMessage;->getMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getMessageID()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/e;->k:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public getNonMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lk9/g;->E()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeMessage;->getNonMatchingHeaderLines([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getNonMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lk9/g;->E()V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeMessage;->getNonMatchingHeaders([Ljava/lang/String;)Ljava/util/Enumeration;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public getReceivedDate()Ljava/util/Date;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->c:Ljava/util/Date;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Ljava/util/Date;

    .line 14
    .line 15
    iget-object v1, p0, Lk9/g;->c:Ljava/util/Date;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public getRecipients(Ljavax/mail/Message$RecipientType;)[Ljavax/mail/Address;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    sget-object v0, Ljavax/mail/Message$RecipientType;->TO:Ljavax/mail/Message$RecipientType;

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lk9/g;->b:Ll9/e;

    .line 12
    .line 13
    iget-object p1, p1, Ll9/e;->g:[Ljavax/mail/internet/InternetAddress;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lk9/g;->f([Ljavax/mail/internet/InternetAddress;)[Ljavax/mail/internet/InternetAddress;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object v0, Ljavax/mail/Message$RecipientType;->CC:Ljavax/mail/Message$RecipientType;

    .line 21
    .line 22
    if-ne p1, v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lk9/g;->b:Ll9/e;

    .line 25
    .line 26
    iget-object p1, p1, Ll9/e;->h:[Ljavax/mail/internet/InternetAddress;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lk9/g;->f([Ljavax/mail/internet/InternetAddress;)[Ljavax/mail/internet/InternetAddress;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    sget-object v0, Ljavax/mail/Message$RecipientType;->BCC:Ljavax/mail/Message$RecipientType;

    .line 34
    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    iget-object p1, p0, Lk9/g;->b:Ll9/e;

    .line 38
    .line 39
    iget-object p1, p1, Ll9/e;->i:[Ljavax/mail/internet/InternetAddress;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lk9/g;->f([Ljavax/mail/internet/InternetAddress;)[Ljavax/mail/internet/InternetAddress;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_2
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeMessage;->getRecipients(Ljavax/mail/Message$RecipientType;)[Ljavax/mail/Address;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public getReplyTo()[Ljavax/mail/Address;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/e;->f:[Ljavax/mail/internet/InternetAddress;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lk9/g;->f([Ljavax/mail/internet/InternetAddress;)[Ljavax/mail/internet/InternetAddress;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public getSender()Ljavax/mail/Address;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/e;->e:[Ljavax/mail/internet/InternetAddress;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    aget-object v0, v0, v1

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return-object v0
.end method

.method public getSentDate()Ljava/util/Date;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/e;->b:Ljava/util/Date;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Ljava/util/Date;

    .line 16
    .line 17
    iget-object v1, p0, Lk9/g;->b:Ll9/e;

    .line 18
    .line 19
    iget-object v1, v1, Ll9/e;->b:Ljava/util/Date;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/util/Date;->getTime()J

    .line 22
    .line 23
    .line 24
    move-result-wide v1

    .line 25
    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public getSize()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    iget v0, p0, Lk9/g;->d:I

    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget v0, p0, Lk9/g;->d:I

    .line 13
    .line 14
    return v0
.end method

.method public getSubject()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lk9/g;->j:Ljava/lang/String;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 13
    .line 14
    iget-object v0, v0, Ll9/e;->c:Ljava/lang/String;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    return-object v0

    .line 20
    :cond_1
    :try_start_0
    invoke-static {v0}, Ljavax/mail/internet/MimeUtility;->decodeText(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lk9/g;->j:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 28
    .line 29
    iget-object v0, v0, Ll9/e;->c:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lk9/g;->j:Ljava/lang/String;

    .line 32
    .line 33
    :goto_0
    iget-object v0, p0, Lk9/g;->j:Ljava/lang/String;

    .line 34
    .line 35
    return-object v0
.end method

.method public declared-synchronized isSet(Ljavax/mail/Flags$Flag;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lk9/g;->D()V

    .line 6
    .line 7
    .line 8
    invoke-super {p0, p1}, Ljavax/mail/internet/MimeMessage;->isSet(Ljavax/mail/Flags$Flag;)Z

    .line 9
    .line 10
    .line 11
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    monitor-exit p0

    .line 13
    return p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public final declared-synchronized m()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/g;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public n()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessageRemovedException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Ljavax/mail/Message;->expunged:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljavax/mail/MessageRemovedException;

    .line 7
    .line 8
    invoke-direct {v0}, Ljavax/mail/MessageRemovedException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw v0
.end method

.method public q()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessageRemovedException;,
            Ljavax/mail/FolderClosedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ll9/i;->s0()V
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v1

    .line 15
    goto :goto_2

    .line 16
    :catch_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :catch_1
    :goto_0
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    iget-boolean v0, p0, Ljavax/mail/Message;->expunged:Z

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance v0, Ljavax/mail/MessageRemovedException;

    .line 25
    .line 26
    invoke-direct {v0}, Ljavax/mail/MessageRemovedException;-><init>()V

    .line 27
    .line 28
    .line 29
    throw v0

    .line 30
    :goto_1
    :try_start_2
    new-instance v2, Ljavax/mail/FolderClosedException;

    .line 31
    .line 32
    iget-object v3, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v2, v3, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw v2

    .line 42
    :goto_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    throw v1
.end method

.method public r()I
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljavax/mail/Folder;->getStore()Ljavax/mail/Store;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lk9/k;

    .line 8
    .line 9
    invoke-virtual {v0}, Lk9/k;->h()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public removeHeader(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public s()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lk9/g;->C()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 8
    .line 9
    iget-object v0, v0, Ll9/e;->j:Ljava/lang/String;

    .line 10
    .line 11
    return-object v0
.end method

.method public setContentID(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setContentLanguage([Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setContentMD5(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setDataHandler(Ljavax/activation/DataHandler;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setDescription(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setDisposition(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setExpunged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ljavax/mail/Message;->setExpunged(Z)V

    .line 2
    .line 3
    .line 4
    const/4 p1, -0x1

    .line 5
    iput p1, p0, Lk9/g;->f:I

    .line 6
    .line 7
    return-void
.end method

.method public setFileName(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public declared-synchronized setFlags(Ljavax/mail/Flags;Z)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    :try_start_1
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    invoke-virtual {v1, v2, p1, p2}, Ll9/i;->N0(ILjavax/mail/Flags;Z)V
    :try_end_1
    .catch Lj9/g; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lj9/l; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    .line 20
    .line 21
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 22
    monitor-exit p0

    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_2

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :catch_1
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :goto_0
    :try_start_3
    new-instance p2, Ljavax/mail/MessagingException;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-direct {p2, v1, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 37
    .line 38
    .line 39
    throw p2

    .line 40
    :goto_1
    new-instance p2, Ljavax/mail/FolderClosedException;

    .line 41
    .line 42
    iget-object v1, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-direct {p2, v1, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p2

    .line 52
    :goto_2
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 53
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 54
    :catchall_1
    move-exception p1

    .line 55
    monitor-exit p0

    .line 56
    throw p1
.end method

.method public setFrom(Ljavax/mail/Address;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setHeader(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setMessageNumber(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ljavax/mail/Message;->setMessageNumber(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setRecipients(Ljavax/mail/Message$RecipientType;[Ljavax/mail/Address;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setReplyTo([Ljavax/mail/Address;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setSender(Ljavax/mail/Address;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setSentDate(Ljava/util/Date;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string v0, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public setSubject(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljavax/mail/IllegalWriteException;

    .line 2
    .line 3
    const-string p2, "IMAPMessage is read-only"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljavax/mail/IllegalWriteException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public t()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 2
    .line 3
    check-cast v0, Lk9/e;

    .line 4
    .line 5
    iget-object v0, v0, Lk9/e;->l:Ljava/lang/Object;

    .line 6
    .line 7
    return-object v0
.end method

.method public declared-synchronized u()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/g;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public v()Ll9/i;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;,
            Ljavax/mail/FolderClosedException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 2
    .line 3
    check-cast v0, Lk9/e;

    .line 4
    .line 5
    invoke-virtual {v0}, Lk9/e;->S()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 9
    .line 10
    check-cast v0, Lk9/e;

    .line 11
    .line 12
    iget-object v0, v0, Lk9/e;->j:Ll9/i;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 18
    .line 19
    iget-object v1, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;)V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public w()I
    .locals 1

    .line 1
    iget v0, p0, Lk9/g;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public writeTo(Ljava/io/OutputStream;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljavax/mail/MessagingException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lk9/g;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lk9/g;->t()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    monitor-enter v1

    .line 10
    :try_start_0
    invoke-virtual {p0}, Lk9/g;->v()Ll9/i;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {p0}, Lk9/g;->n()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v2}, Ll9/i;->j0()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    const/4 v4, 0x0

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object v3, p0, Lk9/g;->h:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v2, v0, v3}, Ll9/i;->v0(ILjava/lang/String;)Ll9/c;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    goto :goto_5

    .line 39
    :catch_0
    move-exception p1

    .line 40
    goto :goto_3

    .line 41
    :catch_1
    move-exception p1

    .line 42
    goto :goto_4

    .line 43
    :cond_0
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget-object v3, p0, Lk9/g;->h:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v2, v0, v3}, Ll9/i;->N(ILjava/lang/String;)Ll9/c;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    :goto_0
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0}, Ll9/c;->b()Ljava/io/ByteArrayInputStream;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    invoke-virtual {p0}, Lk9/g;->w()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-virtual {v2, v0, v4}, Ll9/i;->U(ILjava/lang/String;)Ll9/r;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {v0}, Ll9/r;->b()Ljava/io/ByteArrayInputStream;

    .line 71
    .line 72
    .line 73
    move-result-object v4
    :try_end_0
    .catch Lj9/g; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lj9/l; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    :cond_2
    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    if-eqz v4, :cond_4

    .line 76
    .line 77
    const/16 v0, 0x400

    .line 78
    .line 79
    new-array v0, v0, [B

    .line 80
    .line 81
    :goto_2
    invoke-virtual {v4, v0}, Ljava/io/InputStream;->read([B)I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    const/4 v2, -0x1

    .line 86
    if-ne v1, v2, :cond_3

    .line 87
    .line 88
    return-void

    .line 89
    :cond_3
    const/4 v2, 0x0

    .line 90
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    new-instance p1, Ljavax/mail/MessagingException;

    .line 95
    .line 96
    const-string v0, "No content"

    .line 97
    .line 98
    invoke-direct {p1, v0}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    throw p1

    .line 102
    :goto_3
    :try_start_2
    invoke-virtual {p0}, Lk9/g;->q()V

    .line 103
    .line 104
    .line 105
    new-instance v0, Ljavax/mail/MessagingException;

    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-direct {v0, v2, p1}, Ljavax/mail/MessagingException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 112
    .line 113
    .line 114
    throw v0

    .line 115
    :goto_4
    new-instance v0, Ljavax/mail/FolderClosedException;

    .line 116
    .line 117
    iget-object v2, p0, Ljavax/mail/Message;->folder:Ljavax/mail/Folder;

    .line 118
    .line 119
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-direct {v0, v2, p1}, Ljavax/mail/FolderClosedException;-><init>(Ljavax/mail/Folder;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw v0

    .line 127
    :goto_5
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 128
    throw p1
.end method

.method public x()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lk9/g;->g:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public declared-synchronized y()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lk9/g;->l:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lk9/g;->m:Ljava/util/Hashtable;

    .line 7
    .line 8
    iput-object v0, p0, Lk9/g;->b:Ll9/e;

    .line 9
    .line 10
    iput-object v0, p0, Lk9/g;->a:Ll9/d;

    .line 11
    .line 12
    iput-object v0, p0, Lk9/g;->c:Ljava/util/Date;

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    iput v1, p0, Lk9/g;->d:I

    .line 16
    .line 17
    iput-object v0, p0, Lk9/g;->i:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Lk9/g;->j:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v0, p0, Lk9/g;->k:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    monitor-exit p0

    .line 27
    throw v0
.end method

.method public final declared-synchronized z(Ljava/lang/String;)Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lk9/g;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    :try_start_1
    iget-object v0, p0, Lk9/g;->m:Ljava/util/Hashtable;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {v0, p1}, Ljava/util/Hashtable;->containsKey(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    :goto_0
    monitor-exit p0

    .line 28
    return p1

    .line 29
    :goto_1
    monitor-exit p0

    .line 30
    throw p1
.end method
