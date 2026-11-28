.class public final Lt7/b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt7/b;->f(Lr7/y;Ljava/lang/String;ZLu7/C;)Lu7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/a;

.field public final synthetic b:Z

.field public final synthetic c:Lu7/Y;

.field public final synthetic d:Lu7/C;


# direct methods
.method public constructor <init>(Lr7/a;ZLu7/Y;Lu7/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt7/b$b;->a:Lr7/a;

    .line 2
    .line 3
    iput-boolean p2, p0, Lt7/b$b;->b:Z

    .line 4
    .line 5
    iput-object p3, p0, Lt7/b$b;->c:Lu7/Y;

    .line 6
    .line 7
    iput-object p4, p0, Lt7/b$b;->d:Lu7/C;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {p2}, Lt7/c;->a(Lr7/G;)Lt7/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lt7/b$b;->a:Lr7/a;

    .line 6
    .line 7
    invoke-virtual {v0}, Lr7/a;->t()Ljava/net/InetSocketAddress;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p1, Lt7/c;->d:Ljava/net/InetSocketAddress;

    .line 12
    .line 13
    iget-boolean v0, p0, Lt7/b$b;->b:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lt7/b$b;->a:Lr7/a;

    .line 18
    .line 19
    invoke-virtual {v0}, Lr7/b;->close()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lt7/b$b;->c:Lu7/Y;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lu7/Y;->R(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object v0, p0, Lt7/b$b;->d:Lu7/C;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    invoke-interface {v0, v1, p1}, Lu7/C;->c(Ljava/lang/Exception;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    :catch_0
    :goto_0
    invoke-virtual {p2}, Lr7/G;->O()V

    .line 35
    .line 36
    .line 37
    return-void
.end method
