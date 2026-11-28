.class public final Lׅ/md1;
.super Lׅ/he1;
.source "_"


# instance fields
.field public final о:Lׅ/au0;


# direct methods
.method public constructor <init>(Lׅ/bf1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/he1;-><init>(Lׅ/bf1;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lׅ/au0;

    .line 5
    .line 6
    invoke-direct {p1, p0}, Lׅ/th1;-><init>(Lׅ/ph1;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lׅ/md1;->о:Lׅ/au0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final K0()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "all_tracks"

    .line 2
    .line 3
    return-object v0
.end method

.method public final Q0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 9

    .line 1
    sget-object p1, Lׅ/a20;->m:Lׅ/ci0;

    .line 2
    .line 3
    iget p1, p1, Lׅ/zf0;->А:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {}, Lׅ/yn1;->О()[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v8, 0x0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v0, p2

    .line 18
    move-object v5, p3

    .line 19
    move-object v3, p4

    .line 20
    invoke-static/range {v0 .. v8}, Lׅ/yn1;->h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 24
    .line 25
    return-object p1
.end method

.method public final X0(Landroid/net/Uri;Lׅ/ls0;Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 9

    .line 1
    sget-object p1, Lׅ/a20;->m:Lׅ/ci0;

    .line 2
    .line 3
    iget p1, p1, Lׅ/zf0;->А:I

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lׅ/je1;->O(I)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-static {}, Lׅ/yn1;->О()[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    const/4 v7, 0x1

    .line 14
    const/4 v8, 0x0

    .line 15
    move-object v0, p2

    .line 16
    move-object v4, p3

    .line 17
    move-object v1, p4

    .line 18
    move-object v5, p5

    .line 19
    move-object v3, p6

    .line 20
    invoke-static/range {v0 .. v8}, Lׅ/yn1;->h(Lׅ/ls0;Ljava/lang/StringBuilder;Ljava/lang/String;Lׅ/cf1;Ljava/lang/String;Ljava/util/ArrayList;[Ljava/lang/String;ZZ)V

    .line 21
    .line 22
    .line 23
    sget-object p1, Lׅ/je1;->K:[Ljava/lang/String;

    .line 24
    .line 25
    return-object p1
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/md1;->о:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "all_tracks"

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .line 1
    const v0, 0x1000006f

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final q1(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "/all_tracks"

    .line 9
    .line 10
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    const-string v0, "/all_tracks/"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/text/StringsKt;->К(Ljava/lang/String;Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1

    .line 27
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 28
    return p1
.end method

.method public final v1()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/md1;->о:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final Х(Lׅ/ul0;Lׅ/ii1;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Lׅ/ul0;->a(Lׅ/ie1;Ljava/lang/Object;)Lׅ/ii1;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
