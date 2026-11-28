.class public final La6/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements La6/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La6/f$a;,
        La6/f$b;
    }
.end annotation


# instance fields
.field public final a:Lwk/t;

.field public final b:La6/b;


# direct methods
.method public constructor <init>(JLXj/b;Lwk/t;Lwk/z;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, La6/f;->a:Lwk/t;

    .line 5
    .line 6
    new-instance v0, La6/b;

    .line 7
    .line 8
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p4

    .line 11
    move-object v5, p5

    .line 12
    invoke-direct/range {v0 .. v5}, La6/b;-><init>(JLXj/b;Lwk/t;Lwk/z;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, La6/f;->b:La6/b;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)La6/f$a;
    .locals 1

    .line 1
    sget-object v0, Lwk/i;->d:Lwk/i;

    .line 2
    .line 3
    invoke-static {p1}, Lwk/i$a;->c(Ljava/lang/String;)Lwk/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "SHA-256"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lwk/i;->g(Ljava/lang/String;)Lwk/i;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lwk/i;->o()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p0, p0, La6/f;->b:La6/b;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, La6/b;->b(Ljava/lang/String;)La6/b$a;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    new-instance p1, La6/f$a;

    .line 26
    .line 27
    invoke-direct {p1, p0}, La6/f$a;-><init>(La6/b$a;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return-object p0
.end method

.method public final b(Ljava/lang/String;)La6/f$b;
    .locals 1

    .line 1
    sget-object v0, Lwk/i;->d:Lwk/i;

    .line 2
    .line 3
    invoke-static {p1}, Lwk/i$a;->c(Ljava/lang/String;)Lwk/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "SHA-256"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lwk/i;->g(Ljava/lang/String;)Lwk/i;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lwk/i;->o()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p0, p0, La6/f;->b:La6/b;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, La6/b;->c(Ljava/lang/String;)La6/b$c;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    new-instance p1, La6/f$b;

    .line 26
    .line 27
    invoke-direct {p1, p0}, La6/f$b;-><init>(La6/b$c;)V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return-object p0
.end method

.method public final c()Lwk/l;
    .locals 0

    .line 1
    iget-object p0, p0, La6/f;->a:Lwk/t;

    .line 2
    .line 3
    return-object p0
.end method
