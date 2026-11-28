.class public LF4/f;
.super Ljava/lang/Object;
.source "SourceFile"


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


# virtual methods
.method public final a(LF4/g;Ljava/io/File;)Ljavax/mail/Message;
    .locals 3

    .line 1
    invoke-virtual {p1}, LF4/g;->g()Ljava/util/Properties;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    new-instance v2, LF4/f$a;

    .line 7
    .line 8
    invoke-direct {v2, p0, p1}, LF4/f$a;-><init>(LF4/f;LF4/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v2}, Ljavax/mail/Session;->getInstance(Ljava/util/Properties;Ljavax/mail/Authenticator;)Ljavax/mail/Session;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v2, Ljavax/mail/internet/MimeMessage;

    .line 16
    .line 17
    invoke-direct {v2, v0}, Ljavax/mail/internet/MimeMessage;-><init>(Ljavax/mail/Session;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 18
    .line 19
    .line 20
    :try_start_1
    new-instance v0, Ljavax/mail/internet/InternetAddress;

    .line 21
    .line 22
    invoke-virtual {p1}, LF4/g;->c()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Ljavax/mail/internet/InternetAddress;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljavax/mail/internet/MimeMessage;->setFrom(Ljavax/mail/Address;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Ljavax/mail/internet/InternetAddress;

    .line 33
    .line 34
    invoke-virtual {p1}, LF4/g;->i()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Ljavax/mail/internet/InternetAddress;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget-object v1, Ljavax/mail/Message$RecipientType;->TO:Ljavax/mail/Message$RecipientType;

    .line 42
    .line 43
    invoke-virtual {v2, v1, v0}, Ljavax/mail/Message;->setRecipient(Ljavax/mail/Message$RecipientType;Ljavax/mail/Address;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, LF4/g;->h()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v2, v0}, Ljavax/mail/internet/MimeMessage;->setSubject(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Ljavax/mail/internet/MimeBodyPart;

    .line 54
    .line 55
    invoke-direct {v0}, Ljavax/mail/internet/MimeBodyPart;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, LF4/g;->b()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v1, "text/html;charset=UTF-8"

    .line 63
    .line 64
    invoke-virtual {v0, p1, v1}, Ljavax/mail/internet/MimeBodyPart;->setContent(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, Ljavax/mail/internet/MimeMultipart;

    .line 68
    .line 69
    invoke-direct {p1}, Ljavax/mail/internet/MimeMultipart;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljavax/mail/internet/MimeMultipart;->addBodyPart(Ljavax/mail/BodyPart;)V

    .line 73
    .line 74
    .line 75
    new-instance v0, Ljavax/mail/internet/MimeBodyPart;

    .line 76
    .line 77
    invoke-direct {v0}, Ljavax/mail/internet/MimeBodyPart;-><init>()V

    .line 78
    .line 79
    .line 80
    new-instance v1, Ljavax/activation/FileDataSource;

    .line 81
    .line 82
    invoke-direct {v1, p2}, Ljavax/activation/FileDataSource;-><init>(Ljava/io/File;)V

    .line 83
    .line 84
    .line 85
    new-instance p2, Ljavax/activation/DataHandler;

    .line 86
    .line 87
    invoke-direct {p2, v1}, Ljavax/activation/DataHandler;-><init>(Ljavax/activation/DataSource;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, p2}, Ljavax/mail/internet/MimeBodyPart;->setDataHandler(Ljavax/activation/DataHandler;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2}, Ljavax/activation/DataHandler;->getName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-static {p2}, Ljavax/mail/internet/MimeUtility;->encodeText(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {v0, p2}, Ljavax/mail/internet/MimeBodyPart;->setFileName(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v0}, Ljavax/mail/internet/MimeMultipart;->addBodyPart(Ljavax/mail/BodyPart;)V

    .line 105
    .line 106
    .line 107
    const-string p2, "mixed"

    .line 108
    .line 109
    invoke-virtual {p1, p2}, Ljavax/mail/internet/MimeMultipart;->setSubType(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, p1}, Ljavax/mail/internet/MimeMessage;->setContent(Ljavax/mail/Multipart;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Ljavax/mail/internet/MimeMessage;->saveChanges()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :catch_0
    move-exception p1

    .line 120
    move-object v1, v2

    .line 121
    goto :goto_0

    .line 122
    :catch_1
    move-exception p1

    .line 123
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 124
    .line 125
    .line 126
    move-object v2, v1

    .line 127
    :goto_1
    return-object v2
.end method

.method public final b(LF4/g;)Ljavax/mail/Message;
    .locals 3

    .line 1
    invoke-virtual {p1}, LF4/g;->g()Ljava/util/Properties;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :try_start_0
    new-instance v2, LF4/f$b;

    .line 7
    .line 8
    invoke-direct {v2, p0, p1}, LF4/f$b;-><init>(LF4/f;LF4/g;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v2}, Ljavax/mail/Session;->getInstance(Ljava/util/Properties;Ljavax/mail/Authenticator;)Ljavax/mail/Session;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v2, Ljavax/mail/internet/MimeMessage;

    .line 16
    .line 17
    invoke-direct {v2, v0}, Ljavax/mail/internet/MimeMessage;-><init>(Ljavax/mail/Session;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 18
    .line 19
    .line 20
    :try_start_1
    new-instance v0, Ljavax/mail/internet/InternetAddress;

    .line 21
    .line 22
    invoke-virtual {p1}, LF4/g;->c()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Ljavax/mail/internet/InternetAddress;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v0}, Ljavax/mail/internet/MimeMessage;->setFrom(Ljavax/mail/Address;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Ljavax/mail/internet/InternetAddress;

    .line 33
    .line 34
    invoke-virtual {p1}, LF4/g;->i()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {v0, v1}, Ljavax/mail/internet/InternetAddress;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    sget-object v1, Ljavax/mail/Message$RecipientType;->TO:Ljavax/mail/Message$RecipientType;

    .line 42
    .line 43
    invoke-virtual {v2, v1, v0}, Ljavax/mail/Message;->setRecipient(Ljavax/mail/Message$RecipientType;Ljavax/mail/Address;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, LF4/g;->h()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v2, v0}, Ljavax/mail/internet/MimeMessage;->setSubject(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Ljavax/mail/internet/MimeBodyPart;

    .line 54
    .line 55
    invoke-direct {v0}, Ljavax/mail/internet/MimeBodyPart;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1}, LF4/g;->b()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const-string v1, "text/html;charset=UTF-8"

    .line 63
    .line 64
    invoke-virtual {v0, p1, v1}, Ljavax/mail/internet/MimeBodyPart;->setContent(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, Ljavax/mail/internet/MimeMultipart;

    .line 68
    .line 69
    invoke-direct {p1}, Ljavax/mail/internet/MimeMultipart;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v0}, Ljavax/mail/internet/MimeMultipart;->addBodyPart(Ljavax/mail/BodyPart;)V

    .line 73
    .line 74
    .line 75
    const-string v0, "mixed"

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Ljavax/mail/internet/MimeMultipart;->setSubType(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, p1}, Ljavax/mail/internet/MimeMessage;->setContent(Ljavax/mail/Multipart;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, Ljavax/mail/internet/MimeMessage;->saveChanges()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :catch_0
    move-exception p1

    .line 88
    move-object v1, v2

    .line 89
    goto :goto_0

    .line 90
    :catch_1
    move-exception p1

    .line 91
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 92
    .line 93
    .line 94
    move-object v2, v1

    .line 95
    :goto_1
    return-object v2
.end method

.method public c(LF4/g;Ljava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LF4/f;->a(LF4/g;Ljava/io/File;)Ljavax/mail/Message;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p1}, Ljavax/mail/Transport;->send(Ljavax/mail/Message;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public d(LF4/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LF4/f;->b(LF4/g;)Ljavax/mail/Message;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p1}, Ljavax/mail/Transport;->send(Ljavax/mail/Message;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public e(LF4/g;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, LF4/g;->g()Ljava/util/Properties;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, LF4/g;->k()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v1, LF4/h;

    .line 12
    .line 13
    invoke-virtual {p1}, LF4/g;->j()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p1}, LF4/g;->f()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-direct {v1, v2, v3}, LF4/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    invoke-static {v0, v1}, Ljavax/mail/Session;->getDefaultInstance(Ljava/util/Properties;Ljavax/mail/Authenticator;)Ljavax/mail/Session;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    :try_start_0
    new-instance v1, Ljavax/mail/internet/MimeMessage;

    .line 31
    .line 32
    invoke-direct {v1, v0}, Ljavax/mail/internet/MimeMessage;-><init>(Ljavax/mail/Session;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Ljavax/mail/internet/InternetAddress;

    .line 36
    .line 37
    invoke-virtual {p1}, LF4/g;->c()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-direct {v0, v2}, Ljavax/mail/internet/InternetAddress;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v0}, Ljavax/mail/Message;->setFrom(Ljavax/mail/Address;)V

    .line 45
    .line 46
    .line 47
    new-instance v0, Ljavax/mail/internet/InternetAddress;

    .line 48
    .line 49
    invoke-virtual {p1}, LF4/g;->i()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-direct {v0, v2}, Ljavax/mail/internet/InternetAddress;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    sget-object v2, Ljavax/mail/Message$RecipientType;->TO:Ljavax/mail/Message$RecipientType;

    .line 57
    .line 58
    invoke-virtual {v1, v2, v0}, Ljavax/mail/Message;->setRecipient(Ljavax/mail/Message$RecipientType;Ljavax/mail/Address;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, LF4/g;->h()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v1, v0}, Ljavax/mail/Message;->setSubject(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    new-instance v0, Ljava/util/Date;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0}, Ljavax/mail/Message;->setSentDate(Ljava/util/Date;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, LF4/g;->b()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-interface {v1, p1}, Ljavax/mail/Part;->setText(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v1}, Ljavax/mail/Transport;->send(Ljavax/mail/Message;)V
    :try_end_0
    .catch Ljavax/mail/MessagingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 84
    .line 85
    .line 86
    const/4 p1, 0x1

    .line 87
    return p1

    .line 88
    :catch_0
    move-exception p1

    .line 89
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    const/4 p1, 0x0

    .line 93
    return p1
.end method
