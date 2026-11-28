.class public final LWi/j;
.super LWi/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWi/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LWi/e<",
        "LFi/b;",
        "Lij/g<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final c:LHi/N;

.field public final d:LEi/H;

.field public final e:Lqj/f;

.field public f:Lcj/e;


# direct methods
.method public constructor <init>(LHi/N;LEi/H;Ltj/c;LJi/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p4}, LWi/e;-><init>(Ltj/c;LJi/g;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWi/j;->c:LHi/N;

    .line 5
    .line 6
    iput-object p2, p0, LWi/j;->d:LEi/H;

    .line 7
    .line 8
    new-instance p3, Lqj/f;

    .line 9
    .line 10
    invoke-direct {p3, p1, p2}, Lqj/f;-><init>(LEi/D;LEi/H;)V

    .line 11
    .line 12
    .line 13
    iput-object p3, p0, LWi/j;->e:Lqj/f;

    .line 14
    .line 15
    sget-object p1, Lcj/e;->g:Lcj/e;

    .line 16
    .line 17
    iput-object p1, p0, LWi/j;->f:Lcj/e;

    .line 18
    .line 19
    return-void
.end method

.method public static final t(LWi/j;Ldj/f;Ljava/lang/Object;)Lij/g;
    .locals 1

    .line 1
    sget-object v0, Lij/h;->a:Lij/h;

    .line 2
    .line 3
    iget-object p0, p0, LWi/j;->c:LHi/N;

    .line 4
    .line 5
    invoke-virtual {v0, p0, p2}, Lij/h;->b(LHi/N;Ljava/lang/Object;)Lij/g;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    new-instance p0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string p2, "Unsupported annotation argument: "

    .line 14
    .line 15
    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const-string p1, "message"

    .line 26
    .line 27
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance p1, Lij/k$a;

    .line 31
    .line 32
    invoke-direct {p1, p0}, Lij/k$a;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return-object p1

    .line 36
    :cond_0
    return-object p0
.end method


# virtual methods
.method public final p(Ldj/b;LEi/b0;Ljava/util/List;)LWi/k;
    .locals 8

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LWi/j;->c:LHi/N;

    .line 7
    .line 8
    iget-object v1, p0, LWi/j;->d:LEi/H;

    .line 9
    .line 10
    invoke-static {v0, p1, v1}, LEi/u;->c(LEi/D;Ldj/b;LEi/H;)LEi/e;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    new-instance v2, LWi/k;

    .line 15
    .line 16
    move-object v3, p0

    .line 17
    move-object v5, p1

    .line 18
    move-object v7, p2

    .line 19
    move-object v6, p3

    .line 20
    invoke-direct/range {v2 .. v7}, LWi/k;-><init>(LWi/j;LEi/e;Ldj/b;Ljava/util/List;LEi/b0;)V

    .line 21
    .line 22
    .line 23
    return-object v2
.end method
