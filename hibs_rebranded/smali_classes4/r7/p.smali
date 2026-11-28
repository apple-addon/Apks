.class public final synthetic Lr7/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lr7/y;

.field public final synthetic b:Lr7/a;

.field public final synthetic c:Ljava/nio/channels/DatagramChannel;

.field public final synthetic d:Ljava/net/SocketAddress;


# direct methods
.method public synthetic constructor <init>(Lr7/y;Lr7/a;Ljava/nio/channels/DatagramChannel;Ljava/net/SocketAddress;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr7/p;->a:Lr7/y;

    .line 5
    .line 6
    iput-object p2, p0, Lr7/p;->b:Lr7/a;

    .line 7
    .line 8
    iput-object p3, p0, Lr7/p;->c:Ljava/nio/channels/DatagramChannel;

    .line 9
    .line 10
    iput-object p4, p0, Lr7/p;->d:Ljava/net/SocketAddress;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lr7/p;->a:Lr7/y;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/p;->b:Lr7/a;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/p;->c:Ljava/nio/channels/DatagramChannel;

    .line 6
    .line 7
    iget-object v3, p0, Lr7/p;->d:Ljava/net/SocketAddress;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lr7/y;->c(Lr7/y;Lr7/a;Ljava/nio/channels/DatagramChannel;Ljava/net/SocketAddress;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
