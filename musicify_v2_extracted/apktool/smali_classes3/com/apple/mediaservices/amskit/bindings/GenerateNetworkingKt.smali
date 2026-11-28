.class public final Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u001a\u000c\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000c\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a,\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a\u000c\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u000c\u001a\u00020\u0001*\u00020\u0002H\u0002\u00a8\u0006\r"
    }
    d2 = {
        "generateNetworking",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "generateData",
        "mescalProvider",
        "createAnisetteProviderFunctionOverrides",
        "className",
        "",
        "name",
        "returnType",
        "args",
        "anisetteProvider",
        "nativeAnisetteProvider",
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


# direct methods
.method private static final anisetteProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 5

    .line 1
    const-string v0, "AMSCore::IAnisetteProvider"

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
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 12
    .line 13
    .line 14
    const-string v0, "AMSCore::BuiltInAnisetteProvider::BuiltInAnisetteProvider"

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
    const-string v1, "@Name(\"std::make_shared<AMSCore::BuiltInAnisetteProvider>\")"

    .line 25
    .line 26
    const-string v2, "@SharedPtr"

    .line 27
    .line 28
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 33
    .line 34
    .line 35
    const-string v0, "IAnisetteProvider"

    .line 36
    .line 37
    const-string v1, "request"

    .line 38
    .line 39
    const-string v2, "@StdMove(\"AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>\") OTPResponseTask"

    .line 40
    .line 41
    const-string v3, "@Cast(\"std::uint64_t\") long dsid"

    .line 42
    .line 43
    invoke-static {p0, v0, v1, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const-string v1, "@ByVal Session session,\n@ByVal DataBuffer spim,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IMediaAccount>\"}) @SharedPtr(\"AMSCore::IMediaAccount\") @ByPtr @ByVal com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor account,\n@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\") @ByVal int type,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBag>\"}) @SharedPtr(\"AMSCore::IBag\") IBag bag,\n@SharedPtr(\"const AMSCore::IBundleInfo\") @Cast({\"\", \"std::shared_ptr<const AMSCore::IBundleInfo>\"}) @ByVal BundleInfoWrapper bundleInfo"

    .line 47
    .line 48
    const-string v2, "provision"

    .line 49
    .line 50
    const-string v4, "@StdMove(\"AMSCore::Task<>\") UnitTask"

    .line 51
    .line 52
    invoke-static {p0, v0, v2, v4, v1}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v1, "eraseProvisioning"

    .line 56
    .line 57
    invoke-static {p0, v0, v1, v4, v3}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    const-string v1, "synchronize"

    .line 61
    .line 62
    const-string v2, "@ByVal Session session,\n@ByVal DataBuffer sim,\n@ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl identity,\n@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\") @ByVal int type,\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBag>\"}) @SharedPtr(\"AMSCore::IBag\") IBag bag,\n@SharedPtr(\"const AMSCore::IBundleInfo\") @Cast({\"\", \"std::shared_ptr<const AMSCore::IBundleInfo>\"}) @ByVal BundleInfoWrapper bundleInfo"

    .line 63
    .line 64
    invoke-static {p0, v0, v1, v4, v2}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method private static final createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "AMSCore::"

    .line 2
    .line 3
    const-string v1, "::"

    .line 4
    .line 5
    invoke-static {v0, p1, v1, p2}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    filled-new-array {p1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance p1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    const-string v0, "\n            @Virtual(true)\n            public native @ByVal "

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const/16 v0, 0x20

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const/16 v1, 0x28

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string v1, ");\n\n            @Name(\""

    .line 41
    .line 42
    const-string v2, "\")\n            public native @ByVal "

    .line 43
    .line 44
    invoke-static {p1, p4, v1, p2, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p2, "Normally("

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string p2, ");\n            "

    .line 65
    .line 66
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {p1}, LGj/s;->l(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method private static final generateData(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string v0, "AMSCore::IData::Encoding"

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
    const-string v1, "byte"

    .line 12
    .line 13
    filled-new-array {v1}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "@Cast(\"AMSCore::IData::Encoding\")"

    .line 22
    .line 23
    filled-new-array {v1}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 28
    .line 29
    .line 30
    const-string v0, "AMSCore::IData::toEncoding"

    .line 31
    .line 32
    filled-new-array {v0}, [Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 41
    .line 42
    .line 43
    const-string v0, "AMSCore::IData::toContentType"

    .line 44
    .line 45
    filled-new-array {v0}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 54
    .line 55
    .line 56
    const-string v0, "std::ostream &AMSCore::IData::operator<<(std::ostream &os, const Encoding &encoding)"

    .line 57
    .line 58
    const-string v1, "std::ostream &operator<<(std::ostream &os, const Encoding &encoding)"

    .line 59
    .line 60
    const-string v2, "AMSCore::IData::operator<<"

    .line 61
    .line 62
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 71
    .line 72
    .line 73
    const-string v0, "AMSCore::serialize"

    .line 74
    .line 75
    filled-new-array {v0}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 84
    .line 85
    .line 86
    filled-new-array {v0}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 95
    .line 96
    .line 97
    const-string v0, "AMSCore::deserialize"

    .line 98
    .line 99
    filled-new-array {v0}, [Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public static final generateNetworking(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 15

    .line 1
    const-string v1, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "AMSCore::EncodeHTTPRequestTask::Result"

    .line 7
    .line 8
    const-string v14, "Result"

    .line 9
    .line 10
    filled-new-array {v1, v14}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 15
    .line 16
    .line 17
    const/16 v12, 0x7f0

    .line 18
    .line 19
    const/4 v13, 0x0

    .line 20
    const-string v1, "AMSCore::EncodeHTTPRequestTask::Result"

    .line 21
    .line 22
    const-string v2, "com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result"

    .line 23
    .line 24
    const-string v3, "EncodeHttpRequestResult"

    .line 25
    .line 26
    const-string v4, "EncodeHttpRequestBindings.Result"

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    const/4 v9, 0x0

    .line 33
    const/4 v10, 0x0

    .line 34
    const/4 v11, 0x0

    .line 35
    move-object v0, p0

    .line 36
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 37
    .line 38
    .line 39
    const-string v1, "AMSCore::HTTPError"

    .line 40
    .line 41
    filled-new-array {v1}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v2, "com.apple.mediaservices.amskit.bindings.HTTPError"

    .line 50
    .line 51
    filled-new-array {v2}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->define(Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 65
    .line 66
    .line 67
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::Result"

    .line 68
    .line 69
    filled-new-array {v1, v14}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    const-string v2, "com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result"

    .line 78
    .line 79
    filled-new-array {v2}, [Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 84
    .line 85
    .line 86
    const/16 v12, 0x4f0

    .line 87
    .line 88
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::Result"

    .line 89
    .line 90
    const-string v2, "com.apple.mediaservices.amskit.bindings.ExecuteHTTPRequestBindings.Result"

    .line 91
    .line 92
    const-string v3, "ExecuteHTTPRequestResult"

    .line 93
    .line 94
    const-string v4, "ExecuteHTTPRequestBindings.Result"

    .line 95
    .line 96
    const-string v9, "AMSCore::HTTPError"

    .line 97
    .line 98
    const-string v10, "HTTPError"

    .line 99
    .line 100
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 101
    .line 102
    .line 103
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::OptionsBuilder::peek"

    .line 104
    .line 105
    filled-new-array {v1}, [Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 114
    .line 115
    .line 116
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::IHandler"

    .line 117
    .line 118
    filled-new-array {v1}, [Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    const-string v2, "com.apple.mediaservices.amskit.network.IHandlerAdaptor"

    .line 131
    .line 132
    filled-new-array {v2}, [Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 137
    .line 138
    .line 139
    const-string v1, "std::shared_ptr<AMSCore::ExecuteHTTPRequestTask::IHandler>"

    .line 140
    .line 141
    const-string v3, "std::shared_ptr<IHandler>"

    .line 142
    .line 143
    filled-new-array {v1, v3}, [Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    const-string v3, "@SharedPtr"

    .line 152
    .line 153
    filled-new-array {v3}, [Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    filled-new-array {v2}, [Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 166
    .line 167
    .line 168
    const-string v1, "std::shared_ptr<AMSCore::FinanceRequestHandler>"

    .line 169
    .line 170
    const-string v2, "std::shared_ptr<FinanceRequestHandler>"

    .line 171
    .line 172
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    filled-new-array {v3}, [Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    const-string v2, "com.apple.mediaservices.amskit.network.FinanceRequestHandlerAdaptor"

    .line 189
    .line 190
    filled-new-array {v2}, [Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 195
    .line 196
    .line 197
    const-string v1, "AMSCore::FinanceRequestHandlerWithDefaultAuthContext"

    .line 198
    .line 199
    filled-new-array {v1}, [Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 208
    .line 209
    .line 210
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::Options"

    .line 211
    .line 212
    filled-new-array {v1}, [Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    const-string v2, "ExecuteHTTPRequestBindings.Options"

    .line 221
    .line 222
    filled-new-array {v2}, [Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 231
    .line 232
    .line 233
    const-string v1, "AMSCore::EncodeHTTPRequestTask::Options"

    .line 234
    .line 235
    filled-new-array {v1}, [Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    const-string v2, "EncodeHttpRequestBindings.Options"

    .line 244
    .line 245
    filled-new-array {v2}, [Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 254
    .line 255
    .line 256
    const-string v1, "AMSCore::EncodeHTTPRequestTask::OptionsBuilder"

    .line 257
    .line 258
    filled-new-array {v1}, [Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    const-string v2, "EncodeHTTPRequestTaskOptionsBuilder"

    .line 267
    .line 268
    filled-new-array {v2}, [Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 273
    .line 274
    .line 275
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::OptionsBuilder"

    .line 276
    .line 277
    filled-new-array {v1}, [Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    const-string v2, "ExecuteHTTPRequestTaskOptionsBuilder"

    .line 286
    .line 287
    filled-new-array {v2}, [Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 292
    .line 293
    .line 294
    const-string v1, "AMSCore::ExecuteHTTPRequestTask::Options::LoadURLMetricsEventConfigProvider"

    .line 295
    .line 296
    filled-new-array {v1}, [Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 305
    .line 306
    .line 307
    const-string v1, "AMSCore::EncodeHTTPRequestTask::peek"

    .line 308
    .line 309
    filled-new-array {v1}, [Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 318
    .line 319
    .line 320
    const-string v1, "AMSCore::IHTTPHeaderMap"

    .line 321
    .line 322
    filled-new-array {v1}, [Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 327
    .line 328
    .line 329
    move-result-object v1

    .line 330
    const-string v2, "IHTTPHeaderMap"

    .line 331
    .line 332
    filled-new-array {v2}, [Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 341
    .line 342
    .line 343
    const-string v1, "StringUtils::CaseInsensitiveUnorderedMultiMap<std::string,std::string>"

    .line 344
    .line 345
    filled-new-array {v1}, [Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v1

    .line 349
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 350
    .line 351
    .line 352
    move-result-object v1

    .line 353
    const-string v2, "Pointer"

    .line 354
    .line 355
    filled-new-array {v2}, [Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 360
    .line 361
    .line 362
    const-string v1, "AMSCore::EncodeHTTPRequestTask::Options::FPDIInfo"

    .line 363
    .line 364
    filled-new-array {v1}, [Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 369
    .line 370
    .line 371
    move-result-object v1

    .line 372
    const-string v2, "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl"

    .line 373
    .line 374
    filled-new-array {v2}, [Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v3

    .line 378
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 379
    .line 380
    .line 381
    const-string v1, "std::optional<AMSCore::EncodeHTTPRequestTask::Options::FPDIInfo>"

    .line 382
    .line 383
    filled-new-array {v1}, [Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 388
    .line 389
    .line 390
    move-result-object v1

    .line 391
    const-string v3, "com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Optional"

    .line 392
    .line 393
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 398
    .line 399
    .line 400
    const-string v1, "std::shared_ptr<const AMSCore::HTTPResponse>"

    .line 401
    .line 402
    filled-new-array {v1}, [Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v1

    .line 406
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 407
    .line 408
    .line 409
    move-result-object v1

    .line 410
    const-string v2, "@SharedPtr(\"const AMSCore::HTTPResponse\")"

    .line 411
    .line 412
    const-string v3, "@Cast({\"\", \"std::shared_ptr<const AMSCore::HTTPResponse>\"})"

    .line 413
    .line 414
    const-string v4, "@ByPtr"

    .line 415
    .line 416
    filled-new-array {v2, v3, v4}, [Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    const-string v2, "HTTPResponse"

    .line 425
    .line 426
    filled-new-array {v2}, [Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v3

    .line 430
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 431
    .line 432
    .line 433
    const-string v1, "std::shared_ptr<AMSCore::HTTPResponse>"

    .line 434
    .line 435
    filled-new-array {v1}, [Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    const-string v3, "@SharedPtr(\"AMSCore::HTTPResponse\")"

    .line 444
    .line 445
    const-string v5, "@Cast({\"\", \"std::shared_ptr<AMSCore::HTTPResponse>\"})"

    .line 446
    .line 447
    filled-new-array {v3, v5, v4}, [Ljava/lang/String;

    .line 448
    .line 449
    .line 450
    move-result-object v3

    .line 451
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 452
    .line 453
    .line 454
    move-result-object v1

    .line 455
    filled-new-array {v2}, [Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v2

    .line 459
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 460
    .line 461
    .line 462
    const-string v1, "AMSCore::PurchaseTask::Result"

    .line 463
    .line 464
    filled-new-array {v1, v14}, [Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    const-string v2, "PurchaseTaskResult"

    .line 473
    .line 474
    filled-new-array {v2}, [Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v2

    .line 478
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 479
    .line 480
    .line 481
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->generateData(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 482
    .line 483
    .line 484
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->mescalProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 485
    .line 486
    .line 487
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->anisetteProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 488
    .line 489
    .line 490
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->nativeAnisetteProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 491
    .line 492
    .line 493
    return-void
.end method

.method private static final mescalProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string v0, "AMSCore::IMescalProvider::MescalType"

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
    const-string v1, "int"

    .line 12
    .line 13
    filled-new-array {v1}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v2, "@Cast(\"AMSCore::IMescalProvider::MescalType\")"

    .line 22
    .line 23
    filled-new-array {v2}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 28
    .line 29
    .line 30
    const-string v0, "IMescalProvider::PrimeReason"

    .line 31
    .line 32
    const-string v2, "PrimeReason"

    .line 33
    .line 34
    const-string v3, "AMSCore::IMescalProvider::PrimeReason"

    .line 35
    .line 36
    filled-new-array {v3, v0, v2}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    filled-new-array {v1}, [Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "@Cast(\"AMSCore::IMescalProvider::PrimeReason\")"

    .line 53
    .line 54
    filled-new-array {v1}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    const-string v0, "AMSCore::IMescalProvider"

    .line 62
    .line 63
    filled-new-array {v0}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 76
    .line 77
    .line 78
    new-instance v8, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 79
    .line 80
    invoke-direct {v8, v0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v0, "Expected<std::shared_ptr<AMSCore::IMescalProvider> >"

    .line 84
    .line 85
    filled-new-array {v0}, [Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v11

    .line 89
    const/16 v12, 0xd0

    .line 90
    .line 91
    const/4 v13, 0x0

    .line 92
    const-string v3, "std::shared_ptr<AMSCore::IMescalProvider>"

    .line 93
    .line 94
    const-string v4, "MescalProviderImpl"

    .line 95
    .line 96
    const-string v5, "MescalProviderImpl"

    .line 97
    .line 98
    const-string v6, "MescalProviderImpl"

    .line 99
    .line 100
    const/4 v7, 0x0

    .line 101
    const/4 v9, 0x0

    .line 102
    const/4 v10, 0x0

    .line 103
    move-object v2, p0

    .line 104
    invoke-static/range {v2 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    const-string p0, "AMSCore::ServiceProvider<AMSCore::IMescalProvider>"

    .line 108
    .line 109
    filled-new-array {p0}, [Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {v2, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    const-string v0, "Pointer"

    .line 118
    .line 119
    filled-new-array {v0}, [Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {p0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 124
    .line 125
    .line 126
    const-string p0, "AMSCore::AsyncServiceProvider<AMSCore::IMescalProvider>"

    .line 127
    .line 128
    filled-new-array {p0}, [Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    invoke-virtual {v2, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    filled-new-array {v0}, [Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 141
    .line 142
    .line 143
    const-string p0, "AMSCore::IMescalProvider::sign"

    .line 144
    .line 145
    filled-new-array {p0}, [Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    invoke-virtual {v2, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 154
    .line 155
    .line 156
    const-string p0, "AMSCore::IMescalProvider::getDeviceType"

    .line 157
    .line 158
    filled-new-array {p0}, [Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {v2, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 167
    .line 168
    .line 169
    return-void
.end method

.method private static final nativeAnisetteProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 14

    .line 1
    const-string v1, "AMSCore::INativeAnisetteProvider::AnisetteType"

    .line 2
    .line 3
    const-string v2, "AMSCore::IAnisetteProvider::AnisetteType"

    .line 4
    .line 5
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "int"

    .line 14
    .line 15
    filled-new-array {v2}, [Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "@Cast(\"AMSCore::INativeAnisetteProvider::AnisetteType\")"

    .line 24
    .line 25
    filled-new-array {v2}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 30
    .line 31
    .line 32
    const-string v1, "AMSCore::INativeAnisetteProvider"

    .line 33
    .line 34
    filled-new-array {v1}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 43
    .line 44
    .line 45
    const-string v1, "DSID"

    .line 46
    .line 47
    filled-new-array {v1}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    const-string v2, "Long"

    .line 56
    .line 57
    filled-new-array {v2}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 62
    .line 63
    .line 64
    const-string v1, "AMSCore::INativeAnisetteProvider::INativeAnisetteProvider"

    .line 65
    .line 66
    filled-new-array {v1}, [Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aINativeAnisetteProvider>\")"

    .line 75
    .line 76
    const-string v3, "@SharedPtr"

    .line 77
    .line 78
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 83
    .line 84
    .line 85
    const-string v1, "INativeAnisetteProvider"

    .line 86
    .line 87
    const-string v2, "request"

    .line 88
    .line 89
    const-string v3, "ExpectedOTPResponse"

    .line 90
    .line 91
    const-string v4, "@Cast(\"std::uint64_t\") long dsid"

    .line 92
    .line 93
    invoke-static {p0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    const-string v2, "ExpectedStartProvisionResponse"

    .line 97
    .line 98
    const-string v3, "@Cast(\"std::uint64_t\") long dsid, @ByVal DataBufferView spim"

    .line 99
    .line 100
    const-string v5, "startProvisioning"

    .line 101
    .line 102
    invoke-static {p0, v1, v5, v2, v3}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string v2, "eraseProvisioning"

    .line 106
    .line 107
    const-string v3, "ExpectedUnit"

    .line 108
    .line 109
    invoke-static {p0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string v2, "ExpectedSyncResponse"

    .line 113
    .line 114
    const-string v4, "@Cast(\"std::uint64_t\") long dsid, @ByVal DataBufferView sim"

    .line 115
    .line 116
    const-string v5, "synchronize"

    .line 117
    .line 118
    invoke-static {p0, v1, v5, v2, v4}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    const-string v2, "void"

    .line 122
    .line 123
    const-string v4, "@Cast(\"AMSCore::IAnisetteProvider::ADISessionId\") long sessionId"

    .line 124
    .line 125
    const-string v5, "dispose"

    .line 126
    .line 127
    invoke-static {p0, v1, v5, v2, v4}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    const-string v2, "finishProvisioning"

    .line 131
    .line 132
    const-string v4, "@Cast(\"AMSCore::IAnisetteProvider::ADISessionId\") long sessionId,\n                    @ByVal DataBufferView ptm,\n                    @ByVal DataBufferView tk"

    .line 133
    .line 134
    invoke-static {p0, v1, v2, v3, v4}, Lcom/apple/mediaservices/amskit/bindings/GenerateNetworkingKt;->createAnisetteProviderFunctionOverrides(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    const-string v1, "AMSCore::ServiceProvider<AMSCore::IAnisetteProvider>"

    .line 138
    .line 139
    filled-new-array {v1}, [Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    const-string v2, "Pointer"

    .line 148
    .line 149
    filled-new-array {v2}, [Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 154
    .line 155
    .line 156
    const-string v1, "AMSCore::IAnisetteProvider::makeDefault"

    .line 157
    .line 158
    filled-new-array {v1}, [Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 163
    .line 164
    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 167
    .line 168
    .line 169
    const/16 v12, 0x770

    .line 170
    .line 171
    const/4 v13, 0x0

    .line 172
    const-string v1, "AMSCore::INativeAnisetteProvider::OTPResponse"

    .line 173
    .line 174
    const-string v2, "INativeAnisetteProvider.OTPResponse"

    .line 175
    .line 176
    const-string v3, "OTPResponse"

    .line 177
    .line 178
    const-string v4, "INativeAnisetteProvider.OTPResponse"

    .line 179
    .line 180
    const/4 v5, 0x0

    .line 181
    const/4 v6, 0x0

    .line 182
    const/4 v7, 0x0

    .line 183
    const/4 v8, 0x1

    .line 184
    const/4 v9, 0x0

    .line 185
    const/4 v10, 0x0

    .line 186
    const/4 v11, 0x0

    .line 187
    move-object v0, p0

    .line 188
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 189
    .line 190
    .line 191
    const-string v1, "AMSCore::Task<AMSCore::IAnisetteProvider::OTPResponse>"

    .line 192
    .line 193
    const-string v2, "Task<OTPResponse>"

    .line 194
    .line 195
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    const-string v2, "OTPResponseTask"

    .line 204
    .line 205
    filled-new-array {v2}, [Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 210
    .line 211
    .line 212
    const/16 v10, 0x1f0

    .line 213
    .line 214
    const-string v1, "AMSCore::INativeAnisetteProvider::SyncResponse"

    .line 215
    .line 216
    const-string v2, "INativeAnisetteProvider.SyncResponse"

    .line 217
    .line 218
    const-string v3, "SyncResponse"

    .line 219
    .line 220
    const-string v4, "INativeAnisetteProvider.SyncResponse"

    .line 221
    .line 222
    const/4 v8, 0x0

    .line 223
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    const-string v1, "AMSCore::INativeAnisetteProvider::StartProvisionResponse"

    .line 227
    .line 228
    const-string v2, "INativeAnisetteProvider.StartProvisionResponse"

    .line 229
    .line 230
    const-string v3, "StartProvisionResponse"

    .line 231
    .line 232
    const-string v4, "INativeAnisetteProvider.StartProvisionResponse"

    .line 233
    .line 234
    invoke-static/range {v0 .. v11}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    return-void
.end method
