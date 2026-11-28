.class public final LZg/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIg/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "LZg/D;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LZg/h;

.field public static final b:LIg/c;

.field public static final c:LIg/c;

.field public static final d:LIg/c;

.field public static final e:LIg/c;

.field public static final f:LIg/c;

.field public static final g:LIg/c;

.field public static final h:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZg/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZg/h;->a:LZg/h;

    .line 7
    .line 8
    const-string v0, "sessionId"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LZg/h;->b:LIg/c;

    .line 15
    .line 16
    const-string v0, "firstSessionId"

    .line 17
    .line 18
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, LZg/h;->c:LIg/c;

    .line 23
    .line 24
    const-string v0, "sessionIndex"

    .line 25
    .line 26
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, LZg/h;->d:LIg/c;

    .line 31
    .line 32
    const-string v0, "eventTimestampUs"

    .line 33
    .line 34
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, LZg/h;->e:LIg/c;

    .line 39
    .line 40
    const-string v0, "dataCollectionStatus"

    .line 41
    .line 42
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, LZg/h;->f:LIg/c;

    .line 47
    .line 48
    const-string v0, "firebaseInstallationId"

    .line 49
    .line 50
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    sput-object v0, LZg/h;->g:LIg/c;

    .line 55
    .line 56
    const-string v0, "firebaseAuthenticationToken"

    .line 57
    .line 58
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sput-object v0, LZg/h;->h:LIg/c;

    .line 63
    .line 64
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
    check-cast p1, LZg/D;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    iget-object p0, p1, LZg/D;->a:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v0, LZg/h;->b:LIg/c;

    .line 8
    .line 9
    invoke-interface {p2, v0, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 10
    .line 11
    .line 12
    sget-object p0, LZg/h;->c:LIg/c;

    .line 13
    .line 14
    iget-object v0, p1, LZg/D;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p2, p0, v0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 17
    .line 18
    .line 19
    sget-object p0, LZg/h;->d:LIg/c;

    .line 20
    .line 21
    iget v0, p1, LZg/D;->c:I

    .line 22
    .line 23
    invoke-interface {p2, p0, v0}, LIg/e;->c(LIg/c;I)LIg/e;

    .line 24
    .line 25
    .line 26
    sget-object p0, LZg/h;->e:LIg/c;

    .line 27
    .line 28
    iget-wide v0, p1, LZg/D;->d:J

    .line 29
    .line 30
    invoke-interface {p2, p0, v0, v1}, LIg/e;->b(LIg/c;J)LIg/e;

    .line 31
    .line 32
    .line 33
    iget-object p0, p1, LZg/D;->e:LZg/j;

    .line 34
    .line 35
    sget-object v0, LZg/h;->f:LIg/c;

    .line 36
    .line 37
    invoke-interface {p2, v0, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 38
    .line 39
    .line 40
    iget-object p0, p1, LZg/D;->f:Ljava/lang/String;

    .line 41
    .line 42
    sget-object v0, LZg/h;->g:LIg/c;

    .line 43
    .line 44
    invoke-interface {p2, v0, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 45
    .line 46
    .line 47
    sget-object p0, LZg/h;->h:LIg/c;

    .line 48
    .line 49
    iget-object p1, p1, LZg/D;->g:Ljava/lang/String;

    .line 50
    .line 51
    invoke-interface {p2, p0, p1}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 52
    .line 53
    .line 54
    return-void
.end method
