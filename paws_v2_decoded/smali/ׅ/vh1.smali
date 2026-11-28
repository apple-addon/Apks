.class public final Lׅ/vh1;
.super Lׅ/ge;
.source "_"

# interfaces
.implements Lׅ/hg1;
.implements Lׅ/wf1;
.implements Lׅ/jg1;
.implements Lׅ/sf1;
.implements Lׅ/ph1;


# static fields
.field public static final y:[Ljava/lang/String;


# instance fields
.field public final x:Lׅ/au0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "reverb_presets._id"

    .line 2
    .line 3
    filled-new-array {v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lׅ/vh1;->y:[Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lׅ/bf1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lׅ/ge;-><init>(Lׅ/bf1;)V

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
    iput-object p1, p0, Lׅ/vh1;->x:Lׅ/au0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final E0()I
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/AssertionError;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final J0(Lׅ/ls0;Landroid/net/Uri;Ljava/util/ArrayList;[Ljava/lang/String;Lׅ/cf1;)Lׅ/ls0;
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lׅ/yy1;->X(Ljava/lang/String;)J

    .line 6
    .line 7
    .line 8
    move-result-wide p4

    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    cmp-long p2, p4, v0

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    const-string p2, "reverb_presets"

    .line 16
    .line 17
    iput-object p2, p1, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 18
    .line 19
    const-string p2, "reverb_presets._id"

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const-string p2, "=?"

    .line 25
    .line 26
    invoke-virtual {p1, p2}, Lׅ/ls0;->К(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    return-object p1
.end method

.method public final N0(Landroid/net/Uri;Lׅ/ls0;Ljava/util/ArrayList;Lׅ/cf1;)[Ljava/lang/String;
    .locals 0

    .line 1
    const-string p1, "reverb_presets"

    .line 2
    .line 3
    iput-object p1, p2, Lׅ/ls0;->A:Ljava/lang/Object;

    .line 4
    .line 5
    const-string p1, "name"

    .line 6
    .line 7
    iput-object p1, p4, Lׅ/cf1;->B:Ljava/lang/String;

    .line 8
    .line 9
    sget-object p1, Lׅ/vh1;->y:[Ljava/lang/String;

    .line 10
    .line 11
    return-object p1
.end method

.method public final Y(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 4

    .line 1
    invoke-static {p3}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    if-nez p4, :cond_0

    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string p1, " AND "

    .line 17
    .line 18
    invoke-virtual {p1, p4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    const-string p3, "reverb_presets._id=?"

    .line 23
    .line 24
    invoke-static {p3, p1}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p4

    .line 28
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1, p5}, Lׅ/i2;->b(Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p5

    .line 36
    :cond_1
    const-string p1, "reverb_presets"

    .line 37
    .line 38
    invoke-virtual {p2, p1, p4, p5}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public final c0()Lׅ/th1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vh1;->x:Lׅ/au0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "reverb_presets"

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;)J
    .locals 0

    .line 1
    const-string p1, "reverb_presets"

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    invoke-virtual {p2, p1, p3, p4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 5
    .line 6
    .line 7
    move-result-wide p1

    .line 8
    return-wide p1
.end method

.method public final i0()Lׅ/rg1;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/ge;->B:Lׅ/bf1;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j(Lcom/maxmpz/audioplayer/rest/RestProvider;Landroid/database/sqlite/SQLiteDatabase;Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I
    .locals 4

    .line 1
    invoke-static {p3}, Lׅ/yy1;->Х(Landroid/net/Uri;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    if-nez p5, :cond_0

    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string p1, " AND "

    .line 17
    .line 18
    invoke-virtual {p1, p5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    :goto_0
    const-string p3, "reverb_presets._id=?"

    .line 23
    .line 24
    invoke-static {p3, p1}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p5

    .line 28
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1, p6}, Lׅ/i2;->b(Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p6

    .line 36
    :cond_1
    const-string p1, "reverb_presets"

    .line 37
    .line 38
    invoke-virtual {p2, p1, p4, p5, p6}, Landroid/database/sqlite/SQLiteDatabase;->update(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    return p1
.end method
