.class public final LZg/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIg/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "LZg/w;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LZg/g;

.field public static final b:LIg/c;

.field public static final c:LIg/c;

.field public static final d:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LZg/g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LZg/g;->a:LZg/g;

    .line 7
    .line 8
    const-string v0, "eventType"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LZg/g;->b:LIg/c;

    .line 15
    .line 16
    const-string v0, "sessionData"

    .line 17
    .line 18
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, LZg/g;->c:LIg/c;

    .line 23
    .line 24
    const-string v0, "applicationInfo"

    .line 25
    .line 26
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, LZg/g;->d:LIg/c;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final encode(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LZg/w;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    iget-object p0, p1, LZg/w;->a:LZg/k;

    .line 6
    .line 7
    sget-object v0, LZg/g;->b:LIg/c;

    .line 8
    .line 9
    invoke-interface {p2, v0, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 10
    .line 11
    .line 12
    iget-object p0, p1, LZg/w;->b:LZg/D;

    .line 13
    .line 14
    sget-object v0, LZg/g;->c:LIg/c;

    .line 15
    .line 16
    invoke-interface {p2, v0, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 17
    .line 18
    .line 19
    iget-object p0, p1, LZg/w;->c:LZg/b;

    .line 20
    .line 21
    sget-object p1, LZg/g;->d:LIg/c;

    .line 22
    .line 23
    invoke-interface {p2, p1, p0}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 24
    .line 25
    .line 26
    return-void
.end method
