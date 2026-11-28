.class public final synthetic Lr7/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/security/PrivateKey;

.field public final synthetic b:Ljava/security/cert/Certificate;

.field public final synthetic c:Lr7/y;

.field public final synthetic d:Ljava/net/InetAddress;

.field public final synthetic e:I

.field public final synthetic f:Ls7/e;

.field public final synthetic g:Lr7/m$l;


# direct methods
.method public synthetic constructor <init>(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/m$l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr7/j;->a:Ljava/security/PrivateKey;

    .line 5
    .line 6
    iput-object p2, p0, Lr7/j;->b:Ljava/security/cert/Certificate;

    .line 7
    .line 8
    iput-object p3, p0, Lr7/j;->c:Lr7/y;

    .line 9
    .line 10
    iput-object p4, p0, Lr7/j;->d:Ljava/net/InetAddress;

    .line 11
    .line 12
    iput p5, p0, Lr7/j;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lr7/j;->f:Ls7/e;

    .line 15
    .line 16
    iput-object p7, p0, Lr7/j;->g:Lr7/m$l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lr7/j;->a:Ljava/security/PrivateKey;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/j;->b:Ljava/security/cert/Certificate;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/j;->c:Lr7/y;

    .line 6
    .line 7
    iget-object v3, p0, Lr7/j;->d:Ljava/net/InetAddress;

    .line 8
    .line 9
    iget v4, p0, Lr7/j;->e:I

    .line 10
    .line 11
    iget-object v5, p0, Lr7/j;->f:Ls7/e;

    .line 12
    .line 13
    iget-object v6, p0, Lr7/j;->g:Lr7/m$l;

    .line 14
    .line 15
    invoke-static/range {v0 .. v6}, Lr7/m;->r(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/m$l;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
