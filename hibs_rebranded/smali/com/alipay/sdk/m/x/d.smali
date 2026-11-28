.class public Lcom/alipay/sdk/m/x/d;
.super Lcom/alipay/sdk/m/x/c;
.source "SourceFile"

# interfaces
.implements Lcom/alipay/sdk/m/x/e$f;
.implements Lcom/alipay/sdk/m/x/e$g;
.implements Lcom/alipay/sdk/m/x/e$h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/alipay/sdk/m/x/d$g;,
        Lcom/alipay/sdk/m/x/d$f;,
        Lcom/alipay/sdk/m/x/d$e;
    }
.end annotation


# static fields
.field public static final C:Ljava/lang/String; = "action"

.field public static final D:Ljava/lang/String; = "pushWindow"

.field public static final E:Ljava/lang/String; = "h5JsFuncCallback"

.field public static final H:Ljava/lang/String; = "sdkInfo"

.field public static final I:Ljava/lang/String; = "canUseTaoLogin"

.field public static final K:Ljava/lang/String; = "taoLogin"

.field public static final l:Ljava/lang/String; = "sdk_result_code:"

.field public static final m:Ljava/lang/String; = "alipayjsbridge://"

.field public static final n:Ljava/lang/String; = "onBack"

.field public static final o:Ljava/lang/String; = "setTitle"

.field public static final p:Ljava/lang/String; = "onRefresh"

.field public static final q:Ljava/lang/String; = "showBackButton"

.field public static final r:Ljava/lang/String; = "onExit"

.field public static final s:Ljava/lang/String; = "onLoadJs"

.field public static final t:Ljava/lang/String; = "callNativeFunc"

.field public static final u:Ljava/lang/String; = "back"

.field public static final v:Ljava/lang/String; = "title"

.field public static final w:Ljava/lang/String; = "refresh"

.field public static final x:Ljava/lang/String; = "backButton"

.field public static final y:Ljava/lang/String; = "refreshButton"

.field public static final z:Ljava/lang/String; = "exit"


# instance fields
.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Z

.field public final h:Ls2/a;

.field public i:Z

.field public j:Lcom/alipay/sdk/m/x/e;

