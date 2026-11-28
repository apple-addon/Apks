.class public LXb/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:I = 0x10

.field public static final e:I = 0x1

.field public static final f:I = 0x2

.field public static final g:I = 0x4

.field public static final h:I = 0x8

.field public static final i:I = 0x10

.field public static final j:I = 0x20

.field public static final k:I = 0x40

.field public static final l:I = 0x80

.field public static final m:I = 0x100

.field public static final n:I = 0x10000

.field public static final o:I = 0x20000

.field public static final p:I = 0x40000

.field public static final q:I = 0x80000

.field public static final r:I = 0x100000

.field public static final s:I = 0x10000000

.field public static final t:I = 0x20000000

.field public static final u:I = 0x40000000

.field public static final v:I = -0x80000000

.field public static final w:I = 0x1

.field public static final x:I = 0x2

.field public static final y:I = 0x4

.field public static final z:I = 0x8


# instance fields
.field public a:Z

.field public b:I

.field public c:I

.field public d:LXb/w;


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


# virtual methods
.method public a(Ljava/lang/StringBuffer;Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-virtual {p1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result p2

    .line 8
    sub-int/2addr p3, p2

    .line 9
    const/4 p2, 0x0

    .line 10
    :goto_0
    if-ge p2, p3, :cond_0

    .line 11
    .line 12
    const/16 v0, 0x20

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 15
    .line 16
    .line 17
    add-int/lit8 p2, p2, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-void
.end method

.method public b([BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    aget-byte v1, p1, p2

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    iput-boolean v1, p0, LXb/a;->a:Z

    .line 11
    .line 12
    add-int/lit8 v1, p2, 0x2

    .line 13
    .line 14
    aget-byte v0, p1, v0

    .line 15
    .line 16
    and-int/lit16 v0, v0, 0xff

    .line 17
    .line 18
    iput v0, p0, LXb/a;->b:I

    .line 19
    .line 20
    invoke-static {p1, v1}, LXb/y;->g([BI)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/lit8 v1, p2, 0x4

    .line 25
    .line 26
    invoke-static {p1, v1}, LXb/y;->h([BI)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iput v1, p0, LXb/a;->c:I

    .line 31
    .line 32
    add-int/lit8 p2, p2, 0x8

    .line 33
    .line 34
    new-instance v1, LXb/w;

    .line 35
    .line 36
    invoke-direct {v1, p1, p2}, LXb/w;-><init>([BI)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, LXb/a;->d:LXb/w;

    .line 40
    .line 41
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LXb/a;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public d()Ljava/lang/String;
    .locals 2

    .line 1
    iget v0, p0, LXb/a;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0xb

    .line 4
    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x3

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    const-string v0, "Invalid"

    .line 20
    .line 21
    return-object v0

    .line 22
    :pswitch_0
    const-string v0, "Subfolders and files only"

    .line 23
    .line 24
    return-object v0

    .line 25
    :pswitch_1
    const-string v0, "Subfolders only"

    .line 26
    .line 27
    return-object v0

    .line 28
    :pswitch_2
    const-string v0, "Files only"

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_0
    const-string v0, "This folder, subfolders and files"

    .line 32
    .line 33
    return-object v0

    .line 34
    :cond_1
    const-string v0, "This folder and subfolders"

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    const-string v0, "This folder and files"

    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_3
    const-string v0, "This folder only"

    .line 41
    .line 42
    return-object v0

    .line 43
    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, LXb/a;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public f()LXb/w;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/a;->d:LXb/w;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LXb/a;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget v0, p0, LXb/a;->b:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LXb/a;->g()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const-string v1, "Allow "

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v1, "Deny  "

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, LXb/a;->d:LXb/w;

    .line 21
    .line 22
    invoke-virtual {v1}, LXb/w;->t()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/16 v2, 0x19

    .line 27
    .line 28
    invoke-virtual {p0, v0, v1, v2}, LXb/a;->a(Ljava/lang/StringBuffer;Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    const-string v1, " 0x"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 34
    .line 35
    .line 36
    iget v1, p0, LXb/a;->c:I

    .line 37
    .line 38
    const/16 v2, 0x8

    .line 39
    .line 40
    invoke-static {v1, v2}, LYb/e;->d(II)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x20

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, LXb/a;->h()Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    const-string v1, "Inherited "

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    const-string v1, "Direct    "

    .line 62
    .line 63
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, LXb/a;->d()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    const/16 v2, 0x22

    .line 71
    .line 72
    invoke-virtual {p0, v0, v1, v2}, LXb/a;->a(Ljava/lang/StringBuffer;Ljava/lang/String;I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    return-object v0
.end method
