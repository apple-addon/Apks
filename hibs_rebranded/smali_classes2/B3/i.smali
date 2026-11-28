.class public LB3/i;
.super Lx3/b;
.source "SourceFile"


# static fields
.field public static final lb:I

.field public static final mb:I

.field public static final nb:I

.field public static final ob:I

.field public static final pb:I

.field public static final qb:I

.field public static final rb:I

.field public static final sb:I

.field public static final tb:[I


# instance fields
.field public bb:Ljava/io/Reader;

.field public cb:[C

.field public db:Z

.field public eb:Lcom/fasterxml/jackson/core/s;

.field public final fb:LD3/b;

.field public final gb:I

.field public hb:Z

.field public ib:J

.field public jb:I

.field public kb:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->m:Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sput v0, LB3/i;->lb:I

    .line 8
    .line 9
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->j:Lcom/fasterxml/jackson/core/l$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sput v0, LB3/i;->mb:I

    .line 16
    .line 17
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->k:Lcom/fasterxml/jackson/core/l$a;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    sput v0, LB3/i;->nb:I

    .line 24
    .line 25
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->l:Lcom/fasterxml/jackson/core/l$a;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    sput v0, LB3/i;->ob:I

    .line 32
    .line 33
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->g:Lcom/fasterxml/jackson/core/l$a;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    sput v0, LB3/i;->pb:I

    .line 40
    .line 41
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->f:Lcom/fasterxml/jackson/core/l$a;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    sput v0, LB3/i;->qb:I

    .line 48
    .line 49
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->d:Lcom/fasterxml/jackson/core/l$a;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    sput v0, LB3/i;->rb:I

    .line 56
    .line 57
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->e:Lcom/fasterxml/jackson/core/l$a;

    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/l$a;->d()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    sput v0, LB3/i;->sb:I

    .line 64
    .line 65
    invoke-static {}, LA3/a;->i()[I

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, LB3/i;->tb:[I

    .line 70
    .line 71
    return-void
.end method

.method public constructor <init>(LA3/d;ILjava/io/Reader;Lcom/fasterxml/jackson/core/s;LD3/b;)V
    .locals 0

    .line 10
    invoke-direct {p0, p1, p2}, Lx3/b;-><init>(LA3/d;I)V

    .line 11
    iput-object p3, p0, LB3/i;->bb:Ljava/io/Reader;

    .line 12
    invoke-virtual {p1}, LA3/d;->j()[C

    move-result-object p1

    iput-object p1, p0, LB3/i;->cb:[C

    const/4 p1, 0x0

    .line 13
    iput p1, p0, Lx3/b;->x2:I

    .line 14
    iput p1, p0, Lx3/b;->y2:I

    .line 15
    iput-object p4, p0, LB3/i;->eb:Lcom/fasterxml/jackson/core/s;

    .line 16
    iput-object p5, p0, LB3/i;->fb:LD3/b;

    .line 17
    invoke-virtual {p5}, LD3/b;->r()I

    move-result p1

    iput p1, p0, LB3/i;->gb:I

    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, LB3/i;->db:Z

    return-void
.end method

.method public constructor <init>(LA3/d;ILjava/io/Reader;Lcom/fasterxml/jackson/core/s;LD3/b;[CIIZ)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lx3/b;-><init>(LA3/d;I)V

    .line 2
    iput-object p3, p0, LB3/i;->bb:Ljava/io/Reader;

    .line 3
    iput-object p6, p0, LB3/i;->cb:[C

    .line 4
    iput p7, p0, Lx3/b;->x2:I

    .line 5
    iput p8, p0, Lx3/b;->y2:I

    .line 6
    iput-object p4, p0, LB3/i;->eb:Lcom/fasterxml/jackson/core/s;

    .line 7
    iput-object p5, p0, LB3/i;->fb:LD3/b;

    .line 8
    invoke-virtual {p5}, LD3/b;->r()I

    move-result p1

    iput p1, p0, LB3/i;->gb:I

    .line 9
    iput-boolean p9, p0, LB3/i;->db:Z

    return-void
.end method

.method private final K5()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, LB3/i;->cb:[C

    .line 10
    .line 11
    aget-char v2, v1, v0

    .line 12
    .line 13
    const/16 v3, 0x61

    .line 14
    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    add-int/lit8 v2, v0, 0x1

    .line 18
    .line 19
    aget-char v2, v1, v2

    .line 20
    .line 21
    const/16 v3, 0x6c

    .line 22
    .line 23
    if-ne v2, v3, :cond_1

    .line 24
    .line 25
    add-int/lit8 v2, v0, 0x2

    .line 26
    .line 27
    aget-char v2, v1, v2

    .line 28
    .line 29
    const/16 v3, 0x73

    .line 30
    .line 31
    if-ne v2, v3, :cond_1

    .line 32
    .line 33
    add-int/lit8 v2, v0, 0x3

    .line 34
    .line 35
    aget-char v2, v1, v2

    .line 36
    .line 37
    const/16 v3, 0x65

    .line 38
    .line 39
    if-ne v2, v3, :cond_1

    .line 40
    .line 41
    add-int/lit8 v0, v0, 0x4

    .line 42
    .line 43
    aget-char v1, v1, v0

    .line 44
    .line 45
    const/16 v2, 0x30

    .line 46
    .line 47
    if-lt v1, v2, :cond_0

    .line 48
    .line 49
    const/16 v2, 0x5d

    .line 50
    .line 51
    if-eq v1, v2, :cond_0

    .line 52
    .line 53
    const/16 v2, 0x7d

    .line 54
    .line 55
    if-ne v1, v2, :cond_1

    .line 56
    .line 57
    :cond_0
    iput v0, p0, Lx3/b;->x2:I

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    const-string v0, "false"

    .line 61
    .line 62
    const/4 v1, 0x1

    .line 63
    invoke-virtual {p0, v0, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method private final L5()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x3

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, LB3/i;->cb:[C

    .line 10
    .line 11
    aget-char v2, v1, v0

    .line 12
    .line 13
    const/16 v3, 0x75

    .line 14
    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    add-int/lit8 v2, v0, 0x1

    .line 18
    .line 19
    aget-char v2, v1, v2

    .line 20
    .line 21
    const/16 v3, 0x6c

    .line 22
    .line 23
    if-ne v2, v3, :cond_1

    .line 24
    .line 25
    add-int/lit8 v2, v0, 0x2

    .line 26
    .line 27
    aget-char v2, v1, v2

    .line 28
    .line 29
    if-ne v2, v3, :cond_1

    .line 30
    .line 31
    add-int/lit8 v0, v0, 0x3

    .line 32
    .line 33
    aget-char v1, v1, v0

    .line 34
    .line 35
    const/16 v2, 0x30

    .line 36
    .line 37
    if-lt v1, v2, :cond_0

    .line 38
    .line 39
    const/16 v2, 0x5d

    .line 40
    .line 41
    if-eq v1, v2, :cond_0

    .line 42
    .line 43
    const/16 v2, 0x7d

    .line 44
    .line 45
    if-ne v1, v2, :cond_1

    .line 46
    .line 47
    :cond_0
    iput v0, p0, Lx3/b;->x2:I

    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    const-string v0, "null"

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    invoke-virtual {p0, v0, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method private final O5()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x3

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    iget-object v1, p0, LB3/i;->cb:[C

    .line 10
    .line 11
    aget-char v2, v1, v0

    .line 12
    .line 13
    const/16 v3, 0x72

    .line 14
    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    add-int/lit8 v2, v0, 0x1

    .line 18
    .line 19
    aget-char v2, v1, v2

    .line 20
    .line 21
    const/16 v3, 0x75

    .line 22
    .line 23
    if-ne v2, v3, :cond_1

    .line 24
    .line 25
    add-int/lit8 v2, v0, 0x2

    .line 26
    .line 27
    aget-char v2, v1, v2

    .line 28
    .line 29
    const/16 v3, 0x65

    .line 30
    .line 31
    if-ne v2, v3, :cond_1

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x3

    .line 34
    .line 35
    aget-char v1, v1, v0

    .line 36
    .line 37
    const/16 v2, 0x30

    .line 38
    .line 39
    if-lt v1, v2, :cond_0

    .line 40
    .line 41
    const/16 v2, 0x5d

    .line 42
    .line 43
    if-eq v1, v2, :cond_0

    .line 44
    .line 45
    const/16 v2, 0x7d

    .line 46
    .line 47
    if-ne v1, v2, :cond_1

    .line 48
    .line 49
    :cond_0
    iput v0, p0, Lx3/b;->x2:I

    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    const-string v0, "true"

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    invoke-virtual {p0, v0, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 56
    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final A5(Lcom/fasterxml/jackson/core/p;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x5

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x6

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x7

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/p;->c()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 28
    .line 29
    invoke-virtual {p1}, LF3/n;->l()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_2
    iget-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 35
    .line 36
    invoke-virtual {p1}, LB3/d;->b()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public final B3()Ljava/lang/Boolean;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lx3/b;->h5:Z

    .line 10
    .line 11
    iget-object v0, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    iput-object v2, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    sget-object v1, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 25
    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    if-ne v0, v1, :cond_2

    .line 34
    .line 35
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 36
    .line 37
    iget v1, p0, Lx3/b;->q3:I

    .line 38
    .line 39
    iget v3, p0, Lx3/b;->V3:I

    .line 40
    .line 41
    invoke-virtual {v0, v1, v3}, LB3/d;->t(II)LB3/d;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 49
    .line 50
    if-ne v0, v1, :cond_3

    .line 51
    .line 52
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 53
    .line 54
    iget v1, p0, Lx3/b;->q3:I

    .line 55
    .line 56
    iget v3, p0, Lx3/b;->V3:I

    .line 57
    .line 58
    invoke-virtual {v0, v1, v3}, LB3/d;->u(II)LB3/d;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 63
    .line 64
    :cond_3
    :goto_0
    return-object v2

    .line 65
    :cond_4
    invoke-virtual {p0}, LB3/i;->H3()Lcom/fasterxml/jackson/core/p;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_6

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    const/16 v1, 0x9

    .line 76
    .line 77
    if-ne v0, v1, :cond_5

    .line 78
    .line 79
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_5
    const/16 v1, 0xa

    .line 83
    .line 84
    if-ne v0, v1, :cond_6

    .line 85
    .line 86
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 87
    .line 88
    return-object v0

    .line 89
    :cond_6
    return-object v2
.end method

.method public B5()Lcom/fasterxml/jackson/core/p;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LF3/n;->n()[C

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {v1}, LF3/n;->w()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    :goto_0
    iget v2, p0, Lx3/b;->x2:I

    .line 14
    .line 15
    iget v3, p0, Lx3/b;->y2:I

    .line 16
    .line 17
    if-lt v2, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    const-string v2, ": was expecting closing quote for a string value"

    .line 26
    .line 27
    sget-object v3, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 28
    .line 29
    invoke-virtual {p0, v2, v3}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v2, p0, LB3/i;->cb:[C

    .line 33
    .line 34
    iget v3, p0, Lx3/b;->x2:I

    .line 35
    .line 36
    add-int/lit8 v4, v3, 0x1

    .line 37
    .line 38
    iput v4, p0, Lx3/b;->x2:I

    .line 39
    .line 40
    aget-char v2, v2, v3

    .line 41
    .line 42
    const/16 v3, 0x5c

    .line 43
    .line 44
    if-gt v2, v3, :cond_3

    .line 45
    .line 46
    if-ne v2, v3, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, LB3/i;->N4()C

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    const/16 v3, 0x27

    .line 54
    .line 55
    if-gt v2, v3, :cond_3

    .line 56
    .line 57
    if-ne v2, v3, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, LF3/n;->J(I)V

    .line 62
    .line 63
    .line 64
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_2
    const/16 v3, 0x20

    .line 68
    .line 69
    if-ge v2, v3, :cond_3

    .line 70
    .line 71
    const-string v3, "string value"

    .line 72
    .line 73
    invoke-virtual {p0, v2, v3}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_1
    array-length v3, v0

    .line 77
    if-lt v1, v3, :cond_4

    .line 78
    .line 79
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 80
    .line 81
    invoke-virtual {v0}, LF3/n;->s()[C

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const/4 v1, 0x0

    .line 86
    :cond_4
    add-int/lit8 v3, v1, 0x1

    .line 87
    .line 88
    aput-char v2, v0, v1

    .line 89
    .line 90
    move v1, v3

    .line 91
    goto :goto_0
.end method

.method public C3()Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lx3/b;->ba:I

    .line 3
    .line 4
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 5
    .line 6
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LB3/i;->P5()Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    .line 14
    return-object v2

    .line 15
    :cond_0
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, LB3/i;->k6()V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-virtual {p0}, LB3/i;->l6()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-gez v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lx3/b;->close()V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    return-object v2

    .line 34
    :cond_2
    iput-object v2, p0, Lx3/b;->R8:[B

    .line 35
    .line 36
    const/16 v3, 0x5d

    .line 37
    .line 38
    if-eq v0, v3, :cond_f

    .line 39
    .line 40
    const/16 v4, 0x7d

    .line 41
    .line 42
    if-ne v0, v4, :cond_3

    .line 43
    .line 44
    goto/16 :goto_2

    .line 45
    .line 46
    :cond_3
    iget-object v5, p0, Lx3/b;->b4:LB3/d;

    .line 47
    .line 48
    invoke-virtual {v5}, LB3/d;->x()Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_5

    .line 53
    .line 54
    invoke-virtual {p0, v0}, LB3/i;->h6(I)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget v5, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 59
    .line 60
    sget v6, LB3/i;->lb:I

    .line 61
    .line 62
    and-int/2addr v5, v6

    .line 63
    if-eqz v5, :cond_5

    .line 64
    .line 65
    if-eq v0, v3, :cond_4

    .line 66
    .line 67
    if-ne v0, v4, :cond_5

    .line 68
    .line 69
    :cond_4
    invoke-virtual {p0, v0}, LB3/i;->x5(I)V

    .line 70
    .line 71
    .line 72
    return-object v2

    .line 73
    :cond_5
    iget-object v3, p0, Lx3/b;->b4:LB3/d;

    .line 74
    .line 75
    invoke-virtual {v3}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-nez v3, :cond_6

    .line 80
    .line 81
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v0}, LB3/i;->Q5(I)Lcom/fasterxml/jackson/core/p;

    .line 85
    .line 86
    .line 87
    return-object v2

    .line 88
    :cond_6
    invoke-virtual {p0}, LB3/i;->p6()V

    .line 89
    .line 90
    .line 91
    const/16 v2, 0x22

    .line 92
    .line 93
    if-ne v0, v2, :cond_7

    .line 94
    .line 95
    invoke-virtual {p0}, LB3/i;->T5()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    goto :goto_0

    .line 100
    :cond_7
    invoke-virtual {p0, v0}, LB3/i;->D5(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    :goto_0
    iget-object v3, p0, Lx3/b;->b4:LB3/d;

    .line 105
    .line 106
    invoke-virtual {v3, v0}, LB3/d;->B(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    iput-object v1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 110
    .line 111
    invoke-virtual {p0}, LB3/i;->e6()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 116
    .line 117
    .line 118
    if-ne v1, v2, :cond_8

    .line 119
    .line 120
    const/4 v1, 0x1

    .line 121
    iput-boolean v1, p0, LB3/i;->hb:Z

    .line 122
    .line 123
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 124
    .line 125
    iput-object v1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 126
    .line 127
    return-object v0

    .line 128
    :cond_8
    const/16 v2, 0x2d

    .line 129
    .line 130
    if-eq v1, v2, :cond_e

    .line 131
    .line 132
    const/16 v2, 0x5b

    .line 133
    .line 134
    if-eq v1, v2, :cond_d

    .line 135
    .line 136
    const/16 v2, 0x66

    .line 137
    .line 138
    if-eq v1, v2, :cond_c

    .line 139
    .line 140
    const/16 v2, 0x6e

    .line 141
    .line 142
    if-eq v1, v2, :cond_b

    .line 143
    .line 144
    const/16 v2, 0x74

    .line 145
    .line 146
    if-eq v1, v2, :cond_a

    .line 147
    .line 148
    const/16 v2, 0x7b

    .line 149
    .line 150
    if-eq v1, v2, :cond_9

    .line 151
    .line 152
    packed-switch v1, :pswitch_data_0

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0, v1}, LB3/i;->F5(I)Lcom/fasterxml/jackson/core/p;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    goto :goto_1

    .line 160
    :pswitch_0
    invoke-virtual {p0, v1}, LB3/i;->X5(I)Lcom/fasterxml/jackson/core/p;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    goto :goto_1

    .line 165
    :cond_9
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_a
    invoke-direct {p0}, LB3/i;->O5()V

    .line 169
    .line 170
    .line 171
    sget-object v1, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 172
    .line 173
    goto :goto_1

    .line 174
    :cond_b
    invoke-direct {p0}, LB3/i;->L5()V

    .line 175
    .line 176
    .line 177
    sget-object v1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 178
    .line 179
    goto :goto_1

    .line 180
    :cond_c
    invoke-direct {p0}, LB3/i;->K5()V

    .line 181
    .line 182
    .line 183
    sget-object v1, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_d
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_e
    invoke-virtual {p0}, LB3/i;->V5()Lcom/fasterxml/jackson/core/p;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    :goto_1
    iput-object v1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 194
    .line 195
    return-object v0

    .line 196
    :cond_f
    :goto_2
    invoke-virtual {p0, v0}, LB3/i;->x5(I)V

    .line 197
    .line 198
    .line 199
    return-object v2

    .line 200
    nop

    .line 201
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public C5(IZ)Lcom/fasterxml/jackson/core/p;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x49

    .line 2
    .line 3
    if-ne p1, v0, :cond_8

    .line 4
    .line 5
    iget p1, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    iget v0, p0, Lx3/b;->y2:I

    .line 8
    .line 9
    if-lt p1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    sget-object p1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lx3/c;->v4(Lcom/fasterxml/jackson/core/p;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, LB3/i;->cb:[C

    .line 23
    .line 24
    iget v0, p0, Lx3/b;->x2:I

    .line 25
    .line 26
    add-int/lit8 v1, v0, 0x1

    .line 27
    .line 28
    iput v1, p0, Lx3/b;->x2:I

    .line 29
    .line 30
    aget-char p1, p1, v0

    .line 31
    .line 32
    const/16 v0, 0x4e

    .line 33
    .line 34
    const-string v1, "\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"

    .line 35
    .line 36
    const-string v2, "Non-standard token \'"

    .line 37
    .line 38
    const-wide/high16 v3, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 39
    .line 40
    const-wide/high16 v5, -0x10000000000000L    # Double.NEGATIVE_INFINITY

    .line 41
    .line 42
    const/4 v7, 0x3

    .line 43
    if-ne p1, v0, :cond_4

    .line 44
    .line 45
    if-eqz p2, :cond_1

    .line 46
    .line 47
    const-string v0, "-INF"

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const-string v0, "+INF"

    .line 51
    .line 52
    :goto_0
    invoke-virtual {p0, v0, v7}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    iget v7, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 56
    .line 57
    sget v8, LB3/i;->nb:I

    .line 58
    .line 59
    and-int/2addr v7, v8

    .line 60
    if-eqz v7, :cond_3

    .line 61
    .line 62
    if-eqz p2, :cond_2

    .line 63
    .line 64
    move-wide v3, v5

    .line 65
    :cond_2
    invoke-virtual {p0, v0, v3, v4}, Lx3/b;->t5(Ljava/lang/String;D)Lcom/fasterxml/jackson/core/p;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :cond_3
    new-instance p2, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p0, p2}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_4
    const/16 v0, 0x6e

    .line 93
    .line 94
    if-ne p1, v0, :cond_8

    .line 95
    .line 96
    if-eqz p2, :cond_5

    .line 97
    .line 98
    const-string v0, "-Infinity"

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_5
    const-string v0, "+Infinity"

    .line 102
    .line 103
    :goto_1
    invoke-virtual {p0, v0, v7}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 104
    .line 105
    .line 106
    iget v7, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 107
    .line 108
    sget v8, LB3/i;->nb:I

    .line 109
    .line 110
    and-int/2addr v7, v8

    .line 111
    if-eqz v7, :cond_7

    .line 112
    .line 113
    if-eqz p2, :cond_6

    .line 114
    .line 115
    move-wide v3, v5

    .line 116
    :cond_6
    invoke-virtual {p0, v0, v3, v4}, Lx3/b;->t5(Ljava/lang/String;D)Lcom/fasterxml/jackson/core/p;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    return-object p1

    .line 121
    :cond_7
    new-instance p2, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p2

    .line 139
    invoke-virtual {p0, p2}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :cond_8
    :goto_2
    const-string p2, "expected digit (0-9) to follow minus sign, for valid numeric value"

    .line 143
    .line 144
    invoke-virtual {p0, p1, p2}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const/4 p1, 0x0

    .line 148
    return-object p1
.end method

.method public D3(Lcom/fasterxml/jackson/core/u;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lx3/b;->ba:I

    .line 3
    .line 4
    iget-object v1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 5
    .line 6
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, LB3/i;->P5()Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    iget-boolean v1, p0, LB3/i;->hb:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, LB3/i;->k6()V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-virtual {p0}, LB3/i;->l6()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    if-gez v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lx3/b;->close()V

    .line 29
    .line 30
    .line 31
    iput-object v2, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    return v0

    .line 34
    :cond_2
    iput-object v2, p0, Lx3/b;->R8:[B

    .line 35
    .line 36
    const/16 v2, 0x5d

    .line 37
    .line 38
    if-eq v1, v2, :cond_a

    .line 39
    .line 40
    const/16 v3, 0x7d

    .line 41
    .line 42
    if-ne v1, v3, :cond_3

    .line 43
    .line 44
    goto/16 :goto_2

    .line 45
    .line 46
    :cond_3
    iget-object v4, p0, Lx3/b;->b4:LB3/d;

    .line 47
    .line 48
    invoke-virtual {v4}, LB3/d;->x()Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_5

    .line 53
    .line 54
    invoke-virtual {p0, v1}, LB3/i;->h6(I)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    iget v4, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 59
    .line 60
    sget v5, LB3/i;->lb:I

    .line 61
    .line 62
    and-int/2addr v4, v5

    .line 63
    if-eqz v4, :cond_5

    .line 64
    .line 65
    if-eq v1, v2, :cond_4

    .line 66
    .line 67
    if-ne v1, v3, :cond_5

    .line 68
    .line 69
    :cond_4
    invoke-virtual {p0, v1}, LB3/i;->x5(I)V

    .line 70
    .line 71
    .line 72
    return v0

    .line 73
    :cond_5
    iget-object v2, p0, Lx3/b;->b4:LB3/d;

    .line 74
    .line 75
    invoke-virtual {v2}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_6

    .line 80
    .line 81
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v1}, LB3/i;->Q5(I)Lcom/fasterxml/jackson/core/p;

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :cond_6
    invoke-virtual {p0}, LB3/i;->p6()V

    .line 89
    .line 90
    .line 91
    const/16 v2, 0x22

    .line 92
    .line 93
    if-ne v1, v2, :cond_9

    .line 94
    .line 95
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/u;->f()[C

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    array-length v4, v3

    .line 100
    iget v5, p0, Lx3/b;->x2:I

    .line 101
    .line 102
    add-int v6, v5, v4

    .line 103
    .line 104
    add-int/lit8 v6, v6, 0x4

    .line 105
    .line 106
    iget v7, p0, Lx3/b;->y2:I

    .line 107
    .line 108
    if-ge v6, v7, :cond_9

    .line 109
    .line 110
    add-int/2addr v4, v5

    .line 111
    iget-object v6, p0, LB3/i;->cb:[C

    .line 112
    .line 113
    aget-char v6, v6, v4

    .line 114
    .line 115
    if-ne v6, v2, :cond_9

    .line 116
    .line 117
    :goto_0
    if-ne v5, v4, :cond_7

    .line 118
    .line 119
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 120
    .line 121
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/u;->getValue()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-virtual {v0, p1}, LB3/d;->B(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const/4 p1, 0x1

    .line 129
    add-int/2addr v5, p1

    .line 130
    invoke-virtual {p0, v5}, LB3/i;->g6(I)I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-virtual {p0, v0}, LB3/i;->H5(I)V

    .line 135
    .line 136
    .line 137
    return p1

    .line 138
    :cond_7
    aget-char v2, v3, v0

    .line 139
    .line 140
    iget-object v6, p0, LB3/i;->cb:[C

    .line 141
    .line 142
    aget-char v6, v6, v5

    .line 143
    .line 144
    if-eq v2, v6, :cond_8

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 148
    .line 149
    add-int/lit8 v5, v5, 0x1

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_9
    :goto_1
    invoke-interface {p1}, Lcom/fasterxml/jackson/core/u;->getValue()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p0, v1, p1}, LB3/i;->G5(ILjava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    return p1

    .line 161
    :cond_a
    :goto_2
    invoke-virtual {p0, v1}, LB3/i;->x5(I)V

    .line 162
    .line 163
    .line 164
    return v0
.end method

.method public D5(I)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x27

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 6
    .line 7
    sget v1, LB3/i;->pb:I

    .line 8
    .line 9
    and-int/2addr v0, v1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, LB3/i;->R5()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 18
    .line 19
    sget v1, LB3/i;->qb:I

    .line 20
    .line 21
    and-int/2addr v0, v1

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    const-string v0, "was expecting double-quote to start field name"

    .line 25
    .line 26
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-static {}, LA3/a;->j()[I

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    array-length v1, v0

    .line 34
    if-ge p1, v1, :cond_2

    .line 35
    .line 36
    aget v2, v0, p1

    .line 37
    .line 38
    if-nez v2, :cond_3

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    int-to-char v2, p1

    .line 42
    invoke-static {v2}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_4

    .line 47
    .line 48
    :cond_3
    const-string v2, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name"

    .line 49
    .line 50
    invoke-virtual {p0, p1, v2}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    :goto_0
    iget p1, p0, Lx3/b;->x2:I

    .line 54
    .line 55
    iget v2, p0, LB3/i;->gb:I

    .line 56
    .line 57
    iget v3, p0, Lx3/b;->y2:I

    .line 58
    .line 59
    if-ge p1, v3, :cond_8

    .line 60
    .line 61
    :cond_5
    iget-object v4, p0, LB3/i;->cb:[C

    .line 62
    .line 63
    aget-char v5, v4, p1

    .line 64
    .line 65
    if-ge v5, v1, :cond_6

    .line 66
    .line 67
    aget v6, v0, v5

    .line 68
    .line 69
    if-eqz v6, :cond_7

    .line 70
    .line 71
    iget v0, p0, Lx3/b;->x2:I

    .line 72
    .line 73
    add-int/lit8 v0, v0, -0x1

    .line 74
    .line 75
    iput p1, p0, Lx3/b;->x2:I

    .line 76
    .line 77
    iget-object v1, p0, LB3/i;->fb:LD3/b;

    .line 78
    .line 79
    sub-int/2addr p1, v0

    .line 80
    invoke-virtual {v1, v4, v0, p1, v2}, LD3/b;->q([CIII)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    return-object p1

    .line 85
    :cond_6
    int-to-char v4, v5

    .line 86
    invoke-static {v4}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_7

    .line 91
    .line 92
    iget v0, p0, Lx3/b;->x2:I

    .line 93
    .line 94
    add-int/lit8 v0, v0, -0x1

    .line 95
    .line 96
    iput p1, p0, Lx3/b;->x2:I

    .line 97
    .line 98
    iget-object v1, p0, LB3/i;->fb:LD3/b;

    .line 99
    .line 100
    iget-object v3, p0, LB3/i;->cb:[C

    .line 101
    .line 102
    sub-int/2addr p1, v0

    .line 103
    invoke-virtual {v1, v3, v0, p1, v2}, LD3/b;->q([CIII)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    return-object p1

    .line 108
    :cond_7
    mul-int/lit8 v2, v2, 0x21

    .line 109
    .line 110
    add-int/2addr v2, v5

    .line 111
    add-int/lit8 p1, p1, 0x1

    .line 112
    .line 113
    if-lt p1, v3, :cond_5

    .line 114
    .line 115
    :cond_8
    iget v1, p0, Lx3/b;->x2:I

    .line 116
    .line 117
    add-int/lit8 v1, v1, -0x1

    .line 118
    .line 119
    iput p1, p0, Lx3/b;->x2:I

    .line 120
    .line 121
    invoke-virtual {p0, v1, v2, v0}, LB3/i;->E5(II[I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    return-object p1
.end method

.method public final E3(I)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lx3/b;->h5:Z

    .line 9
    .line 10
    iget-object v0, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    sget-object v1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lx3/b;->P1()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    return p1

    .line 26
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 31
    .line 32
    iget v1, p0, Lx3/b;->q3:I

    .line 33
    .line 34
    iget v2, p0, Lx3/b;->V3:I

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, LB3/d;->t(II)LB3/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    if-ne v0, v1, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 48
    .line 49
    iget v1, p0, Lx3/b;->q3:I

    .line 50
    .line 51
    iget v2, p0, Lx3/b;->V3:I

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, LB3/d;->u(II)LB3/d;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 58
    .line 59
    :cond_2
    :goto_0
    return p1

    .line 60
    :cond_3
    invoke-virtual {p0}, LB3/i;->H3()Lcom/fasterxml/jackson/core/p;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 65
    .line 66
    if-ne v0, v1, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Lx3/b;->P1()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    :cond_4
    return p1
.end method

.method public final E5(II[I)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 2
    .line 3
    iget-object v1, p0, LB3/i;->cb:[C

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    sub-int/2addr v2, p1

    .line 8
    invoke-virtual {v0, v1, p1, v2}, LF3/n;->F([CII)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 12
    .line 13
    invoke-virtual {p1}, LF3/n;->v()[C

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 18
    .line 19
    invoke-virtual {v0}, LF3/n;->w()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    array-length v1, p3

    .line 24
    :goto_0
    iget v2, p0, Lx3/b;->x2:I

    .line 25
    .line 26
    iget v3, p0, Lx3/b;->y2:I

    .line 27
    .line 28
    if-lt v2, v3, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    iget-object v2, p0, LB3/i;->cb:[C

    .line 38
    .line 39
    iget v3, p0, Lx3/b;->x2:I

    .line 40
    .line 41
    aget-char v2, v2, v3

    .line 42
    .line 43
    if-ge v2, v1, :cond_1

    .line 44
    .line 45
    aget v3, p3, v2

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-static {v2}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-nez v3, :cond_2

    .line 55
    .line 56
    :goto_1
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 57
    .line 58
    invoke-virtual {p1, v0}, LF3/n;->J(I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 62
    .line 63
    invoke-virtual {p1}, LF3/n;->x()[C

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-virtual {p1}, LF3/n;->y()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    invoke-virtual {p1}, LF3/n;->K()I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    iget-object v1, p0, LB3/i;->fb:LD3/b;

    .line 76
    .line 77
    invoke-virtual {v1, p3, v0, p1, p2}, LD3/b;->q([CIII)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    return-object p1

    .line 82
    :cond_2
    iget v3, p0, Lx3/b;->x2:I

    .line 83
    .line 84
    add-int/lit8 v3, v3, 0x1

    .line 85
    .line 86
    iput v3, p0, Lx3/b;->x2:I

    .line 87
    .line 88
    mul-int/lit8 p2, p2, 0x21

    .line 89
    .line 90
    add-int/2addr p2, v2

    .line 91
    add-int/lit8 v3, v0, 0x1

    .line 92
    .line 93
    aput-char v2, p1, v0

    .line 94
    .line 95
    array-length v0, p1

    .line 96
    if-lt v3, v0, :cond_3

    .line 97
    .line 98
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 99
    .line 100
    invoke-virtual {p1}, LF3/n;->s()[C

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    const/4 v0, 0x0

    .line 105
    goto :goto_0

    .line 106
    :cond_3
    move v0, v3

    .line 107
    goto :goto_0
.end method

.method public final F2()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LB3/i;->hb:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 18
    .line 19
    invoke-virtual {v0}, LF3/n;->l()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_1
    invoke-virtual {p0, v0}, LB3/i;->A5(Lcom/fasterxml/jackson/core/p;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method

.method public final F3(J)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lx3/b;->h5:Z

    .line 9
    .line 10
    iget-object v0, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    iput-object v1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    sget-object v1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lx3/b;->V1()J

    .line 22
    .line 23
    .line 24
    move-result-wide p1

    .line 25
    return-wide p1

    .line 26
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 31
    .line 32
    iget v1, p0, Lx3/b;->q3:I

    .line 33
    .line 34
    iget v2, p0, Lx3/b;->V3:I

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, LB3/d;->t(II)LB3/d;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 44
    .line 45
    if-ne v0, v1, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 48
    .line 49
    iget v1, p0, Lx3/b;->q3:I

    .line 50
    .line 51
    iget v2, p0, Lx3/b;->V3:I

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, LB3/d;->u(II)LB3/d;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 58
    .line 59
    :cond_2
    :goto_0
    return-wide p1

    .line 60
    :cond_3
    invoke-virtual {p0}, LB3/i;->H3()Lcom/fasterxml/jackson/core/p;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 65
    .line 66
    if-ne v0, v1, :cond_4

    .line 67
    .line 68
    invoke-virtual {p0}, Lx3/b;->V1()J

    .line 69
    .line 70
    .line 71
    move-result-wide p1

    .line 72
    :cond_4
    return-wide p1
.end method

.method public F5(I)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x27

    .line 2
    .line 3
    if-eq p1, v0, :cond_8

    .line 4
    .line 5
    const/16 v0, 0x49

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p1, v0, :cond_6

    .line 9
    .line 10
    const/16 v0, 0x4e

    .line 11
    .line 12
    if-eq p1, v0, :cond_4

    .line 13
    .line 14
    const/16 v0, 0x5d

    .line 15
    .line 16
    if-eq p1, v0, :cond_2

    .line 17
    .line 18
    const/16 v0, 0x2b

    .line 19
    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    const/16 v0, 0x2c

    .line 23
    .line 24
    if-eq p1, v0, :cond_3

    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_0
    iget p1, p0, Lx3/b;->x2:I

    .line 29
    .line 30
    iget v0, p0, Lx3/b;->y2:I

    .line 31
    .line 32
    if-lt p1, v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-nez p1, :cond_1

    .line 39
    .line 40
    sget-object p1, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lx3/c;->v4(Lcom/fasterxml/jackson/core/p;)V

    .line 43
    .line 44
    .line 45
    :cond_1
    iget-object p1, p0, LB3/i;->cb:[C

    .line 46
    .line 47
    iget v0, p0, Lx3/b;->x2:I

    .line 48
    .line 49
    add-int/lit8 v1, v0, 0x1

    .line 50
    .line 51
    iput v1, p0, Lx3/b;->x2:I

    .line 52
    .line 53
    aget-char p1, p1, v0

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    invoke-virtual {p0, p1, v0}, LB3/i;->C5(IZ)Lcom/fasterxml/jackson/core/p;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1

    .line 61
    :cond_2
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->k()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_3

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_3
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 71
    .line 72
    sget v2, LB3/i;->ob:I

    .line 73
    .line 74
    and-int/2addr v0, v2

    .line 75
    if-eqz v0, :cond_9

    .line 76
    .line 77
    iget p1, p0, Lx3/b;->x2:I

    .line 78
    .line 79
    sub-int/2addr p1, v1

    .line 80
    iput p1, p0, Lx3/b;->x2:I

    .line 81
    .line 82
    sget-object p1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_4
    const-string v0, "NaN"

    .line 86
    .line 87
    invoke-virtual {p0, v0, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    iget v1, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 91
    .line 92
    sget v2, LB3/i;->nb:I

    .line 93
    .line 94
    and-int/2addr v1, v2

    .line 95
    if-eqz v1, :cond_5

    .line 96
    .line 97
    const-wide/high16 v1, 0x7ff8000000000000L    # Double.NaN

    .line 98
    .line 99
    invoke-virtual {p0, v0, v1, v2}, Lx3/b;->t5(Ljava/lang/String;D)Lcom/fasterxml/jackson/core/p;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    return-object p1

    .line 104
    :cond_5
    const-string v0, "Non-standard token \'NaN\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"

    .line 105
    .line 106
    invoke-virtual {p0, v0}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_6
    const-string v0, "Infinity"

    .line 111
    .line 112
    invoke-virtual {p0, v0, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    iget v1, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 116
    .line 117
    sget v2, LB3/i;->nb:I

    .line 118
    .line 119
    and-int/2addr v1, v2

    .line 120
    if-eqz v1, :cond_7

    .line 121
    .line 122
    const-wide/high16 v1, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 123
    .line 124
    invoke-virtual {p0, v0, v1, v2}, Lx3/b;->t5(Ljava/lang/String;D)Lcom/fasterxml/jackson/core/p;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1

    .line 129
    :cond_7
    const-string v0, "Non-standard token \'Infinity\': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"

    .line 130
    .line 131
    invoke-virtual {p0, v0}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_8
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 136
    .line 137
    sget v1, LB3/i;->pb:I

    .line 138
    .line 139
    and-int/2addr v0, v1

    .line 140
    if-eqz v0, :cond_9

    .line 141
    .line 142
    invoke-virtual {p0}, LB3/i;->B5()Lcom/fasterxml/jackson/core/p;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    return-object p1

    .line 147
    :cond_9
    :goto_0
    invoke-static {p1}, Ljava/lang/Character;->isJavaIdentifierStart(I)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_a

    .line 152
    .line 153
    new-instance v0, Ljava/lang/StringBuilder;

    .line 154
    .line 155
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 156
    .line 157
    .line 158
    const-string v1, ""

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    int-to-char v1, p1

    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {p0}, Lx3/b;->c5()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-virtual {p0, v0, v1}, LB3/i;->a6(Ljava/lang/String;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    :cond_a
    new-instance v0, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    const-string v1, "expected a valid value "

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Lx3/b;->d5()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 200
    .line 201
    .line 202
    const/4 p1, 0x0

    .line 203
    return-object p1
.end method

.method public final G3()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lx3/b;->h5:Z

    .line 10
    .line 11
    iget-object v1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 12
    .line 13
    iput-object v2, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    iput-object v1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    sget-object v3, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 18
    .line 19
    if-ne v1, v3, :cond_1

    .line 20
    .line 21
    iget-boolean v1, p0, LB3/i;->hb:Z

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iput-boolean v0, p0, LB3/i;->hb:Z

    .line 26
    .line 27
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 31
    .line 32
    invoke-virtual {v0}, LF3/n;->l()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :cond_1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    if-ne v1, v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 42
    .line 43
    iget v1, p0, Lx3/b;->q3:I

    .line 44
    .line 45
    iget v3, p0, Lx3/b;->V3:I

    .line 46
    .line 47
    invoke-virtual {v0, v1, v3}, LB3/d;->t(II)LB3/d;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 55
    .line 56
    if-ne v1, v0, :cond_3

    .line 57
    .line 58
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 59
    .line 60
    iget v1, p0, Lx3/b;->q3:I

    .line 61
    .line 62
    iget v3, p0, Lx3/b;->V3:I

    .line 63
    .line 64
    invoke-virtual {v0, v1, v3}, LB3/d;->u(II)LB3/d;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 69
    .line 70
    :cond_3
    :goto_0
    return-object v2

    .line 71
    :cond_4
    invoke-virtual {p0}, LB3/i;->H3()Lcom/fasterxml/jackson/core/p;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 76
    .line 77
    if-ne v0, v1, :cond_5

    .line 78
    .line 79
    invoke-virtual {p0}, LB3/i;->F2()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    :cond_5
    return-object v2
.end method

.method public G5(ILjava/lang/String;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LB3/i;->T5()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {p0, p1}, LB3/i;->D5(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    iget-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, LB3/d;->B(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    iput-object v1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 22
    .line 23
    invoke-virtual {p0}, LB3/i;->e6()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 28
    .line 29
    .line 30
    if-ne v1, v0, :cond_1

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    iput-boolean v0, p0, LB3/i;->hb:Z

    .line 34
    .line 35
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 36
    .line 37
    iput-object v0, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    return p1

    .line 44
    :cond_1
    const/16 v0, 0x2d

    .line 45
    .line 46
    if-eq v1, v0, :cond_7

    .line 47
    .line 48
    const/16 v0, 0x5b

    .line 49
    .line 50
    if-eq v1, v0, :cond_6

    .line 51
    .line 52
    const/16 v0, 0x66

    .line 53
    .line 54
    if-eq v1, v0, :cond_5

    .line 55
    .line 56
    const/16 v0, 0x6e

    .line 57
    .line 58
    if-eq v1, v0, :cond_4

    .line 59
    .line 60
    const/16 v0, 0x74

    .line 61
    .line 62
    if-eq v1, v0, :cond_3

    .line 63
    .line 64
    const/16 v0, 0x7b

    .line 65
    .line 66
    if-eq v1, v0, :cond_2

    .line 67
    .line 68
    packed-switch v1, :pswitch_data_0

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v1}, LB3/i;->F5(I)Lcom/fasterxml/jackson/core/p;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    goto :goto_1

    .line 76
    :pswitch_0
    invoke-virtual {p0, v1}, LB3/i;->X5(I)Lcom/fasterxml/jackson/core/p;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-direct {p0}, LB3/i;->O5()V

    .line 85
    .line 86
    .line 87
    sget-object v0, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-direct {p0}, LB3/i;->L5()V

    .line 91
    .line 92
    .line 93
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_5
    invoke-direct {p0}, LB3/i;->K5()V

    .line 97
    .line 98
    .line 99
    sget-object v0, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_6
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_7
    invoke-virtual {p0}, LB3/i;->V5()Lcom/fasterxml/jackson/core/p;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    :goto_1
    iput-object v0, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 110
    .line 111
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    return p1

    .line 116
    nop

    .line 117
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final H2()[C
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    if-eqz v0, :cond_6

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x5

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eq v0, v1, :cond_2

    .line 12
    .line 13
    const/4 v1, 0x6

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x7

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/16 v1, 0x8

    .line 20
    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->b()[C

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    return-object v0

    .line 30
    :cond_0
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iput-boolean v2, p0, LB3/i;->hb:Z

    .line 35
    .line 36
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 40
    .line 41
    invoke-virtual {v0}, LF3/n;->x()[C

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    return-object v0

    .line 46
    :cond_2
    iget-boolean v0, p0, Lx3/b;->h5:Z

    .line 47
    .line 48
    if-nez v0, :cond_5

    .line 49
    .line 50
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 51
    .line 52
    invoke-virtual {v0}, LB3/d;->b()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iget-object v3, p0, Lx3/b;->R4:[C

    .line 61
    .line 62
    if-nez v3, :cond_3

    .line 63
    .line 64
    iget-object v3, p0, Lx3/b;->p2:LA3/d;

    .line 65
    .line 66
    invoke-virtual {v3, v1}, LA3/d;->g(I)[C

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    iput-object v3, p0, Lx3/b;->R4:[C

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    array-length v3, v3

    .line 74
    if-ge v3, v1, :cond_4

    .line 75
    .line 76
    new-array v3, v1, [C

    .line 77
    .line 78
    iput-object v3, p0, Lx3/b;->R4:[C

    .line 79
    .line 80
    :cond_4
    :goto_0
    iget-object v3, p0, Lx3/b;->R4:[C

    .line 81
    .line 82
    invoke-virtual {v0, v2, v1, v3, v2}, Ljava/lang/String;->getChars(II[CI)V

    .line 83
    .line 84
    .line 85
    const/4 v0, 0x1

    .line 86
    iput-boolean v0, p0, Lx3/b;->h5:Z

    .line 87
    .line 88
    :cond_5
    iget-object v0, p0, Lx3/b;->R4:[C

    .line 89
    .line 90
    return-object v0

    .line 91
    :cond_6
    const/4 v0, 0x0

    .line 92
    return-object v0
.end method

.method public final H3()Lcom/fasterxml/jackson/core/p;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->P5()Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput v0, p0, Lx3/b;->ba:I

    .line 14
    .line 15
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, LB3/i;->k6()V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-virtual {p0}, LB3/i;->l6()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v2, 0x0

    .line 27
    if-gez v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Lx3/b;->close()V

    .line 30
    .line 31
    .line 32
    iput-object v2, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    return-object v2

    .line 35
    :cond_2
    iput-object v2, p0, Lx3/b;->R8:[B

    .line 36
    .line 37
    const/16 v2, 0x5d

    .line 38
    .line 39
    if-eq v0, v2, :cond_13

    .line 40
    .line 41
    const/16 v3, 0x7d

    .line 42
    .line 43
    if-ne v0, v3, :cond_3

    .line 44
    .line 45
    goto/16 :goto_3

    .line 46
    .line 47
    :cond_3
    iget-object v4, p0, Lx3/b;->b4:LB3/d;

    .line 48
    .line 49
    invoke-virtual {v4}, LB3/d;->x()Z

    .line 50
    .line 51
    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_5

    .line 54
    .line 55
    invoke-virtual {p0, v0}, LB3/i;->h6(I)I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    iget v4, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 60
    .line 61
    sget v5, LB3/i;->lb:I

    .line 62
    .line 63
    and-int/2addr v4, v5

    .line 64
    if-eqz v4, :cond_5

    .line 65
    .line 66
    if-eq v0, v2, :cond_4

    .line 67
    .line 68
    if-ne v0, v3, :cond_5

    .line 69
    .line 70
    :cond_4
    invoke-virtual {p0, v0}, LB3/i;->x5(I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_5
    iget-object v2, p0, Lx3/b;->b4:LB3/d;

    .line 77
    .line 78
    invoke-virtual {v2}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    const/16 v4, 0x22

    .line 83
    .line 84
    if-eqz v2, :cond_7

    .line 85
    .line 86
    invoke-virtual {p0}, LB3/i;->p6()V

    .line 87
    .line 88
    .line 89
    if-ne v0, v4, :cond_6

    .line 90
    .line 91
    invoke-virtual {p0}, LB3/i;->T5()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    goto :goto_0

    .line 96
    :cond_6
    invoke-virtual {p0, v0}, LB3/i;->D5(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    :goto_0
    iget-object v5, p0, Lx3/b;->b4:LB3/d;

    .line 101
    .line 102
    invoke-virtual {v5, v0}, LB3/d;->B(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iput-object v1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 106
    .line 107
    invoke-virtual {p0}, LB3/i;->e6()I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    :cond_7
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 112
    .line 113
    .line 114
    if-eq v0, v4, :cond_11

    .line 115
    .line 116
    const/16 v1, 0x2d

    .line 117
    .line 118
    if-eq v0, v1, :cond_10

    .line 119
    .line 120
    const/16 v1, 0x5b

    .line 121
    .line 122
    if-eq v0, v1, :cond_e

    .line 123
    .line 124
    const/16 v1, 0x66

    .line 125
    .line 126
    if-eq v0, v1, :cond_d

    .line 127
    .line 128
    const/16 v1, 0x6e

    .line 129
    .line 130
    if-eq v0, v1, :cond_c

    .line 131
    .line 132
    const/16 v1, 0x74

    .line 133
    .line 134
    if-eq v0, v1, :cond_b

    .line 135
    .line 136
    const/16 v1, 0x7b

    .line 137
    .line 138
    if-eq v0, v1, :cond_9

    .line 139
    .line 140
    if-eq v0, v3, :cond_8

    .line 141
    .line 142
    packed-switch v0, :pswitch_data_0

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v0}, LB3/i;->F5(I)Lcom/fasterxml/jackson/core/p;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    goto :goto_2

    .line 150
    :pswitch_0
    invoke-virtual {p0, v0}, LB3/i;->X5(I)Lcom/fasterxml/jackson/core/p;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    goto :goto_2

    .line 155
    :cond_8
    const-string v1, "expected a value"

    .line 156
    .line 157
    invoke-virtual {p0, v0, v1}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_9
    if-nez v2, :cond_a

    .line 162
    .line 163
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 164
    .line 165
    iget v1, p0, Lx3/b;->q3:I

    .line 166
    .line 167
    iget v3, p0, Lx3/b;->V3:I

    .line 168
    .line 169
    invoke-virtual {v0, v1, v3}, LB3/d;->u(II)LB3/d;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 174
    .line 175
    :cond_a
    sget-object v0, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_b
    :goto_1
    invoke-direct {p0}, LB3/i;->O5()V

    .line 179
    .line 180
    .line 181
    sget-object v0, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_c
    invoke-direct {p0}, LB3/i;->L5()V

    .line 185
    .line 186
    .line 187
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 188
    .line 189
    goto :goto_2

    .line 190
    :cond_d
    invoke-direct {p0}, LB3/i;->K5()V

    .line 191
    .line 192
    .line 193
    sget-object v0, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_e
    if-nez v2, :cond_f

    .line 197
    .line 198
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 199
    .line 200
    iget v1, p0, Lx3/b;->q3:I

    .line 201
    .line 202
    iget v3, p0, Lx3/b;->V3:I

    .line 203
    .line 204
    invoke-virtual {v0, v1, v3}, LB3/d;->t(II)LB3/d;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    iput-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 209
    .line 210
    :cond_f
    sget-object v0, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 211
    .line 212
    goto :goto_2

    .line 213
    :cond_10
    invoke-virtual {p0}, LB3/i;->V5()Lcom/fasterxml/jackson/core/p;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    goto :goto_2

    .line 218
    :cond_11
    const/4 v0, 0x1

    .line 219
    iput-boolean v0, p0, LB3/i;->hb:Z

    .line 220
    .line 221
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 222
    .line 223
    :goto_2
    if-eqz v2, :cond_12

    .line 224
    .line 225
    iput-object v0, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 226
    .line 227
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 228
    .line 229
    return-object v0

    .line 230
    :cond_12
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 231
    .line 232
    return-object v0

    .line 233
    :cond_13
    :goto_3
    invoke-virtual {p0, v0}, LB3/i;->x5(I)V

    .line 234
    .line 235
    .line 236
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 237
    .line 238
    return-object v0

    .line 239
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final H5(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0x22

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq p1, v0, :cond_6

    .line 12
    .line 13
    const/16 v0, 0x2d

    .line 14
    .line 15
    if-eq p1, v0, :cond_5

    .line 16
    .line 17
    const/16 v0, 0x5b

    .line 18
    .line 19
    if-eq p1, v0, :cond_4

    .line 20
    .line 21
    const/16 v0, 0x66

    .line 22
    .line 23
    if-eq p1, v0, :cond_3

    .line 24
    .line 25
    const/16 v0, 0x6e

    .line 26
    .line 27
    if-eq p1, v0, :cond_2

    .line 28
    .line 29
    const/16 v0, 0x74

    .line 30
    .line 31
    if-eq p1, v0, :cond_1

    .line 32
    .line 33
    const/16 v0, 0x7b

    .line 34
    .line 35
    if-eq p1, v0, :cond_0

    .line 36
    .line 37
    packed-switch p1, :pswitch_data_0

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, LB3/i;->F5(I)Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_0
    invoke-virtual {p0, p1}, LB3/i;->X5(I)Lcom/fasterxml/jackson/core/p;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    sget-object p1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 55
    .line 56
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    const-string p1, "true"

    .line 60
    .line 61
    invoke-virtual {p0, p1, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 62
    .line 63
    .line 64
    sget-object p1, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 65
    .line 66
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    const-string p1, "null"

    .line 70
    .line 71
    invoke-virtual {p0, p1, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    sget-object p1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 75
    .line 76
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    const-string p1, "false"

    .line 80
    .line 81
    invoke-virtual {p0, p1, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 82
    .line 83
    .line 84
    sget-object p1, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 85
    .line 86
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 87
    .line 88
    return-void

    .line 89
    :cond_4
    sget-object p1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 90
    .line 91
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 92
    .line 93
    return-void

    .line 94
    :cond_5
    invoke-virtual {p0}, LB3/i;->V5()Lcom/fasterxml/jackson/core/p;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 99
    .line 100
    return-void

    .line 101
    :cond_6
    iput-boolean v1, p0, LB3/i;->hb:Z

    .line 102
    .line 103
    sget-object p1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 104
    .line 105
    iput-object p1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 106
    .line 107
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public I5()Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->y2:I

    .line 2
    .line 3
    iget-object v1, p0, LB3/i;->bb:Ljava/io/Reader;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_2

    .line 7
    .line 8
    iget-object v3, p0, LB3/i;->cb:[C

    .line 9
    .line 10
    array-length v4, v3

    .line 11
    invoke-virtual {v1, v3, v2, v4}, Ljava/io/Reader;->read([CII)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-lez v1, :cond_0

    .line 16
    .line 17
    iput v2, p0, Lx3/b;->x2:I

    .line 18
    .line 19
    iput v1, p0, Lx3/b;->y2:I

    .line 20
    .line 21
    iget-wide v1, p0, Lx3/b;->C2:J

    .line 22
    .line 23
    int-to-long v3, v0

    .line 24
    add-long/2addr v1, v3

    .line 25
    iput-wide v1, p0, Lx3/b;->C2:J

    .line 26
    .line 27
    iget v1, p0, Lx3/b;->V2:I

    .line 28
    .line 29
    sub-int/2addr v1, v0

    .line 30
    iput v1, p0, Lx3/b;->V2:I

    .line 31
    .line 32
    iget-wide v0, p0, LB3/i;->ib:J

    .line 33
    .line 34
    sub-long/2addr v0, v3

    .line 35
    iput-wide v0, p0, LB3/i;->ib:J

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    return v0

    .line 39
    :cond_0
    invoke-virtual {p0}, LB3/i;->K4()V

    .line 40
    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 46
    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "Reader returned 0 characters when trying to read "

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget v2, p0, Lx3/b;->y2:I

    .line 58
    .line 59
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :cond_2
    :goto_0
    return v2
.end method

.method public J1()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LB3/i;->bb:Ljava/io/Reader;

    .line 2
    .line 3
    return-object v0
.end method

.method public J5()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lx3/c;->r4()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public K4()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB3/i;->bb:Ljava/io/Reader;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lx3/b;->p2:LA3/d;

    .line 6
    .line 7
    invoke-virtual {v0}, LA3/d;->q()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lcom/fasterxml/jackson/core/l$a;->c:Lcom/fasterxml/jackson/core/l$a;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/l;->w3(Lcom/fasterxml/jackson/core/l$a;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, LB3/i;->bb:Ljava/io/Reader;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/Reader;->close()V

    .line 24
    .line 25
    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, LB3/i;->bb:Ljava/io/Reader;

    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final L2()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x5

    .line 11
    if-eq v0, v2, :cond_2

    .line 12
    .line 13
    const/4 v2, 0x6

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x7

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/16 v1, 0x8

    .line 20
    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->b()[C

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    array-length v0, v0

    .line 30
    return v0

    .line 31
    :cond_0
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iput-boolean v1, p0, LB3/i;->hb:Z

    .line 36
    .line 37
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 41
    .line 42
    invoke-virtual {v0}, LF3/n;->K()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    return v0

    .line 47
    :cond_2
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 48
    .line 49
    invoke-virtual {v0}, LB3/d;->b()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    return v0

    .line 58
    :cond_3
    return v1
.end method

.method public M3(Lcom/fasterxml/jackson/core/a;Ljava/io/OutputStream;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lx3/b;->p2:LA3/d;

    .line 13
    .line 14
    invoke-virtual {v0}, LA3/d;->d()[B

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    :try_start_0
    invoke-virtual {p0, p1, p2, v0}, LB3/i;->Y5(Lcom/fasterxml/jackson/core/a;Ljava/io/OutputStream;[B)I

    .line 19
    .line 20
    .line 21
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    iget-object p2, p0, Lx3/b;->p2:LA3/d;

    .line 23
    .line 24
    invoke-virtual {p2, v0}, LA3/d;->r([B)V

    .line 25
    .line 26
    .line 27
    return p1

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    iget-object p2, p0, Lx3/b;->p2:LA3/d;

    .line 30
    .line 31
    invoke-virtual {p2, v0}, LA3/d;->r([B)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, LB3/i;->y0(Lcom/fasterxml/jackson/core/a;)[B

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p2, p1}, Ljava/io/OutputStream;->write([B)V

    .line 40
    .line 41
    .line 42
    array-length p1, p1

    .line 43
    return p1
.end method

.method public final M5(Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    add-int/2addr v1, v0

    .line 8
    iget v2, p0, Lx3/b;->y2:I

    .line 9
    .line 10
    if-lt v1, v2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, p1, p2}, LB3/i;->N5(Ljava/lang/String;I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v1, p0, LB3/i;->cb:[C

    .line 17
    .line 18
    iget v2, p0, Lx3/b;->x2:I

    .line 19
    .line 20
    aget-char v1, v1, v2

    .line 21
    .line 22
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eq v1, v2, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-virtual {p1, v1, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0, v1}, LB3/i;->Z5(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget v1, p0, Lx3/b;->x2:I

    .line 37
    .line 38
    add-int/lit8 v1, v1, 0x1

    .line 39
    .line 40
    iput v1, p0, Lx3/b;->x2:I

    .line 41
    .line 42
    add-int/lit8 p2, p2, 0x1

    .line 43
    .line 44
    if-lt p2, v0, :cond_0

    .line 45
    .line 46
    iget-object v0, p0, LB3/i;->cb:[C

    .line 47
    .line 48
    aget-char v0, v0, v1

    .line 49
    .line 50
    const/16 v1, 0x30

    .line 51
    .line 52
    if-lt v0, v1, :cond_2

    .line 53
    .line 54
    const/16 v1, 0x5d

    .line 55
    .line 56
    if-eq v0, v1, :cond_2

    .line 57
    .line 58
    const/16 v1, 0x7d

    .line 59
    .line 60
    if-eq v0, v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0, p1, p2, v0}, LB3/i;->w5(Ljava/lang/String;II)V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-void
.end method

.method public N0()Lcom/fasterxml/jackson/core/s;
    .locals 1

    .line 1
    iget-object v0, p0, LB3/i;->eb:Lcom/fasterxml/jackson/core/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public N4()C
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    const-string v2, " in character escape sequence"

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    sget-object v0, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    invoke-virtual {p0, v2, v0}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, LB3/i;->cb:[C

    .line 21
    .line 22
    iget v1, p0, Lx3/b;->x2:I

    .line 23
    .line 24
    add-int/lit8 v3, v1, 0x1

    .line 25
    .line 26
    iput v3, p0, Lx3/b;->x2:I

    .line 27
    .line 28
    aget-char v0, v0, v1

    .line 29
    .line 30
    const/16 v1, 0x22

    .line 31
    .line 32
    if-eq v0, v1, :cond_a

    .line 33
    .line 34
    const/16 v1, 0x2f

    .line 35
    .line 36
    if-eq v0, v1, :cond_a

    .line 37
    .line 38
    const/16 v1, 0x5c

    .line 39
    .line 40
    if-eq v0, v1, :cond_a

    .line 41
    .line 42
    const/16 v1, 0x62

    .line 43
    .line 44
    if-eq v0, v1, :cond_9

    .line 45
    .line 46
    const/16 v1, 0x66

    .line 47
    .line 48
    if-eq v0, v1, :cond_8

    .line 49
    .line 50
    const/16 v1, 0x6e

    .line 51
    .line 52
    if-eq v0, v1, :cond_7

    .line 53
    .line 54
    const/16 v1, 0x72

    .line 55
    .line 56
    if-eq v0, v1, :cond_6

    .line 57
    .line 58
    const/16 v1, 0x74

    .line 59
    .line 60
    if-eq v0, v1, :cond_5

    .line 61
    .line 62
    const/16 v1, 0x75

    .line 63
    .line 64
    if-eq v0, v1, :cond_1

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lx3/b;->T4(C)C

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    return v0

    .line 71
    :cond_1
    const/4 v0, 0x0

    .line 72
    const/4 v1, 0x0

    .line 73
    :goto_0
    const/4 v3, 0x4

    .line 74
    if-ge v0, v3, :cond_4

    .line 75
    .line 76
    iget v3, p0, Lx3/b;->x2:I

    .line 77
    .line 78
    iget v4, p0, Lx3/b;->y2:I

    .line 79
    .line 80
    if-lt v3, v4, :cond_2

    .line 81
    .line 82
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    if-nez v3, :cond_2

    .line 87
    .line 88
    sget-object v3, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 89
    .line 90
    invoke-virtual {p0, v2, v3}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    iget-object v3, p0, LB3/i;->cb:[C

    .line 94
    .line 95
    iget v4, p0, Lx3/b;->x2:I

    .line 96
    .line 97
    add-int/lit8 v5, v4, 0x1

    .line 98
    .line 99
    iput v5, p0, Lx3/b;->x2:I

    .line 100
    .line 101
    aget-char v3, v3, v4

    .line 102
    .line 103
    invoke-static {v3}, LA3/a;->c(I)I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-gez v4, :cond_3

    .line 108
    .line 109
    const-string v5, "expected a hex-digit for character escape sequence"

    .line 110
    .line 111
    invoke-virtual {p0, v3, v5}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    shl-int/lit8 v1, v1, 0x4

    .line 115
    .line 116
    or-int/2addr v1, v4

    .line 117
    add-int/lit8 v0, v0, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    int-to-char v0, v1

    .line 121
    return v0

    .line 122
    :cond_5
    const/16 v0, 0x9

    .line 123
    .line 124
    return v0

    .line 125
    :cond_6
    const/16 v0, 0xd

    .line 126
    .line 127
    return v0

    .line 128
    :cond_7
    const/16 v0, 0xa

    .line 129
    .line 130
    return v0

    .line 131
    :cond_8
    const/16 v0, 0xc

    .line 132
    .line 133
    return v0

    .line 134
    :cond_9
    const/16 v0, 0x8

    .line 135
    .line 136
    :cond_a
    return v0
.end method

.method public final N5(Ljava/lang/String;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    :cond_0
    iget v1, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    iget v2, p0, Lx3/b;->y2:I

    .line 8
    .line 9
    if-lt v1, v2, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    :cond_1
    iget-object v1, p0, LB3/i;->cb:[C

    .line 18
    .line 19
    iget v2, p0, Lx3/b;->x2:I

    .line 20
    .line 21
    aget-char v1, v1, v2

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eq v1, v2, :cond_3

    .line 28
    .line 29
    :cond_2
    const/4 v1, 0x0

    .line 30
    invoke-virtual {p1, v1, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0, v1}, LB3/i;->Z5(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_3
    iget v1, p0, Lx3/b;->x2:I

    .line 38
    .line 39
    add-int/lit8 v1, v1, 0x1

    .line 40
    .line 41
    iput v1, p0, Lx3/b;->x2:I

    .line 42
    .line 43
    add-int/lit8 p2, p2, 0x1

    .line 44
    .line 45
    if-lt p2, v0, :cond_0

    .line 46
    .line 47
    iget v0, p0, Lx3/b;->y2:I

    .line 48
    .line 49
    if-lt v1, v0, :cond_4

    .line 50
    .line 51
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_4

    .line 56
    .line 57
    return-void

    .line 58
    :cond_4
    iget-object v0, p0, LB3/i;->cb:[C

    .line 59
    .line 60
    iget v1, p0, Lx3/b;->x2:I

    .line 61
    .line 62
    aget-char v0, v0, v1

    .line 63
    .line 64
    const/16 v1, 0x30

    .line 65
    .line 66
    if-lt v0, v1, :cond_5

    .line 67
    .line 68
    const/16 v1, 0x5d

    .line 69
    .line 70
    if-eq v0, v1, :cond_5

    .line 71
    .line 72
    const/16 v1, 0x7d

    .line 73
    .line 74
    if-eq v0, v1, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0, p1, p2, v0}, LB3/i;->w5(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    :cond_5
    return-void
.end method

.method public P0()Lcom/fasterxml/jackson/core/j;
    .locals 9

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->V2:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    add-int/lit8 v8, v0, 0x1

    .line 7
    .line 8
    new-instance v0, Lcom/fasterxml/jackson/core/j;

    .line 9
    .line 10
    invoke-virtual {p0}, Lx3/b;->R4()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-wide v3, p0, Lx3/b;->C2:J

    .line 15
    .line 16
    iget v1, p0, Lx3/b;->x2:I

    .line 17
    .line 18
    int-to-long v5, v1

    .line 19
    add-long/2addr v5, v3

    .line 20
    iget v7, p0, Lx3/b;->I2:I

    .line 21
    .line 22
    const-wide/16 v3, -0x1

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    invoke-direct/range {v1 .. v8}, Lcom/fasterxml/jackson/core/j;-><init>(Ljava/lang/Object;JJII)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public final P2()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->d()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v2, 0x6

    .line 11
    if-eq v0, v2, :cond_0

    .line 12
    .line 13
    const/4 v2, 0x7

    .line 14
    if-eq v0, v2, :cond_1

    .line 15
    .line 16
    const/16 v2, 0x8

    .line 17
    .line 18
    if-eq v0, v2, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    iput-boolean v1, p0, LB3/i;->hb:Z

    .line 26
    .line 27
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 31
    .line 32
    invoke-virtual {v0}, LF3/n;->y()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    return v0

    .line 37
    :cond_2
    :goto_0
    return v1
.end method

.method public final P4()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_2

    .line 6
    .line 7
    sget-object v2, LB3/i;->tb:[I

    .line 8
    .line 9
    array-length v3, v2

    .line 10
    :cond_0
    iget-object v4, p0, LB3/i;->cb:[C

    .line 11
    .line 12
    aget-char v5, v4, v0

    .line 13
    .line 14
    if-ge v5, v3, :cond_1

    .line 15
    .line 16
    aget v6, v2, v5

    .line 17
    .line 18
    if-eqz v6, :cond_1

    .line 19
    .line 20
    const/16 v1, 0x22

    .line 21
    .line 22
    if-ne v5, v1, :cond_2

    .line 23
    .line 24
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 25
    .line 26
    iget v2, p0, Lx3/b;->x2:I

    .line 27
    .line 28
    sub-int v3, v0, v2

    .line 29
    .line 30
    invoke-virtual {v1, v4, v2, v3}, LF3/n;->F([CII)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    iput v0, p0, Lx3/b;->x2:I

    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 39
    .line 40
    if-lt v0, v1, :cond_0

    .line 41
    .line 42
    :cond_2
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 43
    .line 44
    iget-object v2, p0, LB3/i;->cb:[C

    .line 45
    .line 46
    iget v3, p0, Lx3/b;->x2:I

    .line 47
    .line 48
    sub-int v4, v0, v3

    .line 49
    .line 50
    invoke-virtual {v1, v2, v3, v4}, LF3/n;->D([CII)V

    .line 51
    .line 52
    .line 53
    iput v0, p0, Lx3/b;->x2:I

    .line 54
    .line 55
    invoke-virtual {p0}, LB3/i;->z5()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final P5()Lcom/fasterxml/jackson/core/p;
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lx3/b;->h5:Z

    .line 3
    .line 4
    iget-object v0, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lx3/b;->h4:Lcom/fasterxml/jackson/core/p;

    .line 8
    .line 9
    sget-object v1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 14
    .line 15
    iget v2, p0, Lx3/b;->q3:I

    .line 16
    .line 17
    iget v3, p0, Lx3/b;->V3:I

    .line 18
    .line 19
    invoke-virtual {v1, v2, v3}, LB3/d;->t(II)LB3/d;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 31
    .line 32
    iget v2, p0, Lx3/b;->q3:I

    .line 33
    .line 34
    iget v3, p0, Lx3/b;->V3:I

    .line 35
    .line 36
    invoke-virtual {v1, v2, v3}, LB3/d;->u(II)LB3/d;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iput-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 41
    .line 42
    :cond_1
    :goto_0
    iput-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 43
    .line 44
    return-object v0
.end method

.method public final Q5(I)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, LB3/i;->hb:Z

    .line 7
    .line 8
    sget-object p1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 9
    .line 10
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    return-object p1

    .line 13
    :cond_0
    const/16 v0, 0x2c

    .line 14
    .line 15
    if-eq p1, v0, :cond_7

    .line 16
    .line 17
    const/16 v0, 0x2d

    .line 18
    .line 19
    if-eq p1, v0, :cond_6

    .line 20
    .line 21
    const/16 v0, 0x5b

    .line 22
    .line 23
    if-eq p1, v0, :cond_5

    .line 24
    .line 25
    const/16 v0, 0x5d

    .line 26
    .line 27
    if-eq p1, v0, :cond_7

    .line 28
    .line 29
    const/16 v0, 0x66

    .line 30
    .line 31
    if-eq p1, v0, :cond_4

    .line 32
    .line 33
    const/16 v0, 0x6e

    .line 34
    .line 35
    if-eq p1, v0, :cond_3

    .line 36
    .line 37
    const/16 v0, 0x74

    .line 38
    .line 39
    if-eq p1, v0, :cond_2

    .line 40
    .line 41
    const/16 v0, 0x7b

    .line 42
    .line 43
    if-eq p1, v0, :cond_1

    .line 44
    .line 45
    packed-switch p1, :pswitch_data_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :pswitch_0
    invoke-virtual {p0, p1}, LB3/i;->X5(I)Lcom/fasterxml/jackson/core/p;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_1
    iget-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 57
    .line 58
    iget v0, p0, Lx3/b;->q3:I

    .line 59
    .line 60
    iget v1, p0, Lx3/b;->V3:I

    .line 61
    .line 62
    invoke-virtual {p1, v0, v1}, LB3/d;->u(II)LB3/d;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 67
    .line 68
    sget-object p1, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 69
    .line 70
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 71
    .line 72
    return-object p1

    .line 73
    :cond_2
    const-string p1, "true"

    .line 74
    .line 75
    invoke-virtual {p0, p1, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 76
    .line 77
    .line 78
    sget-object p1, Lcom/fasterxml/jackson/core/p;->t:Lcom/fasterxml/jackson/core/p;

    .line 79
    .line 80
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 81
    .line 82
    return-object p1

    .line 83
    :cond_3
    const-string p1, "null"

    .line 84
    .line 85
    invoke-virtual {p0, p1, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 86
    .line 87
    .line 88
    sget-object p1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 89
    .line 90
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 91
    .line 92
    return-object p1

    .line 93
    :cond_4
    const-string p1, "false"

    .line 94
    .line 95
    invoke-virtual {p0, p1, v1}, LB3/i;->M5(Ljava/lang/String;I)V

    .line 96
    .line 97
    .line 98
    sget-object p1, Lcom/fasterxml/jackson/core/p;->u:Lcom/fasterxml/jackson/core/p;

    .line 99
    .line 100
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 101
    .line 102
    return-object p1

    .line 103
    :cond_5
    iget-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 104
    .line 105
    iget v0, p0, Lx3/b;->q3:I

    .line 106
    .line 107
    iget v1, p0, Lx3/b;->V3:I

    .line 108
    .line 109
    invoke-virtual {p1, v0, v1}, LB3/d;->t(II)LB3/d;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    iput-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 114
    .line 115
    sget-object p1, Lcom/fasterxml/jackson/core/p;->m:Lcom/fasterxml/jackson/core/p;

    .line 116
    .line 117
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 118
    .line 119
    return-object p1

    .line 120
    :cond_6
    invoke-virtual {p0}, LB3/i;->V5()Lcom/fasterxml/jackson/core/p;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 125
    .line 126
    return-object p1

    .line 127
    :cond_7
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 128
    .line 129
    sget v2, LB3/i;->ob:I

    .line 130
    .line 131
    and-int/2addr v0, v2

    .line 132
    if-eqz v0, :cond_8

    .line 133
    .line 134
    iget p1, p0, Lx3/b;->x2:I

    .line 135
    .line 136
    sub-int/2addr p1, v1

    .line 137
    iput p1, p0, Lx3/b;->x2:I

    .line 138
    .line 139
    sget-object p1, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 140
    .line 141
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 142
    .line 143
    return-object p1

    .line 144
    :cond_8
    :goto_0
    invoke-virtual {p0, p1}, LB3/i;->F5(I)Lcom/fasterxml/jackson/core/p;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 149
    .line 150
    return-object p1

    .line 151
    :pswitch_data_0
    .packed-switch 0x30
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public R5()Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, LB3/i;->gb:I

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    const/16 v3, 0x27

    .line 8
    .line 9
    if-ge v0, v2, :cond_3

    .line 10
    .line 11
    sget-object v4, LB3/i;->tb:[I

    .line 12
    .line 13
    array-length v5, v4

    .line 14
    :cond_0
    iget-object v6, p0, LB3/i;->cb:[C

    .line 15
    .line 16
    aget-char v7, v6, v0

    .line 17
    .line 18
    if-ne v7, v3, :cond_1

    .line 19
    .line 20
    iget v2, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    add-int/lit8 v3, v0, 0x1

    .line 23
    .line 24
    iput v3, p0, Lx3/b;->x2:I

    .line 25
    .line 26
    iget-object v3, p0, LB3/i;->fb:LD3/b;

    .line 27
    .line 28
    sub-int/2addr v0, v2

    .line 29
    invoke-virtual {v3, v6, v2, v0, v1}, LD3/b;->q([CIII)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0

    .line 34
    :cond_1
    if-ge v7, v5, :cond_2

    .line 35
    .line 36
    aget v6, v4, v7

    .line 37
    .line 38
    if-eqz v6, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    mul-int/lit8 v1, v1, 0x21

    .line 42
    .line 43
    add-int/2addr v1, v7

    .line 44
    add-int/lit8 v0, v0, 0x1

    .line 45
    .line 46
    if-lt v0, v2, :cond_0

    .line 47
    .line 48
    :cond_3
    :goto_0
    iget v2, p0, Lx3/b;->x2:I

    .line 49
    .line 50
    iput v0, p0, Lx3/b;->x2:I

    .line 51
    .line 52
    invoke-virtual {p0, v2, v1, v3}, LB3/i;->U5(III)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method

.method public final S5(IIIZI)Lcom/fasterxml/jackson/core/p;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->y2:I

    .line 2
    .line 3
    const/16 v1, 0x2e

    .line 4
    .line 5
    const/16 v2, 0x39

    .line 6
    .line 7
    const/16 v3, 0x30

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    if-ne p1, v1, :cond_4

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    :goto_0
    if-lt p3, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p4, p2}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object v1, p0, LB3/i;->cb:[C

    .line 21
    .line 22
    add-int/lit8 v5, p3, 0x1

    .line 23
    .line 24
    aget-char p3, v1, p3

    .line 25
    .line 26
    if-lt p3, v3, :cond_2

    .line 27
    .line 28
    if-le p3, v2, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 32
    .line 33
    move p3, v5

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    :goto_1
    if-nez p1, :cond_3

    .line 36
    .line 37
    const-string v1, "Decimal point not followed by a digit"

    .line 38
    .line 39
    invoke-virtual {p0, p3, v1}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_3
    move v8, p3

    .line 43
    move p3, p1

    .line 44
    move p1, v8

    .line 45
    goto :goto_2

    .line 46
    :cond_4
    move v5, p3

    .line 47
    const/4 p3, 0x0

    .line 48
    :goto_2
    const/16 v1, 0x65

    .line 49
    .line 50
    if-eq p1, v1, :cond_5

    .line 51
    .line 52
    const/16 v1, 0x45

    .line 53
    .line 54
    if-ne p1, v1, :cond_c

    .line 55
    .line 56
    :cond_5
    if-lt v5, v0, :cond_6

    .line 57
    .line 58
    iput p2, p0, Lx3/b;->x2:I

    .line 59
    .line 60
    invoke-virtual {p0, p4, p2}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    return-object p1

    .line 65
    :cond_6
    iget-object p1, p0, LB3/i;->cb:[C

    .line 66
    .line 67
    add-int/lit8 v1, v5, 0x1

    .line 68
    .line 69
    aget-char v6, p1, v5

    .line 70
    .line 71
    const/16 v7, 0x2d

    .line 72
    .line 73
    if-eq v6, v7, :cond_8

    .line 74
    .line 75
    const/16 v7, 0x2b

    .line 76
    .line 77
    if-ne v6, v7, :cond_7

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_7
    move v5, v1

    .line 81
    move p1, v6

    .line 82
    goto :goto_4

    .line 83
    :cond_8
    :goto_3
    if-lt v1, v0, :cond_9

    .line 84
    .line 85
    iput p2, p0, Lx3/b;->x2:I

    .line 86
    .line 87
    invoke-virtual {p0, p4, p2}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_9
    add-int/lit8 v5, v5, 0x2

    .line 93
    .line 94
    aget-char p1, p1, v1

    .line 95
    .line 96
    :goto_4
    if-gt p1, v2, :cond_b

    .line 97
    .line 98
    if-lt p1, v3, :cond_b

    .line 99
    .line 100
    add-int/lit8 v4, v4, 0x1

    .line 101
    .line 102
    if-lt v5, v0, :cond_a

    .line 103
    .line 104
    iput p2, p0, Lx3/b;->x2:I

    .line 105
    .line 106
    invoke-virtual {p0, p4, p2}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    return-object p1

    .line 111
    :cond_a
    iget-object p1, p0, LB3/i;->cb:[C

    .line 112
    .line 113
    add-int/lit8 v1, v5, 0x1

    .line 114
    .line 115
    aget-char p1, p1, v5

    .line 116
    .line 117
    move v5, v1

    .line 118
    goto :goto_4

    .line 119
    :cond_b
    if-nez v4, :cond_c

    .line 120
    .line 121
    const-string v0, "Exponent indicator not followed by a digit"

    .line 122
    .line 123
    invoke-virtual {p0, p1, v0}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_c
    add-int/lit8 v5, v5, -0x1

    .line 127
    .line 128
    iput v5, p0, Lx3/b;->x2:I

    .line 129
    .line 130
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->m()Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_d

    .line 137
    .line 138
    invoke-virtual {p0, p1}, LB3/i;->s6(I)V

    .line 139
    .line 140
    .line 141
    :cond_d
    sub-int/2addr v5, p2

    .line 142
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 143
    .line 144
    iget-object v0, p0, LB3/i;->cb:[C

    .line 145
    .line 146
    invoke-virtual {p1, v0, p2, v5}, LF3/n;->F([CII)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, p4, p5, p3, v4}, Lx3/b;->u5(ZIII)Lcom/fasterxml/jackson/core/p;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    return-object p1
.end method

.method public T2()Lcom/fasterxml/jackson/core/j;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    const-wide/16 v3, 0x1

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-wide v1, v0, Lx3/b;->C2:J

    .line 12
    .line 13
    iget-wide v5, v0, LB3/i;->ib:J

    .line 14
    .line 15
    sub-long/2addr v5, v3

    .line 16
    add-long v11, v1, v5

    .line 17
    .line 18
    new-instance v1, Lcom/fasterxml/jackson/core/j;

    .line 19
    .line 20
    invoke-virtual/range {p0 .. p0}, Lx3/b;->R4()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v8

    .line 24
    iget v13, v0, LB3/i;->jb:I

    .line 25
    .line 26
    iget v14, v0, LB3/i;->kb:I

    .line 27
    .line 28
    const-wide/16 v9, -0x1

    .line 29
    .line 30
    move-object v7, v1

    .line 31
    invoke-direct/range {v7 .. v14}, Lcom/fasterxml/jackson/core/j;-><init>(Ljava/lang/Object;JJII)V

    .line 32
    .line 33
    .line 34
    return-object v1

    .line 35
    :cond_0
    new-instance v1, Lcom/fasterxml/jackson/core/j;

    .line 36
    .line 37
    invoke-virtual/range {p0 .. p0}, Lx3/b;->R4()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v16

    .line 41
    iget-wide v5, v0, Lx3/b;->h3:J

    .line 42
    .line 43
    sub-long v19, v5, v3

    .line 44
    .line 45
    iget v2, v0, Lx3/b;->q3:I

    .line 46
    .line 47
    iget v3, v0, Lx3/b;->V3:I

    .line 48
    .line 49
    const-wide/16 v17, -0x1

    .line 50
    .line 51
    move-object v15, v1

    .line 52
    move/from16 v21, v2

    .line 53
    .line 54
    move/from16 v22, v3

    .line 55
    .line 56
    invoke-direct/range {v15 .. v22}, Lcom/fasterxml/jackson/core/j;-><init>(Ljava/lang/Object;JJII)V

    .line 57
    .line 58
    .line 59
    return-object v1
.end method

.method public final T5()Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, LB3/i;->gb:I

    .line 4
    .line 5
    sget-object v2, LB3/i;->tb:[I

    .line 6
    .line 7
    :goto_0
    iget v3, p0, Lx3/b;->y2:I

    .line 8
    .line 9
    const/16 v4, 0x22

    .line 10
    .line 11
    if-ge v0, v3, :cond_1

    .line 12
    .line 13
    iget-object v3, p0, LB3/i;->cb:[C

    .line 14
    .line 15
    aget-char v5, v3, v0

    .line 16
    .line 17
    array-length v6, v2

    .line 18
    if-ge v5, v6, :cond_0

    .line 19
    .line 20
    aget v6, v2, v5

    .line 21
    .line 22
    if-eqz v6, :cond_0

    .line 23
    .line 24
    if-ne v5, v4, :cond_1

    .line 25
    .line 26
    iget v2, p0, Lx3/b;->x2:I

    .line 27
    .line 28
    add-int/lit8 v4, v0, 0x1

    .line 29
    .line 30
    iput v4, p0, Lx3/b;->x2:I

    .line 31
    .line 32
    iget-object v4, p0, LB3/i;->fb:LD3/b;

    .line 33
    .line 34
    sub-int/2addr v0, v2

    .line 35
    invoke-virtual {v4, v3, v2, v0, v1}, LD3/b;->q([CIII)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    :cond_0
    mul-int/lit8 v1, v1, 0x21

    .line 41
    .line 42
    add-int/2addr v1, v5

    .line 43
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget v2, p0, Lx3/b;->x2:I

    .line 47
    .line 48
    iput v0, p0, Lx3/b;->x2:I

    .line 49
    .line 50
    invoke-virtual {p0, v2, v1, v4}, LB3/i;->U5(III)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0
.end method

.method public U3(Ljava/io/Writer;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->y2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->x2:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    const/4 v2, 0x1

    .line 7
    if-ge v0, v2, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_0
    iget-object v2, p0, LB3/i;->cb:[C

    .line 12
    .line 13
    invoke-virtual {p1, v2, v1, v0}, Ljava/io/Writer;->write([CII)V

    .line 14
    .line 15
    .line 16
    return v0
.end method

.method public final U5(III)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 2
    .line 3
    iget-object v1, p0, LB3/i;->cb:[C

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    sub-int/2addr v2, p1

    .line 8
    invoke-virtual {v0, v1, p1, v2}, LF3/n;->F([CII)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 12
    .line 13
    invoke-virtual {p1}, LF3/n;->v()[C

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 18
    .line 19
    invoke-virtual {v0}, LF3/n;->w()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    :goto_0
    iget v1, p0, Lx3/b;->x2:I

    .line 24
    .line 25
    iget v2, p0, Lx3/b;->y2:I

    .line 26
    .line 27
    if-lt v1, v2, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    const-string v1, " in field name"

    .line 36
    .line 37
    sget-object v2, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    invoke-virtual {p0, v1, v2}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    iget-object v1, p0, LB3/i;->cb:[C

    .line 43
    .line 44
    iget v2, p0, Lx3/b;->x2:I

    .line 45
    .line 46
    add-int/lit8 v3, v2, 0x1

    .line 47
    .line 48
    iput v3, p0, Lx3/b;->x2:I

    .line 49
    .line 50
    aget-char v1, v1, v2

    .line 51
    .line 52
    const/16 v2, 0x5c

    .line 53
    .line 54
    if-gt v1, v2, :cond_3

    .line 55
    .line 56
    if-ne v1, v2, :cond_1

    .line 57
    .line 58
    invoke-virtual {p0}, LB3/i;->N4()C

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    if-gt v1, p3, :cond_3

    .line 64
    .line 65
    if-ne v1, p3, :cond_2

    .line 66
    .line 67
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 68
    .line 69
    invoke-virtual {p1, v0}, LF3/n;->J(I)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 73
    .line 74
    invoke-virtual {p1}, LF3/n;->x()[C

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    invoke-virtual {p1}, LF3/n;->y()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {p1}, LF3/n;->K()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    iget-object v1, p0, LB3/i;->fb:LD3/b;

    .line 87
    .line 88
    invoke-virtual {v1, p3, v0, p1, p2}, LD3/b;->q([CIII)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    return-object p1

    .line 93
    :cond_2
    const/16 v2, 0x20

    .line 94
    .line 95
    if-ge v1, v2, :cond_3

    .line 96
    .line 97
    const-string v2, "name"

    .line 98
    .line 99
    invoke-virtual {p0, v1, v2}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :cond_3
    :goto_1
    mul-int/lit8 p2, p2, 0x21

    .line 103
    .line 104
    add-int/2addr p2, v1

    .line 105
    add-int/lit8 v2, v0, 0x1

    .line 106
    .line 107
    aput-char v1, p1, v0

    .line 108
    .line 109
    array-length v0, p1

    .line 110
    if-lt v2, v0, :cond_4

    .line 111
    .line 112
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 113
    .line 114
    invoke-virtual {p1}, LF3/n;->s()[C

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const/4 v0, 0x0

    .line 119
    goto :goto_0

    .line 120
    :cond_4
    move v0, v2

    .line 121
    goto :goto_0
.end method

.method public final V5()Lcom/fasterxml/jackson/core/p;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v3, v0, -0x1

    .line 4
    .line 5
    iget v1, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v2, v3}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0

    .line 15
    :cond_0
    iget-object v4, p0, LB3/i;->cb:[C

    .line 16
    .line 17
    add-int/lit8 v5, v0, 0x1

    .line 18
    .line 19
    aget-char v0, v4, v0

    .line 20
    .line 21
    const/16 v4, 0x39

    .line 22
    .line 23
    if-gt v0, v4, :cond_9

    .line 24
    .line 25
    const/16 v6, 0x30

    .line 26
    .line 27
    if-ge v0, v6, :cond_1

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_1
    if-ne v0, v6, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0, v2, v3}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0

    .line 37
    :cond_2
    const/4 v0, 0x1

    .line 38
    :goto_0
    if-lt v5, v1, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0, v2, v3}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0

    .line 45
    :cond_3
    iget-object v7, p0, LB3/i;->cb:[C

    .line 46
    .line 47
    add-int/lit8 v8, v5, 0x1

    .line 48
    .line 49
    aget-char v7, v7, v5

    .line 50
    .line 51
    if-lt v7, v6, :cond_5

    .line 52
    .line 53
    if-le v7, v4, :cond_4

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    move v5, v8

    .line 59
    goto :goto_0

    .line 60
    :cond_5
    :goto_1
    const/16 v1, 0x2e

    .line 61
    .line 62
    if-eq v7, v1, :cond_8

    .line 63
    .line 64
    const/16 v1, 0x65

    .line 65
    .line 66
    if-eq v7, v1, :cond_8

    .line 67
    .line 68
    const/16 v1, 0x45

    .line 69
    .line 70
    if-ne v7, v1, :cond_6

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_6
    iput v5, p0, Lx3/b;->x2:I

    .line 74
    .line 75
    iget-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/o;->m()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_7

    .line 82
    .line 83
    invoke-virtual {p0, v7}, LB3/i;->s6(I)V

    .line 84
    .line 85
    .line 86
    :cond_7
    sub-int/2addr v5, v3

    .line 87
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 88
    .line 89
    iget-object v4, p0, LB3/i;->cb:[C

    .line 90
    .line 91
    invoke-virtual {v1, v4, v3, v5}, LF3/n;->F([CII)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, v2, v0}, Lx3/b;->v5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    return-object v0

    .line 99
    :cond_8
    :goto_2
    iput v8, p0, Lx3/b;->x2:I

    .line 100
    .line 101
    const/4 v5, 0x1

    .line 102
    move-object v1, p0

    .line 103
    move v2, v7

    .line 104
    move v4, v8

    .line 105
    move v6, v0

    .line 106
    invoke-virtual/range {v1 .. v6}, LB3/i;->S5(IIIZI)Lcom/fasterxml/jackson/core/p;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    return-object v0

    .line 111
    :cond_9
    :goto_3
    iput v5, p0, Lx3/b;->x2:I

    .line 112
    .line 113
    invoke-virtual {p0, v0, v2}, LB3/i;->C5(IZ)Lcom/fasterxml/jackson/core/p;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    return-object v0
.end method

.method public W3(Lcom/fasterxml/jackson/core/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB3/i;->eb:Lcom/fasterxml/jackson/core/s;

    .line 2
    .line 3
    return-void
.end method

.method public final W5(ZI)Lcom/fasterxml/jackson/core/p;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    add-int/lit8 p2, p2, 0x1

    .line 4
    .line 5
    :cond_0
    iput p2, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {p2}, LF3/n;->n()[C

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/16 v0, 0x2d

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    aput-char v0, p2, v1

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v3, 0x0

    .line 24
    :goto_0
    iget v4, p0, Lx3/b;->x2:I

    .line 25
    .line 26
    iget v5, p0, Lx3/b;->y2:I

    .line 27
    .line 28
    if-ge v4, v5, :cond_2

    .line 29
    .line 30
    iget-object v5, p0, LB3/i;->cb:[C

    .line 31
    .line 32
    add-int/lit8 v6, v4, 0x1

    .line 33
    .line 34
    iput v6, p0, Lx3/b;->x2:I

    .line 35
    .line 36
    aget-char v4, v5, v4

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    const-string v4, "No digit following minus sign"

    .line 40
    .line 41
    sget-object v5, Lcom/fasterxml/jackson/core/p;->r:Lcom/fasterxml/jackson/core/p;

    .line 42
    .line 43
    invoke-virtual {p0, v4, v5}, LB3/i;->u6(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)C

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    :goto_1
    const/16 v5, 0x30

    .line 48
    .line 49
    if-ne v4, v5, :cond_3

    .line 50
    .line 51
    invoke-virtual {p0}, LB3/i;->r6()C

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    :cond_3
    const/4 v6, 0x0

    .line 56
    :goto_2
    const/16 v7, 0x39

    .line 57
    .line 58
    if-lt v4, v5, :cond_6

    .line 59
    .line 60
    if-gt v4, v7, :cond_6

    .line 61
    .line 62
    add-int/lit8 v6, v6, 0x1

    .line 63
    .line 64
    array-length v8, p2

    .line 65
    if-lt v3, v8, :cond_4

    .line 66
    .line 67
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 68
    .line 69
    invoke-virtual {p2}, LF3/n;->s()[C

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    const/4 v3, 0x0

    .line 74
    :cond_4
    add-int/lit8 v8, v3, 0x1

    .line 75
    .line 76
    aput-char v4, p2, v3

    .line 77
    .line 78
    iget v3, p0, Lx3/b;->x2:I

    .line 79
    .line 80
    iget v4, p0, Lx3/b;->y2:I

    .line 81
    .line 82
    if-lt v3, v4, :cond_5

    .line 83
    .line 84
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-nez v3, :cond_5

    .line 89
    .line 90
    move v3, v8

    .line 91
    const/4 v4, 0x0

    .line 92
    const/4 v8, 0x1

    .line 93
    goto :goto_3

    .line 94
    :cond_5
    iget-object v3, p0, LB3/i;->cb:[C

    .line 95
    .line 96
    iget v4, p0, Lx3/b;->x2:I

    .line 97
    .line 98
    add-int/lit8 v7, v4, 0x1

    .line 99
    .line 100
    iput v7, p0, Lx3/b;->x2:I

    .line 101
    .line 102
    aget-char v4, v3, v4

    .line 103
    .line 104
    move v3, v8

    .line 105
    goto :goto_2

    .line 106
    :cond_6
    const/4 v8, 0x0

    .line 107
    :goto_3
    if-nez v6, :cond_7

    .line 108
    .line 109
    invoke-virtual {p0, v4, p1}, LB3/i;->C5(IZ)Lcom/fasterxml/jackson/core/p;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    return-object p1

    .line 114
    :cond_7
    const/16 v9, 0x2e

    .line 115
    .line 116
    if-ne v4, v9, :cond_d

    .line 117
    .line 118
    array-length v9, p2

    .line 119
    if-lt v3, v9, :cond_8

    .line 120
    .line 121
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 122
    .line 123
    invoke-virtual {p2}, LF3/n;->s()[C

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    const/4 v3, 0x0

    .line 128
    :cond_8
    add-int/lit8 v9, v3, 0x1

    .line 129
    .line 130
    aput-char v4, p2, v3

    .line 131
    .line 132
    move v3, v9

    .line 133
    const/4 v9, 0x0

    .line 134
    :goto_4
    iget v10, p0, Lx3/b;->x2:I

    .line 135
    .line 136
    iget v11, p0, Lx3/b;->y2:I

    .line 137
    .line 138
    if-lt v10, v11, :cond_9

    .line 139
    .line 140
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    if-nez v10, :cond_9

    .line 145
    .line 146
    const/4 v8, 0x1

    .line 147
    goto :goto_5

    .line 148
    :cond_9
    iget-object v4, p0, LB3/i;->cb:[C

    .line 149
    .line 150
    iget v10, p0, Lx3/b;->x2:I

    .line 151
    .line 152
    add-int/lit8 v11, v10, 0x1

    .line 153
    .line 154
    iput v11, p0, Lx3/b;->x2:I

    .line 155
    .line 156
    aget-char v4, v4, v10

    .line 157
    .line 158
    if-lt v4, v5, :cond_c

    .line 159
    .line 160
    if-le v4, v7, :cond_a

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_a
    add-int/lit8 v9, v9, 0x1

    .line 164
    .line 165
    array-length v10, p2

    .line 166
    if-lt v3, v10, :cond_b

    .line 167
    .line 168
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 169
    .line 170
    invoke-virtual {p2}, LF3/n;->s()[C

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    const/4 v3, 0x0

    .line 175
    :cond_b
    add-int/lit8 v10, v3, 0x1

    .line 176
    .line 177
    aput-char v4, p2, v3

    .line 178
    .line 179
    move v3, v10

    .line 180
    goto :goto_4

    .line 181
    :cond_c
    :goto_5
    if-nez v9, :cond_e

    .line 182
    .line 183
    const-string v10, "Decimal point not followed by a digit"

    .line 184
    .line 185
    invoke-virtual {p0, v4, v10}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 186
    .line 187
    .line 188
    goto :goto_6

    .line 189
    :cond_d
    const/4 v9, 0x0

    .line 190
    :cond_e
    :goto_6
    const/16 v10, 0x65

    .line 191
    .line 192
    if-eq v4, v10, :cond_f

    .line 193
    .line 194
    const/16 v10, 0x45

    .line 195
    .line 196
    if-ne v4, v10, :cond_19

    .line 197
    .line 198
    :cond_f
    array-length v10, p2

    .line 199
    if-lt v3, v10, :cond_10

    .line 200
    .line 201
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 202
    .line 203
    invoke-virtual {p2}, LF3/n;->s()[C

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    const/4 v3, 0x0

    .line 208
    :cond_10
    add-int/lit8 v10, v3, 0x1

    .line 209
    .line 210
    aput-char v4, p2, v3

    .line 211
    .line 212
    iget v3, p0, Lx3/b;->x2:I

    .line 213
    .line 214
    iget v4, p0, Lx3/b;->y2:I

    .line 215
    .line 216
    const-string v11, "expected a digit for number exponent"

    .line 217
    .line 218
    if-ge v3, v4, :cond_11

    .line 219
    .line 220
    iget-object v4, p0, LB3/i;->cb:[C

    .line 221
    .line 222
    add-int/lit8 v12, v3, 0x1

    .line 223
    .line 224
    iput v12, p0, Lx3/b;->x2:I

    .line 225
    .line 226
    aget-char v3, v4, v3

    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_11
    invoke-virtual {p0, v11}, LB3/i;->t6(Ljava/lang/String;)C

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    :goto_7
    if-eq v3, v0, :cond_13

    .line 234
    .line 235
    const/16 v0, 0x2b

    .line 236
    .line 237
    if-ne v3, v0, :cond_12

    .line 238
    .line 239
    goto :goto_9

    .line 240
    :cond_12
    :goto_8
    move v4, v3

    .line 241
    const/4 v0, 0x0

    .line 242
    goto :goto_b

    .line 243
    :cond_13
    :goto_9
    array-length v0, p2

    .line 244
    if-lt v10, v0, :cond_14

    .line 245
    .line 246
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 247
    .line 248
    invoke-virtual {p2}, LF3/n;->s()[C

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    const/4 v10, 0x0

    .line 253
    :cond_14
    add-int/lit8 v0, v10, 0x1

    .line 254
    .line 255
    aput-char v3, p2, v10

    .line 256
    .line 257
    iget v3, p0, Lx3/b;->x2:I

    .line 258
    .line 259
    iget v4, p0, Lx3/b;->y2:I

    .line 260
    .line 261
    if-ge v3, v4, :cond_15

    .line 262
    .line 263
    iget-object v4, p0, LB3/i;->cb:[C

    .line 264
    .line 265
    add-int/lit8 v10, v3, 0x1

    .line 266
    .line 267
    iput v10, p0, Lx3/b;->x2:I

    .line 268
    .line 269
    aget-char v3, v4, v3

    .line 270
    .line 271
    goto :goto_a

    .line 272
    :cond_15
    invoke-virtual {p0, v11}, LB3/i;->t6(Ljava/lang/String;)C

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    :goto_a
    move v10, v0

    .line 277
    goto :goto_8

    .line 278
    :goto_b
    if-gt v4, v7, :cond_18

    .line 279
    .line 280
    if-lt v4, v5, :cond_18

    .line 281
    .line 282
    add-int/lit8 v0, v0, 0x1

    .line 283
    .line 284
    array-length v3, p2

    .line 285
    if-lt v10, v3, :cond_16

    .line 286
    .line 287
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 288
    .line 289
    invoke-virtual {p2}, LF3/n;->s()[C

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    const/4 v10, 0x0

    .line 294
    :cond_16
    add-int/lit8 v3, v10, 0x1

    .line 295
    .line 296
    aput-char v4, p2, v10

    .line 297
    .line 298
    iget v10, p0, Lx3/b;->x2:I

    .line 299
    .line 300
    iget v11, p0, Lx3/b;->y2:I

    .line 301
    .line 302
    if-lt v10, v11, :cond_17

    .line 303
    .line 304
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 305
    .line 306
    .line 307
    move-result v10

    .line 308
    if-nez v10, :cond_17

    .line 309
    .line 310
    move v1, v0

    .line 311
    const/4 v8, 0x1

    .line 312
    goto :goto_c

    .line 313
    :cond_17
    iget-object v4, p0, LB3/i;->cb:[C

    .line 314
    .line 315
    iget v10, p0, Lx3/b;->x2:I

    .line 316
    .line 317
    add-int/lit8 v11, v10, 0x1

    .line 318
    .line 319
    iput v11, p0, Lx3/b;->x2:I

    .line 320
    .line 321
    aget-char v4, v4, v10

    .line 322
    .line 323
    move v10, v3

    .line 324
    goto :goto_b

    .line 325
    :cond_18
    move v1, v0

    .line 326
    move v3, v10

    .line 327
    :goto_c
    if-nez v1, :cond_19

    .line 328
    .line 329
    const-string p2, "Exponent indicator not followed by a digit"

    .line 330
    .line 331
    invoke-virtual {p0, v4, p2}, Lx3/c;->I4(ILjava/lang/String;)V

    .line 332
    .line 333
    .line 334
    :cond_19
    if-nez v8, :cond_1a

    .line 335
    .line 336
    iget p2, p0, Lx3/b;->x2:I

    .line 337
    .line 338
    sub-int/2addr p2, v2

    .line 339
    iput p2, p0, Lx3/b;->x2:I

    .line 340
    .line 341
    iget-object p2, p0, Lx3/b;->b4:LB3/d;

    .line 342
    .line 343
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/o;->m()Z

    .line 344
    .line 345
    .line 346
    move-result p2

    .line 347
    if-eqz p2, :cond_1a

    .line 348
    .line 349
    invoke-virtual {p0, v4}, LB3/i;->s6(I)V

    .line 350
    .line 351
    .line 352
    :cond_1a
    iget-object p2, p0, Lx3/b;->I4:LF3/n;

    .line 353
    .line 354
    invoke-virtual {p2, v3}, LF3/n;->J(I)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {p0, p1, v6, v9, v1}, Lx3/b;->s5(ZIII)Lcom/fasterxml/jackson/core/p;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    return-object p1
.end method

.method public final X5(I)Lcom/fasterxml/jackson/core/p;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v3, v0, -0x1

    .line 4
    .line 5
    iget v1, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/16 v4, 0x30

    .line 9
    .line 10
    if-ne p1, v4, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v2, v3}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    const/4 p1, 0x1

    .line 18
    const/4 v6, 0x1

    .line 19
    :goto_0
    if-lt v0, v1, :cond_1

    .line 20
    .line 21
    iput v3, p0, Lx3/b;->x2:I

    .line 22
    .line 23
    invoke-virtual {p0, v2, v3}, LB3/i;->W5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_1
    iget-object p1, p0, LB3/i;->cb:[C

    .line 29
    .line 30
    add-int/lit8 v5, v0, 0x1

    .line 31
    .line 32
    aget-char p1, p1, v0

    .line 33
    .line 34
    if-lt p1, v4, :cond_3

    .line 35
    .line 36
    const/16 v7, 0x39

    .line 37
    .line 38
    if-le p1, v7, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 42
    .line 43
    move v0, v5

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    :goto_1
    const/16 v1, 0x2e

    .line 46
    .line 47
    if-eq p1, v1, :cond_6

    .line 48
    .line 49
    const/16 v1, 0x65

    .line 50
    .line 51
    if-eq p1, v1, :cond_6

    .line 52
    .line 53
    const/16 v1, 0x45

    .line 54
    .line 55
    if-ne p1, v1, :cond_4

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_4
    iput v0, p0, Lx3/b;->x2:I

    .line 59
    .line 60
    iget-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 61
    .line 62
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/o;->m()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_5

    .line 67
    .line 68
    invoke-virtual {p0, p1}, LB3/i;->s6(I)V

    .line 69
    .line 70
    .line 71
    :cond_5
    sub-int/2addr v0, v3

    .line 72
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 73
    .line 74
    iget-object v1, p0, LB3/i;->cb:[C

    .line 75
    .line 76
    invoke-virtual {p1, v1, v3, v0}, LF3/n;->F([CII)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v2, v6}, Lx3/b;->v5(ZI)Lcom/fasterxml/jackson/core/p;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    return-object p1

    .line 84
    :cond_6
    :goto_2
    iput v5, p0, Lx3/b;->x2:I

    .line 85
    .line 86
    const/4 v0, 0x0

    .line 87
    move-object v1, p0

    .line 88
    move v2, p1

    .line 89
    move v4, v5

    .line 90
    move v5, v0

    .line 91
    invoke-virtual/range {v1 .. v6}, LB3/i;->S5(IIIZI)Lcom/fasterxml/jackson/core/p;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    return-object p1
.end method

.method public Y4()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lx3/b;->Y4()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LB3/i;->fb:LD3/b;

    .line 5
    .line 6
    invoke-virtual {v0}, LD3/b;->x()V

    .line 7
    .line 8
    .line 9
    iget-boolean v0, p0, LB3/i;->db:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LB3/i;->cb:[C

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-object v1, p0, LB3/i;->cb:[C

    .line 19
    .line 20
    iget-object v1, p0, Lx3/b;->p2:LA3/d;

    .line 21
    .line 22
    invoke-virtual {v1, v0}, LA3/d;->v([C)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public Y5(Lcom/fasterxml/jackson/core/a;Ljava/io/OutputStream;[B)I
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    array-length v4, v3

    .line 10
    const/4 v5, 0x3

    .line 11
    sub-int/2addr v4, v5

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v8, 0x0

    .line 15
    :goto_0
    iget v9, v0, Lx3/b;->x2:I

    .line 16
    .line 17
    iget v10, v0, Lx3/b;->y2:I

    .line 18
    .line 19
    if-lt v9, v10, :cond_0

    .line 20
    .line 21
    invoke-virtual/range {p0 .. p0}, LB3/i;->J5()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v9, v0, LB3/i;->cb:[C

    .line 25
    .line 26
    iget v10, v0, Lx3/b;->x2:I

    .line 27
    .line 28
    add-int/lit8 v11, v10, 0x1

    .line 29
    .line 30
    iput v11, v0, Lx3/b;->x2:I

    .line 31
    .line 32
    aget-char v9, v9, v10

    .line 33
    .line 34
    const/16 v10, 0x20

    .line 35
    .line 36
    if-le v9, v10, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1, v9}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 39
    .line 40
    .line 41
    move-result v10

    .line 42
    const/16 v11, 0x22

    .line 43
    .line 44
    if-gez v10, :cond_3

    .line 45
    .line 46
    if-ne v9, v11, :cond_1

    .line 47
    .line 48
    goto/16 :goto_2

    .line 49
    .line 50
    :cond_1
    invoke-virtual {v0, v1, v9, v6}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 51
    .line 52
    .line 53
    move-result v10

    .line 54
    if-gez v10, :cond_3

    .line 55
    .line 56
    :cond_2
    const/4 v11, 0x3

    .line 57
    goto/16 :goto_4

    .line 58
    .line 59
    :cond_3
    if-le v7, v4, :cond_4

    .line 60
    .line 61
    add-int/2addr v8, v7

    .line 62
    invoke-virtual {v2, v3, v6, v7}, Ljava/io/OutputStream;->write([BII)V

    .line 63
    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    :cond_4
    iget v9, v0, Lx3/b;->x2:I

    .line 67
    .line 68
    iget v12, v0, Lx3/b;->y2:I

    .line 69
    .line 70
    if-lt v9, v12, :cond_5

    .line 71
    .line 72
    invoke-virtual/range {p0 .. p0}, LB3/i;->J5()V

    .line 73
    .line 74
    .line 75
    :cond_5
    iget-object v9, v0, LB3/i;->cb:[C

    .line 76
    .line 77
    iget v12, v0, Lx3/b;->x2:I

    .line 78
    .line 79
    add-int/lit8 v13, v12, 0x1

    .line 80
    .line 81
    iput v13, v0, Lx3/b;->x2:I

    .line 82
    .line 83
    aget-char v9, v9, v12

    .line 84
    .line 85
    invoke-virtual {v1, v9}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 86
    .line 87
    .line 88
    move-result v12

    .line 89
    const/4 v13, 0x1

    .line 90
    if-gez v12, :cond_6

    .line 91
    .line 92
    invoke-virtual {v0, v1, v9, v13}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 93
    .line 94
    .line 95
    move-result v12

    .line 96
    :cond_6
    shl-int/lit8 v9, v10, 0x6

    .line 97
    .line 98
    or-int/2addr v9, v12

    .line 99
    iget v10, v0, Lx3/b;->x2:I

    .line 100
    .line 101
    iget v12, v0, Lx3/b;->y2:I

    .line 102
    .line 103
    if-lt v10, v12, :cond_7

    .line 104
    .line 105
    invoke-virtual/range {p0 .. p0}, LB3/i;->J5()V

    .line 106
    .line 107
    .line 108
    :cond_7
    iget-object v10, v0, LB3/i;->cb:[C

    .line 109
    .line 110
    iget v12, v0, Lx3/b;->x2:I

    .line 111
    .line 112
    add-int/lit8 v14, v12, 0x1

    .line 113
    .line 114
    iput v14, v0, Lx3/b;->x2:I

    .line 115
    .line 116
    aget-char v10, v10, v12

    .line 117
    .line 118
    invoke-virtual {v1, v10}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 119
    .line 120
    .line 121
    move-result v12

    .line 122
    const/4 v14, -0x2

    .line 123
    const/4 v15, 0x2

    .line 124
    if-gez v12, :cond_e

    .line 125
    .line 126
    if-eq v12, v14, :cond_a

    .line 127
    .line 128
    if-ne v10, v11, :cond_9

    .line 129
    .line 130
    shr-int/lit8 v4, v9, 0x4

    .line 131
    .line 132
    add-int/lit8 v5, v7, 0x1

    .line 133
    .line 134
    int-to-byte v4, v4

    .line 135
    aput-byte v4, v3, v7

    .line 136
    .line 137
    invoke-virtual/range {p1 .. p1}, Lcom/fasterxml/jackson/core/a;->w()Z

    .line 138
    .line 139
    .line 140
    move-result v4

    .line 141
    if-eqz v4, :cond_8

    .line 142
    .line 143
    iget v4, v0, Lx3/b;->x2:I

    .line 144
    .line 145
    sub-int/2addr v4, v13

    .line 146
    iput v4, v0, Lx3/b;->x2:I

    .line 147
    .line 148
    invoke-virtual/range {p0 .. p1}, Lx3/b;->S4(Lcom/fasterxml/jackson/core/a;)V

    .line 149
    .line 150
    .line 151
    :cond_8
    move v7, v5

    .line 152
    goto/16 :goto_2

    .line 153
    .line 154
    :cond_9
    invoke-virtual {v0, v1, v10, v15}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 155
    .line 156
    .line 157
    move-result v12

    .line 158
    :cond_a
    if-ne v12, v14, :cond_e

    .line 159
    .line 160
    iget v10, v0, Lx3/b;->x2:I

    .line 161
    .line 162
    iget v11, v0, Lx3/b;->y2:I

    .line 163
    .line 164
    if-lt v10, v11, :cond_b

    .line 165
    .line 166
    invoke-virtual/range {p0 .. p0}, LB3/i;->J5()V

    .line 167
    .line 168
    .line 169
    :cond_b
    iget-object v10, v0, LB3/i;->cb:[C

    .line 170
    .line 171
    iget v11, v0, Lx3/b;->x2:I

    .line 172
    .line 173
    add-int/lit8 v12, v11, 0x1

    .line 174
    .line 175
    iput v12, v0, Lx3/b;->x2:I

    .line 176
    .line 177
    aget-char v10, v10, v11

    .line 178
    .line 179
    invoke-virtual {v1, v10}, Lcom/fasterxml/jackson/core/a;->x(C)Z

    .line 180
    .line 181
    .line 182
    move-result v11

    .line 183
    if-nez v11, :cond_d

    .line 184
    .line 185
    invoke-virtual {v0, v1, v10, v5}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 186
    .line 187
    .line 188
    move-result v11

    .line 189
    if-ne v11, v14, :cond_c

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_c
    new-instance v2, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    const-string v3, "expected padding character \'"

    .line 198
    .line 199
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual/range {p1 .. p1}, Lcom/fasterxml/jackson/core/a;->u()C

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    const-string v3, "\'"

    .line 210
    .line 211
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {v0, v1, v10, v5, v2}, Lx3/b;->r5(Lcom/fasterxml/jackson/core/a;IILjava/lang/String;)Ljava/lang/IllegalArgumentException;

    .line 219
    .line 220
    .line 221
    move-result-object v1

    .line 222
    throw v1

    .line 223
    :cond_d
    :goto_1
    shr-int/lit8 v9, v9, 0x4

    .line 224
    .line 225
    add-int/lit8 v10, v7, 0x1

    .line 226
    .line 227
    int-to-byte v9, v9

    .line 228
    aput-byte v9, v3, v7

    .line 229
    .line 230
    move v7, v10

    .line 231
    goto/16 :goto_0

    .line 232
    .line 233
    :cond_e
    shl-int/lit8 v9, v9, 0x6

    .line 234
    .line 235
    or-int/2addr v9, v12

    .line 236
    iget v10, v0, Lx3/b;->x2:I

    .line 237
    .line 238
    iget v12, v0, Lx3/b;->y2:I

    .line 239
    .line 240
    if-lt v10, v12, :cond_f

    .line 241
    .line 242
    invoke-virtual/range {p0 .. p0}, LB3/i;->J5()V

    .line 243
    .line 244
    .line 245
    :cond_f
    iget-object v10, v0, LB3/i;->cb:[C

    .line 246
    .line 247
    iget v12, v0, Lx3/b;->x2:I

    .line 248
    .line 249
    add-int/lit8 v5, v12, 0x1

    .line 250
    .line 251
    iput v5, v0, Lx3/b;->x2:I

    .line 252
    .line 253
    aget-char v5, v10, v12

    .line 254
    .line 255
    invoke-virtual {v1, v5}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 256
    .line 257
    .line 258
    move-result v10

    .line 259
    if-gez v10, :cond_14

    .line 260
    .line 261
    if-eq v10, v14, :cond_13

    .line 262
    .line 263
    if-ne v5, v11, :cond_12

    .line 264
    .line 265
    shr-int/lit8 v4, v9, 0x2

    .line 266
    .line 267
    add-int/lit8 v5, v7, 0x1

    .line 268
    .line 269
    shr-int/lit8 v9, v9, 0xa

    .line 270
    .line 271
    int-to-byte v9, v9

    .line 272
    aput-byte v9, v3, v7

    .line 273
    .line 274
    add-int/2addr v7, v15

    .line 275
    int-to-byte v4, v4

    .line 276
    aput-byte v4, v3, v5

    .line 277
    .line 278
    invoke-virtual/range {p1 .. p1}, Lcom/fasterxml/jackson/core/a;->w()Z

    .line 279
    .line 280
    .line 281
    move-result v4

    .line 282
    if-eqz v4, :cond_10

    .line 283
    .line 284
    iget v4, v0, Lx3/b;->x2:I

    .line 285
    .line 286
    sub-int/2addr v4, v13

    .line 287
    iput v4, v0, Lx3/b;->x2:I

    .line 288
    .line 289
    invoke-virtual/range {p0 .. p1}, Lx3/b;->S4(Lcom/fasterxml/jackson/core/a;)V

    .line 290
    .line 291
    .line 292
    :cond_10
    :goto_2
    iput-boolean v6, v0, LB3/i;->hb:Z

    .line 293
    .line 294
    if-lez v7, :cond_11

    .line 295
    .line 296
    add-int/2addr v8, v7

    .line 297
    invoke-virtual {v2, v3, v6, v7}, Ljava/io/OutputStream;->write([BII)V

    .line 298
    .line 299
    .line 300
    :cond_11
    return v8

    .line 301
    :cond_12
    const/4 v11, 0x3

    .line 302
    invoke-virtual {v0, v1, v5, v11}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 303
    .line 304
    .line 305
    move-result v10

    .line 306
    goto :goto_3

    .line 307
    :cond_13
    const/4 v11, 0x3

    .line 308
    :goto_3
    if-ne v10, v14, :cond_15

    .line 309
    .line 310
    shr-int/lit8 v5, v9, 0x2

    .line 311
    .line 312
    add-int/lit8 v10, v7, 0x1

    .line 313
    .line 314
    shr-int/lit8 v9, v9, 0xa

    .line 315
    .line 316
    int-to-byte v9, v9

    .line 317
    aput-byte v9, v3, v7

    .line 318
    .line 319
    add-int/lit8 v7, v7, 0x2

    .line 320
    .line 321
    int-to-byte v5, v5

    .line 322
    aput-byte v5, v3, v10

    .line 323
    .line 324
    :goto_4
    const/4 v5, 0x3

    .line 325
    goto/16 :goto_0

    .line 326
    .line 327
    :cond_14
    const/4 v11, 0x3

    .line 328
    :cond_15
    shl-int/lit8 v5, v9, 0x6

    .line 329
    .line 330
    or-int/2addr v5, v10

    .line 331
    add-int/lit8 v9, v7, 0x1

    .line 332
    .line 333
    shr-int/lit8 v10, v5, 0x10

    .line 334
    .line 335
    int-to-byte v10, v10

    .line 336
    aput-byte v10, v3, v7

    .line 337
    .line 338
    add-int/lit8 v10, v7, 0x2

    .line 339
    .line 340
    shr-int/lit8 v12, v5, 0x8

    .line 341
    .line 342
    int-to-byte v12, v12

    .line 343
    aput-byte v12, v3, v9

    .line 344
    .line 345
    add-int/lit8 v7, v7, 0x3

    .line 346
    .line 347
    int-to-byte v5, v5

    .line 348
    aput-byte v5, v3, v10

    .line 349
    .line 350
    goto :goto_4
.end method

.method public Z5(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lx3/b;->c5()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, v0}, LB3/i;->a6(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public a6(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget p1, p0, Lx3/b;->x2:I

    .line 7
    .line 8
    iget v1, p0, Lx3/b;->y2:I

    .line 9
    .line 10
    if-lt p1, v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_3

    .line 17
    .line 18
    :cond_1
    iget-object p1, p0, LB3/i;->cb:[C

    .line 19
    .line 20
    iget v1, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    aget-char p1, p1, v1

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget v1, p0, Lx3/b;->x2:I

    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    iput v1, p0, Lx3/b;->x2:I

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    const/16 v1, 0x100

    .line 45
    .line 46
    if-lt p1, v1, :cond_0

    .line 47
    .line 48
    const-string p1, "..."

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    :cond_3
    :goto_0
    const-string p1, "Unrecognized token \'%s\': was expecting %s"

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0, p2}, Lx3/c;->p4(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final b6()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v1, "Unexpected end-of-input within/between "

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/o;->q()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, " entries"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/l;->j(Ljava/lang/String;)Lcom/fasterxml/jackson/core/k;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    throw v0

    .line 47
    :cond_2
    :goto_1
    iget-object v0, p0, LB3/i;->cb:[C

    .line 48
    .line 49
    iget v1, p0, Lx3/b;->x2:I

    .line 50
    .line 51
    add-int/lit8 v2, v1, 0x1

    .line 52
    .line 53
    iput v2, p0, Lx3/b;->x2:I

    .line 54
    .line 55
    aget-char v0, v0, v1

    .line 56
    .line 57
    const/16 v1, 0x20

    .line 58
    .line 59
    if-le v0, v1, :cond_5

    .line 60
    .line 61
    const/16 v1, 0x2f

    .line 62
    .line 63
    if-ne v0, v1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0}, LB3/i;->i6()V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const/16 v1, 0x23

    .line 70
    .line 71
    if-ne v0, v1, :cond_4

    .line 72
    .line 73
    invoke-virtual {p0}, LB3/i;->n6()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    return v0

    .line 81
    :cond_5
    if-ge v0, v1, :cond_0

    .line 82
    .line 83
    const/16 v1, 0xa

    .line 84
    .line 85
    if-ne v0, v1, :cond_6

    .line 86
    .line 87
    iget v0, p0, Lx3/b;->I2:I

    .line 88
    .line 89
    add-int/lit8 v0, v0, 0x1

    .line 90
    .line 91
    iput v0, p0, Lx3/b;->I2:I

    .line 92
    .line 93
    iput v2, p0, Lx3/b;->V2:I

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_6
    const/16 v1, 0xd

    .line 97
    .line 98
    if-ne v0, v1, :cond_7

    .line 99
    .line 100
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 101
    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_7
    const/16 v1, 0x9

    .line 105
    .line 106
    if-eq v0, v1, :cond_0

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 109
    .line 110
    .line 111
    goto :goto_0
.end method

.method public final c6()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    :cond_1
    iget-object v0, p0, LB3/i;->cb:[C

    .line 14
    .line 15
    iget v1, p0, Lx3/b;->x2:I

    .line 16
    .line 17
    add-int/lit8 v2, v1, 0x1

    .line 18
    .line 19
    iput v2, p0, Lx3/b;->x2:I

    .line 20
    .line 21
    aget-char v0, v0, v1

    .line 22
    .line 23
    const/16 v1, 0x2a

    .line 24
    .line 25
    if-gt v0, v1, :cond_0

    .line 26
    .line 27
    if-ne v0, v1, :cond_4

    .line 28
    .line 29
    iget v0, p0, Lx3/b;->y2:I

    .line 30
    .line 31
    if-lt v2, v0, :cond_3

    .line 32
    .line 33
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_3

    .line 38
    .line 39
    :cond_2
    const-string v0, " in a comment"

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-virtual {p0, v0, v1}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_3
    iget-object v0, p0, LB3/i;->cb:[C

    .line 47
    .line 48
    iget v1, p0, Lx3/b;->x2:I

    .line 49
    .line 50
    aget-char v0, v0, v1

    .line 51
    .line 52
    const/16 v2, 0x2f

    .line 53
    .line 54
    if-ne v0, v2, :cond_0

    .line 55
    .line 56
    add-int/lit8 v1, v1, 0x1

    .line 57
    .line 58
    iput v1, p0, Lx3/b;->x2:I

    .line 59
    .line 60
    return-void

    .line 61
    :cond_4
    const/16 v1, 0x20

    .line 62
    .line 63
    if-ge v0, v1, :cond_0

    .line 64
    .line 65
    const/16 v1, 0xa

    .line 66
    .line 67
    if-ne v0, v1, :cond_5

    .line 68
    .line 69
    iget v0, p0, Lx3/b;->I2:I

    .line 70
    .line 71
    add-int/lit8 v0, v0, 0x1

    .line 72
    .line 73
    iput v0, p0, Lx3/b;->I2:I

    .line 74
    .line 75
    iput v2, p0, Lx3/b;->V2:I

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_5
    const/16 v1, 0xd

    .line 79
    .line 80
    if-ne v0, v1, :cond_6

    .line 81
    .line 82
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_6
    const/16 v1, 0x9

    .line 87
    .line 88
    if-eq v0, v1, :cond_0

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 91
    .line 92
    .line 93
    goto :goto_0
.end method

.method public final d6()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LB3/i;->cb:[C

    .line 14
    .line 15
    iget v1, p0, Lx3/b;->x2:I

    .line 16
    .line 17
    aget-char v0, v0, v1

    .line 18
    .line 19
    const/16 v2, 0xa

    .line 20
    .line 21
    if-ne v0, v2, :cond_1

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    iput v1, p0, Lx3/b;->x2:I

    .line 26
    .line 27
    :cond_1
    iget v0, p0, Lx3/b;->I2:I

    .line 28
    .line 29
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    iput v0, p0, Lx3/b;->I2:I

    .line 32
    .line 33
    iget v0, p0, Lx3/b;->x2:I

    .line 34
    .line 35
    iput v0, p0, Lx3/b;->V2:I

    .line 36
    .line 37
    return-void
.end method

.method public final e6()I
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    iget v2, p0, Lx3/b;->y2:I

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-lt v1, v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v3}, LB3/i;->f6(Z)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0

    .line 15
    :cond_0
    iget-object v1, p0, LB3/i;->cb:[C

    .line 16
    .line 17
    aget-char v2, v1, v0

    .line 18
    .line 19
    const/16 v4, 0x3a

    .line 20
    .line 21
    const/16 v5, 0x9

    .line 22
    .line 23
    const/16 v6, 0x23

    .line 24
    .line 25
    const/16 v7, 0x2f

    .line 26
    .line 27
    const/16 v8, 0x20

    .line 28
    .line 29
    const/4 v9, 0x1

    .line 30
    if-ne v2, v4, :cond_8

    .line 31
    .line 32
    add-int/lit8 v2, v0, 0x1

    .line 33
    .line 34
    iput v2, p0, Lx3/b;->x2:I

    .line 35
    .line 36
    aget-char v2, v1, v2

    .line 37
    .line 38
    if-le v2, v8, :cond_3

    .line 39
    .line 40
    if-eq v2, v7, :cond_2

    .line 41
    .line 42
    if-ne v2, v6, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    add-int/lit8 v0, v0, 0x2

    .line 46
    .line 47
    iput v0, p0, Lx3/b;->x2:I

    .line 48
    .line 49
    return v2

    .line 50
    :cond_2
    :goto_0
    invoke-virtual {p0, v9}, LB3/i;->f6(Z)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    return v0

    .line 55
    :cond_3
    if-eq v2, v8, :cond_4

    .line 56
    .line 57
    if-ne v2, v5, :cond_7

    .line 58
    .line 59
    :cond_4
    add-int/lit8 v2, v0, 0x2

    .line 60
    .line 61
    iput v2, p0, Lx3/b;->x2:I

    .line 62
    .line 63
    aget-char v1, v1, v2

    .line 64
    .line 65
    if-le v1, v8, :cond_7

    .line 66
    .line 67
    if-eq v1, v7, :cond_6

    .line 68
    .line 69
    if-ne v1, v6, :cond_5

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_5
    add-int/lit8 v0, v0, 0x3

    .line 73
    .line 74
    iput v0, p0, Lx3/b;->x2:I

    .line 75
    .line 76
    return v1

    .line 77
    :cond_6
    :goto_1
    invoke-virtual {p0, v9}, LB3/i;->f6(Z)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    return v0

    .line 82
    :cond_7
    invoke-virtual {p0, v9}, LB3/i;->f6(Z)I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    return v0

    .line 87
    :cond_8
    if-eq v2, v8, :cond_9

    .line 88
    .line 89
    if-ne v2, v5, :cond_a

    .line 90
    .line 91
    :cond_9
    add-int/2addr v0, v9

    .line 92
    iput v0, p0, Lx3/b;->x2:I

    .line 93
    .line 94
    aget-char v2, v1, v0

    .line 95
    .line 96
    :cond_a
    if-ne v2, v4, :cond_12

    .line 97
    .line 98
    iget v0, p0, Lx3/b;->x2:I

    .line 99
    .line 100
    add-int/lit8 v2, v0, 0x1

    .line 101
    .line 102
    iput v2, p0, Lx3/b;->x2:I

    .line 103
    .line 104
    aget-char v2, v1, v2

    .line 105
    .line 106
    if-le v2, v8, :cond_d

    .line 107
    .line 108
    if-eq v2, v7, :cond_c

    .line 109
    .line 110
    if-ne v2, v6, :cond_b

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_b
    add-int/lit8 v0, v0, 0x2

    .line 114
    .line 115
    iput v0, p0, Lx3/b;->x2:I

    .line 116
    .line 117
    return v2

    .line 118
    :cond_c
    :goto_2
    invoke-virtual {p0, v9}, LB3/i;->f6(Z)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    return v0

    .line 123
    :cond_d
    if-eq v2, v8, :cond_e

    .line 124
    .line 125
    if-ne v2, v5, :cond_11

    .line 126
    .line 127
    :cond_e
    add-int/lit8 v2, v0, 0x2

    .line 128
    .line 129
    iput v2, p0, Lx3/b;->x2:I

    .line 130
    .line 131
    aget-char v1, v1, v2

    .line 132
    .line 133
    if-le v1, v8, :cond_11

    .line 134
    .line 135
    if-eq v1, v7, :cond_10

    .line 136
    .line 137
    if-ne v1, v6, :cond_f

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_f
    add-int/lit8 v0, v0, 0x3

    .line 141
    .line 142
    iput v0, p0, Lx3/b;->x2:I

    .line 143
    .line 144
    return v1

    .line 145
    :cond_10
    :goto_3
    invoke-virtual {p0, v9}, LB3/i;->f6(Z)I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    return v0

    .line 150
    :cond_11
    invoke-virtual {p0, v9}, LB3/i;->f6(Z)I

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    return v0

    .line 155
    :cond_12
    invoke-virtual {p0, v3}, LB3/i;->f6(Z)I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    return v0
.end method

.method public final f6(Z)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v0, " within/between "

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->q()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, " entries"

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-virtual {p0, p1, v0}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, -0x1

    .line 47
    return p1

    .line 48
    :cond_2
    :goto_1
    iget-object v0, p0, LB3/i;->cb:[C

    .line 49
    .line 50
    iget v1, p0, Lx3/b;->x2:I

    .line 51
    .line 52
    add-int/lit8 v2, v1, 0x1

    .line 53
    .line 54
    iput v2, p0, Lx3/b;->x2:I

    .line 55
    .line 56
    aget-char v0, v0, v1

    .line 57
    .line 58
    const/16 v1, 0x20

    .line 59
    .line 60
    const/4 v3, 0x1

    .line 61
    if-le v0, v1, :cond_7

    .line 62
    .line 63
    const/16 v1, 0x2f

    .line 64
    .line 65
    if-ne v0, v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, LB3/i;->i6()V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_3
    const/16 v1, 0x23

    .line 72
    .line 73
    if-ne v0, v1, :cond_4

    .line 74
    .line 75
    invoke-virtual {p0}, LB3/i;->n6()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_4

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    if-eqz p1, :cond_5

    .line 83
    .line 84
    return v0

    .line 85
    :cond_5
    const/16 p1, 0x3a

    .line 86
    .line 87
    if-eq v0, p1, :cond_6

    .line 88
    .line 89
    const-string p1, "was expecting a colon to separate field name and value"

    .line 90
    .line 91
    invoke-virtual {p0, v0, p1}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_6
    const/4 p1, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_7
    if-ge v0, v1, :cond_0

    .line 97
    .line 98
    const/16 v1, 0xa

    .line 99
    .line 100
    if-ne v0, v1, :cond_8

    .line 101
    .line 102
    iget v0, p0, Lx3/b;->I2:I

    .line 103
    .line 104
    add-int/2addr v0, v3

    .line 105
    iput v0, p0, Lx3/b;->I2:I

    .line 106
    .line 107
    iput v2, p0, Lx3/b;->V2:I

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_8
    const/16 v1, 0xd

    .line 111
    .line 112
    if-ne v0, v1, :cond_9

    .line 113
    .line 114
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_9
    const/16 v1, 0x9

    .line 119
    .line 120
    if-eq v0, v1, :cond_0

    .line 121
    .line 122
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 123
    .line 124
    .line 125
    goto :goto_0
.end method

.method public final g6(I)I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB3/i;->cb:[C

    .line 2
    .line 3
    add-int/lit8 v1, p1, 0x1

    .line 4
    .line 5
    aget-char v2, v0, p1

    .line 6
    .line 7
    const/16 v3, 0x9

    .line 8
    .line 9
    const/16 v4, 0x23

    .line 10
    .line 11
    const/16 v5, 0x2f

    .line 12
    .line 13
    const/16 v6, 0x20

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    const/16 v8, 0x3a

    .line 17
    .line 18
    if-ne v2, v8, :cond_4

    .line 19
    .line 20
    add-int/lit8 v2, p1, 0x2

    .line 21
    .line 22
    aget-char v1, v0, v1

    .line 23
    .line 24
    if-le v1, v6, :cond_0

    .line 25
    .line 26
    if-eq v1, v5, :cond_3

    .line 27
    .line 28
    if-eq v1, v4, :cond_3

    .line 29
    .line 30
    iput v2, p0, Lx3/b;->x2:I

    .line 31
    .line 32
    return v1

    .line 33
    :cond_0
    if-eq v1, v6, :cond_1

    .line 34
    .line 35
    if-ne v1, v3, :cond_3

    .line 36
    .line 37
    :cond_1
    add-int/lit8 p1, p1, 0x3

    .line 38
    .line 39
    aget-char v0, v0, v2

    .line 40
    .line 41
    if-le v0, v6, :cond_2

    .line 42
    .line 43
    if-eq v0, v5, :cond_2

    .line 44
    .line 45
    if-eq v0, v4, :cond_2

    .line 46
    .line 47
    iput p1, p0, Lx3/b;->x2:I

    .line 48
    .line 49
    return v0

    .line 50
    :cond_2
    move v2, p1

    .line 51
    :cond_3
    sub-int/2addr v2, v7

    .line 52
    iput v2, p0, Lx3/b;->x2:I

    .line 53
    .line 54
    invoke-virtual {p0, v7}, LB3/i;->f6(Z)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    return p1

    .line 59
    :cond_4
    if-eq v2, v6, :cond_5

    .line 60
    .line 61
    if-ne v2, v3, :cond_6

    .line 62
    .line 63
    :cond_5
    add-int/lit8 p1, p1, 0x2

    .line 64
    .line 65
    aget-char v2, v0, v1

    .line 66
    .line 67
    move v1, p1

    .line 68
    :cond_6
    if-ne v2, v8, :cond_7

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_7
    const/4 p1, 0x0

    .line 73
    :goto_0
    if-eqz p1, :cond_b

    .line 74
    .line 75
    add-int/lit8 v2, v1, 0x1

    .line 76
    .line 77
    aget-char v8, v0, v1

    .line 78
    .line 79
    if-le v8, v6, :cond_8

    .line 80
    .line 81
    if-eq v8, v5, :cond_9

    .line 82
    .line 83
    if-eq v8, v4, :cond_9

    .line 84
    .line 85
    iput v2, p0, Lx3/b;->x2:I

    .line 86
    .line 87
    return v8

    .line 88
    :cond_8
    if-eq v8, v6, :cond_a

    .line 89
    .line 90
    if-ne v8, v3, :cond_9

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_9
    move v1, v2

    .line 94
    goto :goto_2

    .line 95
    :cond_a
    :goto_1
    add-int/lit8 v1, v1, 0x2

    .line 96
    .line 97
    aget-char v0, v0, v2

    .line 98
    .line 99
    if-le v0, v6, :cond_b

    .line 100
    .line 101
    if-eq v0, v5, :cond_b

    .line 102
    .line 103
    if-eq v0, v4, :cond_b

    .line 104
    .line 105
    iput v1, p0, Lx3/b;->x2:I

    .line 106
    .line 107
    return v0

    .line 108
    :cond_b
    :goto_2
    sub-int/2addr v1, v7

    .line 109
    iput v1, p0, Lx3/b;->x2:I

    .line 110
    .line 111
    invoke-virtual {p0, p1}, LB3/i;->f6(Z)I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    return p1
.end method

.method public final h6(I)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x2c

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "was expecting comma to separate "

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lx3/b;->b4:LB3/d;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/o;->q()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v1, " entries"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0, p1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    :goto_0
    iget p1, p0, Lx3/b;->x2:I

    .line 37
    .line 38
    iget v0, p0, Lx3/b;->y2:I

    .line 39
    .line 40
    if-ge p1, v0, :cond_6

    .line 41
    .line 42
    iget-object v0, p0, LB3/i;->cb:[C

    .line 43
    .line 44
    add-int/lit8 v1, p1, 0x1

    .line 45
    .line 46
    iput v1, p0, Lx3/b;->x2:I

    .line 47
    .line 48
    aget-char v0, v0, p1

    .line 49
    .line 50
    const/16 v2, 0x20

    .line 51
    .line 52
    if-le v0, v2, :cond_3

    .line 53
    .line 54
    const/16 v1, 0x2f

    .line 55
    .line 56
    if-eq v0, v1, :cond_2

    .line 57
    .line 58
    const/16 v1, 0x23

    .line 59
    .line 60
    if-ne v0, v1, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    return v0

    .line 64
    :cond_2
    :goto_1
    iput p1, p0, Lx3/b;->x2:I

    .line 65
    .line 66
    invoke-virtual {p0}, LB3/i;->b6()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    return p1

    .line 71
    :cond_3
    if-ge v0, v2, :cond_0

    .line 72
    .line 73
    const/16 p1, 0xa

    .line 74
    .line 75
    if-ne v0, p1, :cond_4

    .line 76
    .line 77
    iget p1, p0, Lx3/b;->I2:I

    .line 78
    .line 79
    add-int/lit8 p1, p1, 0x1

    .line 80
    .line 81
    iput p1, p0, Lx3/b;->I2:I

    .line 82
    .line 83
    iput v1, p0, Lx3/b;->V2:I

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_4
    const/16 p1, 0xd

    .line 87
    .line 88
    if-ne v0, p1, :cond_5

    .line 89
    .line 90
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    const/16 p1, 0x9

    .line 95
    .line 96
    if-eq v0, p1, :cond_0

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_6
    invoke-virtual {p0}, LB3/i;->b6()I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    return p1
.end method

.method public i0()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LB3/i;->hb:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final i6()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 2
    .line 3
    sget v1, LB3/i;->rb:I

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    const/16 v1, 0x2f

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const-string v0, "maybe a (non-standard) comment? (not recognized as one since Feature \'ALLOW_COMMENTS\' not enabled for parser)"

    .line 11
    .line 12
    invoke-virtual {p0, v1, v0}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v0, p0, Lx3/b;->x2:I

    .line 16
    .line 17
    iget v2, p0, Lx3/b;->y2:I

    .line 18
    .line 19
    if-lt v0, v2, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const-string v0, " in a comment"

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {p0, v0, v2}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, LB3/i;->cb:[C

    .line 34
    .line 35
    iget v2, p0, Lx3/b;->x2:I

    .line 36
    .line 37
    add-int/lit8 v3, v2, 0x1

    .line 38
    .line 39
    iput v3, p0, Lx3/b;->x2:I

    .line 40
    .line 41
    aget-char v0, v0, v2

    .line 42
    .line 43
    if-ne v0, v1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, LB3/i;->j6()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/16 v1, 0x2a

    .line 50
    .line 51
    if-ne v0, v1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0}, LB3/i;->c6()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    const-string v1, "was expecting either \'*\' or \'/\' for a comment"

    .line 58
    .line 59
    invoke-virtual {p0, v0, v1}, Lx3/c;->x4(ILjava/lang/String;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method public final j6()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_3

    .line 12
    .line 13
    :cond_1
    iget-object v0, p0, LB3/i;->cb:[C

    .line 14
    .line 15
    iget v1, p0, Lx3/b;->x2:I

    .line 16
    .line 17
    add-int/lit8 v2, v1, 0x1

    .line 18
    .line 19
    iput v2, p0, Lx3/b;->x2:I

    .line 20
    .line 21
    aget-char v0, v0, v1

    .line 22
    .line 23
    const/16 v1, 0x20

    .line 24
    .line 25
    if-ge v0, v1, :cond_0

    .line 26
    .line 27
    const/16 v1, 0xa

    .line 28
    .line 29
    if-ne v0, v1, :cond_2

    .line 30
    .line 31
    iget v0, p0, Lx3/b;->I2:I

    .line 32
    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    iput v0, p0, Lx3/b;->I2:I

    .line 36
    .line 37
    iput v2, p0, Lx3/b;->V2:I

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const/16 v1, 0xd

    .line 41
    .line 42
    if-ne v0, v1, :cond_4

    .line 43
    .line 44
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 45
    .line 46
    .line 47
    :cond_3
    :goto_1
    return-void

    .line 48
    :cond_4
    const/16 v1, 0x9

    .line 49
    .line 50
    if-eq v0, v1, :cond_0

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0
.end method

.method public final k6()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LB3/i;->hb:Z

    .line 3
    .line 4
    iget v0, p0, Lx3/b;->x2:I

    .line 5
    .line 6
    iget v1, p0, Lx3/b;->y2:I

    .line 7
    .line 8
    iget-object v2, p0, LB3/i;->cb:[C

    .line 9
    .line 10
    :goto_0
    if-lt v0, v1, :cond_1

    .line 11
    .line 12
    iput v0, p0, Lx3/b;->x2:I

    .line 13
    .line 14
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    const-string v0, ": was expecting closing quote for a string value"

    .line 21
    .line 22
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget v0, p0, Lx3/b;->x2:I

    .line 28
    .line 29
    iget v1, p0, Lx3/b;->y2:I

    .line 30
    .line 31
    :cond_1
    add-int/lit8 v3, v0, 0x1

    .line 32
    .line 33
    aget-char v0, v2, v0

    .line 34
    .line 35
    const/16 v4, 0x5c

    .line 36
    .line 37
    if-gt v0, v4, :cond_4

    .line 38
    .line 39
    if-ne v0, v4, :cond_2

    .line 40
    .line 41
    iput v3, p0, Lx3/b;->x2:I

    .line 42
    .line 43
    invoke-virtual {p0}, LB3/i;->N4()C

    .line 44
    .line 45
    .line 46
    iget v0, p0, Lx3/b;->x2:I

    .line 47
    .line 48
    iget v1, p0, Lx3/b;->y2:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/16 v4, 0x22

    .line 52
    .line 53
    if-gt v0, v4, :cond_4

    .line 54
    .line 55
    if-ne v0, v4, :cond_3

    .line 56
    .line 57
    iput v3, p0, Lx3/b;->x2:I

    .line 58
    .line 59
    return-void

    .line 60
    :cond_3
    const/16 v4, 0x20

    .line 61
    .line 62
    if-ge v0, v4, :cond_4

    .line 63
    .line 64
    iput v3, p0, Lx3/b;->x2:I

    .line 65
    .line 66
    const-string v4, "string value"

    .line 67
    .line 68
    invoke-virtual {p0, v0, v4}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_4
    move v0, v3

    .line 72
    goto :goto_0
.end method

.method public final l6()I
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lx3/b;->O4()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    iget-object v0, p0, LB3/i;->cb:[C

    .line 19
    .line 20
    iget v1, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    add-int/lit8 v2, v1, 0x1

    .line 23
    .line 24
    iput v2, p0, Lx3/b;->x2:I

    .line 25
    .line 26
    aget-char v0, v0, v1

    .line 27
    .line 28
    const/16 v3, 0x23

    .line 29
    .line 30
    const/16 v4, 0x2f

    .line 31
    .line 32
    const/16 v5, 0x20

    .line 33
    .line 34
    if-le v0, v5, :cond_3

    .line 35
    .line 36
    if-eq v0, v4, :cond_2

    .line 37
    .line 38
    if-ne v0, v3, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return v0

    .line 42
    :cond_2
    :goto_0
    iput v1, p0, Lx3/b;->x2:I

    .line 43
    .line 44
    invoke-virtual {p0}, LB3/i;->m6()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    return v0

    .line 49
    :cond_3
    const/16 v1, 0x9

    .line 50
    .line 51
    const/16 v6, 0xd

    .line 52
    .line 53
    const/16 v7, 0xa

    .line 54
    .line 55
    if-eq v0, v5, :cond_6

    .line 56
    .line 57
    if-ne v0, v7, :cond_4

    .line 58
    .line 59
    iget v0, p0, Lx3/b;->I2:I

    .line 60
    .line 61
    add-int/lit8 v0, v0, 0x1

    .line 62
    .line 63
    iput v0, p0, Lx3/b;->I2:I

    .line 64
    .line 65
    iput v2, p0, Lx3/b;->V2:I

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    if-ne v0, v6, :cond_5

    .line 69
    .line 70
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_5
    if-eq v0, v1, :cond_6

    .line 75
    .line 76
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 77
    .line 78
    .line 79
    :cond_6
    :goto_1
    iget v0, p0, Lx3/b;->x2:I

    .line 80
    .line 81
    iget v2, p0, Lx3/b;->y2:I

    .line 82
    .line 83
    if-ge v0, v2, :cond_c

    .line 84
    .line 85
    iget-object v2, p0, LB3/i;->cb:[C

    .line 86
    .line 87
    add-int/lit8 v8, v0, 0x1

    .line 88
    .line 89
    iput v8, p0, Lx3/b;->x2:I

    .line 90
    .line 91
    aget-char v2, v2, v0

    .line 92
    .line 93
    if-le v2, v5, :cond_9

    .line 94
    .line 95
    if-eq v2, v4, :cond_8

    .line 96
    .line 97
    if-ne v2, v3, :cond_7

    .line 98
    .line 99
    goto :goto_2

    .line 100
    :cond_7
    return v2

    .line 101
    :cond_8
    :goto_2
    iput v0, p0, Lx3/b;->x2:I

    .line 102
    .line 103
    invoke-virtual {p0}, LB3/i;->m6()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    return v0

    .line 108
    :cond_9
    if-eq v2, v5, :cond_6

    .line 109
    .line 110
    if-ne v2, v7, :cond_a

    .line 111
    .line 112
    iget v0, p0, Lx3/b;->I2:I

    .line 113
    .line 114
    add-int/lit8 v0, v0, 0x1

    .line 115
    .line 116
    iput v0, p0, Lx3/b;->I2:I

    .line 117
    .line 118
    iput v8, p0, Lx3/b;->V2:I

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_a
    if-ne v2, v6, :cond_b

    .line 122
    .line 123
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_b
    if-eq v2, v1, :cond_6

    .line 128
    .line 129
    invoke-virtual {p0, v2}, Lx3/c;->z4(I)V

    .line 130
    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_c
    invoke-virtual {p0}, LB3/i;->m6()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    return v0
.end method

.method public final m6()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    :goto_0
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lx3/b;->O4()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_1
    iget-object v0, p0, LB3/i;->cb:[C

    .line 19
    .line 20
    iget v1, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    add-int/lit8 v2, v1, 0x1

    .line 23
    .line 24
    iput v2, p0, Lx3/b;->x2:I

    .line 25
    .line 26
    aget-char v0, v0, v1

    .line 27
    .line 28
    const/16 v1, 0x20

    .line 29
    .line 30
    if-le v0, v1, :cond_4

    .line 31
    .line 32
    const/16 v1, 0x2f

    .line 33
    .line 34
    if-ne v0, v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, LB3/i;->i6()V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/16 v1, 0x23

    .line 41
    .line 42
    if-ne v0, v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, LB3/i;->n6()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    return v0

    .line 52
    :cond_4
    if-eq v0, v1, :cond_0

    .line 53
    .line 54
    const/16 v1, 0xa

    .line 55
    .line 56
    if-ne v0, v1, :cond_5

    .line 57
    .line 58
    iget v0, p0, Lx3/b;->I2:I

    .line 59
    .line 60
    add-int/lit8 v0, v0, 0x1

    .line 61
    .line 62
    iput v0, p0, Lx3/b;->I2:I

    .line 63
    .line 64
    iput v2, p0, Lx3/b;->V2:I

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_5
    const/16 v1, 0xd

    .line 68
    .line 69
    if-ne v0, v1, :cond_6

    .line 70
    .line 71
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_6
    const/16 v1, 0x9

    .line 76
    .line 77
    if-eq v0, v1, :cond_0

    .line 78
    .line 79
    invoke-virtual {p0, v0}, Lx3/c;->z4(I)V

    .line 80
    .line 81
    .line 82
    goto :goto_0
.end method

.method public final n6()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 2
    .line 3
    sget v1, LB3/i;->sb:I

    .line 4
    .line 5
    and-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    return v0

    .line 10
    :cond_0
    invoke-virtual {p0}, LB3/i;->j6()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0
.end method

.method public final o6()V
    .locals 5

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget-wide v1, p0, Lx3/b;->C2:J

    .line 4
    .line 5
    int-to-long v3, v0

    .line 6
    add-long/2addr v1, v3

    .line 7
    iput-wide v1, p0, Lx3/b;->h3:J

    .line 8
    .line 9
    iget v1, p0, Lx3/b;->I2:I

    .line 10
    .line 11
    iput v1, p0, Lx3/b;->q3:I

    .line 12
    .line 13
    iget v1, p0, Lx3/b;->V2:I

    .line 14
    .line 15
    sub-int/2addr v0, v1

    .line 16
    iput v0, p0, Lx3/b;->V3:I

    .line 17
    .line 18
    return-void
.end method

.method public final p6()V
    .locals 3

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    int-to-long v1, v0

    .line 4
    iput-wide v1, p0, LB3/i;->ib:J

    .line 5
    .line 6
    iget v1, p0, Lx3/b;->I2:I

    .line 7
    .line 8
    iput v1, p0, LB3/i;->jb:I

    .line 9
    .line 10
    iget v1, p0, Lx3/b;->V2:I

    .line 11
    .line 12
    sub-int/2addr v0, v1

    .line 13
    iput v0, p0, LB3/i;->kb:I

    .line 14
    .line 15
    return-void
.end method

.method public final q3()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LB3/i;->hb:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 18
    .line 19
    invoke-virtual {v0}, LF3/n;->l()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 25
    .line 26
    if-ne v0, v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lx3/b;->S0()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_2
    const/4 v0, 0x0

    .line 34
    invoke-super {p0, v0}, Lx3/c;->r3(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method

.method public final q6()C
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    const/16 v2, 0x30

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    iget-object v0, p0, LB3/i;->cb:[C

    .line 17
    .line 18
    iget v1, p0, Lx3/b;->x2:I

    .line 19
    .line 20
    aget-char v0, v0, v1

    .line 21
    .line 22
    if-lt v0, v2, :cond_8

    .line 23
    .line 24
    const/16 v1, 0x39

    .line 25
    .line 26
    if-le v0, v1, :cond_1

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    iget v3, p0, Lcom/fasterxml/jackson/core/l;->a:I

    .line 30
    .line 31
    sget v4, LB3/i;->mb:I

    .line 32
    .line 33
    and-int/2addr v3, v4

    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    const-string v3, "Leading zeroes not allowed"

    .line 37
    .line 38
    invoke-virtual {p0, v3}, Lx3/c;->B4(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget v3, p0, Lx3/b;->x2:I

    .line 42
    .line 43
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    iput v3, p0, Lx3/b;->x2:I

    .line 46
    .line 47
    if-ne v0, v2, :cond_7

    .line 48
    .line 49
    :cond_3
    iget v3, p0, Lx3/b;->x2:I

    .line 50
    .line 51
    iget v4, p0, Lx3/b;->y2:I

    .line 52
    .line 53
    if-lt v3, v4, :cond_4

    .line 54
    .line 55
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_7

    .line 60
    .line 61
    :cond_4
    iget-object v0, p0, LB3/i;->cb:[C

    .line 62
    .line 63
    iget v3, p0, Lx3/b;->x2:I

    .line 64
    .line 65
    aget-char v0, v0, v3

    .line 66
    .line 67
    if-lt v0, v2, :cond_6

    .line 68
    .line 69
    if-le v0, v1, :cond_5

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 73
    .line 74
    iput v3, p0, Lx3/b;->x2:I

    .line 75
    .line 76
    if-eq v0, v2, :cond_3

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_6
    :goto_0
    return v2

    .line 80
    :cond_7
    :goto_1
    return v0

    .line 81
    :cond_8
    :goto_2
    return v2
.end method

.method public final r3(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-boolean p1, p0, LB3/i;->hb:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, LB3/i;->hb:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object p1, p0, Lx3/b;->I4:LF3/n;

    .line 18
    .line 19
    invoke-virtual {p1}, LF3/n;->l()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 25
    .line 26
    if-ne v0, v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lx3/b;->S0()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_2
    invoke-super {p0, p1}, Lx3/c;->r3(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method public final r6()C
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-ge v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v1, p0, LB3/i;->cb:[C

    .line 8
    .line 9
    aget-char v0, v1, v0

    .line 10
    .line 11
    const/16 v1, 0x30

    .line 12
    .line 13
    if-lt v0, v1, :cond_0

    .line 14
    .line 15
    const/16 v2, 0x39

    .line 16
    .line 17
    if-le v0, v2, :cond_1

    .line 18
    .line 19
    :cond_0
    return v1

    .line 20
    :cond_1
    invoke-virtual {p0}, LB3/i;->q6()C

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    return v0
.end method

.method public final s6(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    const/16 v1, 0x9

    .line 8
    .line 9
    if-eq p1, v1, :cond_2

    .line 10
    .line 11
    const/16 v1, 0xa

    .line 12
    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/16 v0, 0xd

    .line 16
    .line 17
    if-eq p1, v0, :cond_0

    .line 18
    .line 19
    const/16 v0, 0x20

    .line 20
    .line 21
    if-eq p1, v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lx3/c;->w4(I)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p0}, LB3/i;->d6()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iget p1, p0, Lx3/b;->I2:I

    .line 32
    .line 33
    add-int/lit8 p1, p1, 0x1

    .line 34
    .line 35
    iput p1, p0, Lx3/b;->I2:I

    .line 36
    .line 37
    iput v0, p0, Lx3/b;->V2:I

    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public t6(Ljava/lang/String;)C
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LB3/i;->u6(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)C

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    return p1
.end method

.method public u6(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)C
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lx3/b;->x2:I

    .line 2
    .line 3
    iget v1, p0, Lx3/b;->y2:I

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, LB3/i;->cb:[C

    .line 17
    .line 18
    iget p2, p0, Lx3/b;->x2:I

    .line 19
    .line 20
    add-int/lit8 v0, p2, 0x1

    .line 21
    .line 22
    iput v0, p0, Lx3/b;->x2:I

    .line 23
    .line 24
    aget-char p1, p1, p2

    .line 25
    .line 26
    return p1
.end method

.method public final w5(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    int-to-char p3, p3

    .line 2
    invoke-static {p3}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    .line 3
    .line 4
    .line 5
    move-result p3

    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    const/4 p3, 0x0

    .line 9
    invoke-virtual {p1, p3, p2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0, p1}, LB3/i;->Z5(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final x5(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    const/16 v0, 0x7d

    .line 2
    .line 3
    const/16 v1, 0x5d

    .line 4
    .line 5
    if-ne p1, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Lx3/b;->b4:LB3/d;

    .line 11
    .line 12
    invoke-virtual {v2}, Lcom/fasterxml/jackson/core/o;->k()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1, v0}, Lx3/b;->Z4(IC)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v2, p0, Lx3/b;->b4:LB3/d;

    .line 22
    .line 23
    invoke-virtual {v2}, LB3/d;->s()LB3/d;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    iput-object v2, p0, Lx3/b;->b4:LB3/d;

    .line 28
    .line 29
    sget-object v2, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 30
    .line 31
    iput-object v2, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    :cond_1
    if-ne p1, v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0}, LB3/i;->o6()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/o;->l()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0, p1, v1}, Lx3/b;->Z4(IC)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 50
    .line 51
    invoke-virtual {p1}, LB3/d;->s()LB3/d;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, Lx3/b;->b4:LB3/d;

    .line 56
    .line 57
    sget-object p1, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 58
    .line 59
    iput-object p1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 60
    .line 61
    :cond_3
    return-void
.end method

.method public y0(Lcom/fasterxml/jackson/core/a;)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->p:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lx3/b;->R8:[B

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    return-object v1

    .line 12
    :cond_0
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v1, "Current token ("

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v1, ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0, v0}, Lx3/c;->n4(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    :try_start_0
    invoke-virtual {p0, p1}, LB3/i;->y5(Lcom/fasterxml/jackson/core/a;)[B

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lx3/b;->R8:[B
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    iput-boolean p1, p0, LB3/i;->hb:Z

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :catch_0
    move-exception v0

    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v2, "Failed to decode VALUE_STRING as base64 ("

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string p1, "): "

    .line 72
    .line 73
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/l;->j(Ljava/lang/String;)Lcom/fasterxml/jackson/core/k;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    throw p1

    .line 92
    :cond_2
    iget-object v0, p0, Lx3/b;->R8:[B

    .line 93
    .line 94
    if-nez v0, :cond_3

    .line 95
    .line 96
    invoke-virtual {p0}, Lx3/b;->Q4()LF3/c;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p0}, LB3/i;->F2()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-virtual {p0, v1, v0, p1}, Lx3/c;->h4(Ljava/lang/String;LF3/c;Lcom/fasterxml/jackson/core/a;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, LF3/c;->J()[B

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    iput-object p1, p0, Lx3/b;->R8:[B

    .line 112
    .line 113
    :cond_3
    :goto_0
    iget-object p1, p0, Lx3/b;->R8:[B

    .line 114
    .line 115
    return-object p1
.end method

.method public y5(Lcom/fasterxml/jackson/core/a;)[B
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lx3/b;->Q4()LF3/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :cond_0
    :goto_0
    iget v1, p0, Lx3/b;->x2:I

    .line 6
    .line 7
    iget v2, p0, Lx3/b;->y2:I

    .line 8
    .line 9
    if-lt v1, v2, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LB3/i;->J5()V

    .line 12
    .line 13
    .line 14
    :cond_1
    iget-object v1, p0, LB3/i;->cb:[C

    .line 15
    .line 16
    iget v2, p0, Lx3/b;->x2:I

    .line 17
    .line 18
    add-int/lit8 v3, v2, 0x1

    .line 19
    .line 20
    iput v3, p0, Lx3/b;->x2:I

    .line 21
    .line 22
    aget-char v1, v1, v2

    .line 23
    .line 24
    const/16 v2, 0x20

    .line 25
    .line 26
    if-le v1, v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/16 v3, 0x22

    .line 33
    .line 34
    if-gez v2, :cond_3

    .line 35
    .line 36
    if-ne v1, v3, :cond_2

    .line 37
    .line 38
    invoke-virtual {v0}, LF3/c;->J()[B

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :cond_2
    const/4 v2, 0x0

    .line 44
    invoke-virtual {p0, p1, v1, v2}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-gez v2, :cond_3

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    iget v1, p0, Lx3/b;->x2:I

    .line 52
    .line 53
    iget v4, p0, Lx3/b;->y2:I

    .line 54
    .line 55
    if-lt v1, v4, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, LB3/i;->J5()V

    .line 58
    .line 59
    .line 60
    :cond_4
    iget-object v1, p0, LB3/i;->cb:[C

    .line 61
    .line 62
    iget v4, p0, Lx3/b;->x2:I

    .line 63
    .line 64
    add-int/lit8 v5, v4, 0x1

    .line 65
    .line 66
    iput v5, p0, Lx3/b;->x2:I

    .line 67
    .line 68
    aget-char v1, v1, v4

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    const/4 v5, 0x1

    .line 75
    if-gez v4, :cond_5

    .line 76
    .line 77
    invoke-virtual {p0, p1, v1, v5}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    :cond_5
    shl-int/lit8 v1, v2, 0x6

    .line 82
    .line 83
    or-int/2addr v1, v4

    .line 84
    iget v2, p0, Lx3/b;->x2:I

    .line 85
    .line 86
    iget v4, p0, Lx3/b;->y2:I

    .line 87
    .line 88
    if-lt v2, v4, :cond_6

    .line 89
    .line 90
    invoke-virtual {p0}, LB3/i;->J5()V

    .line 91
    .line 92
    .line 93
    :cond_6
    iget-object v2, p0, LB3/i;->cb:[C

    .line 94
    .line 95
    iget v4, p0, Lx3/b;->x2:I

    .line 96
    .line 97
    add-int/lit8 v6, v4, 0x1

    .line 98
    .line 99
    iput v6, p0, Lx3/b;->x2:I

    .line 100
    .line 101
    aget-char v2, v2, v4

    .line 102
    .line 103
    invoke-virtual {p1, v2}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    const/4 v6, 0x3

    .line 108
    const/4 v7, 0x2

    .line 109
    const/4 v8, -0x2

    .line 110
    if-gez v4, :cond_d

    .line 111
    .line 112
    if-eq v4, v8, :cond_9

    .line 113
    .line 114
    if-ne v2, v3, :cond_8

    .line 115
    .line 116
    shr-int/lit8 v1, v1, 0x4

    .line 117
    .line 118
    invoke-virtual {v0, v1}, LF3/c;->e(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/a;->w()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-eqz v1, :cond_7

    .line 126
    .line 127
    iget v1, p0, Lx3/b;->x2:I

    .line 128
    .line 129
    sub-int/2addr v1, v5

    .line 130
    iput v1, p0, Lx3/b;->x2:I

    .line 131
    .line 132
    invoke-virtual {p0, p1}, Lx3/b;->S4(Lcom/fasterxml/jackson/core/a;)V

    .line 133
    .line 134
    .line 135
    :cond_7
    invoke-virtual {v0}, LF3/c;->J()[B

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    return-object p1

    .line 140
    :cond_8
    invoke-virtual {p0, p1, v2, v7}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 141
    .line 142
    .line 143
    move-result v4

    .line 144
    :cond_9
    if-ne v4, v8, :cond_d

    .line 145
    .line 146
    iget v2, p0, Lx3/b;->x2:I

    .line 147
    .line 148
    iget v3, p0, Lx3/b;->y2:I

    .line 149
    .line 150
    if-lt v2, v3, :cond_a

    .line 151
    .line 152
    invoke-virtual {p0}, LB3/i;->J5()V

    .line 153
    .line 154
    .line 155
    :cond_a
    iget-object v2, p0, LB3/i;->cb:[C

    .line 156
    .line 157
    iget v3, p0, Lx3/b;->x2:I

    .line 158
    .line 159
    add-int/lit8 v4, v3, 0x1

    .line 160
    .line 161
    iput v4, p0, Lx3/b;->x2:I

    .line 162
    .line 163
    aget-char v2, v2, v3

    .line 164
    .line 165
    invoke-virtual {p1, v2}, Lcom/fasterxml/jackson/core/a;->x(C)Z

    .line 166
    .line 167
    .line 168
    move-result v3

    .line 169
    if-nez v3, :cond_c

    .line 170
    .line 171
    invoke-virtual {p0, p1, v2, v6}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 172
    .line 173
    .line 174
    move-result v3

    .line 175
    if-ne v3, v8, :cond_b

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_b
    new-instance v0, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 181
    .line 182
    .line 183
    const-string v1, "expected padding character \'"

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/a;->u()C

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string v1, "\'"

    .line 196
    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {p0, p1, v2, v6, v0}, Lx3/b;->r5(Lcom/fasterxml/jackson/core/a;IILjava/lang/String;)Ljava/lang/IllegalArgumentException;

    .line 205
    .line 206
    .line 207
    move-result-object p1

    .line 208
    throw p1

    .line 209
    :cond_c
    :goto_1
    shr-int/lit8 v1, v1, 0x4

    .line 210
    .line 211
    invoke-virtual {v0, v1}, LF3/c;->e(I)V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_0

    .line 215
    .line 216
    :cond_d
    shl-int/lit8 v1, v1, 0x6

    .line 217
    .line 218
    or-int/2addr v1, v4

    .line 219
    iget v2, p0, Lx3/b;->x2:I

    .line 220
    .line 221
    iget v4, p0, Lx3/b;->y2:I

    .line 222
    .line 223
    if-lt v2, v4, :cond_e

    .line 224
    .line 225
    invoke-virtual {p0}, LB3/i;->J5()V

    .line 226
    .line 227
    .line 228
    :cond_e
    iget-object v2, p0, LB3/i;->cb:[C

    .line 229
    .line 230
    iget v4, p0, Lx3/b;->x2:I

    .line 231
    .line 232
    add-int/lit8 v9, v4, 0x1

    .line 233
    .line 234
    iput v9, p0, Lx3/b;->x2:I

    .line 235
    .line 236
    aget-char v2, v2, v4

    .line 237
    .line 238
    invoke-virtual {p1, v2}, Lcom/fasterxml/jackson/core/a;->f(C)I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    if-gez v4, :cond_12

    .line 243
    .line 244
    if-eq v4, v8, :cond_11

    .line 245
    .line 246
    if-ne v2, v3, :cond_10

    .line 247
    .line 248
    shr-int/2addr v1, v7

    .line 249
    invoke-virtual {v0, v1}, LF3/c;->i(I)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/a;->w()Z

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    if-eqz v1, :cond_f

    .line 257
    .line 258
    iget v1, p0, Lx3/b;->x2:I

    .line 259
    .line 260
    sub-int/2addr v1, v5

    .line 261
    iput v1, p0, Lx3/b;->x2:I

    .line 262
    .line 263
    invoke-virtual {p0, p1}, Lx3/b;->S4(Lcom/fasterxml/jackson/core/a;)V

    .line 264
    .line 265
    .line 266
    :cond_f
    invoke-virtual {v0}, LF3/c;->J()[B

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    return-object p1

    .line 271
    :cond_10
    invoke-virtual {p0, p1, v2, v6}, Lx3/b;->L4(Lcom/fasterxml/jackson/core/a;CI)I

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    :cond_11
    if-ne v4, v8, :cond_12

    .line 276
    .line 277
    shr-int/lit8 v1, v1, 0x2

    .line 278
    .line 279
    invoke-virtual {v0, v1}, LF3/c;->i(I)V

    .line 280
    .line 281
    .line 282
    goto/16 :goto_0

    .line 283
    .line 284
    :cond_12
    shl-int/lit8 v1, v1, 0x6

    .line 285
    .line 286
    or-int/2addr v1, v4

    .line 287
    invoke-virtual {v0, v1}, LF3/c;->g(I)V

    .line 288
    .line 289
    .line 290
    goto/16 :goto_0
.end method

.method public z2(Ljava/io/Writer;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/c;->g:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    iget-boolean v0, p0, LB3/i;->hb:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iput-boolean v2, p0, LB3/i;->hb:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LB3/i;->P4()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, LF3/n;->m(Ljava/io/Writer;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_1
    sget-object v1, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 25
    .line 26
    if-ne v0, v1, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lx3/b;->b4:LB3/d;

    .line 29
    .line 30
    invoke-virtual {v0}, LB3/d;->b()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_2
    if-eqz v0, :cond_4

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->f()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 51
    .line 52
    invoke-virtual {v0, p1}, LF3/n;->m(Ljava/io/Writer;)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    return p1

    .line 57
    :cond_3
    invoke-virtual {v0}, Lcom/fasterxml/jackson/core/p;->b()[C

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1, v0}, Ljava/io/Writer;->write([C)V

    .line 62
    .line 63
    .line 64
    array-length p1, v0

    .line 65
    return p1

    .line 66
    :cond_4
    return v2
.end method

.method public z5()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 2
    .line 3
    invoke-virtual {v0}, LF3/n;->v()[C

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lx3/b;->I4:LF3/n;

    .line 8
    .line 9
    invoke-virtual {v1}, LF3/n;->w()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sget-object v2, LB3/i;->tb:[I

    .line 14
    .line 15
    array-length v3, v2

    .line 16
    :goto_0
    iget v4, p0, Lx3/b;->x2:I

    .line 17
    .line 18
    iget v5, p0, Lx3/b;->y2:I

    .line 19
    .line 20
    if-lt v4, v5, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, LB3/i;->I5()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    const-string v4, ": was expecting closing quote for a string value"

    .line 29
    .line 30
    sget-object v5, Lcom/fasterxml/jackson/core/p;->q:Lcom/fasterxml/jackson/core/p;

    .line 31
    .line 32
    invoke-virtual {p0, v4, v5}, Lx3/c;->t4(Ljava/lang/String;Lcom/fasterxml/jackson/core/p;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v4, p0, LB3/i;->cb:[C

    .line 36
    .line 37
    iget v5, p0, Lx3/b;->x2:I

    .line 38
    .line 39
    add-int/lit8 v6, v5, 0x1

    .line 40
    .line 41
    iput v6, p0, Lx3/b;->x2:I

    .line 42
    .line 43
    aget-char v4, v4, v5

    .line 44
    .line 45
    if-ge v4, v3, :cond_3

    .line 46
    .line 47
    aget v5, v2, v4

    .line 48
    .line 49
    if-eqz v5, :cond_3

    .line 50
    .line 51
    const/16 v5, 0x22

    .line 52
    .line 53
    if-ne v4, v5, :cond_1

    .line 54
    .line 55
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, LF3/n;->J(I)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    const/16 v5, 0x5c

    .line 62
    .line 63
    if-ne v4, v5, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, LB3/i;->N4()C

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/16 v5, 0x20

    .line 71
    .line 72
    if-ge v4, v5, :cond_3

    .line 73
    .line 74
    const-string v5, "string value"

    .line 75
    .line 76
    invoke-virtual {p0, v4, v5}, Lx3/b;->b5(ILjava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    :goto_1
    array-length v5, v0

    .line 80
    if-lt v1, v5, :cond_4

    .line 81
    .line 82
    iget-object v0, p0, Lx3/b;->I4:LF3/n;

    .line 83
    .line 84
    invoke-virtual {v0}, LF3/n;->s()[C

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const/4 v1, 0x0

    .line 89
    :cond_4
    add-int/lit8 v5, v1, 0x1

    .line 90
    .line 91
    aput-char v4, v0, v1

    .line 92
    .line 93
    move v1, v5

    .line 94
    goto :goto_0
.end method
