.class public final Lyg/a$t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIg/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyg/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "t"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "Lyg/F$e$d;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lyg/a$t;

.field public static final b:LIg/c;

.field public static final c:LIg/c;

.field public static final d:LIg/c;

.field public static final e:LIg/c;

.field public static final f:LIg/c;

.field public static final g:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lyg/a$t;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lyg/a$t;->a:Lyg/a$t;

    .line 7
    .line 8
    const-string v0, "timestamp"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lyg/a$t;->b:LIg/c;

    .line 15
    .line 16
    const-string v0, "type"

    .line 17
    .line 18
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lyg/a$t;->c:LIg/c;

    .line 23
    .line 24
    const-string v0, "app"

    .line 25
    .line 26
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lyg/a$t;->d:LIg/c;

    .line 31
    .line 32
    const-string v0, "device"

    .line 33
    .line 34
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lyg/a$t;->e:LIg/c;

    .line 39
    .line 40
    const-string v0, "log"

    .line 41
    .line 42
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lyg/a$t;->f:LIg/c;

    .line 47
    .line 48
    const-string v0, "rollouts"

    .line 49
    .line 50
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lyg/a$t;->g:LIg/c;

    .line 55
    .line 56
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
    check-cast p1, Lyg/F$e$d;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    invoke-virtual {p1}, Lyg/F$e$d;->e()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sget-object p0, Lyg/a$t;->b:LIg/c;

    .line 10
    .line 11
    invoke-interface {p2, p0, v0, v1}, LIg/e;->b(LIg/c;J)LIg/e;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lyg/a$t;->c:LIg/c;

    .line 15
    .line 16
    invoke-virtual {p1}, Lyg/F$e$d;->f()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p2, p0, v0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lyg/a$t;->d:LIg/c;

    .line 24
    .line 25
    invoke-virtual {p1}, Lyg/F$e$d;->a()Lyg/F$e$d$a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p2, p0, v0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 30
    .line 31
    .line 32
    sget-object p0, Lyg/a$t;->e:LIg/c;

    .line 33
    .line 34
    invoke-virtual {p1}, Lyg/F$e$d;->b()Lyg/F$e$d$c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-interface {p2, p0, v0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 39
    .line 40
    .line 41
    sget-object p0, Lyg/a$t;->f:LIg/c;

    .line 42
    .line 43
    invoke-virtual {p1}, Lyg/F$e$d;->c()Lyg/F$e$d$d;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {p2, p0, v0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 48
    .line 49
    .line 50
    sget-object p0, Lyg/a$t;->g:LIg/c;

    .line 51
    .line 52
    invoke-virtual {p1}, Lyg/F$e$d;->d()Lyg/F$e$d$f;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p2, p0, p1}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 57
    .line 58
    .line 59
    return-void
.end method
