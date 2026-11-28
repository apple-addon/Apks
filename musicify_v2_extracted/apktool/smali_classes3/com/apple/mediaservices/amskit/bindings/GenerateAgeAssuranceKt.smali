.class public final Lcom/apple/mediaservices/amskit/bindings/GenerateAgeAssuranceKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000c\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0008"
    }
    d2 = {
        "generateAgeAssurance",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "generateExternalAgeSignals",
        "MEDIA_ACCOUNT_PARAM",
        "",
        "generateGetAgeSignalsTask",
        "generateCheckAgeMismatchTask",
        "AMSKit_fullRelease"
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
.field private static final MEDIA_ACCOUNT_PARAM:Ljava/lang/String; = "@SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account"


# direct methods
.method public static final generateAgeAssurance(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateAgeAssuranceKt;->generateExternalAgeSignals(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateAgeAssuranceKt;->generateGetAgeSignalsTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateAgeAssuranceKt;->generateCheckAgeMismatchTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private static final generateCheckAgeMismatchTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 1

    .line 1
    const-string v0, "AMSCore::CheckAgeMismatchTask::perform"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v0, "@Namespace(\"AMSCore::CheckAgeMismatchTask\")\n@StdMove(\"AMSCore::Task<>\")\n@Name(\"perform\")\npublic static native UnitTask performCheckAgeMismatchTask(\n    @ByVal Session session,\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @ByVal BagService bag,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>\"}) @SharedPtr(\"AMSCore::ExecuteHTTPRequestTask::IHandler\") @ByPtr @ByVal com.apple.mediaservices.amskit.network.IHandlerAdaptor handler,\n    @ByVal ExternalAgeSignalsOptional externalSignals);"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private static final generateExternalAgeSignals(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 2

    .line 1
    const-string v0, "AMSCore::ExternalAgeSignals::ageUpper"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 12
    .line 13
    .line 14
    const-string v0, "std::optional<AMSCore::ExternalAgeSignals>"

    .line 15
    .line 16
    const-string v1, "std::optional<ExternalAgeSignals>"

    .line 17
    .line 18
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const-string v0, "ExternalAgeSignalsOptional"

    .line 27
    .line 28
    filled-new-array {v0}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method private static final generateGetAgeSignalsTask(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 15

    .line 1
    const-string v0, "AMSCore::GetAgeSignalsTask::AgeCategory"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 12
    .line 13
    .line 14
    const-string v0, "AMSCore::GetAgeSignalsTask::AgeSignals::fromAppleAgeSignals"

    .line 15
    .line 16
    filled-new-array {v0}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    const-string v0, "AMSCore::GetAgeSignalsTask::AgeSignals::fromExternalAgeSignals"

    .line 28
    .line 29
    filled-new-array {v0}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 38
    .line 39
    .line 40
    const-string v0, "std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>"

    .line 41
    .line 42
    const-string v1, "std::optional<GetAgeSignalsTask::AgeSignals>"

    .line 43
    .line 44
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "AgeSignalsOptional"

    .line 53
    .line 54
    filled-new-array {v1}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    const-string v0, "Task<std::optional<AMSCore::GetAgeSignalsTask::AgeSignals> >"

    .line 66
    .line 67
    filled-new-array {v0}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    const/16 v13, 0x37c

    .line 72
    .line 73
    const/4 v14, 0x0

    .line 74
    const-string v2, "std::optional<AMSCore::GetAgeSignalsTask::AgeSignals>"

    .line 75
    .line 76
    const-string v3, "AgeSignalsOptional"

    .line 77
    .line 78
    const/4 v4, 0x0

    .line 79
    const/4 v5, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    const/4 v7, 0x0

    .line 82
    const/4 v8, 0x0

    .line 83
    const/4 v9, 0x1

    .line 84
    const/4 v10, 0x0

    .line 85
    const/4 v11, 0x0

    .line 86
    move-object v1, p0

    .line 87
    invoke-static/range {v1 .. v14}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    const-string v0, "@StdMove"

    .line 92
    .line 93
    filled-new-array {v0}, [Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 98
    .line 99
    .line 100
    const-string p0, "AMSCore::GetAgeSignalsTask::perform"

    .line 101
    .line 102
    filled-new-array {p0}, [Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {v1, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    const-string v0, "@Namespace(\"AMSCore::GetAgeSignalsTask\")\n@ByVal\n@Name(\"perform\")\npublic static native AgeSignalsOptionalTask performGetAgeSignalsTask(\n    @ByVal Session session,\n    @SharedPtr @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n    @ByVal BagService bag,\n    @ByVal ExternalAgeSignalsOptional externalSignals);"

    .line 111
    .line 112
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 113
    .line 114
    .line 115
    return-void
.end method
