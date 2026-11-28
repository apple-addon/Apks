.class Lorg/apache/log4j/net/SMTPAppender$1;
.super Ljavax/mail/Authenticator;
.source "SourceFile"


# instance fields
.field private final synthetic this$0:Lorg/apache/log4j/net/SMTPAppender;


# direct methods
.method public constructor <init>(Lorg/apache/log4j/net/SMTPAppender;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/apache/log4j/net/SMTPAppender$1;->this$0:Lorg/apache/log4j/net/SMTPAppender;

    .line 2
    .line 3
    invoke-direct {p0}, Ljavax/mail/Authenticator;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getPasswordAuthentication()Ljavax/mail/PasswordAuthentication;
    .locals 3

    .line 1
    new-instance v0, Ljavax/mail/PasswordAuthentication;

    .line 2
    .line 3
    iget-object v1, p0, Lorg/apache/log4j/net/SMTPAppender$1;->this$0:Lorg/apache/log4j/net/SMTPAppender;

    .line 4
    .line 5
    invoke-static {v1}, Lorg/apache/log4j/net/SMTPAppender;->access$000(Lorg/apache/log4j/net/SMTPAppender;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lorg/apache/log4j/net/SMTPAppender$1;->this$0:Lorg/apache/log4j/net/SMTPAppender;

    .line 10
    .line 11
    invoke-static {v2}, Lorg/apache/log4j/net/SMTPAppender;->access$100(Lorg/apache/log4j/net/SMTPAppender;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v0, v1, v2}, Ljavax/mail/PasswordAuthentication;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
