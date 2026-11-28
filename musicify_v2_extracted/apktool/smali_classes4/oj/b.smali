.class public final Loj/b;
.super LAj/C;
.source "MusicApp"

# interfaces
.implements Loj/e;


# instance fields
.field public final c:LHi/t;

.field public final d:Ldj/f;


# direct methods
.method public constructor <init>(LEi/a;Luj/z;Ldj/f;Loj/f;)V
    .locals 1

    .line 1
    const-string v0, "receiverType"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2, p4}, LAj/C;-><init>(Luj/z;Loj/f;)V

    .line 7
    .line 8
    .line 9
    check-cast p1, LHi/t;

    .line 10
    .line 11
    iput-object p1, p0, Loj/b;->c:LHi/t;

    .line 12
    .line 13
    iput-object p3, p0, Loj/b;->d:Ldj/f;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a()Ldj/f;
    .locals 0

    .line 1
    iget-object p0, p0, Loj/b;->d:Ldj/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Cxt { "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Loj/b;->c:LHi/t;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string p0, " }"

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
