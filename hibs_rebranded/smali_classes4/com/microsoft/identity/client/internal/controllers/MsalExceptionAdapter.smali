.class public Lcom/microsoft/identity/client/internal/controllers/MsalExceptionAdapter;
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

.method public static msalExceptionFromBaseException(Lcom/microsoft/identity/common/exception/BaseException;)Lcom/microsoft/identity/client/exception/MsalException;
    .locals 5

    .line 1
    instance-of v0, p0, Lcom/microsoft/identity/client/exception/MsalException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/microsoft/identity/client/exception/MsalException;

    .line 7
    .line 8
    goto/16 :goto_1

    .line 9
    .line 10
    :cond_0
    instance-of v0, p0, Lcom/microsoft/identity/common/exception/ClientException;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    check-cast v0, Lcom/microsoft/identity/common/exception/ClientException;

    .line 16
    .line 17
    new-instance v1, Lcom/microsoft/identity/client/exception/MsalClientException;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/BaseException;->getErrorCode()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-direct {v1, v2, v3, v0}, Lcom/microsoft/identity/client/exception/MsalClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    move-object v0, v1

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    instance-of v0, p0, Lcom/microsoft/identity/common/exception/ArgumentException;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    move-object v0, p0

    .line 37
    check-cast v0, Lcom/microsoft/identity/common/exception/ArgumentException;

    .line 38
    .line 39
    new-instance v1, Lcom/microsoft/identity/client/exception/MsalArgumentException;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/ArgumentException;->getArgumentName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/ArgumentException;->getOperationName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/microsoft/identity/client/exception/MsalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    instance-of v0, p0, Lcom/microsoft/identity/common/exception/UiRequiredException;

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    move-object v0, p0

    .line 62
    check-cast v0, Lcom/microsoft/identity/common/exception/UiRequiredException;

    .line 63
    .line 64
    new-instance v1, Lcom/microsoft/identity/client/exception/MsalUiRequiredException;

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/BaseException;->getErrorCode()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-direct {v1, v2, v0}, Lcom/microsoft/identity/client/exception/MsalUiRequiredException;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    instance-of v0, p0, Lcom/microsoft/identity/common/exception/IntuneAppProtectionPolicyRequiredException;

    .line 79
    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    new-instance v0, Lcom/microsoft/identity/client/exception/MsalIntuneAppProtectionPolicyRequiredException;

    .line 83
    .line 84
    move-object v1, p0

    .line 85
    check-cast v1, Lcom/microsoft/identity/common/exception/IntuneAppProtectionPolicyRequiredException;

    .line 86
    .line 87
    invoke-direct {v0, v1}, Lcom/microsoft/identity/client/exception/MsalIntuneAppProtectionPolicyRequiredException;-><init>(Lcom/microsoft/identity/common/exception/IntuneAppProtectionPolicyRequiredException;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    instance-of v0, p0, Lcom/microsoft/identity/common/exception/ServiceException;

    .line 92
    .line 93
    if-eqz v0, :cond_5

    .line 94
    .line 95
    move-object v0, p0

    .line 96
    check-cast v0, Lcom/microsoft/identity/common/exception/ServiceException;

    .line 97
    .line 98
    new-instance v1, Lcom/microsoft/identity/client/exception/MsalServiceException;

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/BaseException;->getErrorCode()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v3

    .line 108
    invoke-virtual {v0}, Lcom/microsoft/identity/common/exception/ServiceException;->getHttpStatusCode()I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    invoke-direct {v1, v2, v3, v4, v0}, Lcom/microsoft/identity/client/exception/MsalServiceException;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_5
    instance-of v0, p0, Lcom/microsoft/identity/common/exception/UserCancelException;

    .line 117
    .line 118
    if-eqz v0, :cond_6

    .line 119
    .line 120
    new-instance v0, Lcom/microsoft/identity/client/exception/MsalUserCancelException;

    .line 121
    .line 122
    invoke-direct {v0}, Lcom/microsoft/identity/client/exception/MsalUserCancelException;-><init>()V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    const/4 v0, 0x0

    .line 127
    :goto_1
    if-nez v0, :cond_7

    .line 128
    .line 129
    new-instance v0, Lcom/microsoft/identity/client/exception/MsalClientException;

    .line 130
    .line 131
    invoke-virtual {p0}, Lcom/microsoft/identity/common/exception/BaseException;->getMessage()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    const-string v2, "unknown_error"

    .line 136
    .line 137
    invoke-direct {v0, v2, v1, p0}, Lcom/microsoft/identity/client/exception/MsalClientException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    return-object v0
.end method
