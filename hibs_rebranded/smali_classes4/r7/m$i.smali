.class public final Lr7/m$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/m;->U(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/m$l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/security/PrivateKey;

.field public final synthetic b:Ljava/security/cert/Certificate;

.field public final synthetic c:Lr7/z;


# direct methods
.method public constructor <init>(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/m$i;->a:Ljava/security/PrivateKey;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/m$i;->b:Ljava/security/cert/Certificate;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/m$i;->c:Lr7/z;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Ljava/security/PrivateKey;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m$i;->a:Ljava/security/PrivateKey;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCertificate()Ljava/security/cert/Certificate;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m$i;->b:Ljava/security/cert/Certificate;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocalPort()I
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m$i;->c:Lr7/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/z;->getLocalPort()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m$i;->c:Lr7/z;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/z;->stop()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
