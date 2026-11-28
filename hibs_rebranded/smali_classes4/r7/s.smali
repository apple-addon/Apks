.class public final synthetic Lr7/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lr7/y;

.field public final synthetic b:Lr7/a;

.field public final synthetic c:Ljava/net/InetAddress;

.field public final synthetic d:I

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Lr7/y;Lr7/a;Ljava/net/InetAddress;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr7/s;->a:Lr7/y;

    .line 5
    .line 6
    iput-object p2, p0, Lr7/s;->b:Lr7/a;

    .line 7
    .line 8
    iput-object p3, p0, Lr7/s;->c:Ljava/net/InetAddress;

    .line 9
    .line 10
    iput p4, p0, Lr7/s;->d:I

    .line 11
    .line 12
    iput-boolean p5, p0, Lr7/s;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lr7/s;->a:Lr7/y;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/s;->b:Lr7/a;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/s;->c:Ljava/net/InetAddress;

    .line 6
    .line 7
    iget v3, p0, Lr7/s;->d:I

    .line 8
    .line 9
    iget-boolean v4, p0, Lr7/s;->e:Z

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Lr7/y;->j(Lr7/y;Lr7/a;Ljava/net/InetAddress;IZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
