.class public final LF8/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/p;"
    }
.end annotation


# instance fields
.field public final synthetic a:LF8/b;

.field public final synthetic b:Lcom/apple/android/music/download/controller/DownloadService;

.field public final synthetic c:LH8/b;

.field public final synthetic d:Ls8/a;

.field public final synthetic e:Lu8/c;


# direct methods
.method public constructor <init>(LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF8/c;->a:LF8/b;

    .line 5
    .line 6
    iput-object p2, p0, LF8/c;->b:Lcom/apple/android/music/download/controller/DownloadService;

    .line 7
    .line 8
    iput-object p3, p0, LF8/c;->c:LH8/b;

    .line 9
    .line 10
    iput-object p4, p0, LF8/c;->d:Ls8/a;

    .line 11
    .line 12
    iput-object p5, p0, LF8/c;->e:Lu8/c;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final subscribe(Lzh/n;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/n<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object v0, LXj/b;->b:LXj/b;

    .line 4
    .line 5
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, LF8/c$a;

    .line 10
    .line 11
    iget-object v8, p0, LF8/c;->e:Lu8/c;

    .line 12
    .line 13
    iget-object v4, p0, LF8/c;->a:LF8/b;

    .line 14
    .line 15
    iget-object v5, p0, LF8/c;->b:Lcom/apple/android/music/download/controller/DownloadService;

    .line 16
    .line 17
    iget-object v6, p0, LF8/c;->c:LH8/b;

    .line 18
    .line 19
    move-object v2, p1

    .line 20
    check-cast v2, LMh/a$a;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    iget-object v7, p0, LF8/c;->d:Ls8/a;

    .line 24
    .line 25
    invoke-direct/range {v1 .. v8}, LF8/c$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, LF8/c$b;

    .line 35
    .line 36
    invoke-direct {p1, p0}, LF8/c$b;-><init>(LNj/J0;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2, p1}, LMh/a$a;->b(LDh/d;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
