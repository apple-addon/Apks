.class public final Ly1/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/b;
.implements LA1/g$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly1/n$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAliyunpanClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliyunpanClient.kt\ncom/alicloud/databox/opensdk/AliyunpanClient\n+ 2 AliyunpanException.kt\ncom/alicloud/databox/opensdk/AliyunpanException$Companion\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,413:1\n19#2:414\n19#2:415\n19#2:416\n19#2:417\n19#2:418\n19#2:426\n19#2:427\n19#2:428\n479#3,7:419\n*S KotlinDebug\n*F\n+ 1 AliyunpanClient.kt\ncom/alicloud/databox/opensdk/AliyunpanClient\n*L\n118#1:414\n271#1:415\n294#1:416\n333#1:417\n338#1:418\n75#1:426\n138#1:427\n148#1:428\n356#1:419,7\n*E\n"
.end annotation


# static fields
.field public static final e:Ly1/n$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final f:Ljava/lang/String; = "AliyunpanClient"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final g:Ljava/lang/String; = "code"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final h:Ljava/lang/String; = "error"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field public final a:Ly1/o;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Landroid/os/Handler;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final c:Lac/D;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final d:Lokhttp3/OkHttpClient;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ly1/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ly1/n$a;-><init>(Lzc/w;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ly1/n;->e:Ly1/n$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ly1/o;)V
    .locals 7

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly1/n;->a:Ly1/o;

    .line 3
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {v1}, Lzc/L;->m(Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 4
    new-instance v0, Ly1/n$b;

    invoke-direct {v0, p0}, Ly1/n$b;-><init>(Ly1/n;)V

    invoke-static {v0}, Lac/E;->c(Lyc/a;)Lac/D;

    move-result-object v0

    iput-object v0, p0, Ly1/n;->c:Lac/D;

    .line 5
    sget-object v0, LA1/f;->a:LA1/f;

    invoke-virtual {v0, p0, p1}, LA1/f;->b(LA1/g$a;LA1/b$b;)Lokhttp3/OkHttpClient;

    move-result-object v0

    iput-object v0, p0, Ly1/n;->d:Lokhttp3/OkHttpClient;

    .line 6
    invoke-virtual {p1}, Ly1/o;->e()Landroid/content/Context;

    move-result-object v2

    .line 7
    invoke-virtual {p1}, Ly1/o;->f()Ly1/q;

    move-result-object p1

    .line 8
    invoke-virtual {p1}, Ly1/q;->j()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 9
    sget-object v1, Ly1/c;->a:Ly1/c;

    sget-object v3, Ly1/a;->a:Ly1/a;

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Ly1/c;->c(Ly1/c;Landroid/content/Context;Ly1/a;Ljava/lang/String;ILjava/lang/Object;)V

    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, Ly1/c;->a:Ly1/c;

    sget-object v3, Ly1/a;->e:Ly1/a;

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Ly1/c;->c(Ly1/c;Landroid/content/Context;Ly1/a;Ljava/lang/String;ILjava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public synthetic constructor <init>(Ly1/o;Lzc/w;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly1/n;-><init>(Ly1/o;)V

    return-void
.end method

.method public static final B(Ly1/o;)Ly1/n;
    .locals 1
    .param p0    # Ly1/o;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    sget-object v0, Ly1/n;->e:Ly1/n$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ly1/n$a;->a(Ly1/o;)Ly1/n;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final D(Ly1/n;Ly1/w;Landroid/content/Context;Ly1/w;Ly1/z;)V
    .locals 3

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$onFailure"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$context"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "$onSuccess"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p4}, Ly1/z;->b()Ly1/z$a;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    invoke-virtual {p4}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object p4

    .line 29
    const-string v0, "redirectUri"

    .line 30
    .line 31
    invoke-virtual {p4, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p4

    .line 35
    invoke-static {p4, v0}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p4}, Ly1/n;->L(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    const-string v1, "oauth redirectUri error"

    .line 43
    .line 44
    const-string v2, "AliyunpanClient"

    .line 45
    .line 46
    if-eqz v0, :cond_0

    .line 47
    .line 48
    sget-object p0, Ly1/r;->c:Ly1/r$a;

    .line 49
    .line 50
    new-instance p0, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string p2, "redirectUri is error uri = "

    .line 56
    .line 57
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    new-instance p2, Ly1/r;

    .line 68
    .line 69
    const-string p3, "AuthRedirectInvalid"

    .line 70
    .line 71
    invoke-direct {p2, p3, p0}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Ly1/x;->a:Ly1/x;

    .line 75
    .line 76
    invoke-virtual {p0, v2, v1, p2}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, p2}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_0
    invoke-virtual {p0, p2, p4}, Ly1/n;->Q(Landroid/content/Context;Ljava/lang/String;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_1

    .line 88
    .line 89
    sget-object p0, Ly1/x;->a:Ly1/x;

    .line 90
    .line 91
    new-instance p1, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string p2, "oauth redirectUri = "

    .line 97
    .line 98
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p0, v2, p1}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    const/4 p0, 0x0

    .line 112
    invoke-interface {p3, p0}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_1
    sget-object p0, Ly1/r;->c:Ly1/r$a;

    .line 117
    .line 118
    new-instance p0, Ly1/r;

    .line 119
    .line 120
    const-string p2, "AuthRedirectError"

    .line 121
    .line 122
    const-string p3, "start redirect failed"

    .line 123
    .line 124
    invoke-direct {p0, p2, p3}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    sget-object p2, Ly1/x;->a:Ly1/x;

    .line 128
    .line 129
    invoke-virtual {p2, v2, v1, p0}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 130
    .line 131
    .line 132
    invoke-interface {p1, p0}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :goto_0
    return-void
.end method

.method public static final E(Ly1/w;Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const-string v0, "$onFailure"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ly1/x;->a:Ly1/x;

    .line 7
    .line 8
    const-string v1, "it"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "AliyunpanClient"

    .line 14
    .line 15
    const-string v2, "oauth request failed"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, p1}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static final H(Ly1/n;Ly1/w;Ly1/w;Lorg/json/JSONObject;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$onSuccess"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$onFailure"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance v1, Ly1/h;

    .line 19
    .line 20
    invoke-direct {v1, p3, p0, p1, p2}, Ly1/h;-><init>(Lorg/json/JSONObject;Ly1/n;Ly1/w;Ly1/w;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static final I(Lorg/json/JSONObject;Ly1/n;Ly1/w;Ly1/w;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$onSuccess"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$onFailure"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1, p0, p2, p3}, Ly1/n;->F(Lorg/json/JSONObject;Ly1/w;Ly1/w;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    sget-object p0, Ly1/x;->a:Ly1/x;

    .line 23
    .line 24
    const-string p1, "AliyunpanClient"

    .line 25
    .line 26
    const-string p2, "oauthQRCode TokenServer not implement getOAuthQRCodeRequest"

    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Ly1/r;->c:Ly1/r$a;

    .line 32
    .line 33
    new-instance p0, Ly1/r;

    .line 34
    .line 35
    const-string p1, "AuthQRCodeError"

    .line 36
    .line 37
    const-string p2, "TokenServer not implement getOAuthQRCodeRequest"

    .line 38
    .line 39
    invoke-direct {p0, p1, p2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p3, p0}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

.method public static final J(Ly1/w;Ly1/n;Ly1/z;)V
    .locals 5

    .line 1
    const-string v0, "$onSuccess"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$0"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Ly1/z;->b()Ly1/z$a;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-string v0, "qrCodeUrl"

    .line 20
    .line 21
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "sid"

    .line 26
    .line 27
    invoke-virtual {p2, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    new-instance v2, Lz1/d;

    .line 32
    .line 33
    iget-object v3, p1, Ly1/n;->a:Ly1/o;

    .line 34
    .line 35
    invoke-virtual {v3}, Ly1/o;->k()Ly1/u;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const-string v4, "qrcodeUrl"

    .line 40
    .line 41
    invoke-static {v0, v4}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p2, v1}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-direct {v2, p1, v3, v0, p2}, Lz1/d;-><init>(Ly1/n;Ly1/u;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p0, v2}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public static final K(Ly1/w;Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const-string v0, "$onFailure"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ly1/x;->a:Ly1/x;

    .line 7
    .line 8
    const-string v1, "it"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "AliyunpanClient"

    .line 14
    .line 15
    const-string v2, "oauth qrcode request failed"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, p1}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public static synthetic f(Lorg/json/JSONObject;Ly1/q;Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Ly1/n;->x(Lorg/json/JSONObject;Ly1/q;Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g(Lorg/json/JSONObject;Ly1/n;Ly1/w;Ly1/w;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ly1/n;->I(Lorg/json/JSONObject;Ly1/n;Ly1/w;Ly1/w;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic h(Ly1/w;Ly1/n;Ly1/z;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Ly1/n;->J(Ly1/w;Ly1/n;Ly1/z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic i(Ly1/n;Ly1/w;Ly1/w;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ly1/n;->H(Ly1/n;Ly1/w;Ly1/w;Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic j(Ly1/n;Ly1/w;Landroid/content/Context;Ly1/w;Ly1/z;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Ly1/n;->D(Ly1/n;Ly1/w;Landroid/content/Context;Ly1/w;Ly1/z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly1/n;->K(Ly1/w;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic l(Landroid/content/Context;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly1/n;->v(Landroid/content/Context;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Ly1/n;Ly1/q;Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Ly1/n;->w(Ly1/n;Ly1/q;Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Ly1/q;Landroid/content/Context;Ly1/z;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Ly1/n;->u(Ly1/q;Landroid/content/Context;Ly1/z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ly1/n;->E(Ly1/w;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic p(Ly1/n;)Ly1/o;
    .locals 0

    .line 1
    iget-object p0, p0, Ly1/n;->a:Ly1/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic s(Ly1/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;ILjava/lang/Object;)V
    .locals 6

    .line 1
    and-int/lit8 p6, p6, 0x4

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    move-object v3, p3

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-virtual/range {v0 .. v5}, Ly1/n;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static final u(Ly1/q;Landroid/content/Context;Ly1/z;)V
    .locals 7

    .line 1
    const-string v0, "AliyunpanClient"

    .line 2
    .line 3
    const-string v1, "$credentials"

    .line 4
    .line 5
    invoke-static {p0, v1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "$context"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p2}, Ly1/z;->b()Ly1/z$a;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Ly1/z$a;->a()Lorg/json/JSONObject;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p0, p2}, Ly1/q;->k(Lorg/json/JSONObject;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Ly1/x;->a:Ly1/x;

    .line 25
    .line 26
    const-string p2, "fetchToken getTokenRequest success"

    .line 27
    .line 28
    invoke-virtual {p0, v0, p2}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    sget-object v1, Ly1/c;->a:Ly1/c;

    .line 32
    .line 33
    sget-object v3, Ly1/a;->a:Ly1/a;

    .line 34
    .line 35
    const/4 v5, 0x4

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v4, 0x0

    .line 38
    move-object v2, p1

    .line 39
    invoke-static/range {v1 .. v6}, Ly1/c;->c(Ly1/c;Landroid/content/Context;Ly1/a;Ljava/lang/String;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception p0

    .line 44
    sget-object p2, Ly1/x;->a:Ly1/x;

    .line 45
    .line 46
    const-string v1, "fetchToken getTokenRequest failed"

    .line 47
    .line 48
    invoke-virtual {p2, v0, v1, p0}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 49
    .line 50
    .line 51
    sget-object p2, Ly1/c;->a:Ly1/c;

    .line 52
    .line 53
    sget-object v0, Ly1/a;->b:Ly1/a;

    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-virtual {p2, p1, v0, p0}, Ly1/c;->b(Landroid/content/Context;Ly1/a;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method public static final v(Landroid/content/Context;Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const-string v0, "$context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ly1/x;->a:Ly1/x;

    .line 7
    .line 8
    const-string v1, "it"

    .line 9
    .line 10
    invoke-static {p1, v1}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "AliyunpanClient"

    .line 14
    .line 15
    const-string v2, "fetchToken getTokenRequest failed"

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2, p1}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Ly1/c;->a:Ly1/c;

    .line 21
    .line 22
    sget-object v1, Ly1/a;->b:Ly1/a;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p0, v1, p1}, Ly1/c;->b(Landroid/content/Context;Ly1/a;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static final w(Ly1/n;Ly1/q;Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$credentials"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$context"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance v0, Ly1/f;

    .line 19
    .line 20
    invoke-direct {v0, p3, p1, p2}, Ly1/f;-><init>(Lorg/json/JSONObject;Ly1/q;Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public static final x(Lorg/json/JSONObject;Ly1/q;Landroid/content/Context;)V
    .locals 7

    .line 1
    const-string v0, "$credentials"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "AliyunpanClient"

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-virtual {p1, p0}, Ly1/q;->k(Lorg/json/JSONObject;)V

    .line 16
    .line 17
    .line 18
    sget-object p0, Ly1/x;->a:Ly1/x;

    .line 19
    .line 20
    const-string p1, "fetchToken getToken success"

    .line 21
    .line 22
    invoke-virtual {p0, v0, p1}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object v1, Ly1/c;->a:Ly1/c;

    .line 26
    .line 27
    sget-object v3, Ly1/a;->a:Ly1/a;

    .line 28
    .line 29
    const/4 v5, 0x4

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    move-object v2, p2

    .line 33
    invoke-static/range {v1 .. v6}, Ly1/c;->c(Ly1/c;Landroid/content/Context;Ly1/a;Ljava/lang/String;ILjava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception p0

    .line 38
    sget-object p1, Ly1/x;->a:Ly1/x;

    .line 39
    .line 40
    const-string v1, "fetchToken getToken failed"

    .line 41
    .line 42
    invoke-virtual {p1, v0, v1, p0}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 43
    .line 44
    .line 45
    sget-object p1, Ly1/c;->a:Ly1/c;

    .line 46
    .line 47
    sget-object v0, Ly1/a;->b:Ly1/a;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p1, p2, v0, p0}, Ly1/c;->b(Landroid/content/Context;Ly1/a;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    sget-object p0, Ly1/x;->a:Ly1/x;

    .line 58
    .line 59
    const-string p1, "fetchToken TokenServer not implement getTokenRequest or getToken"

    .line 60
    .line 61
    invoke-virtual {p0, v0, p1}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Ly1/c;->a:Ly1/c;

    .line 65
    .line 66
    sget-object p1, Ly1/a;->b:Ly1/a;

    .line 67
    .line 68
    const-string v0, "TokenServer not implement getTokenRequest or getToken"

    .line 69
    .line 70
    invoke-virtual {p0, p2, p1, v0}, Ly1/c;->b(Landroid/content/Context;Ly1/a;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void
.end method


# virtual methods
.method public final A()Landroid/os/Handler;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public final C(Ly1/w;Ly1/w;)V
    .locals 9
    .param p1    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly1/w<",
            "Lac/T0;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onSuccess"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onFailure"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ly1/n;->a:Ly1/o;

    .line 12
    .line 13
    invoke-virtual {v0}, Ly1/o;->e()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v0, p0, Ly1/n;->a:Ly1/o;

    .line 18
    .line 19
    invoke-virtual {v0}, Ly1/o;->f()Ly1/q;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ly1/q;->j()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    sget-object v1, Ly1/c;->a:Ly1/c;

    .line 30
    .line 31
    sget-object v3, Ly1/a;->a:Ly1/a;

    .line 32
    .line 33
    const/4 v5, 0x4

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-static/range {v1 .. v6}, Ly1/c;->c(Ly1/c;Landroid/content/Context;Ly1/a;Ljava/lang/String;ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p2, 0x0

    .line 40
    invoke-interface {p1, p2}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-virtual {p0}, Ly1/n;->e()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_1

    .line 49
    .line 50
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 51
    .line 52
    new-instance p1, Ly1/r;

    .line 53
    .line 54
    const-string v0, "AppNotInstall"

    .line 55
    .line 56
    const-string v1, "yunpan app not install"

    .line 57
    .line 58
    invoke-direct {p1, v0, v1}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget-object v0, Ly1/x;->a:Ly1/x;

    .line 62
    .line 63
    const-string v1, "AliyunpanClient"

    .line 64
    .line 65
    const-string v2, "oauth failed"

    .line 66
    .line 67
    invoke-virtual {v0, v1, v2, p1}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p2, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    iget-object v1, p0, Ly1/n;->a:Ly1/o;

    .line 75
    .line 76
    invoke-virtual {v1}, Ly1/o;->h()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1}, Ly1/q;->i(Ljava/lang/String;)Ljava/util/Map;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    new-instance v1, Lokhttp3/Request$Builder;

    .line 85
    .line 86
    invoke-direct {v1}, Lokhttp3/Request$Builder;-><init>()V

    .line 87
    .line 88
    .line 89
    iget-object v3, p0, Ly1/n;->a:Ly1/o;

    .line 90
    .line 91
    invoke-virtual {v3}, Ly1/o;->k()Ly1/u;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    const-string v4, "oauth/authorize"

    .line 96
    .line 97
    invoke-interface {v3, v4, v0}, Ly1/u;->b(Ljava/lang/String;Ljava/util/Map;)Lokhttp3/HttpUrl;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v1, v0}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    sget-object v3, LA1/f;->a:LA1/f;

    .line 110
    .line 111
    iget-object v4, p0, Ly1/n;->d:Lokhttp3/OkHttpClient;

    .line 112
    .line 113
    iget-object v6, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 114
    .line 115
    new-instance v7, Ly1/d;

    .line 116
    .line 117
    invoke-direct {v7, p0, p2, v2, p1}, Ly1/d;-><init>(Ly1/n;Ly1/w;Landroid/content/Context;Ly1/w;)V

    .line 118
    .line 119
    .line 120
    new-instance v8, Ly1/e;

    .line 121
    .line 122
    invoke-direct {v8, p2}, Ly1/e;-><init>(Ly1/w;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual/range {v3 .. v8}, LA1/f;->e(Lokhttp3/OkHttpClient;Lokhttp3/Request;Landroid/os/Handler;Ly1/w;Ly1/w;)V

    .line 126
    .line 127
    .line 128
    return-void
.end method

.method public final F(Lorg/json/JSONObject;Ly1/w;Ly1/w;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Ly1/w<",
            "Lz1/d;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lokhttp3/Request$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lokhttp3/Request$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Ly1/n;->a:Ly1/o;

    .line 7
    .line 8
    invoke-virtual {v1}, Ly1/o;->k()Ly1/u;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "oauth/authorize/qrcode"

    .line 13
    .line 14
    invoke-interface {v1, v2}, Ly1/u;->a(Ljava/lang/String;)Lokhttp3/HttpUrl;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    .line 23
    .line 24
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string v2, "requestJson\n                    .toString()"

    .line 29
    .line 30
    invoke-static {p1, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object v2, Lokhttp3/MediaType;->Companion:Lokhttp3/MediaType$Companion;

    .line 34
    .line 35
    const-string v3, "application/json"

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Lokhttp3/MediaType$Companion;->get(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v1, p1, v2}, Lokhttp3/RequestBody$Companion;->create(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Lokhttp3/Request$Builder;->post(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    sget-object v0, LA1/f;->a:LA1/f;

    .line 54
    .line 55
    iget-object v1, p0, Ly1/n;->d:Lokhttp3/OkHttpClient;

    .line 56
    .line 57
    iget-object v3, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 58
    .line 59
    new-instance v4, Ly1/i;

    .line 60
    .line 61
    invoke-direct {v4, p2, p0}, Ly1/i;-><init>(Ly1/w;Ly1/n;)V

    .line 62
    .line 63
    .line 64
    new-instance v5, Ly1/j;

    .line 65
    .line 66
    invoke-direct {v5, p3}, Ly1/j;-><init>(Ly1/w;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual/range {v0 .. v5}, LA1/f;->e(Lokhttp3/OkHttpClient;Lokhttp3/Request;Landroid/os/Handler;Ly1/w;Ly1/w;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final G(Ly1/w;Ly1/w;)V
    .locals 8
    .param p1    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly1/w<",
            "Lz1/d;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onSuccess"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onFailure"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ly1/n;->a:Ly1/o;

    .line 12
    .line 13
    invoke-virtual {v0}, Ly1/o;->f()Ly1/q;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Ly1/n;->a:Ly1/o;

    .line 18
    .line 19
    invoke-virtual {v1}, Ly1/o;->h()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v1, ","

    .line 24
    .line 25
    filled-new-array {v1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v6, 0x6

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    const/4 v5, 0x0

    .line 33
    invoke-static/range {v2 .. v7}, LNc/s;->U4(Ljava/lang/CharSequence;[Ljava/lang/String;ZIILjava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ly1/q;->b(Ljava/util/List;)Lorg/json/JSONObject;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    if-eqz v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0, v2, p1, p2}, Ly1/n;->F(Lorg/json/JSONObject;Ly1/w;Ly1/w;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance v2, Ly1/g;

    .line 48
    .line 49
    invoke-direct {v2, p0, p1, p2}, Ly1/g;-><init>(Ly1/n;Ly1/w;Ly1/w;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Ly1/q;->d(Ljava/util/List;Ly1/w;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final L(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const/4 v0, 0x2

    .line 10
    const/4 v2, 0x0

    .line 11
    const-string v3, "smartdrive"

    .line 12
    .line 13
    invoke-static {p1, v3, v1, v0, v2}, LNc/s;->v2(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    xor-int/lit8 p1, p1, 0x1

    .line 18
    .line 19
    return p1
.end method

.method public final M(Lokhttp3/Request;Ly1/w;Ly1/w;)V
    .locals 7
    .param p1    # Lokhttp3/Request;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/Request;",
            "Ly1/w<",
            "Ly1/z;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onSuccess"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onFailure"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v1, LA1/f;->a:LA1/f;

    .line 17
    .line 18
    iget-object v2, p0, Ly1/n;->d:Lokhttp3/OkHttpClient;

    .line 19
    .line 20
    iget-object v4, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 21
    .line 22
    move-object v3, p1

    .line 23
    move-object v5, p2

    .line 24
    move-object v6, p3

    .line 25
    invoke-virtual/range {v1 .. v6}, LA1/f;->e(Lokhttp3/OkHttpClient;Lokhttp3/Request;Landroid/os/Handler;Ly1/w;Ly1/w;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final N(Ly1/s;Ly1/w;Ly1/w;)V
    .locals 2
    .param p1    # Ly1/s;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly1/s;",
            "Ly1/w<",
            "Ly1/z;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onSuccess"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onFailure"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ly1/n;->t(Ly1/s;)Lokhttp3/Request;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 23
    .line 24
    new-instance p1, Ly1/r;

    .line 25
    .line 26
    const-string p2, "RequestInvalid"

    .line 27
    .line 28
    const-string v0, "build request failed"

    .line 29
    .line 30
    invoke-direct {p1, p2, v0}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    sget-object p2, Ly1/x;->a:Ly1/x;

    .line 34
    .line 35
    const-string v0, "AliyunpanClient"

    .line 36
    .line 37
    const-string v1, "send failed"

    .line 38
    .line 39
    invoke-virtual {p2, v0, v1, p1}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p3, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Ly1/n;->M(Lokhttp3/Request;Ly1/w;Ly1/w;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final O(Lokhttp3/Request;)Ly1/z;
    .locals 2
    .param p1    # Lokhttp3/Request;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "request"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LA1/f;->a:LA1/f;

    .line 7
    .line 8
    iget-object v1, p0, Ly1/n;->d:Lokhttp3/OkHttpClient;

    .line 9
    .line 10
    invoke-virtual {v0, v1, p1}, LA1/f;->f(Lokhttp3/OkHttpClient;Lokhttp3/Request;)Ly1/z;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final P(Ly1/s;)Ly1/z;
    .locals 3
    .param p1    # Ly1/s;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Ly1/n;->t(Ly1/s;)Lokhttp3/Request;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ly1/n;->O(Lokhttp3/Request;)Ly1/z;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 18
    .line 19
    new-instance p1, Ly1/r;

    .line 20
    .line 21
    const-string v0, "RequestInvalid"

    .line 22
    .line 23
    const-string v1, "build request failed"

    .line 24
    .line 25
    invoke-direct {p1, v0, v1}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    sget-object v0, Ly1/x;->a:Ly1/x;

    .line 29
    .line 30
    const-string v1, "AliyunpanClient"

    .line 31
    .line 32
    const-string v2, "sendSync failed"

    .line 33
    .line 34
    invoke-virtual {v0, v1, v2, p1}, Ly1/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 35
    .line 36
    .line 37
    throw p1
.end method

.method public final Q(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.intent.action.VIEW"

    .line 4
    .line 5
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-direct {v0, v1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    const/high16 p2, 0x10000000

    .line 13
    .line 14
    invoke-virtual {v0, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const-string v0, "Intent(Intent.ACTION_VIE\u2026t.FLAG_ACTIVITY_NEW_TASK)"

    .line 19
    .line 20
    invoke-static {p2, v0}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :catch_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public a()Lokhttp3/OkHttpClient;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/n;->d:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Landroid/app/Activity;)V
    .locals 3
    .param p1    # Landroid/app/Activity;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "code"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "error"

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {p0, v1, v0}, Ly1/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public c()V
    .locals 6

    .line 1
    sget-object v0, Ly1/c;->a:Ly1/c;

    .line 2
    .line 3
    iget-object v1, p0, Ly1/n;->a:Ly1/o;

    .line 4
    .line 5
    invoke-virtual {v1}, Ly1/o;->e()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Ly1/a;->d:Ly1/a;

    .line 10
    .line 11
    const/4 v4, 0x4

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Ly1/c;->c(Ly1/c;Landroid/content/Context;Ly1/a;Ljava/lang/String;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public d()V
    .locals 6

    .line 1
    sget-object v0, Ly1/c;->a:Ly1/c;

    .line 2
    .line 3
    iget-object v1, p0, Ly1/n;->a:Ly1/o;

    .line 4
    .line 5
    invoke-virtual {v1}, Ly1/o;->e()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Ly1/a;->e:Ly1/a;

    .line 10
    .line 11
    const/4 v4, 0x4

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Ly1/c;->c(Ly1/c;Landroid/content/Context;Ly1/a;Ljava/lang/String;ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Ly1/n;->a:Ly1/o;

    .line 18
    .line 19
    invoke-virtual {v0}, Ly1/o;->f()Ly1/q;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ly1/q;->e()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public e()Z
    .locals 3

    .line 1
    iget-object v0, p0, Ly1/n;->a:Ly1/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly1/o;->e()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :try_start_0
    const-string v2, "com.alicloud.databox"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :catch_0
    return v1
.end method

.method public final q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Integer;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ly1/w<",
            "LB1/j;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "driveId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fileId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onSuccess"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onFailure"

    .line 17
    .line 18
    invoke-static {p5, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ly1/n;->z()LB1/i;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v0, "DownloadError"

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 30
    .line 31
    new-instance p1, Ly1/r;

    .line 32
    .line 33
    const-string p2, "downloader is null, must be config download folder"

    .line 34
    .line 35
    invoke-direct {p1, v0, p2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p5, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    if-eqz p3, :cond_1

    .line 43
    .line 44
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-gtz v2, :cond_1

    .line 49
    .line 50
    sget-object p1, Ly1/r;->c:Ly1/r$a;

    .line 51
    .line 52
    new-instance p1, Ly1/r;

    .line 53
    .line 54
    const-string p2, "expireSec must be more than 0"

    .line 55
    .line 56
    invoke-direct {p1, v0, p2}, Ly1/r;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p5, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    move-object v2, p1

    .line 64
    move-object v3, p2

    .line 65
    move-object v4, p3

    .line 66
    move-object v5, p4

    .line 67
    move-object v6, p5

    .line 68
    invoke-virtual/range {v1 .. v6}, LB1/i;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public final r(Ljava/lang/String;Ljava/lang/String;Ly1/w;Ly1/w;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Ly1/w;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ly1/w<",
            "LB1/j;",
            ">;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "driveId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "fileId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onSuccess"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "onFailure"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    move-object v1, p0

    .line 23
    move-object v2, p1

    .line 24
    move-object v3, p2

    .line 25
    move-object v5, p3

    .line 26
    move-object v6, p4

    .line 27
    invoke-virtual/range {v1 .. v6}, Ly1/n;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final t(Ly1/s;)Lokhttp3/Request;
    .locals 5

    .line 1
    iget-object v0, p0, Ly1/n;->a:Ly1/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly1/o;->k()Ly1/u;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ly1/u;->builder()Lokhttp3/HttpUrl$Builder;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1}, Ly1/s;->getHttpMethod()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "POST"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_2

    .line 22
    .line 23
    new-instance v1, Lokhttp3/Request$Builder;

    .line 24
    .line 25
    invoke-direct {v1}, Lokhttp3/Request$Builder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-interface {p1}, Ly1/s;->a()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, v2}, Lokhttp3/HttpUrl$Builder;->addPathSegments(Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lokhttp3/HttpUrl$Builder;->build()Lokhttp3/HttpUrl;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v1, v0}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v1, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    .line 45
    .line 46
    invoke-interface {p1}, Ly1/s;->getRequest()Ljava/util/Map;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    if-eqz v3, :cond_1

    .line 68
    .line 69
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Ljava/util/Map$Entry;

    .line 74
    .line 75
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    if-eqz v4, :cond_0

    .line 80
    .line 81
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v2, v4, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    new-instance p1, Lorg/json/JSONObject;

    .line 94
    .line 95
    invoke-direct {p1, v2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    const-string v2, "JSONObject(scope.getRequ\u2026              .toString()"

    .line 103
    .line 104
    invoke-static {p1, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    sget-object v2, Lokhttp3/MediaType;->Companion:Lokhttp3/MediaType$Companion;

    .line 108
    .line 109
    const-string v3, "application/json"

    .line 110
    .line 111
    invoke-virtual {v2, v3}, Lokhttp3/MediaType$Companion;->get(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-virtual {v1, p1, v2}, Lokhttp3/RequestBody$Companion;->create(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {v0, p1}, Lokhttp3/Request$Builder;->post(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    goto :goto_2

    .line 128
    :cond_2
    const-string v2, "GET"

    .line 129
    .line 130
    invoke-static {v1, v2}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_5

    .line 135
    .line 136
    new-instance v1, Lokhttp3/Request$Builder;

    .line 137
    .line 138
    invoke-direct {v1}, Lokhttp3/Request$Builder;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-interface {p1}, Ly1/s;->a()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    invoke-virtual {v0, v2}, Lokhttp3/HttpUrl$Builder;->addPathSegments(Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-interface {p1}, Ly1/s;->getRequest()Ljava/util/Map;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    :cond_3
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_4

    .line 166
    .line 167
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    check-cast v2, Ljava/util/Map$Entry;

    .line 172
    .line 173
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v3

    .line 177
    if-eqz v3, :cond_3

    .line 178
    .line 179
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Ljava/lang/String;

    .line 184
    .line 185
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    invoke-virtual {v0, v2, v3}, Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;

    .line 190
    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_4
    invoke-virtual {v0}, Lokhttp3/HttpUrl$Builder;->build()Lokhttp3/HttpUrl;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {v1, p1}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->get()Lokhttp3/Request$Builder;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    goto :goto_2

    .line 210
    :cond_5
    const/4 p1, 0x0

    .line 211
    :goto_2
    return-object p1
.end method

.method public final y(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Ly1/n;->a:Ly1/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly1/o;->e()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "AliyunpanClient"

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget-object p1, Ly1/x;->a:Ly1/x;

    .line 19
    .line 20
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v3, "fetchToken error = "

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {p1, v1, v2}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    sget-object p1, Ly1/c;->a:Ly1/c;

    .line 41
    .line 42
    sget-object v1, Ly1/a;->c:Ly1/a;

    .line 43
    .line 44
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1, v0, v1, p2}, Ly1/c;->b(Landroid/content/Context;Ly1/a;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    :goto_0
    if-eqz p1, :cond_4

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    if-nez p2, :cond_2

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    iget-object p2, p0, Ly1/n;->a:Ly1/o;

    .line 62
    .line 63
    invoke-virtual {p2}, Ly1/o;->f()Ly1/q;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    invoke-virtual {p2, p1}, Ly1/q;->a(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    if-eqz v1, :cond_3

    .line 72
    .line 73
    new-instance p1, Lokhttp3/Request$Builder;

    .line 74
    .line 75
    invoke-direct {p1}, Lokhttp3/Request$Builder;-><init>()V

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, Ly1/n;->a:Ly1/o;

    .line 79
    .line 80
    invoke-virtual {v2}, Ly1/o;->k()Ly1/u;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const-string v3, "oauth/access_token"

    .line 85
    .line 86
    invoke-interface {v2, v3}, Ly1/u;->a(Ljava/lang/String;)Lokhttp3/HttpUrl;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    invoke-virtual {p1, v2}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    sget-object v2, Lokhttp3/RequestBody;->Companion:Lokhttp3/RequestBody$Companion;

    .line 95
    .line 96
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    const-string v3, "requestJson\n                        .toString()"

    .line 101
    .line 102
    invoke-static {v1, v3}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    sget-object v3, Lokhttp3/MediaType;->Companion:Lokhttp3/MediaType$Companion;

    .line 106
    .line 107
    const-string v4, "application/json"

    .line 108
    .line 109
    invoke-virtual {v3, v4}, Lokhttp3/MediaType$Companion;->get(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    invoke-virtual {v2, v1, v3}, Lokhttp3/RequestBody$Companion;->create(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {p1, v1}, Lokhttp3/Request$Builder;->post(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    sget-object v1, LA1/f;->a:LA1/f;

    .line 126
    .line 127
    iget-object v2, p0, Ly1/n;->d:Lokhttp3/OkHttpClient;

    .line 128
    .line 129
    iget-object v4, p0, Ly1/n;->b:Landroid/os/Handler;

    .line 130
    .line 131
    new-instance v5, Ly1/k;

    .line 132
    .line 133
    invoke-direct {v5, p2, v0}, Ly1/k;-><init>(Ly1/q;Landroid/content/Context;)V

    .line 134
    .line 135
    .line 136
    new-instance v6, Ly1/l;

    .line 137
    .line 138
    invoke-direct {v6, v0}, Ly1/l;-><init>(Landroid/content/Context;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual/range {v1 .. v6}, LA1/f;->e(Lokhttp3/OkHttpClient;Lokhttp3/Request;Landroid/os/Handler;Ly1/w;Ly1/w;)V

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :cond_3
    new-instance v1, Ly1/m;

    .line 146
    .line 147
    invoke-direct {v1, p0, p2, v0}, Ly1/m;-><init>(Ly1/n;Ly1/q;Landroid/content/Context;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p2, p1, v1}, Ly1/q;->c(Ljava/lang/String;Ly1/w;)V

    .line 151
    .line 152
    .line 153
    return-void

    .line 154
    :cond_4
    :goto_1
    sget-object p1, Ly1/x;->a:Ly1/x;

    .line 155
    .line 156
    const-string p2, "fetchToken code is null or empty"

    .line 157
    .line 158
    invoke-virtual {p1, v1, p2}, Ly1/x;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    sget-object p1, Ly1/c;->a:Ly1/c;

    .line 162
    .line 163
    sget-object p2, Ly1/a;->b:Ly1/a;

    .line 164
    .line 165
    const-string v1, "code is null or empty"

    .line 166
    .line 167
    invoke-virtual {p1, v0, p2, v1}, Ly1/c;->b(Landroid/content/Context;Ly1/a;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public final z()LB1/i;
    .locals 1

    .line 1
    iget-object v0, p0, Ly1/n;->c:Lac/D;

    .line 2
    .line 3
    invoke-interface {v0}, Lac/D;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LB1/i;

    .line 8
    .line 9
    return-object v0
.end method
