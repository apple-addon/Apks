.class public final LZ2/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk3/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lk3/g<",
        "Lc3/f;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LZ2/F0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZ2/F0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZ2/F0;->a:LZ2/F0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 0

    .line 1
    invoke-static {p1, p2}, LJ2/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final b(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object p0, Lc3/l;->a:Lc3/l;

    .line 2
    .line 3
    new-instance v0, LGj/m;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-direct {v0, p1, v1, p2}, LGj/m;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 10
    .line 11
    sget-object p2, LNj/Y;->a:LXj/c;

    .line 12
    .line 13
    sget-object p2, LXj/b;->b:LXj/b;

    .line 14
    .line 15
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p2, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p2}, LNj/H;->a(Lei/e;)LUj/d;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    new-instance v1, LK2/P;

    .line 28
    .line 29
    invoke-direct {v1, p0, v0}, LK2/P;-><init>(LK2/d0;Loi/a;)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LL2/a;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v0, LK2/f;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-direct {v0, p1, v2}, LK2/f;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v0, LK2/m;

    .line 48
    .line 49
    invoke-direct {v0, v1, p1, p0, p2}, LK2/m;-><init>(LK2/P;Ljava/util/List;LK2/c;LNj/G;)V

    .line 50
    .line 51
    .line 52
    return-object v0
.end method
