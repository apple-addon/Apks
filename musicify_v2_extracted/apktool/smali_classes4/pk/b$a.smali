.class public abstract Lpk/b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lwk/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lpk/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "a"
.end annotation


# instance fields
.field public final a:Lwk/o;

.field public b:Z

.field public final synthetic c:Lpk/b;


# direct methods
.method public constructor <init>(Lpk/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpk/b$a;->c:Lpk/b;

    .line 5
    .line 6
    new-instance v0, Lwk/o;

    .line 7
    .line 8
    iget-object p1, p1, Lpk/b;->c:Lwk/C;

    .line 9
    .line 10
    iget-object p1, p1, Lwk/C;->a:Lwk/I;

    .line 11
    .line 12
    invoke-interface {p1}, Lwk/I;->q()Lwk/J;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {v0, p1}, Lwk/o;-><init>(Lwk/J;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lpk/b$a;->a:Lwk/o;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lpk/b$a;->c:Lpk/b;

    .line 2
    .line 3
    iget v1, v0, Lpk/b;->e:I

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v3, 0x5

    .line 10
    if-ne v1, v3, :cond_1

    .line 11
    .line 12
    iget-object p0, p0, Lpk/b$a;->a:Lwk/o;

    .line 13
    .line 14
    invoke-static {v0, p0}, Lpk/b;->i(Lpk/b;Lwk/o;)V

    .line 15
    .line 16
    .line 17
    iput v2, v0, Lpk/b;->e:I

    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v2, "state: "

    .line 25
    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    iget v0, v0, Lpk/b;->e:I

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method

.method public m0(Lwk/f;J)J
    .locals 2

    .line 1
    iget-object v0, p0, Lpk/b$a;->c:Lpk/b;

    .line 2
    .line 3
    const-string v1, "sink"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v1, v0, Lpk/b;->c:Lwk/C;

    .line 9
    .line 10
    invoke-virtual {v1, p1, p2, p3}, Lwk/C;->m0(Lwk/f;J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-wide p0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    iget-object p2, v0, Lpk/b;->b:Lnk/g;

    .line 17
    .line 18
    invoke-virtual {p2}, Lnk/g;->k()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lpk/b$a;->a()V

    .line 22
    .line 23
    .line 24
    throw p1
.end method

.method public final q()Lwk/J;
    .locals 0

    .line 1
    iget-object p0, p0, Lpk/b$a;->a:Lwk/o;

    .line 2
    .line 3
    return-object p0
.end method
