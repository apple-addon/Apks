.class public Lr7/y$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/C;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/y;->v(Ljava/net/InetSocketAddress;Ls7/b;)Lu7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu7/C<",
        "Ljava/net/InetAddress;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ls7/b;

.field public final synthetic b:Lu7/Y;

.field public final synthetic c:Ljava/net/InetSocketAddress;

.field public final synthetic d:Lr7/y;


# direct methods
.method public constructor <init>(Lr7/y;Ls7/b;Lu7/Y;Ljava/net/InetSocketAddress;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/y$d;->d:Lr7/y;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/y$d;->a:Ls7/b;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/y$d;->b:Lu7/Y;

    .line 6
    .line 7
    iput-object p4, p0, Lr7/y$d;->c:Ljava/net/InetSocketAddress;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Ljava/net/InetAddress;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lr7/y$d;->a:Ls7/b;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p2, p1, v0}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 7
    .line 8
    .line 9
    iget-object p2, p0, Lr7/y$d;->b:Lu7/Y;

    .line 10
    .line 11
    invoke-virtual {p2, p1}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object p1, p0, Lr7/y$d;->b:Lu7/Y;

    .line 16
    .line 17
    iget-object v0, p0, Lr7/y$d;->d:Lr7/y;

    .line 18
    .line 19
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 20
    .line 21
    iget-object v2, p0, Lr7/y$d;->c:Ljava/net/InetSocketAddress;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/net/InetSocketAddress;->getPort()I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-direct {v1, p2, v2}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, Lr7/y$d;->a:Ls7/b;

    .line 31
    .line 32
    invoke-virtual {v0, v1, p2}, Lr7/y;->t(Ljava/net/InetSocketAddress;Ls7/b;)Lu7/a;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    check-cast p2, Lr7/y$k;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lu7/Y;->M(Lu7/B;)Lu7/B;

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public bridge synthetic c(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/net/InetAddress;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lr7/y$d;->a(Ljava/lang/Exception;Ljava/net/InetAddress;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
