.class public Lr7/y$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/y;->q(Ljava/lang/String;I)Lr7/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Lr7/a;

.field public final synthetic d:Ljava/nio/channels/DatagramChannel;

.field public final synthetic e:Lr7/y;


# direct methods
.method public constructor <init>(Lr7/y;Ljava/lang/String;ILr7/a;Ljava/nio/channels/DatagramChannel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/y$g;->e:Lr7/y;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/y$g;->a:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lr7/y$g;->b:I

    .line 6
    .line 7
    iput-object p4, p0, Lr7/y$g;->c:Lr7/a;

    .line 8
    .line 9
    iput-object p5, p0, Lr7/y$g;->d:Ljava/nio/channels/DatagramChannel;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/y$g;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lr7/y$g;->b:I

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lr7/y$g;->e:Lr7/y;

    .line 11
    .line 12
    iget-object v2, p0, Lr7/y$g;->c:Lr7/a;

    .line 13
    .line 14
    invoke-static {v1, v2}, Lr7/y;->n(Lr7/y;Lr7/b;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lr7/y$g;->d:Ljava/nio/channels/DatagramChannel;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Ljava/nio/channels/DatagramChannel;->connect(Ljava/net/SocketAddress;)Ljava/nio/channels/DatagramChannel;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    const-string v1, "NIO"

    .line 25
    .line 26
    const-string v2, "Datagram error"

    .line 27
    .line 28
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lr7/y$g;->d:Ljava/nio/channels/DatagramChannel;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    new-array v1, v1, [Ljava/io/Closeable;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    aput-object v0, v1, v2

    .line 38
    .line 39
    invoke-static {v1}, LD7/k;->a([Ljava/io/Closeable;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    return-void
.end method
