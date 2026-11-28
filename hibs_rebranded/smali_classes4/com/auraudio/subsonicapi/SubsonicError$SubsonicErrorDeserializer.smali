.class public Lcom/auraudio/subsonicapi/SubsonicError$SubsonicErrorDeserializer;
.super LG3/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/subsonicapi/SubsonicError;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SubsonicErrorDeserializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG3/k<",
        "Lcom/auraudio/subsonicapi/SubsonicError;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LG3/k;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private getError(ILjava/lang/String;)Lcom/auraudio/subsonicapi/SubsonicError;
    .locals 2

    .line 1
    if-eqz p1, :cond_8

    .line 2
    .line 3
    const/16 v0, 0xa

    .line 4
    .line 5
    if-eq p1, v0, :cond_7

    .line 6
    .line 7
    const/16 v0, 0x14

    .line 8
    .line 9
    if-eq p1, v0, :cond_6

    .line 10
    .line 11
    const/16 v0, 0x1e

    .line 12
    .line 13
    if-eq p1, v0, :cond_5

    .line 14
    .line 15
    const/16 v0, 0x32

    .line 16
    .line 17
    if-eq p1, v0, :cond_4

    .line 18
    .line 19
    const/16 v0, 0x3c

    .line 20
    .line 21
    if-eq p1, v0, :cond_3

    .line 22
    .line 23
    const/16 v0, 0x46

    .line 24
    .line 25
    if-eq p1, v0, :cond_2

    .line 26
    .line 27
    const/16 v0, 0x28

    .line 28
    .line 29
    if-eq p1, v0, :cond_1

    .line 30
    .line 31
    const/16 v0, 0x29

    .line 32
    .line 33
    if-ne p1, v0, :cond_0

    .line 34
    .line 35
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->TokenAuthNotSupportedForLDAP:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 36
    .line 37
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    return-object p1

    .line 41
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    const-string v1, "unknown code "

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p2

    .line 64
    :cond_1
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->WrongUsernameOrPassword:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 65
    .line 66
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    return-object p1

    .line 70
    :cond_2
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->RequestedDataWasNotFound:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 71
    .line 72
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    return-object p1

    .line 76
    :cond_3
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->TrialPeriodIsOver:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 77
    .line 78
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_4
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->UserNotAuthorizedForOperation:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 83
    .line 84
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    return-object p1

    .line 88
    :cond_5
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->IncompatibleServerProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 89
    .line 90
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    return-object p1

    .line 94
    :cond_6
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->IncompatibleClientProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 95
    .line 96
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    return-object p1

    .line 100
    :cond_7
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->RequiredParamMissing:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 101
    .line 102
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    return-object p1

    .line 106
    :cond_8
    sget-object p1, Lcom/auraudio/subsonicapi/SubsonicError;->Generic:Lcom/auraudio/subsonicapi/SubsonicError;

    .line 107
    .line 108
    invoke-static {p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError;->access$002(Lcom/auraudio/subsonicapi/SubsonicError;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    return-object p1
.end method


# virtual methods
.method public deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Lcom/auraudio/subsonicapi/SubsonicError;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const/4 p2, -0x1

    .line 2
    const-string v0, ""

    const/4 v1, -0x1

    .line 3
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    move-result-object v2

    sget-object v3, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    if-eq v2, v3, :cond_3

    .line 4
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->J()Lcom/fasterxml/jackson/core/p;

    move-result-object v2

    sget-object v3, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    if-ne v2, v3, :cond_1

    .line 5
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->d4()Lcom/fasterxml/jackson/core/l;

    goto :goto_0

    .line 6
    :cond_1
    const-string v2, "code"

    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 7
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/core/l;->E3(I)I

    move-result v1

    goto :goto_0

    .line 8
    :cond_2
    const-string v2, "message"

    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 9
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->G3()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    .line 10
    :cond_3
    invoke-direct {p0, v1, v0}, Lcom/auraudio/subsonicapi/SubsonicError$SubsonicErrorDeserializer;->getError(ILjava/lang/String;)Lcom/auraudio/subsonicapi/SubsonicError;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 11
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/subsonicapi/SubsonicError$SubsonicErrorDeserializer;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Lcom/auraudio/subsonicapi/SubsonicError;

    move-result-object p1

    return-object p1
.end method
