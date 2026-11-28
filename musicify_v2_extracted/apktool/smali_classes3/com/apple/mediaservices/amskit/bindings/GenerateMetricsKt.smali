.class public final Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\u0008\u001a\u00020\u0006*\u00020\u0002\u00a8\u0006\t"
    }
    d2 = {
        "generateProvider",
        "Lorg/bytedeco/javacpp/tools/Info;",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "provider",
        "",
        "generateMetricsIdentifier",
        "",
        "generateMetricsProvider",
        "generateMetricsEventKeys",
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
.method public static final generateMetricsEventKeys(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "<this>"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "AMSCore::MetricsEventKeys::auto"

    .line 9
    .line 10
    filled-new-array {v1}, [Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "String"

    .line 19
    .line 20
    filled-new-array {v2}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    const-string v31, "Type"

    .line 28
    .line 29
    const-string v32, "Version"

    .line 30
    .line 31
    const-string v3, "ActionType"

    .line 32
    .line 33
    const-string v4, "Anonymous"

    .line 34
    .line 35
    const-string v5, "BaseVersion"

    .line 36
    .line 37
    const-string v6, "BundleIdentifier"

    .line 38
    .line 39
    const-string v7, "BundleVersion"

    .line 40
    .line 41
    const-string v8, "CanaryIdentifier"

    .line 42
    .line 43
    const-string v9, "ClientIdentifier"

    .line 44
    .line 45
    const-string v10, "ClientBuildType"

    .line 46
    .line 47
    const-string v11, "EngagementMetrics"

    .line 48
    .line 49
    const-string v12, "HardwareBrand"

    .line 50
    .line 51
    const-string v13, "HardwareFamily"

    .line 52
    .line 53
    const-string v14, "HardwareModel"

    .line 54
    .line 55
    const-string v15, "Identifier"

    .line 56
    .line 57
    const-string v16, "OperatingSystemBuildNumber"

    .line 58
    .line 59
    const-string v17, "OperatingSystemName"

    .line 60
    .line 61
    const-string v18, "PageContext"

    .line 62
    .line 63
    const-string v19, "PageDetails"

    .line 64
    .line 65
    const-string v20, "PageIdentifier"

    .line 66
    .line 67
    const-string v21, "PageType"

    .line 68
    .line 69
    const-string v22, "PageUrl"

    .line 70
    .line 71
    const-string v23, "Platform"

    .line 72
    .line 73
    const-string v24, "PlatformVersion"

    .line 74
    .line 75
    const-string v25, "StorefrontHeader"

    .line 76
    .line 77
    const-string v26, "TargetIdentifier"

    .line 78
    .line 79
    const-string v27, "TargetType"

    .line 80
    .line 81
    const-string v28, "TimePoint"

    .line 82
    .line 83
    const-string v29, "TimezoneOffset"

    .line 84
    .line 85
    const-string v30, "Topic"

    .line 86
    .line 87
    filled-new-array/range {v3 .. v32}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_0

    .line 104
    .line 105
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    check-cast v2, Ljava/lang/String;

    .line 110
    .line 111
    const-string v3, "AMSCore::MetricsEventKeys::"

    .line 112
    .line 113
    invoke-static {v3, v2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    filled-new-array {v3}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v0, v3}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const-string v4, "MetricsEventKeys"

    .line 126
    .line 127
    invoke-static {v4, v2}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    filled-new-array {v2}, [Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v3, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_0
    return-void
.end method

.method public static final generateMetricsIdentifier(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "AMSCore::MetricsIdentifierKey"

    .line 7
    .line 8
    filled-new-array {v0}, [Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "MetricsIdentifierKeyBinding"

    .line 21
    .line 22
    filled-new-array {v1}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 27
    .line 28
    .line 29
    const-string v0, "IMetricsIdentifierProvider"

    .line 30
    .line 31
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 32
    .line 33
    .line 34
    const-string v1, "std::shared_ptr<AMSCore::IMetricsIdentifierProvider>"

    .line 35
    .line 36
    filled-new-array {v1}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    const-string v2, "@SharedPtr"

    .line 45
    .line 46
    filled-new-array {v2}, [Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    filled-new-array {v0}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v1, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    const-string v0, "AMSCore::IMetricsIdentifierProvider::makeDefault"

    .line 62
    .line 63
    filled-new-array {v0}, [Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 72
    .line 73
    .line 74
    const-string v0, "AMSCore::IMetricsIdentifierProvider::MetricsIdentifier"

    .line 75
    .line 76
    filled-new-array {v0}, [Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v1, "@StdString"

    .line 85
    .line 86
    filled-new-array {v1}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const-string v1, "String"

    .line 95
    .line 96
    filled-new-array {v1}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 101
    .line 102
    .line 103
    const-string v0, "AMSCore::IMetricsIdentifierProvider::getMetricsIdentifier"

    .line 104
    .line 105
    filled-new-array {v0}, [Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    const-string v0, "@ByVal @NoException(true) public native StringTask getMetricsIdentifier(@ByVal MetricsIdentifierKeyBinding key);"

    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public static final generateMetricsProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 15

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "IMetricsProvider"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateMetricsKt;->generateMetricsEventKeys(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "AMSCore::IMetricsProvider::auto"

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
    const-string v1, "String"

    .line 25
    .line 26
    filled-new-array {v1}, [Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v2, "@StdString"

    .line 35
    .line 36
    filled-new-array {v2}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 41
    .line 42
    .line 43
    const-string v0, "AMSCore::LoadURLMetricsEvent::auto"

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
    filled-new-array {v1}, [Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    filled-new-array {v2}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 66
    .line 67
    .line 68
    const-string v0, "AMSCore::MetricsLoggingEvent::auto"

    .line 69
    .line 70
    filled-new-array {v0}, [Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    filled-new-array {v1}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    filled-new-array {v2}, [Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 91
    .line 92
    .line 93
    const-string v0, "AMSCore::MetricsLoggingSubsystems::auto"

    .line 94
    .line 95
    filled-new-array {v0}, [Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    filled-new-array {v1}, [Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    filled-new-array {v2}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    const-string v0, "AMSCore::OptionalRef<const std::string>"

    .line 119
    .line 120
    filled-new-array {v0}, [Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const-string v3, "BytePointer"

    .line 129
    .line 130
    filled-new-array {v3}, [Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    const-string v3, "@OptionalRef"

    .line 139
    .line 140
    filled-new-array {v3}, [Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 145
    .line 146
    .line 147
    const-string v0, "IDeviceInfo::PlatformVersion"

    .line 148
    .line 149
    const-string v3, "IDeviceInfo::Platform"

    .line 150
    .line 151
    const-string v4, "AMSCore::IDeviceInfo::PlatformVersion"

    .line 152
    .line 153
    filled-new-array {v4, v0, v3}, [Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    filled-new-array {v1}, [Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    filled-new-array {v2}, [Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 174
    .line 175
    .line 176
    new-instance v9, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 177
    .line 178
    const-string v0, "AMSCore::IMetricsProvider"

    .line 179
    .line 180
    invoke-direct {v9, v0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    const-string v0, "Expected<std::shared_ptr<AMSCore::IMetricsProvider> >"

    .line 184
    .line 185
    filled-new-array {v0}, [Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v12

    .line 189
    const/16 v13, 0xd0

    .line 190
    .line 191
    const/4 v14, 0x0

    .line 192
    const-string v4, "std::shared_ptr<AMSCore::IMetricsProvider>"

    .line 193
    .line 194
    const-string v5, "IMetricsProvider"

    .line 195
    .line 196
    const-string v6, "IMetricsProvider"

    .line 197
    .line 198
    const-string v7, "IMetricsProvider"

    .line 199
    .line 200
    const/4 v8, 0x0

    .line 201
    const/4 v10, 0x0

    .line 202
    const/4 v11, 0x0

    .line 203
    move-object v3, p0

    .line 204
    invoke-static/range {v3 .. v14}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    const-string p0, "AMSCore::IMetricsProvider::Event"

    .line 208
    .line 209
    const-string v0, "IMetricsProvider::Event"

    .line 210
    .line 211
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    const-string v0, "IMetricsProvider.Event"

    .line 220
    .line 221
    filled-new-array {v0}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 230
    .line 231
    .line 232
    const-string p0, "AMSCore::IMetricsProvider::Event::lockSession"

    .line 233
    .line 234
    filled-new-array {p0}, [Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 239
    .line 240
    .line 241
    move-result-object p0

    .line 242
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 243
    .line 244
    .line 245
    const-string p0, "AMSCore::LoadURLMetricsEvent"

    .line 246
    .line 247
    filled-new-array {p0}, [Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 252
    .line 253
    .line 254
    move-result-object p0

    .line 255
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 256
    .line 257
    .line 258
    const-string p0, "std::unique_ptr<AMSCore::IMetricsProvider::Event>"

    .line 259
    .line 260
    filled-new-array {p0}, [Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p0

    .line 264
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 265
    .line 266
    .line 267
    move-result-object p0

    .line 268
    const-string v0, "@StdMove"

    .line 269
    .line 270
    filled-new-array {v0}, [Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 275
    .line 276
    .line 277
    move-result-object p0

    .line 278
    const-string v0, "EventUPtr"

    .line 279
    .line 280
    filled-new-array {v0}, [Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 285
    .line 286
    .line 287
    const-string p0, "const std::vector<std::unique_ptr<AMSCore::IMetricsProvider::Event> >"

    .line 288
    .line 289
    const-string v0, "std::vector<std::unique_ptr<AMSCore::IMetricsProvider::Event> >"

    .line 290
    .line 291
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object p0

    .line 295
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 296
    .line 297
    .line 298
    move-result-object p0

    .line 299
    const-string v0, "public native void reserve(@Cast(\"size_t\") long i);\npublic native void emplace_back(@ByRef(true) EventUPtr event);"

    .line 300
    .line 301
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 302
    .line 303
    .line 304
    move-result-object p0

    .line 305
    const-string v0, "MetricsVector"

    .line 306
    .line 307
    filled-new-array {v0}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    const-string v0, "@ByRef(true)"

    .line 316
    .line 317
    filled-new-array {v0}, [Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 322
    .line 323
    .line 324
    move-result-object p0

    .line 325
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 326
    .line 327
    .line 328
    const-string p0, "std::optional<std::string>"

    .line 329
    .line 330
    filled-new-array {p0}, [Ljava/lang/String;

    .line 331
    .line 332
    .line 333
    move-result-object p0

    .line 334
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 335
    .line 336
    .line 337
    move-result-object p0

    .line 338
    filled-new-array {v1}, [Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 343
    .line 344
    .line 345
    move-result-object p0

    .line 346
    const-string v0, "@OptionalStringAdapter"

    .line 347
    .line 348
    const-string v1, "@androidx.annotation.Nullable"

    .line 349
    .line 350
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 355
    .line 356
    .line 357
    const-string p0, "AMSCore::IDeviceInfo"

    .line 358
    .line 359
    filled-new-array {p0}, [Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object p0

    .line 363
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 364
    .line 365
    .line 366
    move-result-object p0

    .line 367
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 368
    .line 369
    .line 370
    const-string p0, "AMSCore::FinanceMetricsEvent::extractMetricEvent"

    .line 371
    .line 372
    filled-new-array {p0}, [Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 381
    .line 382
    .line 383
    const-string p0, "AMSCore::MetricsLogLevel"

    .line 384
    .line 385
    filled-new-array {p0}, [Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object p0

    .line 389
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 390
    .line 391
    .line 392
    move-result-object p0

    .line 393
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    const-string v0, "byte"

    .line 398
    .line 399
    filled-new-array {v0}, [Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 404
    .line 405
    .line 406
    move-result-object p0

    .line 407
    const-string v0, "@Cast(\"AMSCore::MetricsLogLevel\")"

    .line 408
    .line 409
    filled-new-array {v0}, [Ljava/lang/String;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 414
    .line 415
    .line 416
    const-string p0, "AMSCore::MetricsLoggingEvent"

    .line 417
    .line 418
    filled-new-array {p0}, [Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object p0

    .line 422
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 423
    .line 424
    .line 425
    move-result-object p0

    .line 426
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 427
    .line 428
    .line 429
    const-string p0, "std::pair<AMSCore::TimePoint, AMSCore::AnyMap>"

    .line 430
    .line 431
    filled-new-array {p0}, [Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object p0

    .line 435
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 436
    .line 437
    .line 438
    move-result-object p0

    .line 439
    const-string v0, "TimePointAnyMapPair"

    .line 440
    .line 441
    filled-new-array {v0}, [Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 446
    .line 447
    .line 448
    const-string p0, "std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >"

    .line 449
    .line 450
    const-string v0, "const std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >"

    .line 451
    .line 452
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object p0

    .line 456
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 457
    .line 458
    .line 459
    move-result-object p0

    .line 460
    const-string v0, "TimePointAnyMapPairVector"

    .line 461
    .line 462
    filled-new-array {v0}, [Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v0

    .line 466
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 467
    .line 468
    .line 469
    const-string p0, "AMSCore::MetricsLoggingEvent::withLogLevel"

    .line 470
    .line 471
    filled-new-array {p0}, [Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object p0

    .line 475
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 476
    .line 477
    .line 478
    move-result-object p0

    .line 479
    const-string v0, "@ByRef public native MetricsLoggingEvent withLogLevel(@Cast(\"AMSCore::MetricsLogLevel\") byte logLevel);"

    .line 480
    .line 481
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 482
    .line 483
    .line 484
    const-string p0, "AMSCore::MetricsLoggingEvent::withBreadcrumbs"

    .line 485
    .line 486
    filled-new-array {p0}, [Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object p0

    .line 490
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 491
    .line 492
    .line 493
    move-result-object p0

    .line 494
    const-string v0, "@ByRef public native MetricsLoggingEvent withBreadcrumbs(@ByVal TimePointAnyMapPairVector breadcrumbs);"

    .line 495
    .line 496
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 497
    .line 498
    .line 499
    return-void
.end method

.method public static final generateProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;
    .locals 3

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "provider"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v1, "AMSCore::Interface<"

    .line 14
    .line 15
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/16 v1, 0x3e

    .line 19
    .line 20
    invoke-static {v0, p1, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "AMSCore::Interface<AMSCore::"

    .line 25
    .line 26
    invoke-static {v1, v2, p1}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const-string v2, "Pointer"

    .line 39
    .line 40
    filled-new-array {v2}, [Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 45
    .line 46
    .line 47
    const-string v0, "AMSCore::ServiceProvider<"

    .line 48
    .line 49
    invoke-static {v1, v0, p1}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v2, "AMSCore::ServiceProvider<AMSCore::"

    .line 54
    .line 55
    invoke-static {v1, v2, p1}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-string v2, "ServiceProvider"

    .line 68
    .line 69
    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    filled-new-array {v2}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 86
    .line 87
    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    const-string v2, "AMSCore::AsyncServiceProvider<"

    .line 91
    .line 92
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const-string v2, "AMSCore::AsyncServiceProvider<AMSCore::"

    .line 106
    .line 107
    invoke-static {v1, v2, p1}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const-string v1, "AsyncServiceProvider"

    .line 120
    .line 121
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    filled-new-array {v1}, [Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 138
    .line 139
    .line 140
    const-string v0, "AMSCore::"

    .line 141
    .line 142
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    filled-new-array {v0}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    filled-new-array {p1}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    const-string p1, "purify(...)"

    .line 171
    .line 172
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    return-object p0
.end method
