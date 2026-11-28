.class public final Lk3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk3/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lk3/g<",
        "LO2/e;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lk3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lk3/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lk3/h;->a:Lk3/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 0

    .line 1
    invoke-static {p1, p2}, LJc/a;->d(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final b(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;
    .locals 4

    .line 1
    new-instance p0, Lcom/apple/android/music/profiles/E;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {p0, p1, v0, p2}, Lcom/apple/android/music/profiles/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 8
    .line 9
    sget-object p1, LXj/b;->b:LXj/b;

    .line 10
    .line 11
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p1, p2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object p2, Lbi/x;->a:Lbi/x;

    .line 24
    .line 25
    new-instance v0, LK2/P;

    .line 26
    .line 27
    sget-object v1, LO2/g;->a:LO2/g;

    .line 28
    .line 29
    new-instance v2, LO2/d;

    .line 30
    .line 31
    invoke-direct {v2, p0}, LO2/d;-><init>(Loi/a;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, v1, v2}, LK2/P;-><init>(LK2/d0;Loi/a;)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LO2/c;

    .line 38
    .line 39
    new-instance v1, LL2/a;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v2, LK2/f;

    .line 45
    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-direct {v2, p2, v3}, LK2/f;-><init>(Ljava/util/List;Lkotlin/coroutines/Continuation;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    new-instance v2, LK2/m;

    .line 55
    .line 56
    invoke-direct {v2, v0, p2, v1, p1}, LK2/m;-><init>(LK2/P;Ljava/util/List;LK2/c;LNj/G;)V

    .line 57
    .line 58
    .line 59
    invoke-direct {p0, v2}, LO2/c;-><init>(LK2/i;)V

    .line 60
    .line 61
    .line 62
    new-instance p1, LO2/c;

    .line 63
    .line 64
    invoke-direct {p1, p0}, LO2/c;-><init>(LK2/i;)V

    .line 65
    .line 66
    .line 67
    return-object p1
.end method