.field public k:Lx2/c;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ls2/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p3}, Lcom/alipay/sdk/m/x/c;-><init>(Landroid/app/Activity;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/alipay/sdk/m/x/d;->e:Z

    .line 6
    .line 7
    const-string p1, "GET"

    .line 8
    .line 9
    iput-object p1, p0, Lcom/alipay/sdk/m/x/d;->f:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/alipay/sdk/m/x/d;->g:Z

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-object p1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 16
    .line 17
    new-instance p1, Lx2/c;

    .line 18
    .line 19
    invoke-direct {p1}, Lx2/c;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lcom/alipay/sdk/m/x/d;->k:Lx2/c;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->A()Z

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static synthetic p(Lcom/alipay/sdk/m/x/d;)Lcom/alipay/sdk/m/x/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t(Lcom/alipay/sdk/m/x/d;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/alipay/sdk/m/x/d;->g:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic u(Lcom/alipay/sdk/m/x/d;)Ls2/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final declared-synchronized A()Z
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Lcom/alipay/sdk/m/x/e$e;

    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/c;->m()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x1

    .line 9
    xor-int/2addr v1, v2

    .line 10
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/c;->m()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    xor-int/2addr v3, v2

    .line 15
    invoke-direct {v0, v1, v3}, Lcom/alipay/sdk/m/x/e$e;-><init>(ZZ)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lcom/alipay/sdk/m/x/e;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;

    .line 21
    .line 22
    iget-object v4, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 23
    .line 24
    invoke-direct {v1, v3, v4, v0}, Lcom/alipay/sdk/m/x/e;-><init>(Landroid/content/Context;Ls2/a;Lcom/alipay/sdk/m/x/e$e;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 28
    .line 29
    invoke-virtual {v1, p0}, Lcom/alipay/sdk/m/x/e;->setChromeProxy(Lcom/alipay/sdk/m/x/e$f;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Lcom/alipay/sdk/m/x/e;->setWebClientProxy(Lcom/alipay/sdk/m/x/e$g;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Lcom/alipay/sdk/m/x/e;->setWebEventProxy(Lcom/alipay/sdk/m/x/e$h;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    monitor-exit p0

    .line 48
    return v2

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    monitor-exit p0

    .line 51
    throw v0

    .line 52
    :catch_0
    monitor-exit p0

    .line 53
    const/4 v0, 0x0

    .line 54
    return v0
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener(\'h5PageFinished\');"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final declared-synchronized C()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->k:Lx2/c;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lx2/c;->c()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->y()Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p0, v0}, Lcom/alipay/sdk/m/x/d;->s(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    :goto_0
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :goto_1
    monitor-exit p0

    .line 41
    throw v0
.end method

.method public declared-synchronized a(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 3
    .line 4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v2, "|"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-static {p2}, Lu2/n;->f0(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const-string v1, "biz"

    .line 33
    .line 34
    const-string v2, "h5ldd"

    .line 35
    .line 36
    invoke-static {v0, v1, v2, p2}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->B()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getRefreshButton()Landroid/widget/ImageView;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 p2, 0x0

    .line 47
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    monitor-exit p0

    .line 51
    const/4 p1, 0x1

    .line 52
    return p1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    monitor-exit p0

    .line 55
    throw p1
.end method

.method public declared-synchronized b(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)Z
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 3
    .line 4
    .line 5
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v0

    .line 11
    :cond_0
    :try_start_1
    iget-object p1, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return v1

    .line 18
    :cond_1
    :try_start_2
    iget-object v2, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 19
    .line 20
    invoke-static {v2, p2, p1}, Lu2/n;->B(Ls2/a;Ljava/lang/String;Landroid/app/Activity;)Z

    .line 21
    .line 22
    .line 23
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    monitor-exit p0

    .line 27
    return v1

    .line 28
    :cond_2
    :try_start_3
    const-string v2, "alipayjsbridge://"

    .line 29
    .line 30
    invoke-virtual {p2, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    const/16 p1, 0x11

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p0, p1}, Lcom/alipay/sdk/m/x/d;->v(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const-string v2, "sdklite://h5quit"

    .line 49
    .line 50
    invoke-static {p2, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_4

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lcom/alipay/sdk/m/x/d;->s(Z)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    const-string v0, "http://"

    .line 61
    .line 62
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 67
    .line 68
    const-string v0, "https://"

    .line 69
    .line 70
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_5
    :try_start_4
    new-instance v0, Landroid/content/Intent;

    .line 78
    .line 79
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v2, "android.intent.action.VIEW"

    .line 83
    .line 84
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 85
    .line 86
    .line 87
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {v0, p2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :catchall_1
    move-exception p1

    .line 99
    :try_start_5
    iget-object p2, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 100
    .line 101
    const-string v0, "biz"

    .line 102
    .line 103
    invoke-static {p2, v0, p1}, Lc2/a;->g(Ls2/a;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_6
    :goto_0
    iget-object p1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 108
    .line 109
    invoke-virtual {p1, p2}, Lcom/alipay/sdk/m/x/e;->f(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 110
    .line 111
    .line 112
    :goto_1
    monitor-exit p0

    .line 113
    return v1

    .line 114
    :goto_2
    monitor-exit p0

    .line 115
    throw p1
.end method

.method public declared-synchronized c(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)Z
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p1, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "|"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-static {p2}, Lu2/n;->f0(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "biz"

    .line 33
    .line 34
    const-string v2, "h5ld"

    .line 35
    .line 36
    invoke-static {p1, v1, v2, v0}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_0

    .line 44
    .line 45
    const-string p1, ".apk"

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_0

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->B()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    :goto_0
    monitor-exit p0

    .line 60
    const/4 p1, 0x0

    .line 61
    return p1

    .line 62
    :goto_1
    monitor-exit p0

    .line 63
    throw p1
.end method

.method public declared-synchronized d(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "http"

    .line 3
    .line 4
    invoke-virtual {p2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getUrl()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1, p2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getTitle()Landroid/widget/TextView;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    :goto_0
    monitor-exit p0

    .line 33
    return-void

    .line 34
    :goto_1
    monitor-exit p0

    .line 35
    throw p1
.end method

.method public declared-synchronized e(Lcom/alipay/sdk/m/x/e;ILjava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const/4 p3, 0x1

    .line 3
    :try_start_0
    iput-boolean p3, p0, Lcom/alipay/sdk/m/x/d;->i:Z

    .line 4
    .line 5
    iget-object p3, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 6
    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "onReceivedError:"

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string p2, "|"

    .line 21
    .line 22
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const-string p4, "net"

    .line 33
    .line 34
    const-string v0, "webError"

    .line 35
    .line 36
    invoke-static {p3, p4, v0, p2}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getRefreshButton()Landroid/widget/ImageView;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const/4 p2, 0x0

    .line 44
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    monitor-exit p0

    .line 48
    return p2

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    monitor-exit p0

    .line 51
    throw p1
.end method

.method public declared-synchronized f(Lcom/alipay/sdk/m/x/e;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroid/webkit/WebView;->reload()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getRefreshButton()Landroid/widget/ImageView;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 v0, 0x4

    .line 14
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setVisibility(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0

    .line 21
    throw p1
.end method

.method public declared-synchronized g(Lcom/alipay/sdk/m/x/e;)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->z()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    monitor-exit p0

    .line 9
    throw p1
.end method

.method public declared-synchronized h(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)Z
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string p1, "<head>"

    .line 3
    .line 4
    invoke-virtual {p3, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const-string p1, "sdk_result_code:"

    .line 11
    .line 12
    invoke-virtual {p3, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    new-instance p1, Lcom/alipay/sdk/m/x/d$a;

    .line 19
    .line 20
    invoke-direct {p1, p0}, Lcom/alipay/sdk/m/x/d$a;-><init>(Lcom/alipay/sdk/m/x/d;)V

    .line 21
    .line 22
    .line 23
    iget-object p2, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    invoke-virtual {p5}, Landroid/webkit/JsResult;->cancel()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    monitor-exit p0

    .line 35
    const/4 p1, 0x1

    .line 36
    return p1

    .line 37
    :goto_1
    monitor-exit p0

    .line 38
    throw p1
.end method

.method public declared-synchronized i(Lcom/alipay/sdk/m/x/e;Landroid/webkit/SslErrorHandler;Landroid/net/http/SslError;)Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p1, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return v0

    .line 9
    :cond_0
    :try_start_1
    iget-object v1, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 10
    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v3, "2-"

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    const-string v2, "net"

    .line 29
    .line 30
    const-string v3, "SSLError"

    .line 31
    .line 32
    invoke-static {v1, v2, v3, p3}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance p3, Lcom/alipay/sdk/m/x/d$d;

    .line 36
    .line 37
    invoke-direct {p3, p0, p1, p2}, Lcom/alipay/sdk/m/x/d$d;-><init>(Lcom/alipay/sdk/m/x/d;Landroid/app/Activity;Landroid/webkit/SslErrorHandler;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, p3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    monitor-exit p0

    .line 44
    return v0

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    monitor-exit p0

    .line 47
    throw p1
.end method

.method public declared-synchronized k(Ljava/lang/String;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->f:Ljava/lang/String;

    .line 3
    .line 4
    const-string v1, "POST"

    .line 5
    .line 6
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, p1, v1}, Lcom/alipay/sdk/m/x/e;->g(Ljava/lang/String;[B)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/alipay/sdk/m/x/e;->f(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1}, Lcom/alipay/sdk/m/x/c;->j(Landroid/webkit/WebView;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit p0

    .line 38
    throw p1
.end method

.method public declared-synchronized n()Z
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return v1

    .line 9
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/c;->m()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_5

    .line 14
    .line 15
    iget-object v2, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 16
    .line 17
    if-eqz v2, :cond_4

    .line 18
    .line 19
    invoke-virtual {v2}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    if-nez v3, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-virtual {v2}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Landroid/webkit/WebView;->canGoBack()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->x()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    sget-object v2, La2/c;->f:La2/c;

    .line 43
    .line 44
    invoke-virtual {v2}, La2/c;->d()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    invoke-static {v2}, La2/c;->e(I)La2/c;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, La2/c;->d()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-virtual {v2}, La2/c;->a()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    const-string v4, ""

    .line 61
    .line 62
    invoke-static {v3, v2, v4}, La2/b;->b(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-static {v2}, La2/b;->c(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    invoke-static {}, La2/b;->a()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-static {v2}, La2/b;->c(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_0
    monitor-exit p0

    .line 86
    return v1

    .line 87
    :cond_4
    :goto_1
    :try_start_2
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 88
    .line 89
    .line 90
    monitor-exit p0

    .line 91
    return v1

    .line 92
    :cond_5
    :try_start_3
    iget-boolean v0, p0, Lcom/alipay/sdk/m/x/d;->g:Z

    .line 93
    .line 94
    if-nez v0, :cond_6

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->z()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 97
    .line 98
    .line 99
    :cond_6
    monitor-exit p0

    .line 100
    return v1

    .line 101
    :goto_2
    monitor-exit p0

    .line 102
    throw v0
.end method

.method public declared-synchronized o()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 3
    .line 4
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->c()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->k:Lx2/c;

    .line 8
    .line 9
    invoke-virtual {v0}, Lx2/c;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    monitor-exit p0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    monitor-exit p0

    .line 16
    throw v0
.end method

.method public declared-synchronized onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/alipay/sdk/m/x/d;->g:Z

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 9
    .line 10
    .line 11
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    :goto_0
    monitor-exit p0

    .line 13
    return p1

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    monitor-exit p0

    .line 16
    throw p1
.end method

.method public final declared-synchronized q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 9

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-static {p3}, Lu2/n;->c0(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    new-instance v1, Lcom/alipay/sdk/m/x/d$f;

    .line 13
    .line 14
    invoke-direct {v1, v0, p1, p2, p3}, Lcom/alipay/sdk/m/x/d$f;-><init>(Lcom/alipay/sdk/m/x/e;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 21
    :try_start_2
    iget-object v2, v1, Lcom/alipay/sdk/m/x/d$f;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const/4 v4, 0x1

    .line 28
    const/4 v5, 0x4

    .line 29
    const/4 v6, 0x0

    .line 30
    sparse-switch v3, :sswitch_data_0

    .line 31
    .line 32
    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :sswitch_0
    const-string v3, "refreshButton"

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x5

    .line 44
    goto :goto_1

    .line 45
    :catchall_0
    move-exception p2

    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :sswitch_1
    const-string v3, "sdkInfo"

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_1

    .line 55
    .line 56
    const/4 v2, 0x7

    .line 57
    goto :goto_1

    .line 58
    :sswitch_2
    const-string v3, "backButton"

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_1

    .line 65
    .line 66
    const/4 v2, 0x4

    .line 67
    goto :goto_1

    .line 68
    :sswitch_3
    const-string v3, "pushWindow"

    .line 69
    .line 70
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    if-eqz v2, :cond_1

    .line 75
    .line 76
    const/4 v2, 0x6

    .line 77
    goto :goto_1

    .line 78
    :sswitch_4
    const-string v3, "refresh"

    .line 79
    .line 80
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_1

    .line 85
    .line 86
    const/4 v2, 0x1

    .line 87
    goto :goto_1

    .line 88
    :sswitch_5
    const-string v3, "title"

    .line 89
    .line 90
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_1

    .line 95
    .line 96
    const/4 v2, 0x0

    .line 97
    goto :goto_1

    .line 98
    :sswitch_6
    const-string v3, "exit"

    .line 99
    .line 100
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_1

    .line 105
    .line 106
    const/4 v2, 0x3

    .line 107
    goto :goto_1

    .line 108
    :sswitch_7
    const-string v3, "back"

    .line 109
    .line 110
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_1

    .line 115
    .line 116
    const/4 v2, 0x2

    .line 117
    goto :goto_1

    .line 118
    :sswitch_8
    const-string v3, "taoLogin"

    .line 119
    .line 120
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    if-eqz v2, :cond_1

    .line 125
    .line 126
    const/16 v2, 0x9

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :sswitch_9
    const-string v3, "canUseTaoLogin"

    .line 130
    .line 131
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_1

    .line 136
    .line 137
    const/16 v2, 0x8

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_1
    :goto_0
    const/4 v2, -0x1

    .line 141
    :goto_1
    packed-switch v2, :pswitch_data_0

    .line 142
    .line 143
    .line 144
    goto/16 :goto_3

    .line 145
    .line 146
    :pswitch_0
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getUrl()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    iget-object v2, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 151
    .line 152
    invoke-static {v2, v0}, Lu2/n;->A(Ls2/a;Ljava/lang/String;)Z

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    if-nez v2, :cond_2

    .line 157
    .line 158
    iget-object p2, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 159
    .line 160
    const-string p3, "biz"

    .line 161
    .line 162
    const-string v1, "jsUrlErr"

    .line 163
    .line 164
    invoke-static {p2, p3, v1, v0}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_3

    .line 168
    .line 169
    :cond_2
    const-string v0, "random"

    .line 170
    .line 171
    invoke-virtual {p3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const-string v2, "options"

    .line 176
    .line 177
    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 178
    .line 179
    .line 180
    move-result-object p3

    .line 181
    const-string v2, "random"

    .line 182
    .line 183
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    if-nez v2, :cond_8

    .line 188
    .line 189
    if-nez p3, :cond_3

    .line 190
    .line 191
    goto/16 :goto_3

    .line 192
    .line 193
    :cond_3
    const-string v2, "url"

    .line 194
    .line 195
    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    const-string v2, "action"

    .line 200
    .line 201
    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v7

    .line 205
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result p3

    .line 209
    if-nez p3, :cond_8

    .line 210
    .line 211
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result p3

    .line 215
    if-eqz p3, :cond_4

    .line 216
    .line 217
    goto/16 :goto_3

    .line 218
    .line 219
    :cond_4
    instance-of p3, p2, Landroid/app/Activity;

    .line 220
    .line 221
    if-eqz p3, :cond_8

    .line 222
    .line 223
    iget-object v3, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 224
    .line 225
    move-object v4, p2

    .line 226
    check-cast v4, Landroid/app/Activity;

    .line 227
    .line 228
    new-instance v8, Lcom/alipay/sdk/m/x/d$g;

    .line 229
    .line 230
    invoke-direct {v8, v1, v0}, Lcom/alipay/sdk/m/x/d$g;-><init>(Lcom/alipay/sdk/m/x/d$f;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    const/16 v5, 0x3f2

    .line 234
    .line 235
    invoke-static/range {v3 .. v8}, La2/d;->b(Ls2/a;Landroid/app/Activity;ILjava/lang/String;Ljava/lang/String;La2/d$a;)Z

    .line 236
    .line 237
    .line 238
    goto/16 :goto_3

    .line 239
    .line 240
    :pswitch_1
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getUrl()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p3

    .line 244
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 245
    .line 246
    invoke-static {v0, p3}, Lu2/n;->A(Ls2/a;Ljava/lang/String;)Z

    .line 247
    .line 248
    .line 249
    move-result v0

    .line 250
    if-nez v0, :cond_5

    .line 251
    .line 252
    iget-object p2, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 253
    .line 254
    const-string v0, "biz"

    .line 255
    .line 256
    const-string v1, "jsUrlErr"

    .line 257
    .line 258
    invoke-static {p2, v0, v1, p3}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 259
    .line 260
    .line 261
    goto/16 :goto_3

    .line 262
    .line 263
    :cond_5
    new-instance p3, Lorg/json/JSONObject;

    .line 264
    .line 265
    invoke-direct {p3}, Lorg/json/JSONObject;-><init>()V

    .line 266
    .line 267
    .line 268
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 269
    .line 270
    invoke-static {v0, p2}, La2/d;->c(Ls2/a;Landroid/content/Context;)Z

    .line 271
    .line 272
    .line 273
    move-result p2

    .line 274
    const-string v0, "enabled"

    .line 275
    .line 276
    invoke-virtual {p3, v0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 277
    .line 278
    .line 279
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 280
    .line 281
    :try_start_3
    const-string v2, "biz"

    .line 282
    .line 283
    const-string v3, "TbChk"
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 284
    .line 285
    :try_start_4
    invoke-static {p2}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    invoke-static {v0, v2, v3, p2}, Lc2/a;->d(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v1, p3}, Lcom/alipay/sdk/m/x/d$f;->b(Lorg/json/JSONObject;)V

    .line 293
    .line 294
    .line 295
    goto/16 :goto_3

    .line 296
    .line 297
    :catchall_1
    move-exception p1

    .line 298
    goto/16 :goto_4

    .line 299
    .line 300
    :pswitch_2
    new-instance p2, Lorg/json/JSONObject;

    .line 301
    .line 302
    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    .line 303
    .line 304
    .line 305
    const-string p3, "sdk_version"

    .line 306
    .line 307
    const-string v0, "15.8.17"

    .line 308
    .line 309
    invoke-virtual {p2, p3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 310
    .line 311
    .line 312
    :try_start_5
    const-string p3, "app_name"
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 313
    .line 314
    :try_start_6
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 315
    .line 316
    invoke-virtual {v0}, Ls2/a;->h()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    invoke-virtual {p2, p3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 321
    .line 322
    .line 323
    :try_start_7
    const-string p3, "app_version"
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 324
    .line 325
    :try_start_8
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 326
    .line 327
    invoke-virtual {v0}, Ls2/a;->m()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    invoke-virtual {p2, p3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1, p2}, Lcom/alipay/sdk/m/x/d$f;->b(Lorg/json/JSONObject;)V

    .line 335
    .line 336
    .line 337
    goto/16 :goto_3

    .line 338
    .line 339
    :pswitch_3
    const-string p2, "url"

    .line 340
    .line 341
    invoke-virtual {p3, p2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p2

    .line 345
    const-string v0, "title"

    .line 346
    .line 347
    const-string v1, ""

    .line 348
    .line 349
    invoke-virtual {p3, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object p3

    .line 353
    invoke-virtual {p0, p2, p3}, Lcom/alipay/sdk/m/x/d;->w(Ljava/lang/String;Ljava/lang/String;)Z

    .line 354
    .line 355
    .line 356
    goto :goto_3

    .line 357
    :pswitch_4
    const-string p2, "show"

    .line 358
    .line 359
    invoke-virtual {p3, p2, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 360
    .line 361
    .line 362
    move-result p2

    .line 363
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getRefreshButton()Landroid/widget/ImageView;

    .line 364
    .line 365
    .line 366
    move-result-object p3

    .line 367
    if-eqz p2, :cond_6

    .line 368
    .line 369
    const/4 v5, 0x0

    .line 370
    :cond_6
    invoke-virtual {p3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 371
    .line 372
    .line 373
    goto :goto_3

    .line 374
    :pswitch_5
    const-string p2, "show"

    .line 375
    .line 376
    invoke-virtual {p3, p2, v4}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 377
    .line 378
    .line 379
    move-result p2

    .line 380
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getBackButton()Landroid/widget/ImageView;

    .line 381
    .line 382
    .line 383
    move-result-object p3

    .line 384
    if-eqz p2, :cond_7

    .line 385
    .line 386
    const/4 v5, 0x0

    .line 387
    :cond_7
    invoke-virtual {p3, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 388
    .line 389
    .line 390
    goto :goto_3

    .line 391
    :pswitch_6
    const-string p2, "result"

    .line 392
    .line 393
    const/4 v0, 0x0

    .line 394
    invoke-virtual {p3, p2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p2

    .line 398
    invoke-static {p2}, La2/b;->c(Ljava/lang/String;)V

    .line 399
    .line 400
    .line 401
    const-string p2, "success"

    .line 402
    .line 403
    invoke-virtual {p3, p2, v6}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 404
    .line 405
    .line 406
    move-result p2

    .line 407
    invoke-virtual {p0, p2}, Lcom/alipay/sdk/m/x/d;->s(Z)V

    .line 408
    .line 409
    .line 410
    goto :goto_3

    .line 411
    :pswitch_7
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->C()V

    .line 412
    .line 413
    .line 414
    goto :goto_3

    .line 415
    :pswitch_8
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 416
    .line 417
    .line 418
    move-result-object p2

    .line 419
    invoke-virtual {p2}, Landroid/webkit/WebView;->reload()V

    .line 420
    .line 421
    .line 422
    goto :goto_3

    .line 423
    :pswitch_9
    const-string p2, "title"

    .line 424
    .line 425
    invoke-virtual {p3, p2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 426
    .line 427
    .line 428
    move-result p2

    .line 429
    if-eqz p2, :cond_8

    .line 430
    .line 431
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getTitle()Landroid/widget/TextView;

    .line 432
    .line 433
    .line 434
    move-result-object p2

    .line 435
    const-string v0, "title"

    .line 436
    .line 437
    const-string v1, ""

    .line 438
    .line 439
    invoke-virtual {p3, v0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object p3

    .line 443
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 444
    .line 445
    .line 446
    goto :goto_3

    .line 447
    :goto_2
    :try_start_9
    iget-object p3, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 448
    .line 449
    const-string v0, "biz"

    .line 450
    .line 451
    const-string v1, "jInfoErr"

    .line 452
    .line 453
    invoke-static {p3, v0, v1, p2, p1}, Lc2/a;->f(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 454
    .line 455
    .line 456
    :cond_8
    :goto_3
    monitor-exit p0

    .line 457
    return-void

    .line 458
    :goto_4
    monitor-exit p0

    .line 459
    throw p1

    .line 460
    nop

    .line 461
    :sswitch_data_0
    .sparse-switch
        -0x6a677262 -> :sswitch_9
        -0x20ee4b19 -> :sswitch_8
        0x2e04e7 -> :sswitch_7
        0x2fb91e -> :sswitch_6
        0x6942258 -> :sswitch_5
        0x40b292db -> :sswitch_4
        0x65883baa -> :sswitch_3
        0x71a18ef9 -> :sswitch_2
        0x7417e808 -> :sswitch_1
        0x7938d5ed -> :sswitch_0
    .end sparse-switch

    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public declared-synchronized r(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p2, p0, Lcom/alipay/sdk/m/x/d;->f:Ljava/lang/String;

    .line 3
    .line 4
    iget-object p2, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 5
    .line 6
    invoke-virtual {p2}, Lcom/alipay/sdk/m/x/e;->getTitle()Landroid/widget/TextView;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    iput-boolean p3, p0, Lcom/alipay/sdk/m/x/d;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    monitor-exit p0

    .line 19
    throw p1
.end method

.method public final declared-synchronized s(Z)V
    .locals 0

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, La2/b;->d(Z)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    monitor-exit p0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    monitor-exit p0

    .line 14
    throw p1
.end method

.method public final declared-synchronized v(Ljava/lang/String;)V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 3
    .line 4
    invoke-static {v0, p1}, Lu2/n;->I(Ls2/a;Ljava/lang/String;)Ljava/util/Map;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const-string v1, "callNativeFunc"

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const-string p1, "func"

    .line 17
    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Ljava/lang/String;

    .line 23
    .line 24
    const-string v1, "cbId"

    .line 25
    .line 26
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ljava/lang/String;

    .line 31
    .line 32
    const-string v2, "data"

    .line 33
    .line 34
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {p0, p1, v1, v0}, Lcom/alipay/sdk/m/x/d;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto/16 :goto_2

    .line 47
    .line 48
    :cond_0
    const-string v1, "onBack"

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/d;->C()V

    .line 57
    .line 58
    .line 59
    goto/16 :goto_1

    .line 60
    .line 61
    :cond_1
    const-string v1, "setTitle"

    .line 62
    .line 63
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    const-string v1, "title"

    .line 70
    .line 71
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    iget-object p1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getTitle()Landroid/widget/TextView;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string v1, "title"

    .line 84
    .line 85
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Ljava/lang/CharSequence;

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    goto/16 :goto_1

    .line 95
    .line 96
    :cond_2
    const-string v1, "onRefresh"

    .line 97
    .line 98
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_3

    .line 103
    .line 104
    iget-object p1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 105
    .line 106
    invoke-virtual {p1}, Lcom/alipay/sdk/m/x/e;->getWebView()Landroid/webkit/WebView;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Landroid/webkit/WebView;->reload()V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    const-string v1, "showBackButton"

    .line 115
    .line 116
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-eqz v1, :cond_5

    .line 121
    .line 122
    const-string v1, "bshow"

    .line 123
    .line 124
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_5

    .line 129
    .line 130
    const-string p1, "bshow"

    .line 131
    .line 132
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    check-cast p1, Ljava/lang/CharSequence;

    .line 137
    .line 138
    const-string v0, "true"

    .line 139
    .line 140
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/alipay/sdk/m/x/e;->getBackButton()Landroid/widget/ImageView;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz p1, :cond_4

    .line 151
    .line 152
    const/4 p1, 0x0

    .line 153
    goto :goto_0

    .line 154
    :cond_4
    const/4 p1, 0x4

    .line 155
    :goto_0
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_5
    const-string v1, "onExit"

    .line 160
    .line 161
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    if-eqz v1, :cond_6

    .line 166
    .line 167
    const-string p1, "result"

    .line 168
    .line 169
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    check-cast p1, Ljava/lang/String;

    .line 174
    .line 175
    invoke-static {p1}, La2/b;->c(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    const-string p1, "bsucc"

    .line 179
    .line 180
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    check-cast p1, Ljava/lang/CharSequence;

    .line 185
    .line 186
    const-string v0, "true"

    .line 187
    .line 188
    invoke-static {v0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    invoke-virtual {p0, p1}, Lcom/alipay/sdk/m/x/d;->s(Z)V

    .line 193
    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_6
    const-string v0, "onLoadJs"

    .line 197
    .line 198
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    if-eqz p1, :cond_7

    .line 203
    .line 204
    iget-object p1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 205
    .line 206
    const-string v0, "javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n"

    .line 207
    .line 208
    invoke-virtual {p1, v0}, Lcom/alipay/sdk/m/x/e;->f(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 209
    .line 210
    .line 211
    :cond_7
    :goto_1
    monitor-exit p0

    .line 212
    return-void

    .line 213
    :goto_2
    monitor-exit p0

    .line 214
    throw p1
.end method

.method public final declared-synchronized w(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 15

    .line 1
    move-object v1, p0

    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    iget-object v0, v1, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_1
    new-instance v3, Lcom/alipay/sdk/m/x/e$e;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/c;->m()Z

    .line 9
    .line 10
    .line 11
    move-result v4

    .line 12
    const/4 v5, 0x1

    .line 13
    xor-int/2addr v4, v5

    .line 14
    invoke-virtual {p0}, Lcom/alipay/sdk/m/x/c;->m()Z

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    xor-int/2addr v6, v5

    .line 19
    invoke-direct {v3, v4, v6}, Lcom/alipay/sdk/m/x/e$e;-><init>(ZZ)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/alipay/sdk/m/x/e;

    .line 23
    .line 24
    iget-object v6, v1, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;

    .line 25
    .line 26
    iget-object v7, v1, Lcom/alipay/sdk/m/x/d;->h:Ls2/a;

    .line 27
    .line 28
    invoke-direct {v4, v6, v7, v3}, Lcom/alipay/sdk/m/x/e;-><init>(Landroid/content/Context;Ls2/a;Lcom/alipay/sdk/m/x/e$e;)V

    .line 29
    .line 30
    .line 31
    iput-object v4, v1, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 32
    .line 33
    invoke-virtual {v4, p0}, Lcom/alipay/sdk/m/x/e;->setChromeProxy(Lcom/alipay/sdk/m/x/e$f;)V

    .line 34
    .line 35
    .line 36
    iget-object v3, v1, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 37
    .line 38
    invoke-virtual {v3, p0}, Lcom/alipay/sdk/m/x/e;->setWebClientProxy(Lcom/alipay/sdk/m/x/e$g;)V

    .line 39
    .line 40
    .line 41
    iget-object v3, v1, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 42
    .line 43
    invoke-virtual {v3, p0}, Lcom/alipay/sdk/m/x/e;->setWebEventProxy(Lcom/alipay/sdk/m/x/e$h;)V

    .line 44
    .line 45
    .line 46
    invoke-static/range {p2 .. p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_0

    .line 51
    .line 52
    iget-object v3, v1, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 53
    .line 54
    invoke-virtual {v3}, Lcom/alipay/sdk/m/x/e;->getTitle()Landroid/widget/TextView;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    move-object/from16 v4, p2

    .line 59
    .line 60
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 61
    .line 62
    .line 63
    :cond_0
    :try_start_2
    iput-boolean v5, v1, Lcom/alipay/sdk/m/x/d;->g:Z

    .line 64
    .line 65
    iget-object v3, v1, Lcom/alipay/sdk/m/x/d;->k:Lx2/c;

    .line 66
    .line 67
    invoke-virtual {v3, v0}, Lx2/c;->b(Lcom/alipay/sdk/m/x/e;)V

    .line 68
    .line 69
    .line 70
    new-instance v3, Landroid/view/animation/TranslateAnimation;

    .line 71
    .line 72
    const/4 v13, 0x1

    .line 73
    const/4 v14, 0x0

    .line 74
    const/4 v7, 0x1

    .line 75
    const/high16 v8, 0x3f800000    # 1.0f

    .line 76
    .line 77
    const/4 v9, 0x1

    .line 78
    const/4 v10, 0x0

    .line 79
    const/4 v11, 0x1

    .line 80
    const/4 v12, 0x0

    .line 81
    move-object v6, v3

    .line 82
    invoke-direct/range {v6 .. v14}, Landroid/view/animation/TranslateAnimation;-><init>(IFIFIFIF)V

    .line 83
    .line 84
    .line 85
    const-wide/16 v6, 0x190

    .line 86
    .line 87
    invoke-virtual {v3, v6, v7}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v2}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 91
    .line 92
    .line 93
    new-instance v2, Lcom/alipay/sdk/m/x/d$c;

    .line 94
    .line 95
    move-object/from16 v4, p1

    .line 96
    .line 97
    invoke-direct {v2, p0, v0, v4}, Lcom/alipay/sdk/m/x/d$c;-><init>(Lcom/alipay/sdk/m/x/d;Lcom/alipay/sdk/m/x/e;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v3, v2}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 101
    .line 102
    .line 103
    iget-object v0, v1, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 104
    .line 105
    invoke-virtual {v0, v3}, Landroid/view/View;->setAnimation(Landroid/view/animation/Animation;)V

    .line 106
    .line 107
    .line 108
    iget-object v0, v1, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 109
    .line 110
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 111
    .line 112
    .line 113
    monitor-exit p0

    .line 114
    return v5

    .line 115
    :catchall_0
    move-exception v0

    .line 116
    goto :goto_0

    .line 117
    :catchall_1
    monitor-exit p0

    .line 118
    return v2

    .line 119
    :goto_0
    monitor-exit p0

    .line 120
    throw v0
.end method

.method public x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/alipay/sdk/m/x/d;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public final declared-synchronized y()Z
    .locals 12

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->k:Lx2/c;

    .line 3
    .line 4
    invoke-virtual {v0}, Lx2/c;->c()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iput-boolean v1, p0, Lcom/alipay/sdk/m/x/d;->g:Z

    .line 20
    .line 21
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/alipay/sdk/m/x/d;->k:Lx2/c;

    .line 24
    .line 25
    invoke-virtual {v2}, Lx2/c;->d()Lcom/alipay/sdk/m/x/e;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iput-object v2, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 30
    .line 31
    new-instance v2, Landroid/view/animation/TranslateAnimation;

    .line 32
    .line 33
    const/4 v10, 0x1

    .line 34
    const/4 v11, 0x0

    .line 35
    const/4 v4, 0x1

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v6, 0x1

    .line 38
    const/high16 v7, 0x3f800000    # 1.0f

    .line 39
    .line 40
    const/4 v8, 0x1

    .line 41
    const/4 v9, 0x0

    .line 42
    move-object v3, v2

    .line 43
    invoke-direct/range {v3 .. v11}, Landroid/view/animation/TranslateAnimation;-><init>(IFIFIFIF)V

    .line 44
    .line 45
    .line 46
    const-wide/16 v3, 0x190

    .line 47
    .line 48
    invoke-virtual {v2, v3, v4}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 49
    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-virtual {v2, v3}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 53
    .line 54
    .line 55
    new-instance v3, Lcom/alipay/sdk/m/x/d$b;

    .line 56
    .line 57
    invoke-direct {v3, p0, v0}, Lcom/alipay/sdk/m/x/d$b;-><init>(Lcom/alipay/sdk/m/x/d;Lcom/alipay/sdk/m/x/e;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v3}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroid/view/View;->setAnimation(Landroid/view/animation/Animation;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    .line 73
    .line 74
    :goto_0
    monitor-exit p0

    .line 75
    return v1

    .line 76
    :goto_1
    monitor-exit p0

    .line 77
    throw v0
.end method

.method public final declared-synchronized z()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/alipay/sdk/m/x/c;->a:Landroid/app/Activity;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/alipay/sdk/m/x/d;->j:Lcom/alipay/sdk/m/x/e;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    iget-boolean v2, p0, Lcom/alipay/sdk/m/x/d;->e:Z

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_2

    .line 21
    :cond_1
    const-string v0, "javascript:window.AlipayJSBridge.callListener(\'h5BackAction\');"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Lcom/alipay/sdk/m/x/e;->f(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    :goto_0
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :cond_2
    :goto_1
    monitor-exit p0

    .line 29
    return-void

    .line 30
    :goto_2
    monitor-exit p0

    .line 31
    throw v0
.end method
