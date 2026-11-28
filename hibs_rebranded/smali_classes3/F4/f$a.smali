.class public LF4/f$a;
.super Ljavax/mail/Authenticator;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF4/f;->a(LF4/g;Ljava/io/File;)Ljavax/mail/Message;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LF4/g;

.field public final synthetic b:LF4/f;


# direct methods
.method public constructor <init>(LF4/f;LF4/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF4/f$a;->b:LF4/f;

    .line 2
    .line 3
    iput-object p2, p0, LF4/f$a;->a:LF4/g;

    .line 4
    .line 5
    invoke-direct {p0}, Ljavax/mail/Authenticator;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getPasswordAuthentication()Ljavax/mail/PasswordAuthentication;
    .locals 3

    .line 1
    new-instance v0, Ljavax/mail/PasswordAuthentication;

    .line 2
    .line 3
    iget-object v1, p0, LF4/f$a;->a:LF4/g;

    .line 4
    .line 5
    invoke-virtual {v1}, LF4/g;->j()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LF4/f$a;->a:LF4/g;

    .line 10
    .line 11
    invoke-virtual {v2}, LF4/g;->f()Ljava/lang/String;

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
