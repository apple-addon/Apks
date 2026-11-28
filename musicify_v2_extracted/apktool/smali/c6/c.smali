.class public final Lc6/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/c$a;
    }
.end annotation


# instance fields
.field public final a:Ljava/nio/ByteBuffer;

.field public final b:Li6/k;


# direct methods
.method public constructor <init>(Ljava/nio/ByteBuffer;Li6/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc6/c;->a:Ljava/nio/ByteBuffer;

    .line 5
    .line 6
    iput-object p2, p0, Lc6/c;->b:Li6/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lc6/g;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lc6/c;->a:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :try_start_0
    new-instance v1, Lwk/f;

    .line 5
    .line 6
    invoke-direct {v1}, Lwk/f;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v1, p1}, Lwk/f;->write(Ljava/nio/ByteBuffer;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 13
    .line 14
    .line 15
    new-instance p1, Lc6/m;

    .line 16
    .line 17
    iget-object p0, p0, Lc6/c;->b:Li6/k;

    .line 18
    .line 19
    iget-object p0, p0, Li6/k;->a:Landroid/content/Context;

    .line 20
    .line 21
    new-instance v0, LZ5/t;

    .line 22
    .line 23
    new-instance v2, LZ5/q;

    .line 24
    .line 25
    invoke-direct {v2, p0}, LZ5/q;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    invoke-direct {v0, v1, v2, p0}, LZ5/t;-><init>(Lwk/h;Loi/a;LZ5/p$a;)V

    .line 30
    .line 31
    .line 32
    sget-object v1, LZ5/f;->MEMORY:LZ5/f;

    .line 33
    .line 34
    invoke-direct {p1, v0, p0, v1}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 35
    .line 36
    .line 37
    return-object p1

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 40
    .line 41
    .line 42
    throw p0
.end method
