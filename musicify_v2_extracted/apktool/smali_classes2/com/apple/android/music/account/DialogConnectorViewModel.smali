.class public final Lcom/apple/android/music/account/DialogConnectorViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/account/DialogConnectorViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 X2\u00020\u0001:\u0001YB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J1\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000c\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J-\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010\"\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\"\u0010\u0018J%\u0010$\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e\u00a2\u0006\u0004\u0008$\u0010%J!\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e\u00a2\u0006\u0004\u0008&\u0010\'J%\u0010(\u001a\u00020\u00112\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00110\u001cj\u0002`\u001e\u00a2\u0006\u0004\u0008(\u0010%J!\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e\u00a2\u0006\u0004\u0008)\u0010\'J\u000f\u0010*\u001a\u00020\u0011H\u0014\u00a2\u0006\u0004\u0008*\u0010\u0018J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008+\u0010\u0013J\r\u0010,\u001a\u00020\u0011\u00a2\u0006\u0004\u0008,\u0010\u0018J\r\u0010-\u001a\u00020\u0011\u00a2\u0006\u0004\u0008-\u0010\u0018J\u0015\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.\u00a2\u0006\u0004\u00080\u00101R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u0010\u0013R\u001a\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u001d\u0010:\u001a\u0008\u0012\u0004\u0012\u00020\u0006098\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u00108R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n098\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010;\u001a\u0004\u0008@\u0010=R\u001a\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u00108R\u001d\u0010B\u001a\u0008\u0012\u0004\u0012\u00020\u0006098\u0006\u00a2\u0006\u000c\n\u0004\u0008B\u0010;\u001a\u0004\u0008C\u0010=R\u001a\u0010D\u001a\u0008\u0012\u0004\u0012\u00020\u0006068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u00108R\u001d\u0010E\u001a\u0008\u0012\u0004\u0012\u00020\u0006098\u0006\u00a2\u0006\u000c\n\u0004\u0008E\u0010;\u001a\u0004\u0008F\u0010=R\u001d\u0010H\u001a\u0008\u0012\u0004\u0012\u00020\u00060G8\u0006\u00a2\u0006\u000c\n\u0004\u0008H\u0010I\u001a\u0004\u0008J\u0010KR\"\u0010N\u001a\u0010\u0012\u000c\u0012\n M*\u0004\u0018\u00010\u001a0\u001a0L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010OR\u001d\u0010Q\u001a\u0008\u0012\u0004\u0012\u00020\u001a0P8\u0006\u00a2\u0006\u000c\n\u0004\u0008Q\u0010R\u001a\u0004\u0008S\u0010TR*\u0010U\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008U\u0010VR*\u0010W\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008W\u0010V\u00a8\u0006Z"
    }
    d2 = {
        "Lcom/apple/android/music/account/DialogConnectorViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "authentication",
        "standard",
        "commerceWebView",
        "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
        "amsAuthType",
        "isAnyDialogVisible",
        "(ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z",
        "()Z",
        "Lg7/a;",
        "dialogState",
        "",
        "showAuthenticationDialog",
        "(Lg7/a;)V",
        "authType",
        "showAMSAuthWithType",
        "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V",
        "hideAMSAuthWithType",
        "()V",
        "hideAuthenticationDialog",
        "",
        "url",
        "Lkotlin/Function1;",
        "Lyb/d;",
        "Lcom/apple/android/music/bootstrapper/storeapi/ProtocolDialogActionCallback;",
        "dialogActionCallback",
        "showCommerceWebDialog",
        "(Ljava/lang/String;Loi/l;)V",
        "hideCommerceWebDialog",
        "callback",
        "setPendingCommerceWebViewCallback",
        "(Loi/l;)V",
        "consumePendingCommerceWebViewCallback",
        "()Loi/l;",
        "setPendingPrivacySplashCallback",
        "consumePendingPrivacySplashCallback",
        "onCleared",
        "showAuthFlowDialog",
        "hideAuthFlowDialog",
        "cancelAction",
        "Lyb/b;",
        "buttonSelected",
        "continueStandardDialog",
        "(Lyb/b;)V",
        "Lg7/a;",
        "getDialogState",
        "()Lg7/a;",
        "setDialogState",
        "LQj/j0;",
        "_shouldShowAuthenticationDialog",
        "LQj/j0;",
        "LQj/x0;",
        "shouldShowAuthenticationDialog",
        "LQj/x0;",
        "getShouldShowAuthenticationDialog",
        "()LQj/x0;",
        "_shouldShowAMSAuthWithType",
        "shouldShowAMSAuthWithType",
        "getShouldShowAMSAuthWithType",
        "_shouldShowStandardDialog",
        "shouldShowStandardDialog",
        "getShouldShowStandardDialog",
        "_shouldShowCommerceWebView",
        "shouldShowCommerceWebView",
        "getShouldShowCommerceWebView",
        "LQj/g;",
        "anyDialogVisible",
        "LQj/g;",
        "getAnyDialogVisible",
        "()LQj/g;",
        "Landroidx/lifecycle/MutableLiveData;",
        "kotlin.jvm.PlatformType",
        "_commerceUrl",
        "Landroidx/lifecycle/MutableLiveData;",
        "Landroidx/lifecycle/H;",
        "commerceUrl",
        "Landroidx/lifecycle/H;",
        "getCommerceUrl",
        "()Landroidx/lifecycle/H;",
        "pendingPrivacySplashCallback",
        "Loi/l;",
        "pendingCommerceWebViewCallback",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/account/DialogConnectorViewModel$a;

.field private static final TAG:Ljava/lang/String; = "DialogConnectorViewModel"


# instance fields
.field private final _commerceUrl:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _shouldShowAMSAuthWithType:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            ">;"
        }
    .end annotation
