.class public final Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a.\u0010\u0005\u001a\u00020\u00022\u001c\u0010\u0004\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a6\u0010\u0008\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u00072\u001c\u0010\u0004\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0000H\u0086@\u00a2\u0006\u0004\u0008\u0008\u0010\u0006\u001a\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\"\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        "",
        "block",
        "apiExceptionToErrorCode",
        "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "T",
        "apiExceptionToOptional",
        "Lcom/apple/mediaservices/amskit/AMSException;",
        "e",
        "mapAmsException",
        "(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "app_fuseRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AmsErrorMapping"


# direct methods
.method public static final apiExceptionToErrorCode(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amsfacade/ErrorCode;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :try_start_1
    iput v3, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToErrorCode$1;->label:I

    .line 52
    .line 53
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-ne p1, v1, :cond_3

    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amsfacade/ErrorCode;
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 61
    .line 62
    return-object p1

    .line 63
    :catch_0
    move-exception v0

    .line 64
    move-object p0, v0

    .line 65
    new-instance v0, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 66
    .line 67
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const/4 v4, 0x4

    .line 74
    const/4 v5, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    .line 77
    .line 78
    .line 79
    goto :goto_2

    .line 80
    :catch_1
    move-exception v0

    .line 81
    move-object p0, v0

    .line 82
    throw p0

    .line 83
    :catch_2
    move-exception v0

    .line 84
    move-object p0, v0

    .line 85
    invoke-static {p0}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt;->mapAmsException(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    :goto_2
    return-object v0
.end method

.method public static final apiExceptionToOptional(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Loi/l<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;

    .line 21
    .line 22
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :try_start_1
    iput v3, v0, Lcom/apple/mediaservices/amsfacade/internal/ErrorMappingKt$apiExceptionToOptional$1;->label:I

    .line 52
    .line 53
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 57
    if-ne p0, v1, :cond_3

    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_3
    return-object p0

    .line 61
    :catch_0
    const/4 p0, 0x0

    .line 62
    return-object p0

    .line 63
    :catch_1
    move-exception p0

    .line 64
    throw p0
.end method

.method public static final mapAmsException(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amsfacade/ErrorCode;
    .locals 4

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-wide v0, p0, Lcom/apple/mediaservices/amskit/AMSException;->errorCode:J

    .line 7
    .line 8
    long-to-int v0, v0

    .line 9
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->cancelled:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 10
    .line 11
    iget v1, v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 12
    .line 13
    if-eq v0, v1, :cond_e

    .line 14
    .line 15
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->userCancelled:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 16
    .line 17
    iget v1, v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_0
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->inconsistentState:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 24
    .line 25
    iget v1, v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 26
    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->ServiceUnavailable:Lcom/apple/mediaservices/amsfacade/Error;

    .line 30
    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_1
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->noBag:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 34
    .line 35
    iget v1, v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 36
    .line 37
    if-eq v0, v1, :cond_d

    .line 38
    .line 39
    const/16 v1, 0xc8

    .line 40
    .line 41
    if-gt v1, v0, :cond_2

    .line 42
    .line 43
    const/16 v1, 0xcf

    .line 44
    .line 45
    if-ge v0, v1, :cond_2

    .line 46
    .line 47
    goto/16 :goto_2

    .line 48
    .line 49
    :cond_2
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->noAccount:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 50
    .line 51
    iget v1, v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 52
    .line 53
    if-ne v0, v1, :cond_3

    .line 54
    .line 55
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->AuthFailed:Lcom/apple/mediaservices/amsfacade/Error;

    .line 56
    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :cond_3
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->acceptPrivacyFailed:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 60
    .line 61
    iget v1, v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 62
    .line 63
    if-ne v0, v1, :cond_4

    .line 64
    .line 65
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->PrivacyRequired:Lcom/apple/mediaservices/amsfacade/Error;

    .line 66
    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_4
    const/16 v1, 0x65

    .line 70
    .line 71
    if-gt v1, v0, :cond_5

    .line 72
    .line 73
    const/16 v1, 0x6c

    .line 74
    .line 75
    if-ge v0, v1, :cond_5

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_5
    const/16 v1, 0x6d

    .line 79
    .line 80
    if-gt v1, v0, :cond_6

    .line 81
    .line 82
    const/16 v1, 0x70

    .line 83
    .line 84
    if-ge v0, v1, :cond_6

    .line 85
    .line 86
    :goto_0
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->AuthFailed:Lcom/apple/mediaservices/amsfacade/Error;

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_6
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->timeout:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 90
    .line 91
    iget v1, v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->value:I

    .line 92
    .line 93
    if-eq v0, v1, :cond_c

    .line 94
    .line 95
    const/16 v1, 0x12c

    .line 96
    .line 97
    if-gt v1, v0, :cond_7

    .line 98
    .line 99
    const/16 v1, 0x13c

    .line 100
    .line 101
    if-ge v0, v1, :cond_7

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_7
    const/16 v1, 0x190

    .line 105
    .line 106
    if-gt v1, v0, :cond_8

    .line 107
    .line 108
    const/16 v1, 0x19b

    .line 109
    .line 110
    if-ge v0, v1, :cond_8

    .line 111
    .line 112
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_8
    const/16 v1, 0x258

    .line 116
    .line 117
    if-gt v1, v0, :cond_9

    .line 118
    .line 119
    const/16 v1, 0x2a9

    .line 120
    .line 121
    if-ge v0, v1, :cond_9

    .line 122
    .line 123
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 124
    .line 125
    goto :goto_4

    .line 126
    :cond_9
    const/16 v1, 0x2bc

    .line 127
    .line 128
    if-gt v1, v0, :cond_a

    .line 129
    .line 130
    const/16 v1, 0x320

    .line 131
    .line 132
    if-ge v0, v1, :cond_a

    .line 133
    .line 134
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->UserCancelled:Lcom/apple/mediaservices/amsfacade/Error;

    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_a
    const/16 v1, 0x4b0

    .line 138
    .line 139
    if-gt v1, v0, :cond_b

    .line 140
    .line 141
    const/16 v1, 0x4bb

    .line 142
    .line 143
    if-ge v0, v1, :cond_b

    .line 144
    .line 145
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->AuthFailed:Lcom/apple/mediaservices/amsfacade/Error;

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_b
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_c
    :goto_1
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->NetworkFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_d
    :goto_2
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->DefaultFailure:Lcom/apple/mediaservices/amsfacade/Error;

    .line 155
    .line 156
    goto :goto_4

    .line 157
    :cond_e
    :goto_3
    sget-object v1, Lcom/apple/mediaservices/amsfacade/Error;->UserCancelled:Lcom/apple/mediaservices/amsfacade/Error;

    .line 158
    .line 159
    :goto_4
    new-instance v2, Lcom/apple/mediaservices/amsfacade/ErrorCode;

    .line 160
    .line 161
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    if-nez v3, :cond_f

    .line 166
    .line 167
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/AMSException;->errorChain:Ljava/lang/String;

    .line 168
    .line 169
    :cond_f
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-direct {v2, v1, v3, p0}, Lcom/apple/mediaservices/amsfacade/ErrorCode;-><init>(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 174
    .line 175
    .line 176
    return-object v2
.end method
