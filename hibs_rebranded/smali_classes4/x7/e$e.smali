.class public Lx7/e$e;
.super Lx7/e$f;
.source "SourceFile"

# interfaces
.implements Lr7/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic r:Lx7/e;


# direct methods
.method public constructor <init>(Lx7/e;Lx7/e$h;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx7/e$e;->r:Lx7/e;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lx7/e$f;-><init>(Lx7/e;Lx7/e$h;J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b()Ljavax/net/ssl/SSLEngine;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public c()[Ljava/security/cert/X509Certificate;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
