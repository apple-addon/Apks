.class public final Lyg/a$s;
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
    name = "s"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "Lyg/F$e$d$c;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lyg/a$s;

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
    new-instance v0, Lyg/a$s;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lyg/a$s;->a:Lyg/a$s;

    .line 7
    .line 8
    const-string v0, "batteryLevel"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lyg/a$s;->b:LIg/c;

    .line 15
    .line 16
    const-string v0, "batteryVelocity"

    .line 17
    .line 18
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lyg/a$s;->c:LIg/c;

    .line 23
    .line 24
    const-string v0, "proximityOn"

    .line 25
    .line 26
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lyg/a$s;->d:LIg/c;

    .line 31
    .line 32
    const-string v0, "orientation"

    .line 33
    .line 34
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lyg/a$s;->e:LIg/c;

    .line 39
    .line 40
    const-string v0, "ramUsed"

    .line 41
    .line 42
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lyg/a$s;->f:LIg/c;

    .line 47
    .line 48
    const-string v0, "diskUsed"

    .line 49
    .line 50
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, Lyg/a$s;->g:LIg/c;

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
    check-cast p1, Lyg/F$e$d$c;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    invoke-virtual {p1}, Lyg/F$e$d$c;->a()Ljava/lang/Double;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object v0, Lyg/a$s;->b:LIg/c;

    .line 10
    .line 11
    invoke-interface {p2, v0, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lyg/a$s;->c:LIg/c;

    .line 15
    .line 16
    invoke-virtual {p1}, Lyg/F$e$d$c;->b()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-interface {p2, p0, v0}, LIg/e;->c(LIg/c;I)LIg/e;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lyg/a$s;->d:LIg/c;

    .line 24
    .line 25
    invoke-virtual {p1}, Lyg/F$e$d$c;->f()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-interface {p2, p0, v0}, LIg/e;->e(LIg/c;Z)LIg/e;

    .line 30
    .line 31
    .line 32
    sget-object p0, Lyg/a$s;->e:LIg/c;

    .line 33
    .line 34
    invoke-virtual {p1}, Lyg/F$e$d$c;->d()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-interface {p2, p0, v0}, LIg/e;->c(LIg/c;I)LIg/e;

    .line 39
    .line 40
    .line 41
    sget-object p0, Lyg/a$s;->f:LIg/c;

    .line 42
    .line 43
    invoke-virtual {p1}, Lyg/F$e$d$c;->e()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    invoke-interface {p2, p0, v0, v1}, LIg/e;->b(LIg/c;J)LIg/e;

    .line 48
    .line 49
    .line 50
    sget-object p0, Lyg/a$s;->g:LIg/c;

    .line 51
    .line 52
    invoke-virtual {p1}, Lyg/F$e$d$c;->c()J

    .line 53
    .line 54
    .line 55
    move-result-wide v0

    .line 56
    invoke-interface {p2, p0, v0, v1}, LIg/e;->b(LIg/c;J)LIg/e;

    .line 57
    .line 58
    .line 59
    return-void
.end method