.end field

.field private final _shouldShowAuthenticationDialog:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _shouldShowCommerceWebView:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _shouldShowStandardDialog:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final anyDialogVisible:LQj/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final commerceUrl:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private dialogState:Lg7/a;

.field private pendingCommerceWebViewCallback:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private pendingPrivacySplashCallback:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final shouldShowAMSAuthWithType:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            ">;"
        }
    .end annotation
.end field

.field private final shouldShowAuthenticationDialog:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final shouldShowCommerceWebView:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final shouldShowStandardDialog:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/account/DialogConnectorViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/account/DialogConnectorViewModel;->Companion:Lcom/apple/android/music/account/DialogConnectorViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 6

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 10
    .line 11
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAuthenticationDialog:LQj/j0;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iput-object v1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowAuthenticationDialog:LQj/x0;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iput-object v2, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAMSAuthWithType:LQj/j0;

    .line 29
    .line 30
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iput-object v3, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowAMSAuthWithType:LQj/x0;

    .line 35
    .line 36
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    iput-object v3, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowStandardDialog:LQj/j0;

    .line 41
    .line 42
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    iput-object v4, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowStandardDialog:LQj/x0;

    .line 47
    .line 48
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowCommerceWebView:LQj/j0;

    .line 53
    .line 54
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    iput-object v4, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowCommerceWebView:LQj/x0;

    .line 59
    .line 60
    new-instance v4, Lcom/apple/android/music/account/DialogConnectorViewModel$b;

    .line 61
    .line 62
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/account/DialogConnectorViewModel$b;-><init>(Lcom/apple/android/music/account/DialogConnectorViewModel;Lkotlin/coroutines/Continuation;)V

    .line 63
    .line 64
    .line 65
    const/4 v1, 0x4

    .line 66
    new-array v1, v1, [LQj/g;

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    aput-object v0, v1, v5

    .line 70
    .line 71
    const/4 v0, 0x1

    .line 72
    aput-object v3, v1, v0

    .line 73
    .line 74
    const/4 v0, 0x2

    .line 75
    aput-object p1, v1, v0

    .line 76
    .line 77
    const/4 p1, 0x3

    .line 78
    aput-object v2, v1, p1

    .line 79
    .line 80
    new-instance p1, LQj/e0;

    .line 81
    .line 82
    invoke-direct {p1, v1, v4}, LQj/e0;-><init>([LQj/g;Loi/s;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->anyDialogVisible:LQj/g;

    .line 86
    .line 87
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 88
    .line 89
    const-string v0, ""

    .line 90
    .line 91
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_commerceUrl:Landroidx/lifecycle/MutableLiveData;

    .line 95
    .line 96
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->commerceUrl:Landroidx/lifecycle/H;

    .line 97
    .line 98
    return-void
.end method

.method public static final synthetic access$isAnyDialogVisible(Lcom/apple/android/music/account/DialogConnectorViewModel;ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/account/DialogConnectorViewModel;->isAnyDialogVisible(ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final isAnyDialogVisible(ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z
    .locals 0

    .line 1
    if-nez p1, :cond_1

    if-nez p2, :cond_1

    if-nez p3, :cond_1

    if-eqz p4, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public final cancelAction()V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->dialogState:Lg7/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lyb/d;

    .line 6
    .line 7
    invoke-direct {v0}, Lyb/d;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, Lyb/d;->c:Z

    .line 12
    .line 13
    iget-object p0, p0, Lg7/a;->b:Loi/l;

    .line 14
    .line 15
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final consumePendingCommerceWebViewCallback()Loi/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingCommerceWebViewCallback:Loi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingCommerceWebViewCallback:Loi/l;

    .line 5
    .line 6
    return-object v0
.end method

.method public final consumePendingPrivacySplashCallback()Loi/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Loi/l<",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingPrivacySplashCallback:Loi/l;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingPrivacySplashCallback:Loi/l;

    .line 5
    .line 6
    return-object v0
.end method

.method public final continueStandardDialog(Lyb/b;)V
    .locals 3

    .line 1
    const-string v0, "buttonSelected"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/account/DialogConnectorViewModel$c;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/account/DialogConnectorViewModel$c;-><init>(Lcom/apple/android/music/account/DialogConnectorViewModel;Lyb/b;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final getAnyDialogVisible()LQj/g;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/g<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->anyDialogVisible:LQj/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCommerceUrl()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->commerceUrl:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDialogState()Lg7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->dialogState:Lg7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShouldShowAMSAuthWithType()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowAMSAuthWithType:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShouldShowAuthenticationDialog()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowAuthenticationDialog:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShouldShowCommerceWebView()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowCommerceWebView:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShouldShowStandardDialog()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->shouldShowStandardDialog:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hideAMSAuthWithType()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAMSAuthWithType:LQj/j0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final hideAuthFlowDialog()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowStandardDialog:LQj/j0;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->dialogState:Lg7/a;

    .line 10
    .line 11
    return-void
.end method

.method public final hideAuthenticationDialog()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAuthenticationDialog:LQj/j0;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {p0, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final hideCommerceWebDialog()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->consumePendingCommerceWebViewCallback()Loi/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v1, Lyb/d;

    .line 8
    .line 9
    invoke-direct {v1}, Lyb/d;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    iput-boolean v2, v1, Lyb/d;->c:Z

    .line 14
    .line 15
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowCommerceWebView:LQj/j0;

    .line 19
    .line 20
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-interface {v0, v1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_commerceUrl:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    const-string v0, ""

    .line 28
    .line 29
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final isAnyDialogVisible()Z
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAuthenticationDialog:LQj/j0;

    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    .line 3
    iget-object v1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowStandardDialog:LQj/j0;

    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 4
    iget-object v2, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowCommerceWebView:LQj/j0;

    invoke-interface {v2}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    .line 5
    iget-object v3, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAMSAuthWithType:LQj/j0;

    invoke-interface {v3}, LQj/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;

    .line 6
    invoke-direct {p0, v0, v1, v2, v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->isAnyDialogVisible(ZZZLcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)Z

    move-result p0

    return p0
.end method

.method public onCleared()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->consumePendingPrivacySplashCallback()Loi/l;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v2, Lyb/d;

    .line 12
    .line 13
    invoke-direct {v2}, Lyb/d;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-boolean v1, v2, Lyb/d;->c:Z

    .line 17
    .line 18
    invoke-interface {v0, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->consumePendingCommerceWebViewCallback()Loi/l;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    if-eqz p0, :cond_1

    .line 26
    .line 27
    new-instance v0, Lyb/d;

    .line 28
    .line 29
    invoke-direct {v0}, Lyb/d;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-boolean v1, v0, Lyb/d;->c:Z

    .line 33
    .line 34
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final setDialogState(Lg7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->dialogState:Lg7/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setPendingCommerceWebViewCallback(Loi/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingCommerceWebViewCallback:Loi/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v1, Lyb/d;

    .line 11
    .line 12
    invoke-direct {v1}, Lyb/d;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    iput-boolean v2, v1, Lyb/d;->c:Z

    .line 17
    .line 18
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingCommerceWebViewCallback:Loi/l;

    .line 22
    .line 23
    return-void
.end method

.method public final setPendingPrivacySplashCallback(Loi/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "callback"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingPrivacySplashCallback:Loi/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v1, Lyb/d;

    .line 11
    .line 12
    invoke-direct {v1}, Lyb/d;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    iput-boolean v2, v1, Lyb/d;->c:Z

    .line 17
    .line 18
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->pendingPrivacySplashCallback:Loi/l;

    .line 22
    .line 23
    return-void
.end method

.method public final showAMSAuthWithType(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;)V
    .locals 1

    .line 1
    const-string v0, "authType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAMSAuthWithType:LQj/j0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final showAuthFlowDialog(Lg7/a;)V
    .locals 1

    .line 1
    const-string v0, "dialogState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->dialogState:Lg7/a;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowStandardDialog:LQj/j0;

    .line 9
    .line 10
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final showAuthenticationDialog(Lg7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->dialogState:Lg7/a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowAuthenticationDialog:LQj/j0;

    .line 4
    .line 5
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final showCommerceWebDialog(Ljava/lang/String;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/l<",
            "-",
            "Lyb/d;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dialogActionCallback"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2}, Lcom/apple/android/music/account/DialogConnectorViewModel;->setPendingCommerceWebViewCallback(Loi/l;)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_shouldShowCommerceWebView:LQj/j0;

    .line 15
    .line 16
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-interface {p2, v0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/account/DialogConnectorViewModel;->_commerceUrl:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
