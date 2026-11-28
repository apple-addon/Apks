.class public final Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u000c\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u0008\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\t\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\n\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\u000c\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000c\u0010\r\u001a\u00020\u0001*\u00020\u0002H\u0002\u00a8\u0006\u000e"
    }
    d2 = {
        "generateWebContainers",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;",
        "generateJSAccountOption",
        "generateWebAppearance",
        "generateWebJSDataProvider",
        "generateWebClientContext",
        "generateViewFactory",
        "generateWebActionRegistry",
        "generateView",
        "generateWebView",
        "generateWebHandler",
        "generateIWindow",
        "generateNavigationController",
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
.method private static final generateIWindow(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string v0, "AMSCore::IWindow"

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
    const-string v0, "AMSCore::AndroidWindow"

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
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    const-string v0, "AMSCore::AndroidWindow::AndroidWindow"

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
    const-string v1, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWindow>\")"

    .line 38
    .line 39
    const-string v2, "@SharedPtr"

    .line 40
    .line 41
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 46
    .line 47
    .line 48
    const-string v0, "AMSCore::IWindowScene"

    .line 49
    .line 50
    filled-new-array {v0}, [Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 59
    .line 60
    .line 61
    const-string v0, "std::shared_ptr<AMSCore::IWindowScene>"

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
    const-string v1, "@Cast({\"\", \"std::shared_ptr<AMSCore::IWindowScene>\"})"

    .line 72
    .line 73
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-string v1, "IWindowScene"

    .line 82
    .line 83
    filled-new-array {v1}, [Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 88
    .line 89
    .line 90
    const-string v0, "AMSCore::IWindowScene::getSessionPersistentIdentifier"

    .line 91
    .line 92
    filled-new-array {v0}, [Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v1, "@Virtual(true) @Cast({\"\", \"std::string\"}) @StdString\n             public native String getSessionPersistentIdentifier();"

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 103
    .line 104
    .line 105
    const-string v0, "AMSCore::AndroidWindowScene"

    .line 106
    .line 107
    filled-new-array {v0}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 116
    .line 117
    .line 118
    const-string v0, "AMSCore::AndroidWindowScene::AndroidWindowScene"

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
    move-result-object p0

    .line 128
    const-string v0, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWindowScene>\")"

    .line 129
    .line 130
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 135
    .line 136
    .line 137
    return-void
.end method

.method private static final generateJSAccountOption(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 13

    .line 1
    const-string v0, "AMSCore::JSAccountOption"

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
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 16
    .line 17
    .line 18
    const-string v0, "AMSCore::JSAccountOption::JSAccountOption"

    .line 19
    .line 20
    filled-new-array {v0}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 29
    .line 30
    .line 31
    const-string v0, "AMSKit/Core/Web Containers/JSAccountOption.hpp"

    .line 32
    .line 33
    filled-new-array {v0}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const-string v1, ".*explicit JSAccountOption.*"

    .line 42
    .line 43
    filled-new-array {v1}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->linePatterns([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    .line 54
    const/16 v11, 0x1fe

    .line 55
    .line 56
    const/4 v12, 0x0

    .line 57
    const-string v2, "AMSCore::JSAccountOption"

    .line 58
    .line 59
    const/4 v3, 0x0

    .line 60
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v6, 0x0

    .line 63
    const/4 v7, 0x0

    .line 64
    const/4 v8, 0x0

    .line 65
    const/4 v9, 0x0

    .line 66
    const/4 v10, 0x0

    .line 67
    move-object v1, p0

    .line 68
    invoke-static/range {v1 .. v12}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method private static final generateNavigationController(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 2

    .line 1
    const-string v0, "std::enable_shared_from_this<NavigationController>"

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
    const-string v1, "Pointer"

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
    const-string v0, "AMSCore::NavigationController::getViewControllers"

    .line 21
    .line 22
    filled-new-array {v0}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 31
    .line 32
    .line 33
    const-string v0, "AMSCore::NavigationController::popToRootViewController"

    .line 34
    .line 35
    filled-new-array {v0}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 44
    .line 45
    .line 46
    const-string v0, "AMSCore::NavigationController::popToViewController"

    .line 47
    .line 48
    filled-new-array {v0}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 57
    .line 58
    .line 59
    const-string v0, "AMSCore::NavigationController::popViewController"

    .line 60
    .line 61
    filled-new-array {v0}, [Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 70
    .line 71
    .line 72
    const-string v0, "AMSCore::NavigationController::observeDismissed"

    .line 73
    .line 74
    filled-new-array {v0}, [Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 83
    .line 84
    .line 85
    const-string v0, "AMSCore::NavigationController::loadView"

    .line 86
    .line 87
    filled-new-array {v0}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 96
    .line 97
    .line 98
    const-string v0, "AMSCore::NavigationController::setViewControllers"

    .line 99
    .line 100
    filled-new-array {v0}, [Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 109
    .line 110
    .line 111
    const-string v0, "AMSCore::NavigationController::make"

    .line 112
    .line 113
    filled-new-array {v0}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method private static final generateView(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string v0, "AMSCore::UserInterfaceStyle"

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
    move-result-object v0

    .line 15
    const-string v1, "@Cast(\"AMSCore::UserInterfaceStyle\")"

    .line 16
    .line 17
    filled-new-array {v1}, [Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "byte"

    .line 26
    .line 27
    filled-new-array {v1}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 32
    .line 33
    .line 34
    const-string v0, "std::shared_ptr<AMSCore::IViewColor>"

    .line 35
    .line 36
    filled-new-array {v0}, [Ljava/lang/String;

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
    const-string v1, "@Cast({\"\", \"std::shared_ptr<AMSCore::IViewColor>\"})"

    .line 45
    .line 46
    const-string v2, "@SharedPtr"

    .line 47
    .line 48
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v1, "IViewColor"

    .line 57
    .line 58
    filled-new-array {v1}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    const-string v0, "AMSCore::IViewColor::getRGBHexString"

    .line 66
    .line 67
    filled-new-array {v0}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const-string v1, "\n            @Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getRGBHexString();\n            "

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    const-string v0, "AMSCore::IView::setUserInterfaceStyle"

    .line 81
    .line 82
    filled-new-array {v0}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const-string v1, "@Virtual(true) public native void\nsetUserInterfaceStyle(\n    @Cast({\"AMSCore::UserInterfaceStyle\", \"AMSCore::UserInterfaceStyle\"})\n    byte style\n);"

    .line 91
    .line 92
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 93
    .line 94
    .line 95
    const-string v0, "AMSCore::IView::addSubview"

    .line 96
    .line 97
    filled-new-array {v0}, [Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const-string v1, "@Virtual(true) @NoException(true)\npublic native void addSubview(@Const @SharedPtr @ByRef @Cast({\"\", \"const std::shared_ptr<AMSCore::IView> &\"}) IView subview);"

    .line 106
    .line 107
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 108
    .line 109
    .line 110
    const-string v0, "AMSCore::IView::removeFromSuperview"

    .line 111
    .line 112
    filled-new-array {v0}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    const-string v1, "@Virtual(true) @NoException(true)\npublic native void removeFromSuperview();"

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 123
    .line 124
    .line 125
    const-string v0, "AMSCore::IView::bringSubviewToFront"

    .line 126
    .line 127
    filled-new-array {v0}, [Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    const-string v1, "@Virtual(true) @NoException(true)\npublic native void bringSubviewToFront(@Const @SharedPtr @ByRef @Cast({\"\", \"const std::shared_ptr<AMSCore::IView> &\"}) IView subview);"

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 138
    .line 139
    .line 140
    const-string v0, "AMSCore::IView::setBackgroundColor"

    .line 141
    .line 142
    filled-new-array {v0}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    const-string v1, "@Virtual(true) @NoException(true)\npublic native void setBackgroundColor(@Const @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IViewColor> &\"}) @ByRef IViewColor color);"

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 153
    .line 154
    .line 155
    const-string v0, "AMSCore::AndroidView"

    .line 156
    .line 157
    filled-new-array {v0}, [Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 166
    .line 167
    .line 168
    const-string v0, "AMSCore::AndroidView::AndroidView"

    .line 169
    .line 170
    filled-new-array {v0}, [Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const-string v1, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidView>\")"

    .line 179
    .line 180
    filled-new-array {v2, v1}, [Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 185
    .line 186
    .line 187
    const-string v0, "AMSCore::AndroidViewColor"

    .line 188
    .line 189
    filled-new-array {v0}, [Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 198
    .line 199
    .line 200
    const-string v0, "AMSCore::AndroidViewColor::AndroidViewColor"

    .line 201
    .line 202
    filled-new-array {v0}, [Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    const-string v0, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidViewColor>\")"

    .line 211
    .line 212
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 217
    .line 218
    .line 219
    return-void
.end method

.method private static final generateViewFactory(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "AMSCore::AndroidViewFactory"

    .line 4
    .line 5
    filled-new-array {v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 14
    .line 15
    .line 16
    const-string v1, "AMSCore::AndroidViewFactory::AndroidViewFactory"

    .line 17
    .line 18
    filled-new-array {v1}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidViewFactory>\")"

    .line 27
    .line 28
    const-string v14, "@SharedPtr"

    .line 29
    .line 30
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 35
    .line 36
    .line 37
    const-string v15, "AMSCore::IActivityIndicatorView"

    .line 38
    .line 39
    filled-new-array {v15}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 48
    .line 49
    .line 50
    const-string v16, "AMSCore::IBarButtonItem"

    .line 51
    .line 52
    filled-new-array/range {v16 .. v16}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 61
    .line 62
    .line 63
    const-string v1, "AMSCore::IButton"

    .line 64
    .line 65
    filled-new-array {v1}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 74
    .line 75
    .line 76
    const-string v1, "AMSCore::IControl"

    .line 77
    .line 78
    filled-new-array {v1}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 87
    .line 88
    .line 89
    const-string v1, "AMSCore::IErrorView"

    .line 90
    .line 91
    filled-new-array {v1}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 100
    .line 101
    .line 102
    const-string v1, "AMSCore::ILabel"

    .line 103
    .line 104
    filled-new-array {v1}, [Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 113
    .line 114
    .line 115
    const-string v1, "AMSCore::IMessageLoadingView"

    .line 116
    .line 117
    filled-new-array {v1}, [Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 126
    .line 127
    .line 128
    const-string v17, "AMSCore::INavigationBar"

    .line 129
    .line 130
    filled-new-array/range {v17 .. v17}, [Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 139
    .line 140
    .line 141
    const-string v1, "AMSCore::ISandboxedWebView"

    .line 142
    .line 143
    filled-new-array {v1}, [Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 152
    .line 153
    .line 154
    const-string v1, "AMSCore::ISandboxedWebViewHandler"

    .line 155
    .line 156
    filled-new-array {v1}, [Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 165
    .line 166
    .line 167
    const-string v1, "AMSCore::INavigationView"

    .line 168
    .line 169
    filled-new-array {v1}, [Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 178
    .line 179
    .line 180
    const-string v1, "AMSCore::IView"

    .line 181
    .line 182
    filled-new-array {v1}, [Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 191
    .line 192
    .line 193
    const-string v1, "AMSCore::IViewColor"

    .line 194
    .line 195
    filled-new-array {v1}, [Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 204
    .line 205
    .line 206
    const-string v1, "AMSCore::IViewFactory"

    .line 207
    .line 208
    filled-new-array {v1}, [Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 217
    .line 218
    .line 219
    const-string v1, "AMSCore::IWebCameraReaderInfoView"

    .line 220
    .line 221
    filled-new-array {v1}, [Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 230
    .line 231
    .line 232
    const-string v1, "AMSCore::IWebSnapshotView"

    .line 233
    .line 234
    filled-new-array {v1}, [Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 243
    .line 244
    .line 245
    const-string v2, "AMSCore::IWebHandler"

    .line 246
    .line 247
    filled-new-array {v2}, [Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v2

    .line 251
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 256
    .line 257
    .line 258
    const-string v2, "AMSCore::IWebView"

    .line 259
    .line 260
    filled-new-array {v2}, [Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 269
    .line 270
    .line 271
    const-string v2, "AMSCore::IWebContainerView"

    .line 272
    .line 273
    filled-new-array {v2}, [Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v2

    .line 277
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 282
    .line 283
    .line 284
    const-string v2, "std::shared_ptr<AMSCore::IActivityIndicatorView>"

    .line 285
    .line 286
    filled-new-array {v2}, [Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v2

    .line 290
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IActivityIndicatorView>\"})"

    .line 295
    .line 296
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v3

    .line 300
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    const-string v3, "IActivityIndicatorView"

    .line 305
    .line 306
    filled-new-array {v3}, [Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 311
    .line 312
    .line 313
    const-string v2, "std::shared_ptr<AMSCore::IBarButtonItem>"

    .line 314
    .line 315
    filled-new-array {v2}, [Ljava/lang/String;

    .line 316
    .line 317
    .line 318
    move-result-object v2

    .line 319
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 320
    .line 321
    .line 322
    move-result-object v2

    .line 323
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})"

    .line 324
    .line 325
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v3

    .line 329
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    const-string v3, "IBarButtonItem"

    .line 334
    .line 335
    filled-new-array {v3}, [Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 340
    .line 341
    .line 342
    const-string v2, "std::shared_ptr<AMSCore::IButton>"

    .line 343
    .line 344
    filled-new-array {v2}, [Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 349
    .line 350
    .line 351
    move-result-object v2

    .line 352
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IButton>\"})"

    .line 353
    .line 354
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v3

    .line 358
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 359
    .line 360
    .line 361
    move-result-object v2

    .line 362
    const-string v3, "IButton"

    .line 363
    .line 364
    filled-new-array {v3}, [Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 369
    .line 370
    .line 371
    const-string v2, "std::shared_ptr<AMSCore::IControl>"

    .line 372
    .line 373
    filled-new-array {v2}, [Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object v2

    .line 377
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IControl>\"})"

    .line 382
    .line 383
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 388
    .line 389
    .line 390
    move-result-object v2

    .line 391
    const-string v3, "IControl"

    .line 392
    .line 393
    filled-new-array {v3}, [Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 398
    .line 399
    .line 400
    const-string v2, "std::shared_ptr<AMSCore::IErrorView>"

    .line 401
    .line 402
    filled-new-array {v2}, [Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v2

    .line 406
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IErrorView>\"})"

    .line 411
    .line 412
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 417
    .line 418
    .line 419
    move-result-object v2

    .line 420
    const-string v3, "IErrorView"

    .line 421
    .line 422
    filled-new-array {v3}, [Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 427
    .line 428
    .line 429
    const-string v2, "std::shared_ptr<AMSCore::ILabel>"

    .line 430
    .line 431
    filled-new-array {v2}, [Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v2

    .line 435
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 436
    .line 437
    .line 438
    move-result-object v2

    .line 439
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::ILabel>\"})"

    .line 440
    .line 441
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    const-string v3, "ILabel"

    .line 450
    .line 451
    filled-new-array {v3}, [Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object v3

    .line 455
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 456
    .line 457
    .line 458
    const-string v2, "std::shared_ptr<AMSCore::IMessageLoadingView>"

    .line 459
    .line 460
    filled-new-array {v2}, [Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 465
    .line 466
    .line 467
    move-result-object v2

    .line 468
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IMessageLoadingView>\"})"

    .line 469
    .line 470
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object v3

    .line 474
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 475
    .line 476
    .line 477
    move-result-object v2

    .line 478
    const-string v3, "IMessageLoadingView"

    .line 479
    .line 480
    filled-new-array {v3}, [Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v3

    .line 484
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 485
    .line 486
    .line 487
    const-string v2, "std::shared_ptr<AMSCore::INavigationBar>"

    .line 488
    .line 489
    filled-new-array {v2}, [Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 494
    .line 495
    .line 496
    move-result-object v2

    .line 497
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationBar>\"})"

    .line 498
    .line 499
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v3

    .line 503
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 504
    .line 505
    .line 506
    move-result-object v2

    .line 507
    const-string v3, "INavigationBar"

    .line 508
    .line 509
    filled-new-array {v3}, [Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v3

    .line 513
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 514
    .line 515
    .line 516
    const-string v2, "std::shared_ptr<AMSCore::INavigationView>"

    .line 517
    .line 518
    filled-new-array {v2}, [Ljava/lang/String;

    .line 519
    .line 520
    .line 521
    move-result-object v2

    .line 522
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationView>\"})"

    .line 527
    .line 528
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v3

    .line 532
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    const-string v3, "INavigationView"

    .line 537
    .line 538
    filled-new-array {v3}, [Ljava/lang/String;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 543
    .line 544
    .line 545
    const-string v2, "AMSCore::AndroidSandboxedWebHandler"

    .line 546
    .line 547
    filled-new-array {v2}, [Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 552
    .line 553
    .line 554
    move-result-object v2

    .line 555
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 556
    .line 557
    .line 558
    const-string v2, "AMSCore::AndroidSandboxedWebHandler::AndroidSandboxedWebHandler"

    .line 559
    .line 560
    filled-new-array {v2}, [Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v2

    .line 564
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 565
    .line 566
    .line 567
    move-result-object v2

    .line 568
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 569
    .line 570
    .line 571
    const-string v2, "AMSCore::AndroidSandboxedWebHandler::getTarget"

    .line 572
    .line 573
    filled-new-array {v2}, [Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v2

    .line 577
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 578
    .line 579
    .line 580
    move-result-object v2

    .line 581
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 582
    .line 583
    .line 584
    const-string v2, "std::weak_ptr<AMSCore::ISandboxedWebHandler>"

    .line 585
    .line 586
    filled-new-array {v2}, [Ljava/lang/String;

    .line 587
    .line 588
    .line 589
    move-result-object v2

    .line 590
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 591
    .line 592
    .line 593
    move-result-object v2

    .line 594
    const-string v3, "@Cast({\"\", \"std::weak_ptr<AMSCore::ISandboxedWebHandler>\"})"

    .line 595
    .line 596
    const-string v4, "@WeakHandle"

    .line 597
    .line 598
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v3

    .line 602
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    const-string v3, "AndroidSandboxedWebHandler"

    .line 607
    .line 608
    filled-new-array {v3}, [Ljava/lang/String;

    .line 609
    .line 610
    .line 611
    move-result-object v3

    .line 612
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 613
    .line 614
    .line 615
    const-string v2, "std::shared_ptr<AMSCore::ISandboxedWebView>"

    .line 616
    .line 617
    filled-new-array {v2}, [Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v2

    .line 621
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 622
    .line 623
    .line 624
    move-result-object v2

    .line 625
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::ISandboxedWebView>\"})"

    .line 626
    .line 627
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v3

    .line 631
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 632
    .line 633
    .line 634
    move-result-object v2

    .line 635
    const-string v3, "ISandboxedWebView"

    .line 636
    .line 637
    filled-new-array {v3}, [Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v3

    .line 641
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 642
    .line 643
    .line 644
    const-string v2, "std::shared_ptr<AMSCore::IView>"

    .line 645
    .line 646
    filled-new-array {v2}, [Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v2

    .line 650
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 651
    .line 652
    .line 653
    move-result-object v2

    .line 654
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"})"

    .line 655
    .line 656
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v3

    .line 660
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 661
    .line 662
    .line 663
    move-result-object v2

    .line 664
    const-string v3, "IView"

    .line 665
    .line 666
    filled-new-array {v3}, [Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v3

    .line 670
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 671
    .line 672
    .line 673
    const-string v2, "AMSCore::AndroidViewEvents"

    .line 674
    .line 675
    filled-new-array {v2}, [Ljava/lang/String;

    .line 676
    .line 677
    .line 678
    move-result-object v2

    .line 679
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 680
    .line 681
    .line 682
    move-result-object v2

    .line 683
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 684
    .line 685
    .line 686
    const-string v2, "AMSCore::AndroidViewEvents::AndroidViewEvents"

    .line 687
    .line 688
    filled-new-array {v2}, [Ljava/lang/String;

    .line 689
    .line 690
    .line 691
    move-result-object v2

    .line 692
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 693
    .line 694
    .line 695
    move-result-object v2

    .line 696
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 697
    .line 698
    .line 699
    const-string v2, "AMSCore::AndroidViewEvents::getEvents"

    .line 700
    .line 701
    filled-new-array {v2}, [Ljava/lang/String;

    .line 702
    .line 703
    .line 704
    move-result-object v2

    .line 705
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 706
    .line 707
    .line 708
    move-result-object v2

    .line 709
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 710
    .line 711
    .line 712
    const-string v2, "std::weak_ptr<AMSCore::IViewEvents>"

    .line 713
    .line 714
    filled-new-array {v2}, [Ljava/lang/String;

    .line 715
    .line 716
    .line 717
    move-result-object v2

    .line 718
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 719
    .line 720
    .line 721
    move-result-object v2

    .line 722
    const-string v3, "@Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"})"

    .line 723
    .line 724
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v3

    .line 728
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 729
    .line 730
    .line 731
    move-result-object v2

    .line 732
    const-string v3, "AndroidViewEvents"

    .line 733
    .line 734
    filled-new-array {v3}, [Ljava/lang/String;

    .line 735
    .line 736
    .line 737
    move-result-object v3

    .line 738
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 739
    .line 740
    .line 741
    const-string v2, "std::shared_ptr<AMSCore::IViewFactory>"

    .line 742
    .line 743
    filled-new-array {v2}, [Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v2

    .line 747
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 748
    .line 749
    .line 750
    move-result-object v2

    .line 751
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IViewFactory>\"})"

    .line 752
    .line 753
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v3

    .line 757
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 758
    .line 759
    .line 760
    move-result-object v2

    .line 761
    const-string v3, "IViewFactory"

    .line 762
    .line 763
    filled-new-array {v3}, [Ljava/lang/String;

    .line 764
    .line 765
    .line 766
    move-result-object v3

    .line 767
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 768
    .line 769
    .line 770
    const-string v2, "std::shared_ptr<AMSCore::IWebCameraReaderInfoView>"

    .line 771
    .line 772
    filled-new-array {v2}, [Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    move-result-object v2

    .line 776
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 777
    .line 778
    .line 779
    move-result-object v2

    .line 780
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebCameraReaderInfoView>\"})"

    .line 781
    .line 782
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 783
    .line 784
    .line 785
    move-result-object v3

    .line 786
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 787
    .line 788
    .line 789
    move-result-object v2

    .line 790
    const-string v3, "IWebCameraReaderInfoView"

    .line 791
    .line 792
    filled-new-array {v3}, [Ljava/lang/String;

    .line 793
    .line 794
    .line 795
    move-result-object v3

    .line 796
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 797
    .line 798
    .line 799
    const-string v2, "std::shared_ptr<AMSCore::IWebSnapshotView>"

    .line 800
    .line 801
    filled-new-array {v2}, [Ljava/lang/String;

    .line 802
    .line 803
    .line 804
    move-result-object v2

    .line 805
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 806
    .line 807
    .line 808
    move-result-object v2

    .line 809
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebSnapshotView>\"})"

    .line 810
    .line 811
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 812
    .line 813
    .line 814
    move-result-object v3

    .line 815
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 816
    .line 817
    .line 818
    move-result-object v2

    .line 819
    const-string v3, "IWebSnapshotView"

    .line 820
    .line 821
    filled-new-array {v3}, [Ljava/lang/String;

    .line 822
    .line 823
    .line 824
    move-result-object v3

    .line 825
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 826
    .line 827
    .line 828
    const-string v2, "std::shared_ptr<AMSCore::IWebView>"

    .line 829
    .line 830
    filled-new-array {v2}, [Ljava/lang/String;

    .line 831
    .line 832
    .line 833
    move-result-object v2

    .line 834
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 835
    .line 836
    .line 837
    move-result-object v2

    .line 838
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"})"

    .line 839
    .line 840
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 845
    .line 846
    .line 847
    move-result-object v2

    .line 848
    const-string v3, "IWebView"

    .line 849
    .line 850
    filled-new-array {v3}, [Ljava/lang/String;

    .line 851
    .line 852
    .line 853
    move-result-object v3

    .line 854
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 855
    .line 856
    .line 857
    const-string v2, "std::shared_ptr<AMSCore::IWebContainerView>"

    .line 858
    .line 859
    filled-new-array {v2}, [Ljava/lang/String;

    .line 860
    .line 861
    .line 862
    move-result-object v2

    .line 863
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 864
    .line 865
    .line 866
    move-result-object v2

    .line 867
    const-string v3, "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebContainerView>\"})"

    .line 868
    .line 869
    filled-new-array {v14, v3}, [Ljava/lang/String;

    .line 870
    .line 871
    .line 872
    move-result-object v3

    .line 873
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 874
    .line 875
    .line 876
    move-result-object v2

    .line 877
    const-string v3, "IWebContainerView"

    .line 878
    .line 879
    filled-new-array {v3}, [Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v3

    .line 883
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 884
    .line 885
    .line 886
    const-string v2, "AMSCore::ViewOffset"

    .line 887
    .line 888
    filled-new-array {v2}, [Ljava/lang/String;

    .line 889
    .line 890
    .line 891
    move-result-object v2

    .line 892
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 893
    .line 894
    .line 895
    move-result-object v2

    .line 896
    const-string v3, "double"

    .line 897
    .line 898
    filled-new-array {v3}, [Ljava/lang/String;

    .line 899
    .line 900
    .line 901
    move-result-object v3

    .line 902
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaNames([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 903
    .line 904
    .line 905
    const-string v18, "AMSCore::IBarButtonItem::getTitle"

    .line 906
    .line 907
    filled-new-array/range {v18 .. v18}, [Ljava/lang/String;

    .line 908
    .line 909
    .line 910
    move-result-object v2

    .line 911
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 912
    .line 913
    .line 914
    move-result-object v2

    .line 915
    const-string v3, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getTitle();"

    .line 916
    .line 917
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 918
    .line 919
    .line 920
    const-string v2, "AMSCore::IBarButtonItem::setTitle"

    .line 921
    .line 922
    filled-new-array {v2}, [Ljava/lang/String;

    .line 923
    .line 924
    .line 925
    move-result-object v2

    .line 926
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 927
    .line 928
    .line 929
    move-result-object v2

    .line 930
    const-string v4, "@Virtual(true) public native void setTitle(@Const @StdString String title);"

    .line 931
    .line 932
    invoke-virtual {v2, v4}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 933
    .line 934
    .line 935
    const-string v2, "AMSCore::IButton::getTitle"

    .line 936
    .line 937
    filled-new-array {v2}, [Ljava/lang/String;

    .line 938
    .line 939
    .line 940
    move-result-object v2

    .line 941
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 942
    .line 943
    .line 944
    move-result-object v2

    .line 945
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 946
    .line 947
    .line 948
    const-string v2, "AMSCore::IButton::setTitle"

    .line 949
    .line 950
    filled-new-array {v2}, [Ljava/lang/String;

    .line 951
    .line 952
    .line 953
    move-result-object v2

    .line 954
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 955
    .line 956
    .line 957
    move-result-object v2

    .line 958
    invoke-virtual {v2, v4}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 959
    .line 960
    .line 961
    const-string v2, "AMSCore::IErrorView::getButtonTitle"

    .line 962
    .line 963
    filled-new-array {v2}, [Ljava/lang/String;

    .line 964
    .line 965
    .line 966
    move-result-object v2

    .line 967
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 968
    .line 969
    .line 970
    move-result-object v2

    .line 971
    const-string v5, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getButtonTitle();"

    .line 972
    .line 973
    invoke-virtual {v2, v5}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 974
    .line 975
    .line 976
    const-string v2, "AMSCore::IErrorView::setButtonTitle"

    .line 977
    .line 978
    filled-new-array {v2}, [Ljava/lang/String;

    .line 979
    .line 980
    .line 981
    move-result-object v2

    .line 982
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 983
    .line 984
    .line 985
    move-result-object v2

    .line 986
    const-string v5, "@Virtual(true) public native void setButtonTitle(@Const @StdString String title);"

    .line 987
    .line 988
    invoke-virtual {v2, v5}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 989
    .line 990
    .line 991
    const-string v2, "AMSCore::IErrorView::getMessage"

    .line 992
    .line 993
    filled-new-array {v2}, [Ljava/lang/String;

    .line 994
    .line 995
    .line 996
    move-result-object v2

    .line 997
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 998
    .line 999
    .line 1000
    move-result-object v2

    .line 1001
    const-string v5, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getMessage();"

    .line 1002
    .line 1003
    invoke-virtual {v2, v5}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1004
    .line 1005
    .line 1006
    const-string v2, "AMSCore::IErrorView::setMessage"

    .line 1007
    .line 1008
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1009
    .line 1010
    .line 1011
    move-result-object v2

    .line 1012
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v2

    .line 1016
    const-string v6, "@Virtual(true) public native void setMessage(@Const @StdString String message);"

    .line 1017
    .line 1018
    invoke-virtual {v2, v6}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1019
    .line 1020
    .line 1021
    const-string v2, "AMSCore::IErrorView::getTitle"

    .line 1022
    .line 1023
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v2

    .line 1027
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v2

    .line 1031
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1032
    .line 1033
    .line 1034
    const-string v2, "AMSCore::IErrorView::setTitle"

    .line 1035
    .line 1036
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v2

    .line 1040
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v2

    .line 1044
    invoke-virtual {v2, v4}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1045
    .line 1046
    .line 1047
    const-string v2, "AMSCore::ILabel::getText"

    .line 1048
    .line 1049
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v2

    .line 1053
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v2

    .line 1057
    const-string v7, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getText();"

    .line 1058
    .line 1059
    invoke-virtual {v2, v7}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1060
    .line 1061
    .line 1062
    const-string v2, "AMSCore::ILabel::setText"

    .line 1063
    .line 1064
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v2

    .line 1068
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v2

    .line 1072
    const-string v7, "@Virtual(true) public native void setText(@Const @StdString String text);"

    .line 1073
    .line 1074
    invoke-virtual {v2, v7}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1075
    .line 1076
    .line 1077
    const-string v2, "AMSCore::ILabel::getTextAlignment"

    .line 1078
    .line 1079
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v2

    .line 1083
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v2

    .line 1087
    const-string v7, "@Virtual(true) public native @Cast(\"AMSCore::TextAlignment\") int getTextAlignment();"

    .line 1088
    .line 1089
    invoke-virtual {v2, v7}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1090
    .line 1091
    .line 1092
    const-string v2, "AMSCore::ILabel::setTextAlignment"

    .line 1093
    .line 1094
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v2

    .line 1098
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v2

    .line 1102
    const-string v7, "@Virtual(true) public native void setTextAlignment(@Cast(\"AMSCore::TextAlignment\") int alignment);"

    .line 1103
    .line 1104
    invoke-virtual {v2, v7}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1105
    .line 1106
    .line 1107
    const-string v2, "AMSCore::IMessageLoadingView::getMessage"

    .line 1108
    .line 1109
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v2

    .line 1113
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v2

    .line 1117
    invoke-virtual {v2, v5}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1118
    .line 1119
    .line 1120
    const-string v2, "AMSCore::IMessageLoadingView::setMessage"

    .line 1121
    .line 1122
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v2

    .line 1126
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v2

    .line 1130
    invoke-virtual {v2, v6}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1131
    .line 1132
    .line 1133
    const-string v2, "AMSCore::INavigationBar::setBackAction"

    .line 1134
    .line 1135
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1136
    .line 1137
    .line 1138
    move-result-object v2

    .line 1139
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1140
    .line 1141
    .line 1142
    move-result-object v2

    .line 1143
    const-string v5, "@Virtual(true) public native void setBackAction(@ByVal ViewAction action);"

    .line 1144
    .line 1145
    invoke-virtual {v2, v5}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1146
    .line 1147
    .line 1148
    const-string v2, "AMSCore::INavigationBar::getTitle"

    .line 1149
    .line 1150
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1151
    .line 1152
    .line 1153
    move-result-object v2

    .line 1154
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v2

    .line 1158
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1159
    .line 1160
    .line 1161
    const-string v2, "AMSCore::INavigationBar::setTitle"

    .line 1162
    .line 1163
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v2

    .line 1167
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1168
    .line 1169
    .line 1170
    move-result-object v2

    .line 1171
    invoke-virtual {v2, v4}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1172
    .line 1173
    .line 1174
    const-string v2, "AMSCore::INavigationBar::swapTo"

    .line 1175
    .line 1176
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1177
    .line 1178
    .line 1179
    move-result-object v2

    .line 1180
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v2

    .line 1184
    const-string v3, "@Virtual(true) public native void swapTo(@Cast(\"AMSCore::ViewAnimation\") byte animation);"

    .line 1185
    .line 1186
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1187
    .line 1188
    .line 1189
    const-string v2, "AMSCore::ISandboxedWebView::getLogKey"

    .line 1190
    .line 1191
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1192
    .line 1193
    .line 1194
    move-result-object v2

    .line 1195
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1196
    .line 1197
    .line 1198
    move-result-object v2

    .line 1199
    const-string v3, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getLogKey();"

    .line 1200
    .line 1201
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1202
    .line 1203
    .line 1204
    const-string v2, "AMSCore::ISandboxedWebView::setLogKey"

    .line 1205
    .line 1206
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v2

    .line 1210
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v2

    .line 1214
    const-string v3, "@Virtual(true) public native void setLogKey(@Const @StdString String key);"

    .line 1215
    .line 1216
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1217
    .line 1218
    .line 1219
    const-string v2, "AMSCore::ISandboxedWebView::getScheme"

    .line 1220
    .line 1221
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v2

    .line 1225
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v2

    .line 1229
    const-string v3, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getScheme();"

    .line 1230
    .line 1231
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1232
    .line 1233
    .line 1234
    const-string v2, "AMSCore::ISandboxedWebView::setScheme"

    .line 1235
    .line 1236
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v2

    .line 1240
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v2

    .line 1244
    const-string v3, "@Virtual(true) public native void setScheme(@Const @StdString String scheme);"

    .line 1245
    .line 1246
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1247
    .line 1248
    .line 1249
    const-string v2, "AMSCore::IView::getAccessibilityIdentifier"

    .line 1250
    .line 1251
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v2

    .line 1255
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1256
    .line 1257
    .line 1258
    move-result-object v2

    .line 1259
    const-string v3, "\n            @Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getAccessibilityIdentifier();\n            "

    .line 1260
    .line 1261
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1262
    .line 1263
    .line 1264
    const-string v2, "AMSCore::IView::setAccessibilityIdentifier"

    .line 1265
    .line 1266
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1267
    .line 1268
    .line 1269
    move-result-object v2

    .line 1270
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v2

    .line 1274
    const-string v3, "@Virtual(true) public native void setAccessibilityIdentifier(@Const @StdString String identifier);"

    .line 1275
    .line 1276
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1277
    .line 1278
    .line 1279
    const-string v2, "AMSCore::IView::debugDescription"

    .line 1280
    .line 1281
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1282
    .line 1283
    .line 1284
    move-result-object v2

    .line 1285
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1286
    .line 1287
    .line 1288
    move-result-object v2

    .line 1289
    const-string v3, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String debugDescription();"

    .line 1290
    .line 1291
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1292
    .line 1293
    .line 1294
    const-string v2, "AMSCore::IView::getViewHierarchyString"

    .line 1295
    .line 1296
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v2

    .line 1300
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1301
    .line 1302
    .line 1303
    move-result-object v2

    .line 1304
    const-string v3, "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String\ngetViewHierarchyString(@Cast(\"bool\") boolean fromRoot);"

    .line 1305
    .line 1306
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1307
    .line 1308
    .line 1309
    const-string v2, "AMSCore::IViewFactory::makeActivityIndicatorView"

    .line 1310
    .line 1311
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1312
    .line 1313
    .line 1314
    move-result-object v2

    .line 1315
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v2

    .line 1319
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IActivityIndicatorView>\"})\npublic native @ByVal IActivityIndicatorView makeActivityIndicatorView();"

    .line 1320
    .line 1321
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1322
    .line 1323
    .line 1324
    const-string v2, "AMSCore::IViewFactory::makeBackBarButtonItem"

    .line 1325
    .line 1326
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1327
    .line 1328
    .line 1329
    move-result-object v2

    .line 1330
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v2

    .line 1334
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})\npublic native @ByVal IBarButtonItem makeBackBarButtonItem();"

    .line 1335
    .line 1336
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1337
    .line 1338
    .line 1339
    const-string v2, "AMSCore::IViewFactory::makeBarButtonItem"

    .line 1340
    .line 1341
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v2

    .line 1345
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1346
    .line 1347
    .line 1348
    move-result-object v2

    .line 1349
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})\npublic native @ByVal IBarButtonItem makeBarButtonItem(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::WebButtonModel>\"}) WebButtonModel button,\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::WebNavigationBarModel>\"}) WebNavigationBarModel navigationBar,\n    @ByVal @Cast({\"\", \"AMSCore::ViewAction\"}) ViewAction action);"

    .line 1350
    .line 1351
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1352
    .line 1353
    .line 1354
    const-string v2, "AMSCore::IViewFactory::makeView"

    .line 1355
    .line 1356
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v2

    .line 1360
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1361
    .line 1362
    .line 1363
    move-result-object v2

    .line 1364
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"})\npublic native @ByVal IView makeView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"

    .line 1365
    .line 1366
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1367
    .line 1368
    .line 1369
    const-string v2, "AMSCore::IViewFactory::makeErrorView"

    .line 1370
    .line 1371
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v2

    .line 1375
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v2

    .line 1379
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IErrorView>\"})\npublic native @ByVal IErrorView makeErrorView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n    @ByVal com.apple.mediaservices.amskit.bindings.ViewRect frame,\n    @Const @StdString String title);"

    .line 1380
    .line 1381
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1382
    .line 1383
    .line 1384
    const-string v2, "AMSCore::IViewFactory::makeMessageLoadingView"

    .line 1385
    .line 1386
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1387
    .line 1388
    .line 1389
    move-result-object v2

    .line 1390
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1391
    .line 1392
    .line 1393
    move-result-object v2

    .line 1394
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IMessageLoadingView>\"})\npublic native @ByVal IMessageLoadingView makeMessageLoadingView();"

    .line 1395
    .line 1396
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1397
    .line 1398
    .line 1399
    const-string v2, "AMSCore::IViewFactory::makeNavigationBar"

    .line 1400
    .line 1401
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1402
    .line 1403
    .line 1404
    move-result-object v2

    .line 1405
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1406
    .line 1407
    .line 1408
    move-result-object v2

    .line 1409
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationBar>\"})\npublic native @ByVal INavigationBar makeNavigationBar();"

    .line 1410
    .line 1411
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1412
    .line 1413
    .line 1414
    const-string v2, "AMSCore::IViewFactory::makeNavigationView"

    .line 1415
    .line 1416
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v2

    .line 1420
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1421
    .line 1422
    .line 1423
    move-result-object v2

    .line 1424
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationView>\"})\npublic native @ByVal INavigationView makeNavigationView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"

    .line 1425
    .line 1426
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1427
    .line 1428
    .line 1429
    const-string v2, "AMSCore::IViewFactory::makeSandboxedWebView"

    .line 1430
    .line 1431
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1432
    .line 1433
    .line 1434
    move-result-object v2

    .line 1435
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1436
    .line 1437
    .line 1438
    move-result-object v2

    .line 1439
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::ISandboxedWebView>\"})\npublic native @ByVal ISandboxedWebView makeSandboxedWebView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n    @Const @ByRef com.apple.mediaservices.amskit.bindings.WebAppearance appearance,\n    @Const @StdString String scheme,\n    @Const @ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl data,\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::ISandboxedWebHandler>\"}) AndroidSandboxedWebHandler handler);"

    .line 1440
    .line 1441
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1442
    .line 1443
    .line 1444
    const-string v2, "AMSCore::IViewFactory::makeWebCameraReaderInfoView"

    .line 1445
    .line 1446
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1447
    .line 1448
    .line 1449
    move-result-object v2

    .line 1450
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1451
    .line 1452
    .line 1453
    move-result-object v2

    .line 1454
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebCameraReaderInfoView>\"})\npublic native @ByVal IWebCameraReaderInfoView makeWebCameraReaderInfoView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"

    .line 1455
    .line 1456
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1457
    .line 1458
    .line 1459
    const-string v2, "AMSCore::IViewFactory::makeWebContainerView"

    .line 1460
    .line 1461
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1462
    .line 1463
    .line 1464
    move-result-object v2

    .line 1465
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1466
    .line 1467
    .line 1468
    move-result-object v2

    .line 1469
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebContainerView>\"})\npublic native @ByVal IWebContainerView makeWebContainerView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"

    .line 1470
    .line 1471
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1472
    .line 1473
    .line 1474
    const-string v2, "AMSCore::IViewFactory::makeWebSnapshotView"

    .line 1475
    .line 1476
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1477
    .line 1478
    .line 1479
    move-result-object v2

    .line 1480
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1481
    .line 1482
    .line 1483
    move-result-object v2

    .line 1484
    const-string v3, "@Virtual(true) @ByVal @NoException(true) @StdMove(\"AMSCore::Task<std::shared_ptr<AMSCore::IWebSnapshotView> >\")\npublic native IWebSnapshotViewTask makeWebSnapshotView(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"}) IWebView view);"

    .line 1485
    .line 1486
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1487
    .line 1488
    .line 1489
    const-string v2, "AMSCore::IViewFactory::makeWebView"

    .line 1490
    .line 1491
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1492
    .line 1493
    .line 1494
    move-result-object v2

    .line 1495
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1496
    .line 1497
    .line 1498
    move-result-object v2

    .line 1499
    const-string v3, "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"})\npublic native @ByVal IWebView makeWebView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n            @Cast({\"AMSCore::WebClientContext*\", \"std::shared_ptr<AMSCore::WebClientContext>\"})\n            @SharedPtr WebClientContext context,\n            @ByVal\n            @Cast({\n                \"\",\n                \"std::span<const AMSCore::JavaScriptView>\"\n            })\n            StringSpan scripts);"

    .line 1500
    .line 1501
    invoke-virtual {v2, v3}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1502
    .line 1503
    .line 1504
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 1505
    .line 1506
    invoke-direct {v5, v1}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 1507
    .line 1508
    .line 1509
    const/16 v12, 0x760

    .line 1510
    .line 1511
    const/4 v13, 0x0

    .line 1512
    const-string v1, "std::shared_ptr<AMSCore::IWebSnapshotView>"

    .line 1513
    .line 1514
    const-string v2, "IWebSnapshotView"

    .line 1515
    .line 1516
    const-string v3, "IWebSnapshotView"

    .line 1517
    .line 1518
    const-string v4, "IWebSnapshotView"

    .line 1519
    .line 1520
    const/4 v6, 0x0

    .line 1521
    const/4 v7, 0x0

    .line 1522
    const/4 v8, 0x1

    .line 1523
    const/4 v9, 0x0

    .line 1524
    const/4 v10, 0x0

    .line 1525
    const/4 v11, 0x0

    .line 1526
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1527
    .line 1528
    .line 1529
    move-result-object v1

    .line 1530
    const-string v19, "@StdMove"

    .line 1531
    .line 1532
    filled-new-array/range {v19 .. v19}, [Ljava/lang/String;

    .line 1533
    .line 1534
    .line 1535
    move-result-object v0

    .line 1536
    invoke-virtual {v1, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1537
    .line 1538
    .line 1539
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$UniquePointer;

    .line 1540
    .line 1541
    const-string v0, "AMSCore::IPrivacyBundle"

    .line 1542
    .line 1543
    invoke-direct {v5, v0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$UniquePointer;-><init>(Ljava/lang/String;)V

    .line 1544
    .line 1545
    .line 1546
    const-string v1, "std::unique_ptr<AMSCore::IPrivacyBundle>"

    .line 1547
    .line 1548
    const-string v2, "com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle"

    .line 1549
    .line 1550
    const-string v3, "IPrivacyBundle"

    .line 1551
    .line 1552
    const-string v4, "com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle"

    .line 1553
    .line 1554
    move-object/from16 v0, p0

    .line 1555
    .line 1556
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v1

    .line 1560
    filled-new-array/range {v19 .. v19}, [Ljava/lang/String;

    .line 1561
    .line 1562
    .line 1563
    move-result-object v2

    .line 1564
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1565
    .line 1566
    .line 1567
    filled-new-array {v15}, [Ljava/lang/String;

    .line 1568
    .line 1569
    .line 1570
    move-result-object v1

    .line 1571
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1572
    .line 1573
    .line 1574
    move-result-object v1

    .line 1575
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 1576
    .line 1577
    .line 1578
    const-string v1, "AMSCore::AndroidActivityIndicatorView"

    .line 1579
    .line 1580
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v1

    .line 1584
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v1

    .line 1588
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 1589
    .line 1590
    .line 1591
    const-string v1, "AMSCore::AndroidActivityIndicatorView::AndroidActivityIndicatorView"

    .line 1592
    .line 1593
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1594
    .line 1595
    .line 1596
    move-result-object v1

    .line 1597
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1598
    .line 1599
    .line 1600
    move-result-object v1

    .line 1601
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidActivityIndicatorView>\")"

    .line 1602
    .line 1603
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 1604
    .line 1605
    .line 1606
    move-result-object v2

    .line 1607
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1608
    .line 1609
    .line 1610
    filled-new-array/range {v16 .. v16}, [Ljava/lang/String;

    .line 1611
    .line 1612
    .line 1613
    move-result-object v1

    .line 1614
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1615
    .line 1616
    .line 1617
    move-result-object v1

    .line 1618
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 1619
    .line 1620
    .line 1621
    const-string v1, "AMSCore::AndroidBarButtonItem"

    .line 1622
    .line 1623
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1624
    .line 1625
    .line 1626
    move-result-object v1

    .line 1627
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1628
    .line 1629
    .line 1630
    move-result-object v1

    .line 1631
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 1632
    .line 1633
    .line 1634
    const-string v1, "AMSCore::AndroidBarButtonItem::AndroidBarButtonItem"

    .line 1635
    .line 1636
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1637
    .line 1638
    .line 1639
    move-result-object v1

    .line 1640
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v1

    .line 1644
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidBarButtonItem>\")"

    .line 1645
    .line 1646
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v2

    .line 1650
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1651
    .line 1652
    .line 1653
    filled-new-array/range {v18 .. v18}, [Ljava/lang/String;

    .line 1654
    .line 1655
    .line 1656
    move-result-object v1

    .line 1657
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1658
    .line 1659
    .line 1660
    move-result-object v1

    .line 1661
    const-string v2, "@Virtual(true)\n@Cast({\"\", \"std::string\"})\n@StdString\n@ByVal\npublic native  String getTitle();"

    .line 1662
    .line 1663
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1664
    .line 1665
    .line 1666
    const-string v1, "AMSCore::WebButtonModel"

    .line 1667
    .line 1668
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1669
    .line 1670
    .line 1671
    move-result-object v1

    .line 1672
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1673
    .line 1674
    .line 1675
    move-result-object v1

    .line 1676
    const-string v2, "com.apple.mediaservices.amskit.bindings.webcontainers.WebButtonModel"

    .line 1677
    .line 1678
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1679
    .line 1680
    .line 1681
    move-result-object v2

    .line 1682
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1683
    .line 1684
    .line 1685
    move-result-object v1

    .line 1686
    const/4 v2, 0x0

    .line 1687
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->define(Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 1688
    .line 1689
    .line 1690
    const-string v1, "AMSCore::WebButtonModel::make"

    .line 1691
    .line 1692
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1693
    .line 1694
    .line 1695
    move-result-object v1

    .line 1696
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1697
    .line 1698
    .line 1699
    move-result-object v1

    .line 1700
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1701
    .line 1702
    .line 1703
    const-string v1, "AMSCore::WebButtonModel::getAction"

    .line 1704
    .line 1705
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v1

    .line 1709
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v1

    .line 1713
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1714
    .line 1715
    .line 1716
    const-string v1, "AMSCore::WebButtonModel::getActivityIndicator"

    .line 1717
    .line 1718
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1719
    .line 1720
    .line 1721
    move-result-object v1

    .line 1722
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1723
    .line 1724
    .line 1725
    move-result-object v1

    .line 1726
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 1727
    .line 1728
    .line 1729
    const-string v1, "AMSCore::WebButtonModel::getTitle"

    .line 1730
    .line 1731
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1732
    .line 1733
    .line 1734
    move-result-object v1

    .line 1735
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1736
    .line 1737
    .line 1738
    move-result-object v1

    .line 1739
    const-string v2, "@Cast({\"\", \"std::string\"})\n@StdString\n@ByVal\npublic native String getTitle();"

    .line 1740
    .line 1741
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1742
    .line 1743
    .line 1744
    const-string v1, "AMSCore::AndroidErrorView"

    .line 1745
    .line 1746
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1747
    .line 1748
    .line 1749
    move-result-object v1

    .line 1750
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1751
    .line 1752
    .line 1753
    move-result-object v1

    .line 1754
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 1755
    .line 1756
    .line 1757
    const-string v1, "AMSCore::AndroidErrorView::AndroidErrorView"

    .line 1758
    .line 1759
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1760
    .line 1761
    .line 1762
    move-result-object v1

    .line 1763
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1764
    .line 1765
    .line 1766
    move-result-object v1

    .line 1767
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidErrorView>\")"

    .line 1768
    .line 1769
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 1770
    .line 1771
    .line 1772
    move-result-object v2

    .line 1773
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1774
    .line 1775
    .line 1776
    filled-new-array/range {v17 .. v17}, [Ljava/lang/String;

    .line 1777
    .line 1778
    .line 1779
    move-result-object v1

    .line 1780
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1781
    .line 1782
    .line 1783
    move-result-object v1

    .line 1784
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 1785
    .line 1786
    .line 1787
    const-string v1, "AMSCore::AndroidNavigationBar"

    .line 1788
    .line 1789
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1790
    .line 1791
    .line 1792
    move-result-object v1

    .line 1793
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v1

    .line 1797
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 1798
    .line 1799
    .line 1800
    const-string v1, "AMSCore::AndroidNavigationBar::AndroidNavigationBar"

    .line 1801
    .line 1802
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1803
    .line 1804
    .line 1805
    move-result-object v1

    .line 1806
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1807
    .line 1808
    .line 1809
    move-result-object v1

    .line 1810
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidNavigationBar>\")"

    .line 1811
    .line 1812
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 1813
    .line 1814
    .line 1815
    move-result-object v2

    .line 1816
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1817
    .line 1818
    .line 1819
    const-string v1, "std::vector<std::shared_ptr<AMSCore::IBarButtonItem> >"

    .line 1820
    .line 1821
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1822
    .line 1823
    .line 1824
    move-result-object v1

    .line 1825
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1826
    .line 1827
    .line 1828
    move-result-object v1

    .line 1829
    const-string v2, "IBarButtonItemVector"

    .line 1830
    .line 1831
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1832
    .line 1833
    .line 1834
    move-result-object v2

    .line 1835
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1836
    .line 1837
    .line 1838
    move-result-object v1

    .line 1839
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->define()Lorg/bytedeco/javacpp/tools/Info;

    .line 1840
    .line 1841
    .line 1842
    const-string v1, "AMSCore::NavigationItem::getLeftBarButtonItems"

    .line 1843
    .line 1844
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1845
    .line 1846
    .line 1847
    move-result-object v1

    .line 1848
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1849
    .line 1850
    .line 1851
    move-result-object v1

    .line 1852
    const-string v2, "public native @Const @ByRef IBarButtonItemVector getLeftBarButtonItems();"

    .line 1853
    .line 1854
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1855
    .line 1856
    .line 1857
    const-string v1, "AMSCore::NavigationItem::getRightBarButtonItems"

    .line 1858
    .line 1859
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1860
    .line 1861
    .line 1862
    move-result-object v1

    .line 1863
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1864
    .line 1865
    .line 1866
    move-result-object v1

    .line 1867
    const-string v2, "public native @Const @ByRef IBarButtonItemVector getRightBarButtonItems();"

    .line 1868
    .line 1869
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1870
    .line 1871
    .line 1872
    const-string v1, "AMSCore::NavigationItem::BackgroundStyle"

    .line 1873
    .line 1874
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1875
    .line 1876
    .line 1877
    move-result-object v1

    .line 1878
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1879
    .line 1880
    .line 1881
    move-result-object v1

    .line 1882
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 1883
    .line 1884
    .line 1885
    move-result-object v1

    .line 1886
    const-string v2, "@Cast(\"AMSCore::NavigationItem::BackgroundStyle\")"

    .line 1887
    .line 1888
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1889
    .line 1890
    .line 1891
    move-result-object v2

    .line 1892
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1893
    .line 1894
    .line 1895
    move-result-object v1

    .line 1896
    const-string v2, "byte"

    .line 1897
    .line 1898
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1899
    .line 1900
    .line 1901
    move-result-object v3

    .line 1902
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1903
    .line 1904
    .line 1905
    const-string v1, "AMSCore::NavigationItem::LargeTitleDisplayMode"

    .line 1906
    .line 1907
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1908
    .line 1909
    .line 1910
    move-result-object v1

    .line 1911
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1912
    .line 1913
    .line 1914
    move-result-object v1

    .line 1915
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 1916
    .line 1917
    .line 1918
    move-result-object v1

    .line 1919
    const-string v3, "@Cast(\"AMSCore::NavigationItem::LargeTitleDisplayMode\")"

    .line 1920
    .line 1921
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1922
    .line 1923
    .line 1924
    move-result-object v3

    .line 1925
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1926
    .line 1927
    .line 1928
    move-result-object v1

    .line 1929
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1930
    .line 1931
    .line 1932
    move-result-object v3

    .line 1933
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1934
    .line 1935
    .line 1936
    const-string v1, "AMSCore::ViewAnimation"

    .line 1937
    .line 1938
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1939
    .line 1940
    .line 1941
    move-result-object v1

    .line 1942
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1943
    .line 1944
    .line 1945
    move-result-object v1

    .line 1946
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 1947
    .line 1948
    .line 1949
    move-result-object v1

    .line 1950
    const-string v3, "@Cast(\"AMSCore::ViewAnimation\")"

    .line 1951
    .line 1952
    filled-new-array {v3}, [Ljava/lang/String;

    .line 1953
    .line 1954
    .line 1955
    move-result-object v3

    .line 1956
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1957
    .line 1958
    .line 1959
    move-result-object v1

    .line 1960
    filled-new-array {v2}, [Ljava/lang/String;

    .line 1961
    .line 1962
    .line 1963
    move-result-object v2

    .line 1964
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1965
    .line 1966
    .line 1967
    const-string v1, "AMSCore::INavigationView::swapTo"

    .line 1968
    .line 1969
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1970
    .line 1971
    .line 1972
    move-result-object v1

    .line 1973
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1974
    .line 1975
    .line 1976
    move-result-object v1

    .line 1977
    const-string v2, "@Virtual(true) public native void swapTo(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"}) @ByVal IView view,\n    @Cast(\"AMSCore::ViewAnimation\") byte animation);"

    .line 1978
    .line 1979
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1980
    .line 1981
    .line 1982
    const-string v1, "AMSCore::INavigationView::setOnDismissedByUser"

    .line 1983
    .line 1984
    filled-new-array {v1}, [Ljava/lang/String;

    .line 1985
    .line 1986
    .line 1987
    move-result-object v1

    .line 1988
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1989
    .line 1990
    .line 1991
    move-result-object v1

    .line 1992
    const-string v2, "@Virtual(true) public native void setOnDismissedByUser(@ByVal ViewAction action);"

    .line 1993
    .line 1994
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 1995
    .line 1996
    .line 1997
    const-string v1, "AMSCore::AndroidNavigationView"

    .line 1998
    .line 1999
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2000
    .line 2001
    .line 2002
    move-result-object v1

    .line 2003
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2004
    .line 2005
    .line 2006
    move-result-object v1

    .line 2007
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2008
    .line 2009
    .line 2010
    const-string v1, "AMSCore::AndroidNavigationView::AndroidNavigationView"

    .line 2011
    .line 2012
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2013
    .line 2014
    .line 2015
    move-result-object v1

    .line 2016
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2017
    .line 2018
    .line 2019
    move-result-object v1

    .line 2020
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidNavigationView>\")"

    .line 2021
    .line 2022
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2023
    .line 2024
    .line 2025
    move-result-object v2

    .line 2026
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2027
    .line 2028
    .line 2029
    const-string v1, "AMSCore::AndroidSandboxedWebView"

    .line 2030
    .line 2031
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2032
    .line 2033
    .line 2034
    move-result-object v1

    .line 2035
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2036
    .line 2037
    .line 2038
    move-result-object v1

    .line 2039
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2040
    .line 2041
    .line 2042
    const-string v1, "AMSCore::AndroidSandboxedWebView::AndroidSandboxedWebView"

    .line 2043
    .line 2044
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2045
    .line 2046
    .line 2047
    move-result-object v1

    .line 2048
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2049
    .line 2050
    .line 2051
    move-result-object v1

    .line 2052
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidSandboxedWebView>\")"

    .line 2053
    .line 2054
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2055
    .line 2056
    .line 2057
    move-result-object v2

    .line 2058
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2059
    .line 2060
    .line 2061
    const-string v1, "AMSCore::AndroidButton"

    .line 2062
    .line 2063
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2064
    .line 2065
    .line 2066
    move-result-object v1

    .line 2067
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2068
    .line 2069
    .line 2070
    move-result-object v1

    .line 2071
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2072
    .line 2073
    .line 2074
    const-string v1, "AMSCore::AndroidButton::AndroidButton"

    .line 2075
    .line 2076
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2077
    .line 2078
    .line 2079
    move-result-object v1

    .line 2080
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2081
    .line 2082
    .line 2083
    move-result-object v1

    .line 2084
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidButton>\")"

    .line 2085
    .line 2086
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2087
    .line 2088
    .line 2089
    move-result-object v2

    .line 2090
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2091
    .line 2092
    .line 2093
    const-string v1, "AMSCore::AndroidControl"

    .line 2094
    .line 2095
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2096
    .line 2097
    .line 2098
    move-result-object v1

    .line 2099
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2100
    .line 2101
    .line 2102
    move-result-object v1

    .line 2103
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2104
    .line 2105
    .line 2106
    const-string v1, "AMSCore::AndroidControl::AndroidControl"

    .line 2107
    .line 2108
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2109
    .line 2110
    .line 2111
    move-result-object v1

    .line 2112
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2113
    .line 2114
    .line 2115
    move-result-object v1

    .line 2116
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidControl>\")"

    .line 2117
    .line 2118
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2119
    .line 2120
    .line 2121
    move-result-object v2

    .line 2122
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2123
    .line 2124
    .line 2125
    const-string v1, "AMSCore::AndroidLabel"

    .line 2126
    .line 2127
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2128
    .line 2129
    .line 2130
    move-result-object v1

    .line 2131
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2132
    .line 2133
    .line 2134
    move-result-object v1

    .line 2135
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2136
    .line 2137
    .line 2138
    const-string v1, "AMSCore::AndroidLabel::AndroidLabel"

    .line 2139
    .line 2140
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2141
    .line 2142
    .line 2143
    move-result-object v1

    .line 2144
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2145
    .line 2146
    .line 2147
    move-result-object v1

    .line 2148
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidLabel>\")"

    .line 2149
    .line 2150
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2151
    .line 2152
    .line 2153
    move-result-object v2

    .line 2154
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2155
    .line 2156
    .line 2157
    const-string v1, "AMSCore::AndroidMessageLoadingView"

    .line 2158
    .line 2159
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2160
    .line 2161
    .line 2162
    move-result-object v1

    .line 2163
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2164
    .line 2165
    .line 2166
    move-result-object v1

    .line 2167
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2168
    .line 2169
    .line 2170
    const-string v1, "AMSCore::AndroidMessageLoadingView::AndroidMessageLoadingView"

    .line 2171
    .line 2172
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2173
    .line 2174
    .line 2175
    move-result-object v1

    .line 2176
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2177
    .line 2178
    .line 2179
    move-result-object v1

    .line 2180
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidMessageLoadingView>\")"

    .line 2181
    .line 2182
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2183
    .line 2184
    .line 2185
    move-result-object v2

    .line 2186
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2187
    .line 2188
    .line 2189
    const-string v1, "AMSCore::AndroidWebCameraReaderInfoView"

    .line 2190
    .line 2191
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2192
    .line 2193
    .line 2194
    move-result-object v1

    .line 2195
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2196
    .line 2197
    .line 2198
    move-result-object v1

    .line 2199
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2200
    .line 2201
    .line 2202
    const-string v1, "AMSCore::AndroidWebCameraReaderInfoView::AndroidWebCameraReaderInfoView"

    .line 2203
    .line 2204
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2205
    .line 2206
    .line 2207
    move-result-object v1

    .line 2208
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2209
    .line 2210
    .line 2211
    move-result-object v1

    .line 2212
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebCameraReaderInfoView>\")"

    .line 2213
    .line 2214
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2215
    .line 2216
    .line 2217
    move-result-object v2

    .line 2218
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2219
    .line 2220
    .line 2221
    const-string v1, "AMSCore::AndroidWebContainerView"

    .line 2222
    .line 2223
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2224
    .line 2225
    .line 2226
    move-result-object v1

    .line 2227
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2228
    .line 2229
    .line 2230
    move-result-object v1

    .line 2231
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2232
    .line 2233
    .line 2234
    const-string v1, "AMSCore::AndroidWebContainerView::AndroidWebContainerView"

    .line 2235
    .line 2236
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2237
    .line 2238
    .line 2239
    move-result-object v1

    .line 2240
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2241
    .line 2242
    .line 2243
    move-result-object v1

    .line 2244
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebContainerView>\")"

    .line 2245
    .line 2246
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 2247
    .line 2248
    .line 2249
    move-result-object v2

    .line 2250
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2251
    .line 2252
    .line 2253
    const-string v1, "AMSCore::AndroidWebSnapshotView"

    .line 2254
    .line 2255
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2256
    .line 2257
    .line 2258
    move-result-object v1

    .line 2259
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2260
    .line 2261
    .line 2262
    move-result-object v1

    .line 2263
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 2264
    .line 2265
    .line 2266
    const-string v1, "AMSCore::AndroidWebSnapshotView::AndroidWebSnapshotView"

    .line 2267
    .line 2268
    filled-new-array {v1}, [Ljava/lang/String;

    .line 2269
    .line 2270
    .line 2271
    move-result-object v1

    .line 2272
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2273
    .line 2274
    .line 2275
    move-result-object v0

    .line 2276
    const-string v1, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebSnapshotView>\")"

    .line 2277
    .line 2278
    filled-new-array {v14, v1}, [Ljava/lang/String;

    .line 2279
    .line 2280
    .line 2281
    move-result-object v1

    .line 2282
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 2283
    .line 2284
    .line 2285
    return-void
.end method

.method private static final generateWebActionRegistry(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 15

    .line 1
    const-string v0, "AMSCore::WebActionRegistry"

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
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 12
    .line 13
    .line 14
    const-string v0, "AMSCore::WebActionRegistry::WebActionRegistry"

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
    const-string v0, "AMSCore::IWebActionRunnerHandler::actionDidEncodeNetworkRequest"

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
    const-string v0, "AMSCore::IWebActionRunnerHandler::actionDidFinishPurchaseWithResult"

    .line 41
    .line 42
    filled-new-array {v0}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 51
    .line 52
    .line 53
    const-string v0, "AMSCore::IWebActionRunnerHandler::handleOpenURL"

    .line 54
    .line 55
    filled-new-array {v0}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 64
    .line 65
    .line 66
    const-string v0, "AMSCore::IWebAction"

    .line 67
    .line 68
    filled-new-array {v0}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const-string v2, "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction"

    .line 81
    .line 82
    filled-new-array {v2}, [Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 87
    .line 88
    .line 89
    const-string v1, "AMSCore::WebActionFactory"

    .line 90
    .line 91
    filled-new-array {v1}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const-string v3, "com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory"

    .line 104
    .line 105
    filled-new-array {v3}, [Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 110
    .line 111
    .line 112
    const-string v1, "std::shared_ptr<AMSCore::IWebAction>"

    .line 113
    .line 114
    filled-new-array {v1}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const-string v3, "@SharedPtr"

    .line 123
    .line 124
    const-string v4, "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebAction>\"})"

    .line 125
    .line 126
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    filled-new-array {v2}, [Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 139
    .line 140
    .line 141
    new-instance v9, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 142
    .line 143
    invoke-direct {v9, v0}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const/16 v13, 0x1d0

    .line 147
    .line 148
    const/4 v14, 0x0

    .line 149
    const-string v4, "std::shared_ptr<AMSCore::IWebAction>"

    .line 150
    .line 151
    const-string v5, "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction"

    .line 152
    .line 153
    const-string v6, "IWebAction"

    .line 154
    .line 155
    const-string v7, "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction"

    .line 156
    .line 157
    const/4 v8, 0x0

    .line 158
    const/4 v10, 0x0

    .line 159
    const/4 v11, 0x0

    .line 160
    const/4 v12, 0x0

    .line 161
    move-object v3, p0

    .line 162
    invoke-static/range {v3 .. v14}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    const-string p0, "AMSCore::WebActions::Buy::make"

    .line 166
    .line 167
    filled-new-array {p0}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-virtual {v3, p0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    const-string v0, "@Namespace(\"AMSCore::WebActions::Buy\")\n@ByVal\n@Name(\"make\")\npublic static native ExpectedIWebAction makeBuyAction(\n    @Const @ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl data,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::WebClientContext>\"})\n    @SharedPtr @ByVal WebClientContext context);"

    .line 176
    .line 177
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 178
    .line 179
    .line 180
    return-void
.end method

.method private static final generateWebAppearance(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string v0, "AMSCore::WebAppearance"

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
    const-string v1, "com.apple.mediaservices.amskit.bindings.WebAppearance"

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
    const/4 v1, 0x0

    .line 22
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->define(Z)Lorg/bytedeco/javacpp/tools/Info;

    .line 23
    .line 24
    .line 25
    const-string v0, "ViewFactory.hpp"

    .line 26
    .line 27
    filled-new-array {v0}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const-string v2, ".*class WebAppearance.*"

    .line 36
    .line 37
    filled-new-array {v2}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->linePatterns([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 46
    .line 47
    .line 48
    filled-new-array {v0}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    const-string v0, ".*class WebClientContext.*"

    .line 57
    .line 58
    filled-new-array {v0}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->linePatterns([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method private static final generateWebClientContext(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string v0, "std::enable_shared_from_this<AMSCore::WebClientContext>"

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
    const-string v1, "Pointer"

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
    const-string v0, "std::enable_shared_from_this<WebClientContext>"

    .line 21
    .line 22
    filled-new-array {v0}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    filled-new-array {v1}, [Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 35
    .line 36
    .line 37
    const-string v0, "AMSCore::WebClientContext::make"

    .line 38
    .line 39
    filled-new-array {v0}, [Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 48
    .line 49
    .line 50
    const-string v0, "AMSCore::WebClientContext::getViewFactory"

    .line 51
    .line 52
    filled-new-array {v0}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 61
    .line 62
    .line 63
    const-string v0, "AMSCore::WebClientContext::getAccountFromDSID"

    .line 64
    .line 65
    filled-new-array {v0}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 74
    .line 75
    .line 76
    const-string v0, "AMSCore::WebClientContext::getAccountIdentityFromJSAccount"

    .line 77
    .line 78
    filled-new-array {v0}, [Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 87
    .line 88
    .line 89
    const-string v0, "AMSCore::WebClientContext::getActionHandler"

    .line 90
    .line 91
    filled-new-array {v0}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 100
    .line 101
    .line 102
    const-string v0, "AMSCore::WebClientContext::getBagService"

    .line 103
    .line 104
    filled-new-array {v0}, [Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const-string v1, "public native @ByVal @NoException(true)\ncom.apple.mediaservices.amskit.bindings.BagService getBagService();"

    .line 113
    .line 114
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 115
    .line 116
    .line 117
    const-string v0, "std::shared_ptr<AMSCore::WebClientContext>"

    .line 118
    .line 119
    filled-new-array {v0}, [Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    const-string v0, "WebClientContext"

    .line 128
    .line 129
    filled-new-array {v0}, [Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    const-string v0, "@SharedPtr"

    .line 138
    .line 139
    filled-new-array {v0}, [Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public static final generateWebContainers(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 4

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "AMSCore::ViewController::getNavigationController"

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
    const-string v0, "AMSCore::ViewController::getNavigationIndex"

    .line 20
    .line 21
    filled-new-array {v0}, [Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 30
    .line 31
    .line 32
    const-string v0, "AMSCore::ViewController::ViewHierarchyPrintFlag"

    .line 33
    .line 34
    filled-new-array {v0}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 43
    .line 44
    .line 45
    const-string v0, "AMSCore::ViewController::getViewHierarchy"

    .line 46
    .line 47
    filled-new-array {v0}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 56
    .line 57
    .line 58
    const-string v0, "AMSCore::WebContainerPresentationType"

    .line 59
    .line 60
    filled-new-array {v0}, [Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 69
    .line 70
    .line 71
    const-string v0, "AMSCore::WebContainerViewController"

    .line 72
    .line 73
    filled-new-array {v0}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    const-string v0, "AMSCore::IWebPagePresenter::willPresentPageModel"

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
    const-string v0, "AMSCore::WebPageViewController::willPresentPageModel"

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
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 108
    .line 109
    .line 110
    const-string v0, "AMSCore::WebViewController::getHandler"

    .line 111
    .line 112
    filled-new-array {v0}, [Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 121
    .line 122
    .line 123
    const-string v0, "std::shared_ptr<AMSCore::WebViewController>"

    .line 124
    .line 125
    filled-new-array {v0}, [Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v1, "@SharedPtr"

    .line 134
    .line 135
    filled-new-array {v1}, [Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const-string v2, "WebViewController"

    .line 144
    .line 145
    filled-new-array {v2}, [Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 150
    .line 151
    .line 152
    const-string v0, "AMSCore::WebViewController::loadRequest"

    .line 153
    .line 154
    filled-new-array {v0}, [Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 163
    .line 164
    .line 165
    const-string v0, "std::function<void()>"

    .line 166
    .line 167
    filled-new-array {v0}, [Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const-string v2, "Pointer"

    .line 176
    .line 177
    filled-new-array {v2}, [Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 182
    .line 183
    .line 184
    const-string v0, "std::enable_shared_from_this<ViewController>"

    .line 185
    .line 186
    filled-new-array {v0}, [Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    filled-new-array {v2}, [Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-virtual {v0, v3}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 199
    .line 200
    .line 201
    const-string v0, "std::enable_shared_from_this<WebViewController>"

    .line 202
    .line 203
    filled-new-array {v0}, [Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    filled-new-array {v2}, [Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    invoke-virtual {v0, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 216
    .line 217
    .line 218
    const-string v0, "std::shared_ptr<AMSCore::NavigationItem>"

    .line 219
    .line 220
    filled-new-array {v0}, [Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    filled-new-array {v1}, [Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    const-string v1, "NavigationItem"

    .line 237
    .line 238
    filled-new-array {v1}, [Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 243
    .line 244
    .line 245
    const-string v0, "AMSCore::WebJSAccountParameters::auto"

    .line 246
    .line 247
    filled-new-array {v0}, [Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    const-string v1, "BytePointer"

    .line 256
    .line 257
    filled-new-array {v1}, [Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 262
    .line 263
    .line 264
    const-string v0, "AMSCore::AndroidWebActionRegistry"

    .line 265
    .line 266
    filled-new-array {v0}, [Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->purify()Lorg/bytedeco/javacpp/tools/Info;

    .line 275
    .line 276
    .line 277
    const-string v0, "AMSCore::AndroidWebActionRegistry::AndroidWebActionFactory"

    .line 278
    .line 279
    filled-new-array {v0}, [Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 288
    .line 289
    .line 290
    const-string v0, "AMSCore::AndroidWebActionRegistry::AndroidWebActionFactory::operator ()"

    .line 291
    .line 292
    filled-new-array {v0}, [Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    const-string v1, "@Virtual(true) @ByVal @Name(\"operator ()\") @StdMove\npublic native AMSAnyImplTask apply(\n    @ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl arg0,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::WebClientContext>\"}) @SharedPtr @ByVal WebClientContext arg1);"

    .line 301
    .line 302
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 303
    .line 304
    .line 305
    const-string v0, "std::span<const JavaScriptView>"

    .line 306
    .line 307
    filled-new-array {v0}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    const-string v1, "StringSpan"

    .line 316
    .line 317
    filled-new-array {v1}, [Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v1

    .line 321
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 322
    .line 323
    .line 324
    const-string v0, "std::byte"

    .line 325
    .line 326
    filled-new-array {v0}, [Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v0

    .line 330
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    const-string v1, "@Cast({\"std::byte\", \"std::byte\"})"

    .line 335
    .line 336
    filled-new-array {v1}, [Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 341
    .line 342
    .line 343
    const-string v0, "AMSCore::ViewRectEdges"

    .line 344
    .line 345
    filled-new-array {v0}, [Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->enumerate()Lorg/bytedeco/javacpp/tools/Info;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    const-string v1, "@Cast(\"AMSCore::ViewRectEdges\")"

    .line 358
    .line 359
    filled-new-array {v1}, [Ljava/lang/String;

    .line 360
    .line 361
    .line 362
    move-result-object v1

    .line 363
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    const-string v1, "byte"

    .line 368
    .line 369
    filled-new-array {v1}, [Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v1

    .line 373
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 374
    .line 375
    .line 376
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateWebHandler(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 377
    .line 378
    .line 379
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateViewFactory(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 380
    .line 381
    .line 382
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateView(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 383
    .line 384
    .line 385
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateWebView(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 386
    .line 387
    .line 388
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateWebActionRegistry(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 389
    .line 390
    .line 391
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateWebClientContext(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 392
    .line 393
    .line 394
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateJSAccountOption(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 395
    .line 396
    .line 397
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateWebJSDataProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 398
    .line 399
    .line 400
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateWebAppearance(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 401
    .line 402
    .line 403
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateIWindow(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 404
    .line 405
    .line 406
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/GenerateWebContainersKt;->generateNavigationController(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V

    .line 407
    .line 408
    .line 409
    return-void
.end method

.method private static final generateWebHandler(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 3

    .line 1
    const-string v0, "AMSCore::WebActions::OpenURL::make"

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
    const-string v0, "AMSCore::AndroidWebHandler::AndroidWebHandler"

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
    const-string v1, "@SharedPtr"

    .line 25
    .line 26
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIWebHandler>\")"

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
    const-string v0, "std::weak_ptr<AMSCore::IWebHandler>"

    .line 36
    .line 37
    filled-new-array {v0}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "@WeakPtr"

    .line 46
    .line 47
    filled-new-array {v1}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, "IWebHandler"

    .line 56
    .line 57
    filled-new-array {v1}, [Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 62
    .line 63
    .line 64
    const-string v0, "AMSCore::IWebHandler::getLocalizedString"

    .line 65
    .line 66
    filled-new-array {v0}, [Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const-string v1, "\n            @Virtual(true)\n            public\n            native\n            @Cast({\"\", \"std::string\"}) @StdString String getLocalizedString(\n                @Cast({\"\", \"const std::string &\"}) @StdString String identifier\n            );\n            "

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 77
    .line 78
    .line 79
    const-string v0, "AMSCore::IWebHandler::presentPrivacySplash"

    .line 80
    .line 81
    filled-new-array {v0}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    const-string v0, "@Virtual(true) @ByVal @NoException(true) @StdMove(\"AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >\")\npublic native IPrivacyBundleTask presentPrivacySplash(\n    @Cast({\"\", \"std::string\"}) @StdString String privacyIdentifier\n);"

    .line 90
    .line 91
    invoke-virtual {p0, v0}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method private static final generateWebJSDataProvider(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 1

    .line 1
    const-string v0, "AMSCore::WebJSDataProvider"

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
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skipDefaults()Lorg/bytedeco/javacpp/tools/Info;

    .line 12
    .line 13
    .line 14
    const-string v0, "AMSCore::WebJSDataProvider::WebJSDataProvider"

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
    const-string v0, "AMSCore::WebJSDataProvider::getProperties"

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
    const-string v0, "AMSCore::WebJSDataProvider::getWebView"

    .line 41
    .line 42
    filled-new-array {v0}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 51
    .line 52
    .line 53
    const-string v0, "AMSCore::WebJSDataProvider::makeWebView"

    .line 54
    .line 55
    filled-new-array {v0}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 64
    .line 65
    .line 66
    const-string v0, "AMSCore::WebJSDataProvider::loadPageRenderData"

    .line 67
    .line 68
    filled-new-array {v0}, [Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 77
    .line 78
    .line 79
    const-string v0, "AMSCore::WebJSDataProvider::loadPageModelWithInfo"

    .line 80
    .line 81
    filled-new-array {v0}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 90
    .line 91
    .line 92
    const-string v0, "AMSCore::WebJSDataProvider::runJSRequest"

    .line 93
    .line 94
    filled-new-array {v0}, [Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method private static final generateWebView(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "std::shared_ptr<AMSCore::HTTPRequest>"

    .line 4
    .line 5
    filled-new-array {v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "@Cast({\"\", \"std::shared_ptr<AMSCore::HTTPRequest>\"})"

    .line 14
    .line 15
    const-string v3, "@ByPtr"

    .line 16
    .line 17
    const-string v14, "@SharedPtr"

    .line 18
    .line 19
    filled-new-array {v14, v2, v3}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "HTTPRequest"

    .line 28
    .line 29
    filled-new-array {v2}, [Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 34
    .line 35
    .line 36
    const-string v1, "AMSCore::IWebView::Task<>"

    .line 37
    .line 38
    filled-new-array {v1}, [Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "@StdMove(\"AMSCore::Task<>\")"

    .line 47
    .line 48
    filled-new-array {v2}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    const-string v2, "UnitTask"

    .line 57
    .line 58
    filled-new-array {v2}, [Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 63
    .line 64
    .line 65
    const-string v1, "AMSCore::IWebView::Task<Any>"

    .line 66
    .line 67
    filled-new-array {v1}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const-string v2, "@StdMove(\"AMSCore::Task<AMSCore::Any>\")"

    .line 76
    .line 77
    filled-new-array {v2}, [Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v3, "AMSAnyImplTask"

    .line 86
    .line 87
    filled-new-array {v3}, [Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 92
    .line 93
    .line 94
    const-string v1, "AMSCore::IWebView::Task<std::shared_ptr<AMSCore::WebJSResponse> >"

    .line 95
    .line 96
    filled-new-array {v1}, [Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    const-string v4, "@StdMove(\"AMSCore::Task<std::shared_ptr<AMSCore::WebJSResponse> >\")"

    .line 105
    .line 106
    filled-new-array {v4}, [Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const-string v4, "WebJSResponseTask"

    .line 115
    .line 116
    filled-new-array {v4}, [Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-virtual {v1, v4}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 121
    .line 122
    .line 123
    const-string v1, "AMSCore::IWebHandler::Task<AMSCore::Any>"

    .line 124
    .line 125
    filled-new-array {v1}, [Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    filled-new-array {v2}, [Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    filled-new-array {v3}, [Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 146
    .line 147
    .line 148
    const-string v1, "AMSCore::IWebHandler::Task<AMSCore::AuthenticateResult>"

    .line 149
    .line 150
    filled-new-array {v1}, [Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    const-string v2, "@StdMove(\"AMSCore::Task<AMSCore::AuthenticateResult>\")"

    .line 159
    .line 160
    filled-new-array {v2}, [Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    const-string v2, "AuthenticateResultTask"

    .line 169
    .line 170
    filled-new-array {v2}, [Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 175
    .line 176
    .line 177
    const-string v1, "AMSCore::IWebHandler::Task<AMSCore::DialogResult>"

    .line 178
    .line 179
    filled-new-array {v1}, [Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    const-string v2, "@StdMove(\"AMSCore::Task<AMSCore::DialogResult>\")"

    .line 188
    .line 189
    filled-new-array {v2}, [Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    const-string v2, "DialogResultTask"

    .line 198
    .line 199
    filled-new-array {v2}, [Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 204
    .line 205
    .line 206
    const-string v1, "AMSCore::IWebHandler::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >"

    .line 207
    .line 208
    filled-new-array {v1}, [Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    const-string v2, "@StdMove(\"AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >\")"

    .line 217
    .line 218
    filled-new-array {v2}, [Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    const-string v2, "IPrivacyBundleTask"

    .line 227
    .line 228
    filled-new-array {v2}, [Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 233
    .line 234
    .line 235
    const-string v1, "AMSCore::IWebView::callAsyncJavaScript"

    .line 236
    .line 237
    filled-new-array {v1}, [Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v1

    .line 241
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    const-string v2, "\n            @Virtual(true)\n            @ByVal\n            @NoException(true)\n            @StdMove(\"AMSCore::Task<>\")\n            public\n            native\n            UnitTask callAsyncJavaScript(\n                @Cast({\"\", \"std::string\"})\n                @ByVal @StdString String function,\n                @ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl arguments\n            );\n            "

    .line 246
    .line 247
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 248
    .line 249
    .line 250
    const-string v1, "AMSCore::IWebView::evaluateJavaScript"

    .line 251
    .line 252
    filled-new-array {v1}, [Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 257
    .line 258
    .line 259
    move-result-object v1

    .line 260
    const-string v2, "\n            @Virtual(true)\n            @ByVal\n            @NoException(true)\n            @StdMove(\"AMSCore::Task<AMSCore::Any>\")\n            public\n            native\n            AMSAnyImplTask evaluateJavaScript(\n                @Cast({\"\", \"std::string\"})\n                @ByVal @StdString String function\n            );\n            "

    .line 261
    .line 262
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 263
    .line 264
    .line 265
    const-string v1, "AMSCore::IWebView::getTintColor"

    .line 266
    .line 267
    filled-new-array {v1}, [Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    const-string v2, "@Virtual(true) public native\n@ByVal\n@StdMove(\"AMSCore::Task<std::string>\")\n@Cast({\"\", \"AMSCore::Task<std::string>\"})\nStringTask getTintColor();"

    .line 276
    .line 277
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->javaText(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 278
    .line 279
    .line 280
    const-string v1, "std::shared_ptr<AMSCore::IWindow>"

    .line 281
    .line 282
    filled-new-array {v1}, [Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    const-string v2, "@Cast({\"\", \"std::shared_ptr<AMSCore::IWindow>\"})"

    .line 291
    .line 292
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    const-string v2, "IWindow"

    .line 301
    .line 302
    filled-new-array {v2}, [Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 307
    .line 308
    .line 309
    const-string v1, "std::shared_ptr<AMSCore::WebJSResponse>"

    .line 310
    .line 311
    filled-new-array {v1}, [Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 316
    .line 317
    .line 318
    move-result-object v1

    .line 319
    const-string v2, "WebJSResponse"

    .line 320
    .line 321
    filled-new-array {v2}, [Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    const-string v2, "SharedPtr(\"AMSCore::WebJSResponse\")"

    .line 330
    .line 331
    const-string v3, "@Cast(\"AMSCore::WebJSResponse*\")"

    .line 332
    .line 333
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v2

    .line 337
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 338
    .line 339
    .line 340
    const-string v1, "std::shared_ptr<const AMSCore::WebJSRequest>"

    .line 341
    .line 342
    filled-new-array {v1}, [Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 347
    .line 348
    .line 349
    move-result-object v1

    .line 350
    const-string v2, "WebJSRequest"

    .line 351
    .line 352
    filled-new-array {v2}, [Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v2

    .line 356
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 357
    .line 358
    .line 359
    move-result-object v1

    .line 360
    const-string v2, "@SharedPtr(\"const AMSCore::WebJSRequest\")"

    .line 361
    .line 362
    const-string v3, "@Cast({\"\", \"std::shared_ptr<const AMSCore::WebJSRequest>\"})"

    .line 363
    .line 364
    filled-new-array {v2, v3}, [Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 369
    .line 370
    .line 371
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 372
    .line 373
    const-string v1, "AMSCore::WebJSResponse"

    .line 374
    .line 375
    invoke-direct {v5, v1}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    const/16 v12, 0x760

    .line 379
    .line 380
    const/4 v13, 0x0

    .line 381
    const-string v1, "std::shared_ptr<AMSCore::WebJSResponse>"

    .line 382
    .line 383
    const-string v2, "WebJSResponse"

    .line 384
    .line 385
    const-string v3, "WebJSResponse"

    .line 386
    .line 387
    const-string v4, "WebJSResponse"

    .line 388
    .line 389
    const/4 v6, 0x0

    .line 390
    const/4 v7, 0x0

    .line 391
    const/4 v8, 0x1

    .line 392
    const/4 v9, 0x0

    .line 393
    const/4 v10, 0x0

    .line 394
    const/4 v11, 0x0

    .line 395
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    const-string v15, "@StdMove"

    .line 400
    .line 401
    filled-new-array {v15}, [Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 406
    .line 407
    .line 408
    const-string v1, "AMSCore::AndroidWebView"

    .line 409
    .line 410
    filled-new-array {v1}, [Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 415
    .line 416
    .line 417
    move-result-object v1

    .line 418
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Info;->virtualize()Lorg/bytedeco/javacpp/tools/Info;

    .line 419
    .line 420
    .line 421
    const-string v1, "AMSCore::AndroidWebView::AndroidWebView"

    .line 422
    .line 423
    filled-new-array {v1}, [Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 428
    .line 429
    .line 430
    move-result-object v1

    .line 431
    const-string v2, "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebView>\")"

    .line 432
    .line 433
    filled-new-array {v14, v2}, [Ljava/lang/String;

    .line 434
    .line 435
    .line 436
    move-result-object v2

    .line 437
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 438
    .line 439
    .line 440
    const-string v1, "std::shared_ptr<AMSCore::IView>"

    .line 441
    .line 442
    filled-new-array {v1}, [Ljava/lang/String;

    .line 443
    .line 444
    .line 445
    move-result-object v1

    .line 446
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 447
    .line 448
    .line 449
    move-result-object v1

    .line 450
    filled-new-array {v14}, [Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    const-string v2, "IView"

    .line 459
    .line 460
    filled-new-array {v2}, [Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v2

    .line 464
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 465
    .line 466
    .line 467
    const-string v1, "AMSCore::AndroidViewUtils"

    .line 468
    .line 469
    filled-new-array {v1}, [Ljava/lang/String;

    .line 470
    .line 471
    .line 472
    move-result-object v1

    .line 473
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 474
    .line 475
    .line 476
    const-string v1, "AMSCore::IWebView::getJVMView"

    .line 477
    .line 478
    filled-new-array {v1}, [Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v2

    .line 482
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/tools/Info;->skip()Lorg/bytedeco/javacpp/tools/Info;

    .line 487
    .line 488
    .line 489
    filled-new-array {v1}, [Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v1

    .line 493
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 494
    .line 495
    .line 496
    move-result-object v1

    .line 497
    const/4 v2, 0x0

    .line 498
    new-array v3, v2, [Ljava/lang/String;

    .line 499
    .line 500
    invoke-virtual {v1, v3}, Lorg/bytedeco/javacpp/tools/Info;->cppTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 501
    .line 502
    .line 503
    move-result-object v1

    .line 504
    new-array v2, v2, [Ljava/lang/String;

    .line 505
    .line 506
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 507
    .line 508
    .line 509
    const-string v1, "AMSCore::AndroidView::Wrapper"

    .line 510
    .line 511
    const-string v2, "Wrapper"

    .line 512
    .line 513
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v1

    .line 517
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;->Info([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    filled-new-array {v15}, [Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v2

    .line 525
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 526
    .line 527
    .line 528
    move-result-object v1

    .line 529
    const-string v2, "com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper"

    .line 530
    .line 531
    filled-new-array {v2}, [Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v2

    .line 535
    invoke-virtual {v1, v2}, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 536
    .line 537
    .line 538
    new-instance v5, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;

    .line 539
    .line 540
    const-string v1, "AMSCore::IView"

    .line 541
    .line 542
    invoke-direct {v5, v1}, Lcom/apple/mediaservices/amskit/bindings/StorageType$SharedPointer;-><init>(Ljava/lang/String;)V

    .line 543
    .line 544
    .line 545
    const-string v1, "std::shared_ptr<AMSCore::IView>"

    .line 546
    .line 547
    const-string v2, "IView"

    .line 548
    .line 549
    const-string v3, "IView"

    .line 550
    .line 551
    const-string v4, "IView"

    .line 552
    .line 553
    invoke-static/range {v0 .. v13}, Lcom/apple/mediaservices/amskit/bindings/GenerateTasksKt;->makeTaskAndExpectedInfo$default(Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/StorageType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;ILjava/lang/Object;)Lorg/bytedeco/javacpp/tools/Info;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    filled-new-array {v15}, [Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v1

    .line 561
    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/Info;->annotations([Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    .line 562
    .line 563
    .line 564
    return-void
.end method
