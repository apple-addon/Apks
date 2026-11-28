.class public final Lr7/m$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/m;->Q(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;ZLr7/m$k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/m$k;


# direct methods
.method public constructor <init>(Lr7/m$k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/m$d;->a:Lr7/m$k;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lr7/m$d;->a:Lr7/m$k;

    .line 5
    .line 6
    invoke-interface {v1, p1, v0}, Lr7/m$k;->a(Ljava/lang/Exception;Lr7/e;)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lr7/m$d;->a:Lr7/m$k;

    .line 11
    .line 12
    new-instance v1, Ljavax/net/ssl/SSLException;

    .line 13
    .line 14
    const-string v2, "socket closed during handshake"

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljavax/net/ssl/SSLException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v1, v0}, Lr7/m$k;->a(Ljava/lang/Exception;Lr7/e;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method
