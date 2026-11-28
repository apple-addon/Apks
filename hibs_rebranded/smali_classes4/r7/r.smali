.class public final synthetic Lr7/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/i;


# instance fields
.field public final synthetic a:Ljava/net/InetAddress;


# direct methods
.method public synthetic constructor <init>(Ljava/net/InetAddress;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr7/r;->a:Ljava/net/InetAddress;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/r;->a:Ljava/net/InetAddress;

    .line 2
    .line 3
    invoke-static {v0}, Lr7/y;->g(Ljava/net/InetAddress;)Ljava/net/InetAddress;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
