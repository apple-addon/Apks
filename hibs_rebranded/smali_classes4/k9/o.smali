.class public final Lk9/o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk9/o$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a([Ljavax/mail/Message;Lk9/o$a;)[Ll9/p;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/Vector;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/Vector;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    array-length v3, p0

    .line 9
    if-lt v2, v3, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/Vector;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    new-array p0, p0, [Ll9/p;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    aget-object v3, p0, v2

    .line 30
    .line 31
    check-cast v3, Lk9/g;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljavax/mail/Message;->isExpunged()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_2
    invoke-virtual {v3}, Lk9/g;->w()I

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    invoke-interface {p1, v3}, Lk9/o$a;->a(Lk9/g;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_3

    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_3
    new-instance v3, Ll9/p;

    .line 54
    .line 55
    invoke-direct {v3}, Ll9/p;-><init>()V

    .line 56
    .line 57
    .line 58
    iput v4, v3, Ll9/p;->a:I

    .line 59
    .line 60
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    array-length v5, p0

    .line 63
    if-lt v2, v5, :cond_4

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    aget-object v5, p0, v2

    .line 67
    .line 68
    check-cast v5, Lk9/g;

    .line 69
    .line 70
    invoke-virtual {v5}, Ljavax/mail/Message;->isExpunged()Z

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-eqz v6, :cond_5

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_5
    invoke-virtual {v5}, Lk9/g;->w()I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz p1, :cond_6

    .line 82
    .line 83
    invoke-interface {p1, v5}, Lk9/o$a;->a(Lk9/g;)Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-nez v5, :cond_6

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_6
    add-int/lit8 v5, v4, 0x1

    .line 91
    .line 92
    if-ne v6, v5, :cond_7

    .line 93
    .line 94
    move v4, v6

    .line 95
    goto :goto_1

    .line 96
    :cond_7
    add-int/lit8 v2, v2, -0x1

    .line 97
    .line 98
    :goto_2
    iput v4, v3, Ll9/p;->b:I

    .line 99
    .line 100
    invoke-virtual {v0, v3}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :goto_3
    add-int/2addr v2, v1

    .line 104
    goto :goto_0
.end method

.method public static b([Ljavax/mail/Message;)[Ll9/x;
    .locals 11

    .line 1
    new-instance v0, Ljava/util/Vector;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/Vector;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    array-length v3, p0

    .line 9
    if-lt v2, v3, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/Vector;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    new-array p0, p0, [Ll9/x;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/util/Vector;->copyInto([Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    aget-object v3, p0, v2

    .line 30
    .line 31
    check-cast v3, Lk9/g;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljavax/mail/Message;->isExpunged()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_2
    invoke-virtual {v3}, Lk9/g;->x()J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    new-instance v5, Ll9/x;

    .line 45
    .line 46
    invoke-direct {v5}, Ll9/x;-><init>()V

    .line 47
    .line 48
    .line 49
    iput-wide v3, v5, Ll9/x;->a:J

    .line 50
    .line 51
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    array-length v6, p0

    .line 54
    if-lt v2, v6, :cond_3

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_3
    aget-object v6, p0, v2

    .line 58
    .line 59
    check-cast v6, Lk9/g;

    .line 60
    .line 61
    invoke-virtual {v6}, Ljavax/mail/Message;->isExpunged()Z

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    if-eqz v7, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    invoke-virtual {v6}, Lk9/g;->x()J

    .line 69
    .line 70
    .line 71
    move-result-wide v6

    .line 72
    const-wide/16 v8, 0x1

    .line 73
    .line 74
    add-long/2addr v8, v3

    .line 75
    cmp-long v10, v6, v8

    .line 76
    .line 77
    if-nez v10, :cond_5

    .line 78
    .line 79
    move-wide v3, v6

    .line 80
    goto :goto_1

    .line 81
    :cond_5
    add-int/lit8 v2, v2, -0x1

    .line 82
    .line 83
    :goto_2
    iput-wide v3, v5, Ll9/x;->b:J

    .line 84
    .line 85
    invoke-virtual {v0, v5}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    :goto_3
    add-int/2addr v2, v1

    .line 89
    goto :goto_0
.end method
