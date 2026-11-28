.class public Ljavax/mail/Quota;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljavax/mail/Quota$Resource;
    }
.end annotation


# instance fields
.field public quotaRoot:Ljava/lang/String;

.field public resources:[Ljavax/mail/Quota$Resource;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljavax/mail/Quota;->quotaRoot:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public setResourceLimit(Ljava/lang/String;J)V
    .locals 11

    .line 1
    iget-object v0, p0, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    new-array v0, v0, [Ljavax/mail/Quota$Resource;

    .line 8
    .line 9
    iput-object v0, p0, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 10
    .line 11
    new-instance v8, Ljavax/mail/Quota$Resource;

    .line 12
    .line 13
    const-wide/16 v4, 0x0

    .line 14
    .line 15
    move-object v2, v8

    .line 16
    move-object v3, p1

    .line 17
    move-wide v6, p2

    .line 18
    invoke-direct/range {v2 .. v7}, Ljavax/mail/Quota$Resource;-><init>(Ljava/lang/String;JJ)V

    .line 19
    .line 20
    .line 21
    aput-object v8, v0, v1

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v2, p0, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    if-lt v0, v3, :cond_1

    .line 29
    .line 30
    array-length v0, v2

    .line 31
    add-int/lit8 v3, v0, 0x1

    .line 32
    .line 33
    new-array v3, v3, [Ljavax/mail/Quota$Resource;

    .line 34
    .line 35
    array-length v4, v2

    .line 36
    invoke-static {v2, v1, v3, v1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Ljavax/mail/Quota$Resource;

    .line 40
    .line 41
    const-wide/16 v7, 0x0

    .line 42
    .line 43
    move-object v5, v1

    .line 44
    move-object v6, p1

    .line 45
    move-wide v9, p2

    .line 46
    invoke-direct/range {v5 .. v10}, Ljavax/mail/Quota$Resource;-><init>(Ljava/lang/String;JJ)V

    .line 47
    .line 48
    .line 49
    aput-object v1, v3, v0

    .line 50
    .line 51
    iput-object v3, p0, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 52
    .line 53
    return-void

    .line 54
    :cond_1
    aget-object v2, v2, v0

    .line 55
    .line 56
    iget-object v2, v2, Ljavax/mail/Quota$Resource;->name:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_2

    .line 63
    .line 64
    iget-object p1, p0, Ljavax/mail/Quota;->resources:[Ljavax/mail/Quota$Resource;

    .line 65
    .line 66
    aget-object p1, p1, v0

    .line 67
    .line 68
    iput-wide p2, p1, Ljavax/mail/Quota$Resource;->limit:J

    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 72
    .line 73
    goto :goto_0
.end method
