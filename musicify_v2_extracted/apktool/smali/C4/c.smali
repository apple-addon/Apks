.class public final LC4/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:J

.field public final e:J

.field public final f:LC4/g;

.field public final g:[Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:LC4/c;

.field public final k:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public m:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JJLC4/g;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LC4/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC4/c;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LC4/c;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p10, p0, LC4/c;->i:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p7, p0, LC4/c;->f:LC4/g;

    .line 11
    .line 12
    iput-object p8, p0, LC4/c;->g:[Ljava/lang/String;

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    iput-boolean p1, p0, LC4/c;->c:Z

    .line 20
    .line 21
    iput-wide p3, p0, LC4/c;->d:J

    .line 22
    .line 23
    iput-wide p5, p0, LC4/c;->e:J

    .line 24
    .line 25
    invoke-virtual {p9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iput-object p9, p0, LC4/c;->h:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p11, p0, LC4/c;->j:LC4/c;

    .line 31
    .line 32
    new-instance p1, Ljava/util/HashMap;

    .line 33
    .line 34
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LC4/c;->k:Ljava/util/HashMap;

    .line 38
    .line 39
    new-instance p1, Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LC4/c;->l:Ljava/util/HashMap;

    .line 45
    .line 46
    return-void
.end method

.method public static a(Ljava/lang/String;)LC4/c;
    .locals 12

    .line 1
    new-instance v0, LC4/c;

    .line 2
    .line 3
    const-string v1, "\r\n"

    .line 4
    .line 5
    const-string v2, "\n"

    .line 6
    .line 7
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v1, " *\n *"

    .line 12
    .line 13
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v1, " "

    .line 18
    .line 19
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v2, "[ \t\\x0B\u000c\r]+"

    .line 24
    .line 25
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const/4 v10, 0x0

    .line 30
    const/4 v11, 0x0

    .line 31
    const/4 v1, 0x0

    .line 32
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    const/4 v8, 0x0

    .line 44
    const-string v9, ""

    .line 45
    .line 46
    invoke-direct/range {v0 .. v11}, LC4/c;-><init>(Ljava/lang/String;Ljava/lang/String;JJLC4/g;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LC4/c;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public static e(Ljava/lang/String;Ljava/util/TreeMap;)Landroid/text/SpannableStringBuilder;
    .locals 2

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/TreeMap;->containsKey(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LB3/a$a;

    .line 8
    .line 9
    invoke-direct {v0}, LB3/a$a;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Landroid/text/SpannableStringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, LB3/a$a;->b(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p0, v0}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1, p0}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, LB3/a$a;

    .line 28
    .line 29
    iget-object p0, p0, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    check-cast p0, Landroid/text/SpannableStringBuilder;

    .line 35
    .line 36
    return-object p0
.end method


# virtual methods
.method public final b(I)LC4/c;
    .locals 0

    .line 1
    iget-object p0, p0, LC4/c;->m:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LC4/c;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final c()I
    .locals 0

    .line 1
    iget-object p0, p0, LC4/c;->m:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final d(Ljava/util/TreeSet;Z)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/TreeSet<",
            "Ljava/lang/Long;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    iget-object v1, p0, LC4/c;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const-string v2, "div"

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    iget-object v1, p0, LC4/c;->i:Ljava/lang/String;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    :cond_0
    iget-wide v1, p0, LC4/c;->d:J

    .line 26
    .line 27
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    cmp-long v5, v1, v3

    .line 33
    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {p1, v1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-wide v1, p0, LC4/c;->e:J

    .line 44
    .line 45
    cmp-long v3, v1, v3

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1, v1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object v1, p0, LC4/c;->m:Ljava/util/ArrayList;

    .line 57
    .line 58
    if-nez v1, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/4 v1, 0x0

    .line 62
    move v2, v1

    .line 63
    :goto_0
    iget-object v3, p0, LC4/c;->m:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-ge v2, v3, :cond_6

    .line 70
    .line 71
    iget-object v3, p0, LC4/c;->m:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, LC4/c;

    .line 78
    .line 79
    if-nez p2, :cond_5

    .line 80
    .line 81
    if-eqz v0, :cond_4

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    move v4, v1

    .line 85
    goto :goto_2

    .line 86
    :cond_5
    :goto_1
    const/4 v4, 0x1

    .line 87
    :goto_2
    invoke-virtual {v3, p1, v4}, LC4/c;->d(Ljava/util/TreeSet;Z)V

    .line 88
    .line 89
    .line 90
    add-int/lit8 v2, v2, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_6
    :goto_3
    return-void
.end method

.method public final f(J)Z
    .locals 7

    .line 1
    iget-wide v0, p0, LC4/c;->d:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long v4, v0, v2

    .line 9
    .line 10
    iget-wide v5, p0, LC4/c;->e:J

    .line 11
    .line 12
    if-nez v4, :cond_0

    .line 13
    .line 14
    cmp-long p0, v5, v2

    .line 15
    .line 16
    if-eqz p0, :cond_3

    .line 17
    .line 18
    :cond_0
    cmp-long p0, v0, p1

    .line 19
    .line 20
    if-gtz p0, :cond_1

    .line 21
    .line 22
    cmp-long p0, v5, v2

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    :cond_1
    cmp-long p0, v0, v2

    .line 27
    .line 28
    if-nez p0, :cond_2

    .line 29
    .line 30
    cmp-long p0, p1, v5

    .line 31
    .line 32
    if-ltz p0, :cond_3

    .line 33
    .line 34
    :cond_2
    cmp-long p0, v0, p1

    .line 35
    .line 36
    if-gtz p0, :cond_4

    .line 37
    .line 38
    cmp-long p0, p1, v5

    .line 39
    .line 40
    if-gez p0, :cond_4

    .line 41
    .line 42
    :cond_3
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_4
    const/4 p0, 0x0

    .line 45
    return p0
.end method

.method public final g(JLjava/lang/String;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    iget-object v1, p0, LC4/c;->h:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object p3, v1

    .line 13
    :goto_0
    invoke-virtual {p0, p1, p2}, LC4/c;->f(J)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const-string v0, "div"

    .line 20
    .line 21
    iget-object v1, p0, LC4/c;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, LC4/c;->i:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    new-instance p0, Landroid/util/Pair;

    .line 34
    .line 35
    invoke-direct {p0, p3, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p4, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_1
    const/4 v0, 0x0

    .line 43
    :goto_1
    invoke-virtual {p0}, LC4/c;->c()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-ge v0, v1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0, v0}, LC4/c;->b(I)LC4/c;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, p1, p2, p3, p4}, LC4/c;->g(JLjava/lang/String;Ljava/util/ArrayList;)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    return-void
.end method

.method public final h(JLjava/util/Map;Ljava/util/HashMap;Ljava/lang/String;Ljava/util/TreeMap;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    const/4 v8, 0x1

    .line 7
    invoke-virtual/range {p0 .. p2}, LC4/c;->f(J)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1f

    .line 14
    .line 15
    :cond_0
    const-string v2, ""

    .line 16
    .line 17
    iget-object v3, v0, LC4/c;->h:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    move-object/from16 v6, p5

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object v6, v3

    .line 29
    :goto_0
    iget-object v2, v0, LC4/c;->l:Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-virtual {v2}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-eqz v3, :cond_31

    .line 44
    .line 45
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Ljava/util/Map$Entry;

    .line 50
    .line 51
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    check-cast v7, Ljava/lang/String;

    .line 56
    .line 57
    iget-object v9, v0, LC4/c;->k:Ljava/util/HashMap;

    .line 58
    .line 59
    invoke-virtual {v9, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v10

    .line 63
    if-eqz v10, :cond_2

    .line 64
    .line 65
    invoke-virtual {v9, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    check-cast v9, Ljava/lang/Integer;

    .line 70
    .line 71
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const/4 v9, 0x0

    .line 77
    :goto_2
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Ljava/lang/Integer;

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    if-eq v9, v3, :cond_2e

    .line 88
    .line 89
    move-object/from16 v10, p6

    .line 90
    .line 91
    invoke-virtual {v10, v7}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    check-cast v7, LB3/a$a;

    .line 96
    .line 97
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    move-object/from16 v11, p4

    .line 101
    .line 102
    invoke-virtual {v11, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v12

    .line 106
    check-cast v12, LC4/e;

    .line 107
    .line 108
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    iget-object v13, v0, LC4/c;->f:LC4/g;

    .line 112
    .line 113
    iget-object v14, v0, LC4/c;->g:[Ljava/lang/String;

    .line 114
    .line 115
    invoke-static {v13, v14, v4}, LC4/f;->k(LC4/g;[Ljava/lang/String;Ljava/util/Map;)LC4/g;

    .line 116
    .line 117
    .line 118
    move-result-object v13

    .line 119
    iget-object v14, v7, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 120
    .line 121
    check-cast v14, Landroid/text/SpannableStringBuilder;

    .line 122
    .line 123
    if-nez v14, :cond_3

    .line 124
    .line 125
    new-instance v14, Landroid/text/SpannableStringBuilder;

    .line 126
    .line 127
    invoke-direct {v14}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v7, v14}, LB3/a$a;->b(Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    :cond_3
    if-eqz v13, :cond_2f

    .line 134
    .line 135
    iget v15, v13, LC4/g;->h:I

    .line 136
    .line 137
    if-ne v15, v1, :cond_4

    .line 138
    .line 139
    iget v5, v13, LC4/g;->i:I

    .line 140
    .line 141
    if-ne v5, v1, :cond_4

    .line 142
    .line 143
    move v5, v1

    .line 144
    goto :goto_5

    .line 145
    :cond_4
    if-ne v15, v8, :cond_5

    .line 146
    .line 147
    move v5, v8

    .line 148
    goto :goto_3

    .line 149
    :cond_5
    const/4 v5, 0x0

    .line 150
    :goto_3
    iget v15, v13, LC4/g;->i:I

    .line 151
    .line 152
    if-ne v15, v8, :cond_6

    .line 153
    .line 154
    const/4 v15, 0x2

    .line 155
    goto :goto_4

    .line 156
    :cond_6
    const/4 v15, 0x0

    .line 157
    :goto_4
    or-int/2addr v5, v15

    .line 158
    :goto_5
    if-eq v5, v1, :cond_b

    .line 159
    .line 160
    new-instance v5, Landroid/text/style/StyleSpan;

    .line 161
    .line 162
    iget v15, v13, LC4/g;->h:I

    .line 163
    .line 164
    if-ne v15, v1, :cond_8

    .line 165
    .line 166
    iget v8, v13, LC4/g;->i:I

    .line 167
    .line 168
    if-ne v8, v1, :cond_7

    .line 169
    .line 170
    move v15, v1

    .line 171
    const/4 v8, 0x1

    .line 172
    goto :goto_8

    .line 173
    :cond_7
    const/4 v8, 0x1

    .line 174
    :cond_8
    if-ne v15, v8, :cond_9

    .line 175
    .line 176
    move/from16 v17, v8

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_9
    const/16 v17, 0x0

    .line 180
    .line 181
    :goto_6
    iget v15, v13, LC4/g;->i:I

    .line 182
    .line 183
    if-ne v15, v8, :cond_a

    .line 184
    .line 185
    const/4 v15, 0x2

    .line 186
    goto :goto_7

    .line 187
    :cond_a
    const/4 v15, 0x0

    .line 188
    :goto_7
    or-int v15, v17, v15

    .line 189
    .line 190
    :goto_8
    invoke-direct {v5, v15}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 191
    .line 192
    .line 193
    const/16 v15, 0x21

    .line 194
    .line 195
    invoke-interface {v14, v5, v9, v3, v15}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 196
    .line 197
    .line 198
    goto :goto_9

    .line 199
    :cond_b
    const/16 v15, 0x21

    .line 200
    .line 201
    :goto_9
    iget v5, v13, LC4/g;->f:I

    .line 202
    .line 203
    if-ne v5, v8, :cond_c

    .line 204
    .line 205
    new-instance v5, Landroid/text/style/StrikethroughSpan;

    .line 206
    .line 207
    invoke-direct {v5}, Landroid/text/style/StrikethroughSpan;-><init>()V

    .line 208
    .line 209
    .line 210
    invoke-interface {v14, v5, v9, v3, v15}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 211
    .line 212
    .line 213
    :cond_c
    iget v5, v13, LC4/g;->g:I

    .line 214
    .line 215
    if-ne v5, v8, :cond_d

    .line 216
    .line 217
    new-instance v5, Landroid/text/style/UnderlineSpan;

    .line 218
    .line 219
    invoke-direct {v5}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 220
    .line 221
    .line 222
    invoke-interface {v14, v5, v9, v3, v15}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 223
    .line 224
    .line 225
    :cond_d
    iget-boolean v5, v13, LC4/g;->c:Z

    .line 226
    .line 227
    if-eqz v5, :cond_f

    .line 228
    .line 229
    new-instance v5, Landroid/text/style/ForegroundColorSpan;

    .line 230
    .line 231
    iget-boolean v8, v13, LC4/g;->c:Z

    .line 232
    .line 233
    if-eqz v8, :cond_e

    .line 234
    .line 235
    iget v8, v13, LC4/g;->b:I

    .line 236
    .line 237
    invoke-direct {v5, v8}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 238
    .line 239
    .line 240
    invoke-static {v14, v5, v9, v3}, LB3/h;->f(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;II)V

    .line 241
    .line 242
    .line 243
    goto :goto_a

    .line 244
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 245
    .line 246
    const-string v1, "Font color has not been defined."

    .line 247
    .line 248
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    throw v0

    .line 252
    :cond_f
    :goto_a
    iget-boolean v5, v13, LC4/g;->e:Z

    .line 253
    .line 254
    if-eqz v5, :cond_11

    .line 255
    .line 256
    new-instance v5, Landroid/text/style/BackgroundColorSpan;

    .line 257
    .line 258
    iget-boolean v8, v13, LC4/g;->e:Z

    .line 259
    .line 260
    if-eqz v8, :cond_10

    .line 261
    .line 262
    iget v8, v13, LC4/g;->d:I

    .line 263
    .line 264
    invoke-direct {v5, v8}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    .line 265
    .line 266
    .line 267
    invoke-static {v14, v5, v9, v3}, LB3/h;->f(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;II)V

    .line 268
    .line 269
    .line 270
    goto :goto_b

    .line 271
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 272
    .line 273
    const-string v1, "Background color has not been defined."

    .line 274
    .line 275
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    throw v0

    .line 279
    :cond_11
    :goto_b
    iget-object v5, v13, LC4/g;->a:Ljava/lang/String;

    .line 280
    .line 281
    if-eqz v5, :cond_12

    .line 282
    .line 283
    new-instance v5, Landroid/text/style/TypefaceSpan;

    .line 284
    .line 285
    iget-object v8, v13, LC4/g;->a:Ljava/lang/String;

    .line 286
    .line 287
    invoke-direct {v5, v8}, Landroid/text/style/TypefaceSpan;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    invoke-static {v14, v5, v9, v3}, LB3/h;->f(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;II)V

    .line 291
    .line 292
    .line 293
    :cond_12
    iget-object v5, v13, LC4/g;->r:LC4/b;

    .line 294
    .line 295
    const/4 v8, 0x3

    .line 296
    if-eqz v5, :cond_17

    .line 297
    .line 298
    iget v15, v5, LC4/b;->a:I

    .line 299
    .line 300
    if-ne v15, v1, :cond_15

    .line 301
    .line 302
    iget v12, v12, LC4/e;->j:I

    .line 303
    .line 304
    const/4 v15, 0x2

    .line 305
    if-eq v12, v15, :cond_14

    .line 306
    .line 307
    const/4 v15, 0x1

    .line 308
    if-ne v12, v15, :cond_13

    .line 309
    .line 310
    goto :goto_c

    .line 311
    :cond_13
    const/4 v12, 0x1

    .line 312
    goto :goto_d

    .line 313
    :cond_14
    :goto_c
    move v12, v8

    .line 314
    :goto_d
    move v15, v12

    .line 315
    const/4 v12, 0x1

    .line 316
    :goto_e
    move/from16 v18, v1

    .line 317
    .line 318
    goto :goto_f

    .line 319
    :cond_15
    iget v12, v5, LC4/b;->b:I

    .line 320
    .line 321
    goto :goto_e

    .line 322
    :goto_f
    const/4 v1, -0x2

    .line 323
    iget v5, v5, LC4/b;->c:I

    .line 324
    .line 325
    if-ne v5, v1, :cond_16

    .line 326
    .line 327
    const/4 v5, 0x1

    .line 328
    :cond_16
    new-instance v1, LB3/i;

    .line 329
    .line 330
    invoke-direct {v1, v15, v12, v5}, LB3/i;-><init>(III)V

    .line 331
    .line 332
    .line 333
    invoke-static {v14, v1, v9, v3}, LB3/h;->f(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;II)V

    .line 334
    .line 335
    .line 336
    goto :goto_10

    .line 337
    :cond_17
    move/from16 v18, v1

    .line 338
    .line 339
    :goto_10
    iget v1, v13, LC4/g;->m:I

    .line 340
    .line 341
    const/4 v15, 0x2

    .line 342
    if-eq v1, v15, :cond_19

    .line 343
    .line 344
    if-eq v1, v8, :cond_18

    .line 345
    .line 346
    const/4 v5, 0x4

    .line 347
    if-eq v1, v5, :cond_18

    .line 348
    .line 349
    :goto_11
    move/from16 v15, v18

    .line 350
    .line 351
    goto/16 :goto_18

    .line 352
    .line 353
    :cond_18
    new-instance v1, LC4/a;

    .line 354
    .line 355
    invoke-direct {v1}, LC4/a;-><init>()V

    .line 356
    .line 357
    .line 358
    const/16 v15, 0x21

    .line 359
    .line 360
    invoke-interface {v14, v1, v9, v3, v15}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 361
    .line 362
    .line 363
    goto :goto_11

    .line 364
    :cond_19
    iget-object v1, v0, LC4/c;->j:LC4/c;

    .line 365
    .line 366
    :goto_12
    if-eqz v1, :cond_1b

    .line 367
    .line 368
    iget-object v12, v1, LC4/c;->f:LC4/g;

    .line 369
    .line 370
    iget-object v15, v1, LC4/c;->g:[Ljava/lang/String;

    .line 371
    .line 372
    invoke-static {v12, v15, v4}, LC4/f;->k(LC4/g;[Ljava/lang/String;Ljava/util/Map;)LC4/g;

    .line 373
    .line 374
    .line 375
    move-result-object v12

    .line 376
    if-eqz v12, :cond_1a

    .line 377
    .line 378
    iget v12, v12, LC4/g;->m:I

    .line 379
    .line 380
    const/4 v15, 0x1

    .line 381
    if-ne v12, v15, :cond_1a

    .line 382
    .line 383
    goto :goto_13

    .line 384
    :cond_1a
    iget-object v1, v1, LC4/c;->j:LC4/c;

    .line 385
    .line 386
    goto :goto_12

    .line 387
    :cond_1b
    const/4 v1, 0x0

    .line 388
    :goto_13
    if-nez v1, :cond_1c

    .line 389
    .line 390
    goto :goto_11

    .line 391
    :cond_1c
    new-instance v12, Ljava/util/ArrayDeque;

    .line 392
    .line 393
    invoke-direct {v12}, Ljava/util/ArrayDeque;-><init>()V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v12, v1}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    :goto_14
    invoke-virtual {v12}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 400
    .line 401
    .line 402
    move-result v15

    .line 403
    if-nez v15, :cond_1f

    .line 404
    .line 405
    invoke-virtual {v12}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object v15

    .line 409
    check-cast v15, LC4/c;

    .line 410
    .line 411
    iget-object v5, v15, LC4/c;->f:LC4/g;

    .line 412
    .line 413
    iget-object v8, v15, LC4/c;->g:[Ljava/lang/String;

    .line 414
    .line 415
    invoke-static {v5, v8, v4}, LC4/f;->k(LC4/g;[Ljava/lang/String;Ljava/util/Map;)LC4/g;

    .line 416
    .line 417
    .line 418
    move-result-object v5

    .line 419
    if-eqz v5, :cond_1d

    .line 420
    .line 421
    iget v5, v5, LC4/g;->m:I

    .line 422
    .line 423
    const/4 v8, 0x3

    .line 424
    if-ne v5, v8, :cond_1d

    .line 425
    .line 426
    move-object v5, v15

    .line 427
    goto :goto_16

    .line 428
    :cond_1d
    invoke-virtual {v15}, LC4/c;->c()I

    .line 429
    .line 430
    .line 431
    move-result v5

    .line 432
    const/16 v17, 0x1

    .line 433
    .line 434
    add-int/lit8 v5, v5, -0x1

    .line 435
    .line 436
    :goto_15
    if-ltz v5, :cond_1e

    .line 437
    .line 438
    invoke-virtual {v15, v5}, LC4/c;->b(I)LC4/c;

    .line 439
    .line 440
    .line 441
    move-result-object v8

    .line 442
    invoke-virtual {v12, v8}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    .line 443
    .line 444
    .line 445
    add-int/lit8 v5, v5, -0x1

    .line 446
    .line 447
    goto :goto_15

    .line 448
    :cond_1e
    const/4 v8, 0x3

    .line 449
    goto :goto_14

    .line 450
    :cond_1f
    const/4 v5, 0x0

    .line 451
    :goto_16
    if-nez v5, :cond_20

    .line 452
    .line 453
    goto :goto_11

    .line 454
    :cond_20
    invoke-virtual {v5}, LC4/c;->c()I

    .line 455
    .line 456
    .line 457
    move-result v8

    .line 458
    const/4 v15, 0x1

    .line 459
    if-ne v8, v15, :cond_23

    .line 460
    .line 461
    const/4 v8, 0x0

    .line 462
    invoke-virtual {v5, v8}, LC4/c;->b(I)LC4/c;

    .line 463
    .line 464
    .line 465
    move-result-object v12

    .line 466
    iget-object v12, v12, LC4/c;->b:Ljava/lang/String;

    .line 467
    .line 468
    if-eqz v12, :cond_23

    .line 469
    .line 470
    invoke-virtual {v5, v8}, LC4/c;->b(I)LC4/c;

    .line 471
    .line 472
    .line 473
    move-result-object v12

    .line 474
    iget-object v12, v12, LC4/c;->b:Ljava/lang/String;

    .line 475
    .line 476
    sget v15, LC3/d0;->a:I

    .line 477
    .line 478
    iget-object v15, v5, LC4/c;->f:LC4/g;

    .line 479
    .line 480
    iget-object v5, v5, LC4/c;->g:[Ljava/lang/String;

    .line 481
    .line 482
    invoke-static {v15, v5, v4}, LC4/f;->k(LC4/g;[Ljava/lang/String;Ljava/util/Map;)LC4/g;

    .line 483
    .line 484
    .line 485
    move-result-object v5

    .line 486
    if-eqz v5, :cond_21

    .line 487
    .line 488
    iget v5, v5, LC4/g;->n:I

    .line 489
    .line 490
    move/from16 v15, v18

    .line 491
    .line 492
    goto :goto_17

    .line 493
    :cond_21
    move/from16 v5, v18

    .line 494
    .line 495
    move v15, v5

    .line 496
    :goto_17
    if-ne v5, v15, :cond_22

    .line 497
    .line 498
    iget-object v8, v1, LC4/c;->f:LC4/g;

    .line 499
    .line 500
    iget-object v1, v1, LC4/c;->g:[Ljava/lang/String;

    .line 501
    .line 502
    invoke-static {v8, v1, v4}, LC4/f;->k(LC4/g;[Ljava/lang/String;Ljava/util/Map;)LC4/g;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    if-eqz v1, :cond_22

    .line 507
    .line 508
    iget v5, v1, LC4/g;->n:I

    .line 509
    .line 510
    :cond_22
    new-instance v1, LB3/g;

    .line 511
    .line 512
    invoke-direct {v1, v12, v5}, LB3/g;-><init>(Ljava/lang/String;I)V

    .line 513
    .line 514
    .line 515
    const/16 v5, 0x21

    .line 516
    .line 517
    invoke-interface {v14, v1, v9, v3, v5}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 518
    .line 519
    .line 520
    goto :goto_18

    .line 521
    :cond_23
    move/from16 v15, v18

    .line 522
    .line 523
    const-string v1, "Skipping rubyText node without exactly one text child."

    .line 524
    .line 525
    invoke-static {v1}, LC3/x;->f(Ljava/lang/String;)V

    .line 526
    .line 527
    .line 528
    :goto_18
    iget v1, v13, LC4/g;->q:I

    .line 529
    .line 530
    const/4 v8, 0x1

    .line 531
    if-ne v1, v8, :cond_24

    .line 532
    .line 533
    new-instance v1, LB3/e;

    .line 534
    .line 535
    invoke-direct {v1}, LB3/e;-><init>()V

    .line 536
    .line 537
    .line 538
    invoke-static {v14, v1, v9, v3}, LB3/h;->f(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;II)V

    .line 539
    .line 540
    .line 541
    :cond_24
    iget v1, v13, LC4/g;->j:I

    .line 542
    .line 543
    const/high16 v5, 0x42c80000    # 100.0f

    .line 544
    .line 545
    if-eq v1, v8, :cond_2b

    .line 546
    .line 547
    const/4 v8, 0x2

    .line 548
    if-eq v1, v8, :cond_2a

    .line 549
    .line 550
    const/4 v8, 0x3

    .line 551
    if-eq v1, v8, :cond_25

    .line 552
    .line 553
    move-object/from16 v19, v2

    .line 554
    .line 555
    move/from16 v16, v5

    .line 556
    .line 557
    goto/16 :goto_1c

    .line 558
    .line 559
    :cond_25
    iget v1, v13, LC4/g;->k:F

    .line 560
    .line 561
    div-float/2addr v1, v5

    .line 562
    const-class v8, Landroid/text/style/RelativeSizeSpan;

    .line 563
    .line 564
    invoke-interface {v14, v9, v3, v8}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v8

    .line 568
    check-cast v8, [Landroid/text/style/RelativeSizeSpan;

    .line 569
    .line 570
    array-length v12, v8

    .line 571
    move/from16 v16, v5

    .line 572
    .line 573
    const/4 v5, 0x0

    .line 574
    :goto_19
    if-ge v5, v12, :cond_29

    .line 575
    .line 576
    aget-object v15, v8, v5

    .line 577
    .line 578
    move-object/from16 v19, v2

    .line 579
    .line 580
    invoke-interface {v14, v15}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 581
    .line 582
    .line 583
    move-result v2

    .line 584
    if-gt v2, v9, :cond_26

    .line 585
    .line 586
    invoke-interface {v14, v15}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 587
    .line 588
    .line 589
    move-result v2

    .line 590
    if-lt v2, v3, :cond_26

    .line 591
    .line 592
    invoke-virtual {v15}, Landroid/text/style/RelativeSizeSpan;->getSizeChange()F

    .line 593
    .line 594
    .line 595
    move-result v2

    .line 596
    mul-float/2addr v2, v1

    .line 597
    move v1, v2

    .line 598
    :cond_26
    invoke-interface {v14, v15}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    if-ne v2, v9, :cond_28

    .line 603
    .line 604
    invoke-interface {v14, v15}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 605
    .line 606
    .line 607
    move-result v2

    .line 608
    if-ne v2, v3, :cond_28

    .line 609
    .line 610
    invoke-interface {v14, v15}, Landroid/text/Spanned;->getSpanFlags(Ljava/lang/Object;)I

    .line 611
    .line 612
    .line 613
    move-result v2

    .line 614
    const/16 v4, 0x21

    .line 615
    .line 616
    if-ne v2, v4, :cond_27

    .line 617
    .line 618
    invoke-interface {v14, v15}, Landroid/text/Spannable;->removeSpan(Ljava/lang/Object;)V

    .line 619
    .line 620
    .line 621
    :cond_27
    :goto_1a
    const/16 v17, 0x1

    .line 622
    .line 623
    goto :goto_1b

    .line 624
    :cond_28
    const/16 v4, 0x21

    .line 625
    .line 626
    goto :goto_1a

    .line 627
    :goto_1b
    add-int/lit8 v5, v5, 0x1

    .line 628
    .line 629
    move-object/from16 v4, p3

    .line 630
    .line 631
    move-object/from16 v2, v19

    .line 632
    .line 633
    const/4 v15, -0x1

    .line 634
    goto :goto_19

    .line 635
    :cond_29
    move-object/from16 v19, v2

    .line 636
    .line 637
    const/16 v4, 0x21

    .line 638
    .line 639
    new-instance v2, Landroid/text/style/RelativeSizeSpan;

    .line 640
    .line 641
    invoke-direct {v2, v1}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 642
    .line 643
    .line 644
    invoke-interface {v14, v2, v9, v3, v4}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 645
    .line 646
    .line 647
    goto :goto_1c

    .line 648
    :cond_2a
    move-object/from16 v19, v2

    .line 649
    .line 650
    move/from16 v16, v5

    .line 651
    .line 652
    new-instance v1, Landroid/text/style/RelativeSizeSpan;

    .line 653
    .line 654
    iget v2, v13, LC4/g;->k:F

    .line 655
    .line 656
    invoke-direct {v1, v2}, Landroid/text/style/RelativeSizeSpan;-><init>(F)V

    .line 657
    .line 658
    .line 659
    invoke-static {v14, v1, v9, v3}, LB3/h;->f(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;II)V

    .line 660
    .line 661
    .line 662
    goto :goto_1c

    .line 663
    :cond_2b
    move-object/from16 v19, v2

    .line 664
    .line 665
    move/from16 v16, v5

    .line 666
    .line 667
    new-instance v1, Landroid/text/style/AbsoluteSizeSpan;

    .line 668
    .line 669
    iget v2, v13, LC4/g;->k:F

    .line 670
    .line 671
    float-to-int v2, v2

    .line 672
    const/4 v15, 0x1

    .line 673
    invoke-direct {v1, v2, v15}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    .line 674
    .line 675
    .line 676
    invoke-static {v14, v1, v9, v3}, LB3/h;->f(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;II)V

    .line 677
    .line 678
    .line 679
    :goto_1c
    const-string v1, "p"

    .line 680
    .line 681
    iget-object v2, v0, LC4/c;->a:Ljava/lang/String;

    .line 682
    .line 683
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 684
    .line 685
    .line 686
    move-result v1

    .line 687
    if-eqz v1, :cond_30

    .line 688
    .line 689
    iget v1, v13, LC4/g;->s:F

    .line 690
    .line 691
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 692
    .line 693
    .line 694
    cmpl-float v2, v1, v2

    .line 695
    .line 696
    if-eqz v2, :cond_2c

    .line 697
    .line 698
    const/high16 v2, -0x3d4c0000    # -90.0f

    .line 699
    .line 700
    mul-float/2addr v1, v2

    .line 701
    div-float v1, v1, v16

    .line 702
    .line 703
    iput v1, v7, LB3/a$a;->q:F

    .line 704
    .line 705
    :cond_2c
    iget-object v1, v13, LC4/g;->o:Landroid/text/Layout$Alignment;

    .line 706
    .line 707
    if-eqz v1, :cond_2d

    .line 708
    .line 709
    iput-object v1, v7, LB3/a$a;->c:Landroid/text/Layout$Alignment;

    .line 710
    .line 711
    :cond_2d
    iget-object v1, v13, LC4/g;->p:Landroid/text/Layout$Alignment;

    .line 712
    .line 713
    if-eqz v1, :cond_30

    .line 714
    .line 715
    iput-object v1, v7, LB3/a$a;->d:Landroid/text/Layout$Alignment;

    .line 716
    .line 717
    goto :goto_1d

    .line 718
    :cond_2e
    move-object/from16 v11, p4

    .line 719
    .line 720
    move-object/from16 v10, p6

    .line 721
    .line 722
    :cond_2f
    move-object/from16 v19, v2

    .line 723
    .line 724
    :cond_30
    :goto_1d
    move-object/from16 v4, p3

    .line 725
    .line 726
    move-object/from16 v2, v19

    .line 727
    .line 728
    const/4 v1, -0x1

    .line 729
    const/4 v8, 0x1

    .line 730
    goto/16 :goto_1

    .line 731
    .line 732
    :cond_31
    const/4 v8, 0x0

    .line 733
    :goto_1e
    move-object/from16 v11, p4

    .line 734
    .line 735
    move-object/from16 v10, p6

    .line 736
    .line 737
    invoke-virtual {v0}, LC4/c;->c()I

    .line 738
    .line 739
    .line 740
    move-result v1

    .line 741
    if-ge v8, v1, :cond_32

    .line 742
    .line 743
    invoke-virtual {v0, v8}, LC4/c;->b(I)LC4/c;

    .line 744
    .line 745
    .line 746
    move-result-object v1

    .line 747
    move-wide/from16 v2, p1

    .line 748
    .line 749
    move-object/from16 v4, p3

    .line 750
    .line 751
    move-object v7, v10

    .line 752
    move-object v5, v11

    .line 753
    invoke-virtual/range {v1 .. v7}, LC4/c;->h(JLjava/util/Map;Ljava/util/HashMap;Ljava/lang/String;Ljava/util/TreeMap;)V

    .line 754
    .line 755
    .line 756
    const/16 v17, 0x1

    .line 757
    .line 758
    add-int/lit8 v8, v8, 0x1

    .line 759
    .line 760
    goto :goto_1e

    .line 761
    :cond_32
    :goto_1f
    return-void
.end method

.method public final i(JZLjava/lang/String;Ljava/util/TreeMap;)V
    .locals 11

    .line 1
    move-object/from16 v5, p5

    .line 2
    .line 3
    iget-object v0, p0, LC4/c;->k:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v6, p0, LC4/c;->l:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v6}, Ljava/util/HashMap;->clear()V

    .line 11
    .line 12
    .line 13
    const-string v1, "metadata"

    .line 14
    .line 15
    iget-object v2, p0, LC4/c;->a:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    goto/16 :goto_8

    .line 24
    .line 25
    :cond_0
    const-string v1, ""

    .line 26
    .line 27
    iget-object v3, p0, LC4/c;->h:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    move-object v4, p4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v4, v3

    .line 38
    :goto_0
    iget-boolean v1, p0, LC4/c;->c:Z

    .line 39
    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    if-eqz p3, :cond_2

    .line 43
    .line 44
    invoke-static {v4, v5}, LC4/c;->e(Ljava/lang/String;Ljava/util/TreeMap;)Landroid/text/SpannableStringBuilder;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object p0, p0, LC4/c;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    const-string v1, "br"

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    const/16 v7, 0xa

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    if-eqz p3, :cond_3

    .line 68
    .line 69
    invoke-static {v4, v5}, LC4/c;->e(Ljava/lang/String;Ljava/util/TreeMap;)Landroid/text/SpannableStringBuilder;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0, v7}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    invoke-virtual/range {p0 .. p2}, LC4/c;->f(J)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_a

    .line 82
    .line 83
    invoke-virtual {v5}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-eqz v3, :cond_4

    .line 96
    .line 97
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    check-cast v3, Ljava/util/Map$Entry;

    .line 102
    .line 103
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    check-cast v8, Ljava/lang/String;

    .line 108
    .line 109
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    check-cast v3, LB3/a$a;

    .line 114
    .line 115
    iget-object v3, v3, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 116
    .line 117
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    .line 119
    .line 120
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {v0, v8, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    const-string v0, "p"

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    const/4 v9, 0x0

    .line 139
    move v10, v9

    .line 140
    :goto_2
    invoke-virtual {p0}, LC4/c;->c()I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    const/4 v1, 0x1

    .line 145
    if-ge v10, v0, :cond_7

    .line 146
    .line 147
    invoke-virtual {p0, v10}, LC4/c;->b(I)LC4/c;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    if-nez p3, :cond_6

    .line 152
    .line 153
    if-eqz v8, :cond_5

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_5
    move v3, v9

    .line 157
    :goto_3
    move-wide v1, p1

    .line 158
    goto :goto_5

    .line 159
    :cond_6
    :goto_4
    move v3, v1

    .line 160
    goto :goto_3

    .line 161
    :goto_5
    invoke-virtual/range {v0 .. v5}, LC4/c;->i(JZLjava/lang/String;Ljava/util/TreeMap;)V

    .line 162
    .line 163
    .line 164
    add-int/lit8 v10, v10, 0x1

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_7
    if-eqz v8, :cond_9

    .line 168
    .line 169
    invoke-static {v4, v5}, LC4/c;->e(Ljava/lang/String;Ljava/util/TreeMap;)Landroid/text/SpannableStringBuilder;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    sub-int/2addr p1, v1

    .line 178
    :goto_6
    if-ltz p1, :cond_8

    .line 179
    .line 180
    invoke-virtual {p0, p1}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    .line 181
    .line 182
    .line 183
    move-result p2

    .line 184
    const/16 p3, 0x20

    .line 185
    .line 186
    if-ne p2, p3, :cond_8

    .line 187
    .line 188
    add-int/lit8 p1, p1, -0x1

    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_8
    if-ltz p1, :cond_9

    .line 192
    .line 193
    invoke-virtual {p0, p1}, Landroid/text/SpannableStringBuilder;->charAt(I)C

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    if-eq p1, v7, :cond_9

    .line 198
    .line 199
    invoke-virtual {p0, v7}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 200
    .line 201
    .line 202
    :cond_9
    invoke-virtual {v5}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    :goto_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-eqz p1, :cond_a

    .line 215
    .line 216
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Ljava/util/Map$Entry;

    .line 221
    .line 222
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    check-cast p2, Ljava/lang/String;

    .line 227
    .line 228
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    check-cast p1, LB3/a$a;

    .line 233
    .line 234
    iget-object p1, p1, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 235
    .line 236
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-virtual {v6, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    goto :goto_7

    .line 251
    :cond_a
    :goto_8
    return-void
.end method
