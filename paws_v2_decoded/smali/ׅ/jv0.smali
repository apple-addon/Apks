.class public final Lׅ/jv0;
.super Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;
.source "_"

# interfaces
.implements Lׅ/bj;


# instance fields
.field public C:Ljava/util/ArrayList;

.field public final c:Lׅ/ov0;

.field public С:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/ov0;)V
    .locals 10

    .line 1
    const/4 v8, 0x0

    .line 2
    const/16 v9, 0x1c0

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x1

    .line 8
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v9}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;-><init>(Landroid/content/Context;Z[Ljava/lang/String;ZZZLׅ/gk1;II)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    .line 17
    const/16 v1, 0x32

    .line 18
    .line 19
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iput-object p1, v0, Lׅ/jv0;->C:Ljava/util/ArrayList;

    .line 23
    .line 24
    iput-object p2, v0, Lׅ/jv0;->c:Lׅ/ov0;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/jv0;->C:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lׅ/jv0;->С:Z

    .line 7
    .line 8
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/scanner/folder/DirAndSAFScanner;->В(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final endDirectory(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lׅ/jv0;->c:Lׅ/ov0;

    .line 2
    .line 3
    iget-boolean p1, p1, Lׅ/ov0;->х:Z

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    iget-boolean p1, p0, Lׅ/jv0;->С:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lׅ/jv0;->C:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_1

    .line 18
    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    return p1
.end method

.method public final fileFound(Ljava/lang/String;IIIJJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final startDirectory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    const-string p3, ".."

    .line 2
    .line 3
    invoke-virtual {p2, p3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    if-nez p3, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Lׅ/vp0;->о(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p3, p0, Lׅ/jv0;->C:Ljava/util/ArrayList;

    .line 14
    .line 15
    new-instance p4, Lׅ/au;

    .line 16
    .line 17
    invoke-direct {p4, p1, p2}, Lׅ/au;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return-object p1
.end method

.method public final В(Ljava/lang/String;)V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method
