.class public final LHd/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIg/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "LKd/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LHd/e;

.field public static final b:LIg/c;

.field public static final c:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LHd/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LHd/e;->a:LHd/e;

    .line 7
    .line 8
    invoke-static {}, LLg/a;->b()LLg/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    iput v1, v0, LLg/a;->a:I

    .line 14
    .line 15
    invoke-virtual {v0}, LLg/a;->a()LLg/a$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-class v1, LLg/d;

    .line 20
    .line 21
    invoke-static {v1, v0}, LHd/a;->f(Ljava/lang/Class;LLg/a$a;)Ljava/util/HashMap;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v2, LIg/c;

    .line 26
    .line 27
    invoke-static {v0}, LHd/b;->b(Ljava/util/HashMap;)Ljava/util/Map;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v3, "eventsDroppedCount"

    .line 32
    .line 33
    invoke-direct {v2, v3, v0}, LIg/c;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 34
    .line 35
    .line 36
    sput-object v2, LHd/e;->b:LIg/c;

    .line 37
    .line 38
    invoke-static {}, LLg/a;->b()LLg/a;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const/4 v2, 0x3

    .line 43
    iput v2, v0, LLg/a;->a:I

    .line 44
    .line 45
    invoke-virtual {v0}, LLg/a;->a()LLg/a$a;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v1, v0}, LHd/a;->f(Ljava/lang/Class;LLg/a$a;)Ljava/util/HashMap;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    new-instance v1, LIg/c;

    .line 54
    .line 55
    invoke-static {v0}, LHd/b;->b(Ljava/util/HashMap;)Ljava/util/Map;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v2, "reason"

    .line 60
    .line 61
    invoke-direct {v1, v2, v0}, LIg/c;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 62
    .line 63
    .line 64
    sput-object v1, LHd/e;->c:LIg/c;

    .line 65
    .line 66
    return-void
.end method


# virtual methods
.method public final encode(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LKd/c;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    iget-wide v0, p1, LKd/c;->a:J

    .line 6
    .line 7
    sget-object p0, LHd/e;->b:LIg/c;

    .line 8
    .line 9
    invoke-interface {p2, p0, v0, v1}, LIg/e;->b(LIg/c;J)LIg/e;

    .line 10
    .line 11
    .line 12
    sget-object p0, LHd/e;->c:LIg/c;

    .line 13
    .line 14
    iget-object p1, p1, LKd/c;->b:LKd/c$a;

    .line 15
    .line 16
    invoke-interface {p2, p0, p1}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 17
    .line 18
    .line 19
    return-void
.end method
