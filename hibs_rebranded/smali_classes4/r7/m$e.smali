.class public Lr7/m$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/j;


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
    iput-object p1, p0, Lr7/m$e;->a:Lr7/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m$e;->a:Lr7/m;

    .line 2
    .line 3
    iget-object v0, v0, Lr7/m;->l:Ls7/j;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ls7/j;->a()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
