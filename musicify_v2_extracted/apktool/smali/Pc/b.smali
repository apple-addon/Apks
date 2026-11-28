.class public final LPc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LOc/r;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPc/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LOc/r<",
        "LOc/j;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final b:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LOc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOc/q<",
            "LOc/j;",
            "LOc/j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x9c4

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout"

    .line 8
    .line 9
    invoke-static {v0, v1}, LIc/h;->a(Ljava/lang/Object;Ljava/lang/String;)LIc/h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, LPc/b;->b:LIc/h;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(LOc/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOc/q<",
            "LOc/j;",
            "LOc/j;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LPc/b;->a:LOc/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, LOc/j;

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0
.end method

.method public final b(Ljava/lang/Object;IILIc/i;)LOc/r$a;
    .locals 2

    .line 1
    check-cast p1, LOc/j;

    .line 2
    .line 3
    iget-object p0, p0, LPc/b;->a:LOc/q;

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-static {p2, p2, p1}, LOc/q$a;->a(IILjava/lang/Object;)LOc/q$a;

    .line 9
    .line 10
    .line 11
    move-result-object p3

    .line 12
    iget-object v0, p0, LOc/q;->a:LOc/p;

    .line 13
    .line 14
    invoke-virtual {v0, p3}, Led/i;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, LOc/q$a;->d:Ljava/util/ArrayDeque;

    .line 19
    .line 20
    monitor-enter v1

    .line 21
    :try_start_0
    invoke-virtual {v1, p3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    check-cast v0, LOc/j;

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    invoke-static {p2, p2, p1}, LOc/q$a;->a(IILjava/lang/Object;)LOc/q$a;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p0, p0, LOc/q;->a:LOc/p;

    .line 34
    .line 35
    invoke-virtual {p0, p2, p1}, Led/i;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move-object p1, v0

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 43
    throw p0

    .line 44
    :cond_1
    :goto_0
    sget-object p0, LPc/b;->b:LIc/h;

    .line 45
    .line 46
    invoke-virtual {p4, p0}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    new-instance p2, LOc/r$a;

    .line 57
    .line 58
    new-instance p3, Lcom/bumptech/glide/load/data/j;

    .line 59
    .line 60
    invoke-direct {p3, p1, p0}, Lcom/bumptech/glide/load/data/j;-><init>(LOc/j;I)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p2, p1, p3}, LOc/r$a;-><init>(LIc/f;Lcom/bumptech/glide/load/data/d;)V

    .line 64
    .line 65
    .line 66
    return-object p2
.end method
