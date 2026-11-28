.class public final Lo9/c$a;
.super Landroidx/room/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo9/c;-><init>(Landroidx/room/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/room/f<",
        "Lo9/f;",
        ">;"
    }
.end annotation


# virtual methods
.method public final bind(Lo5/c;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, Lo9/f;

    .line 2
    .line 3
    const-string p0, "statement"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "entity"

    .line 9
    .line 10
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    iget-object v0, p2, Lo9/f;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p1, p0, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    iget-object v0, p2, Lo9/f;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {p1, p0, v0}, Lo5/c;->J(ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget p0, p2, Lo9/f;->c:I

    .line 26
    .line 27
    int-to-long v0, p0

    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x4

    .line 33
    iget-wide v0, p2, Lo9/f;->d:J

    .line 34
    .line 35
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 36
    .line 37
    .line 38
    iget p0, p2, Lo9/f;->e:I

    .line 39
    .line 40
    int-to-long v0, p0

    .line 41
    const/4 p0, 0x5

    .line 42
    invoke-interface {p1, p0, v0, v1}, Lo5/c;->y(IJ)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR REPLACE INTO `CachedAudioAnalysis` (`id`,`json_value`,`source`,`timestamp`,`hasFades`) VALUES (?,?,?,?,?)"

    .line 2
    .line 3
    return-object p0
.end method
