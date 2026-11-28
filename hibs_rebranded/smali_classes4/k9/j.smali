.class public Lk9/j;
.super Lk9/k;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljavax/mail/Session;Ljavax/mail/URLName;)V
    .locals 6

    .line 1
    const/16 v4, 0x3e1

    .line 2
    .line 3
    const/4 v5, 0x1

    .line 4
    const-string v3, "imaps"

    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v2, p2

    .line 9
    invoke-direct/range {v0 .. v5}, Lk9/k;-><init>(Ljavax/mail/Session;Ljavax/mail/URLName;Ljava/lang/String;IZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
