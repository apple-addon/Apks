.class public Lr7/m$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/m;-><init>(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/m;


# direct methods
.method public constructor <init>(Lr7/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/m$f;->a:Lr7/m;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/m$f;->a:Lr7/m;

    .line 2
    .line 3
    iget-boolean v1, v0, Lr7/m;->p:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v1, 0x1

    .line 9
    iput-boolean v1, v0, Lr7/m;->p:Z

    .line 10
    .line 11
    iput-object p1, v0, Lr7/m;->q:Ljava/lang/Exception;

    .line 12
    .line 13
    iget-object v0, v0, Lr7/m;->r:Lr7/G;

    .line 14
    .line 15
    invoke-virtual {v0}, Lr7/G;->w()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lr7/m$f;->a:Lr7/m;

    .line 22
    .line 23
    iget-object v0, v0, Lr7/m;->u:Ls7/a;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method
