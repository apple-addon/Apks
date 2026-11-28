.class public final Lr7/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/m;->b0(Lr7/y;Ljavax/net/ssl/SSLContext;Ljava/net/InetAddress;ILs7/e;)Lr7/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lv7/M;

.field public final synthetic c:Ljavax/net/ssl/SSLContext;

.field public final synthetic d:Ls7/e;


# direct methods
.method public constructor <init>(ILv7/M;Ljavax/net/ssl/SSLContext;Ls7/e;)V
    .locals 0

    .line 1
    iput p1, p0, Lr7/m$a;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lr7/m$a;->b:Lv7/M;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/m$a;->c:Ljavax/net/ssl/SSLContext;

    .line 6
    .line 7
    iput-object p4, p0, Lr7/m$a;->d:Ls7/e;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Lr7/A;Ls7/e;Ljava/lang/Exception;Lr7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lr7/m$a;->b(Lr7/A;Ls7/e;Ljava/lang/Exception;Lr7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lr7/A;Ls7/e;Ljava/lang/Exception;Lr7/e;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Lr7/I;->close()V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    invoke-interface {p1, p3}, Ls7/e;->I(Lr7/A;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public I(Lr7/A;)V
    .locals 8

    .line 1
    iget v2, p0, Lr7/m$a;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lr7/m$a;->b:Lv7/M;

    .line 4
    .line 5
    iget-object v1, p0, Lr7/m$a;->c:Ljavax/net/ssl/SSLContext;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-virtual {v0, v1, v3, v2}, Lv7/M;->a(Ljavax/net/ssl/SSLContext;Ljava/lang/String;I)Ljavax/net/ssl/SSLEngine;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    iget-object v0, p0, Lr7/m$a;->d:Ls7/e;

    .line 13
    .line 14
    new-instance v7, Lr7/l;

    .line 15
    .line 16
    invoke-direct {v7, p1, v0}, Lr7/l;-><init>(Lr7/A;Ls7/e;)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x0

    .line 23
    move-object v0, p1

    .line 24
    invoke-static/range {v0 .. v7}, Lr7/m;->Q(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;ZLr7/m$k;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public l(Lr7/z;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m$a;->d:Ls7/e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ls7/e;->l(Lr7/z;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m$a;->d:Ls7/e;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
