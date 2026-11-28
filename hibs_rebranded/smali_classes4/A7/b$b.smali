.class public LA7/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/b;->J(ILjavax/net/ssl/SSLContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljavax/net/ssl/SSLContext;

.field public final synthetic c:LA7/b;


# direct methods
.method public constructor <init>(LA7/b;ILjavax/net/ssl/SSLContext;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/b$b;->c:LA7/b;

    .line 2
    .line 3
    iput p2, p0, LA7/b$b;->a:I

    .line 4
    .line 5
    iput-object p3, p0, LA7/b$b;->b:Ljavax/net/ssl/SSLContext;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public I(Lr7/A;)V
    .locals 8

    .line 1
    iget v2, p0, LA7/b$b;->a:I

    .line 2
    .line 3
    iget-object v0, p0, LA7/b$b;->b:Ljavax/net/ssl/SSLContext;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->createSSLEngine()Ljavax/net/ssl/SSLEngine;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    new-instance v7, LA7/b$b$a;

    .line 10
    .line 11
    invoke-direct {v7, p0}, LA7/b$b$a;-><init>(LA7/b$b;)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    move-object v0, p1

    .line 19
    invoke-static/range {v0 .. v7}, Lr7/m;->Q(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;ZLr7/m$k;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public l(Lr7/z;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b$b;->c:LA7/b;

    .line 2
    .line 3
    iget-object v0, v0, LA7/b;->f:Ls7/e;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ls7/e;->l(Lr7/z;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, LA7/b$b;->c:LA7/b;

    .line 2
    .line 3
    iget-object v0, v0, LA7/b;->f:Ls7/e;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
