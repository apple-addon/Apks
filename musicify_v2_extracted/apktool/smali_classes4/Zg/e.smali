.class public final LZg/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIg/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "LZg/j;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LZg/e;

.field public static final b:LIg/c;

.field public static final c:LIg/c;

.field public static final d:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZg/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZg/e;->a:LZg/e;

    .line 7
    .line 8
    const-string v0, "performance"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LZg/e;->b:LIg/c;

    .line 15
    .line 16
    const-string v0, "crashlytics"

    .line 17
    .line 18
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, LZg/e;->c:LIg/c;

    .line 23
    .line 24
    const-string v0, "sessionSamplingRate"

    .line 25
    .line 26
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, LZg/e;->d:LIg/c;

    .line 31
    .line 32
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
    check-cast p1, LZg/j;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    iget-object p0, p1, LZg/j;->a:LZg/i;

    .line 6
    .line 7
    sget-object v0, LZg/e;->b:LIg/c;

    .line 8
    .line 9
    invoke-interface {p2, v0, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 10
    .line 11
    .line 12
    sget-object p0, LZg/e;->c:LIg/c;

    .line 13
    .line 14
    iget-object v0, p1, LZg/j;->b:LZg/i;

    .line 15
    .line 16
    invoke-interface {p2, p0, v0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 17
    .line 18
    .line 19
    sget-object p0, LZg/e;->d:LIg/c;

    .line 20
    .line 21
    iget-wide v0, p1, LZg/j;->c:D

    .line 22
    .line 23
    invoke-interface {p2, p0, v0, v1}, LIg/e;->a(LIg/c;D)LIg/e;

    .line 24
    .line 25
    .line 26
    return-void
.end method
