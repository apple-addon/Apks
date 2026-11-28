.class public final Lyg/a$l;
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
    name = "l"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "Lyg/F$e$d$a$b$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lyg/a$l;

.field public static final b:LIg/c;

.field public static final c:LIg/c;

.field public static final d:LIg/c;

.field public static final e:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lyg/a$l;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lyg/a$l;->a:Lyg/a$l;

    .line 7
    .line 8
    const-string v0, "baseAddress"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lyg/a$l;->b:LIg/c;

    .line 15
    .line 16
    const-string v0, "size"

    .line 17
    .line 18
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lyg/a$l;->c:LIg/c;

    .line 23
    .line 24
    const-string v0, "name"

    .line 25
    .line 26
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lyg/a$l;->d:LIg/c;

    .line 31
    .line 32
    const-string v0, "uuid"

    .line 33
    .line 34
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lyg/a$l;->e:LIg/c;

    .line 39
    .line 40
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
    check-cast p1, Lyg/F$e$d$a$b$a;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    invoke-virtual {p1}, Lyg/F$e$d$a$b$a;->a()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sget-object p0, Lyg/a$l;->b:LIg/c;

    .line 10
    .line 11
    invoke-interface {p2, p0, v0, v1}, LIg/e;->b(LIg/c;J)LIg/e;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lyg/a$l;->c:LIg/c;

    .line 15
    .line 16
    invoke-virtual {p1}, Lyg/F$e$d$a$b$a;->c()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    invoke-interface {p2, p0, v0, v1}, LIg/e;->b(LIg/c;J)LIg/e;

    .line 21
    .line 22
    .line 23
    sget-object p0, Lyg/a$l;->d:LIg/c;

    .line 24
    .line 25
    invoke-virtual {p1}, Lyg/F$e$d$a$b$a;->b()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-interface {p2, p0, v0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lyg/F$e$d$a$b$a;->d()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    sget-object p1, Lyg/F;->a:Ljava/nio/charset/Charset;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    :goto_0
    sget-object p1, Lyg/a$l;->e:LIg/c;

    .line 47
    .line 48
    invoke-interface {p2, p1, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 49
    .line 50
    .line 51
    return-void
.end method
