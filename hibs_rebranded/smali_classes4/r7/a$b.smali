.class public Lr7/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/a;->T(Ljava/net/InetSocketAddress;Ljava/nio/ByteBuffer;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/net/InetSocketAddress;

.field public final synthetic b:Ljava/nio/ByteBuffer;

.field public final synthetic c:Lr7/a;


# direct methods
.method public constructor <init>(Lr7/a;Ljava/net/InetSocketAddress;Ljava/nio/ByteBuffer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/a$b;->c:Lr7/a;

    .line 2
    .line 3
    iput-object p2, p0, Lr7/a$b;->a:Ljava/net/InetSocketAddress;

    .line 4
    .line 5
    iput-object p3, p0, Lr7/a$b;->b:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lr7/a$b;->c:Lr7/a;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/a$b;->a:Ljava/net/InetSocketAddress;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/a$b;->b:Ljava/nio/ByteBuffer;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, Lr7/a;->T(Ljava/net/InetSocketAddress;Ljava/nio/ByteBuffer;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
