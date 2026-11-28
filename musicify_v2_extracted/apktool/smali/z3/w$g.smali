.class public final Lz3/w$g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# static fields
.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final m:Ljava/lang/String;

.field public static final n:Ljava/lang/String;

.field public static final o:Ljava/lang/String;

.field public static final p:Ljava/lang/String;


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:Ljava/lang/String;

.field public final c:Lz3/w$e;

.field public final d:Lz3/w$a;

.field public final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/I;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/lang/String;

.field public final g:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Lz3/w$j;",
            ">;"
        }
    .end annotation
.end field

.field public final h:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LC3/d0;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x24

    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lz3/w$g;->i:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lz3/w$g;->j:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, Lz3/w$g;->k:Ljava/lang/String;

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lz3/w$g;->l:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, Lz3/w$g;->m:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v0, 0x5

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lz3/w$g;->n:Ljava/lang/String;

    .line 46
    .line 47
    const/4 v0, 0x6

    .line 48
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sput-object v0, Lz3/w$g;->o:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v0, 0x7

    .line 55
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lz3/w$g;->p:Ljava/lang/String;

    .line 60
    .line 61
    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 5
    .line 6
    invoke-static {p2}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lz3/w$g;->b:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p3, p0, Lz3/w$g;->c:Lz3/w$e;

    .line 13
    .line 14
    iput-object p4, p0, Lz3/w$g;->d:Lz3/w$a;

    .line 15
    .line 16
    iput-object p5, p0, Lz3/w$g;->e:Ljava/util/List;

    .line 17
    .line 18
    iput-object p6, p0, Lz3/w$g;->f:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p7, p0, Lz3/w$g;->g:LUf/E;

    .line 21
    .line 22
    sget-object p1, LUf/E;->b:LUf/E$b;

    .line 23
    .line 24
    new-instance p1, LUf/E$a;

    .line 25
    .line 26
    invoke-direct {p1}, LUf/E$a;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 p2, 0x0

    .line 30
    :goto_0
    invoke-virtual {p7}, Ljava/util/AbstractCollection;->size()I

    .line 31
    .line 32
    .line 33
    move-result p3

    .line 34
    if-ge p2, p3, :cond_0

    .line 35
    .line 36
    invoke-interface {p7, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p3

    .line 40
    check-cast p3, Lz3/w$j;

    .line 41
    .line 42
    new-instance p4, Lz3/w$j$a;

    .line 43
    .line 44
    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iget-object p5, p3, Lz3/w$j;->a:Landroid/net/Uri;

    .line 48
    .line 49
    iput-object p5, p4, Lz3/w$j$a;->a:Landroid/net/Uri;

    .line 50
    .line 51
    iget-object p5, p3, Lz3/w$j;->b:Ljava/lang/String;

    .line 52
    .line 53
    iput-object p5, p4, Lz3/w$j$a;->b:Ljava/lang/String;

    .line 54
    .line 55
    iget-object p5, p3, Lz3/w$j;->c:Ljava/lang/String;

    .line 56
    .line 57
    iput-object p5, p4, Lz3/w$j$a;->c:Ljava/lang/String;

    .line 58
    .line 59
    iget p5, p3, Lz3/w$j;->d:I

    .line 60
    .line 61
    iput p5, p4, Lz3/w$j$a;->d:I

    .line 62
    .line 63
    iget p5, p3, Lz3/w$j;->e:I

    .line 64
    .line 65
    iput p5, p4, Lz3/w$j$a;->e:I

    .line 66
    .line 67
    iget-object p5, p3, Lz3/w$j;->f:Ljava/lang/String;

    .line 68
    .line 69
    iput-object p5, p4, Lz3/w$j$a;->f:Ljava/lang/String;

    .line 70
    .line 71
    iget-object p3, p3, Lz3/w$j;->g:Ljava/lang/String;

    .line 72
    .line 73
    iput-object p3, p4, Lz3/w$j$a;->g:Ljava/lang/String;

    .line 74
    .line 75
    new-instance p3, Lz3/w$i;

    .line 76
    .line 77
    invoke-direct {p3, p4}, Lz3/w$j;-><init>(Lz3/w$j$a;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p1, p3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    add-int/lit8 p2, p2, 0x1

    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    invoke-virtual {p1}, LUf/E$a;->g()LUf/l0;

    .line 87
    .line 88
    .line 89
    iput-wide p8, p0, Lz3/w$g;->h:J

    .line 90
    .line 91
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lz3/w$g;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lz3/w$g;

    .line 10
    .line 11
    iget-object v0, p1, Lz3/w$g;->a:Landroid/net/Uri;

    .line 12
    .line 13
    iget-object v1, p0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lz3/w$g;->b:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p1, Lz3/w$g;->b:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, Lz3/w$g;->c:Lz3/w$e;

    .line 32
    .line 33
    iget-object v1, p1, Lz3/w$g;->c:Lz3/w$e;

    .line 34
    .line 35
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lz3/w$g;->d:Lz3/w$a;

    .line 42
    .line 43
    iget-object v1, p1, Lz3/w$g;->d:Lz3/w$a;

    .line 44
    .line 45
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    iget-object v0, p0, Lz3/w$g;->e:Ljava/util/List;

    .line 52
    .line 53
    iget-object v1, p1, Lz3/w$g;->e:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v0, v1}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    iget-object v0, p0, Lz3/w$g;->f:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v1, p1, Lz3/w$g;->f:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    iget-object v0, p0, Lz3/w$g;->g:LUf/E;

    .line 72
    .line 73
    iget-object v1, p1, Lz3/w$g;->g:LUf/E;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    iget-wide v0, p0, Lz3/w$g;->h:J

    .line 82
    .line 83
    iget-wide p0, p1, Lz3/w$g;->h:J

    .line 84
    .line 85
    cmp-long p0, v0, p0

    .line 86
    .line 87
    if-nez p0, :cond_2

    .line 88
    .line 89
    :goto_0
    const/4 p0, 0x1

    .line 90
    return p0

    .line 91
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 92
    return p0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lz3/w$g;->a:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/net/Uri;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iget-object v2, p0, Lz3/w$g;->b:Ljava/lang/String;

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    move v2, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    :goto_0
    add-int/2addr v0, v2

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    iget-object v2, p0, Lz3/w$g;->c:Lz3/w$e;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    move v2, v1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v2}, Lz3/w$e;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    :goto_1
    add-int/2addr v0, v2

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 35
    .line 36
    iget-object v2, p0, Lz3/w$g;->d:Lz3/w$a;

    .line 37
    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    move v2, v1

    .line 41
    goto :goto_2

    .line 42
    :cond_2
    invoke-virtual {v2}, Lz3/w$a;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    :goto_2
    add-int/2addr v0, v2

    .line 47
    mul-int/lit8 v0, v0, 0x1f

    .line 48
    .line 49
    iget-object v2, p0, Lz3/w$g;->e:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v2}, Ljava/util/List;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    add-int/2addr v2, v0

    .line 56
    mul-int/lit8 v2, v2, 0x1f

    .line 57
    .line 58
    iget-object v0, p0, Lz3/w$g;->f:Ljava/lang/String;

    .line 59
    .line 60
    if-nez v0, :cond_3

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    :goto_3
    add-int/2addr v2, v1

    .line 68
    mul-int/lit8 v2, v2, 0x1f

    .line 69
    .line 70
    iget-object v0, p0, Lz3/w$g;->g:LUf/E;

    .line 71
    .line 72
    invoke-virtual {v0}, LUf/E;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    add-int/2addr v0, v2

    .line 77
    mul-int/lit8 v0, v0, 0x1f

    .line 78
    .line 79
    const-wide/16 v1, 0x1f

    .line 80
    .line 81
    int-to-long v3, v0

    .line 82
    mul-long/2addr v3, v1

    .line 83
    iget-wide v0, p0, Lz3/w$g;->h:J

    .line 84
    .line 85
    add-long/2addr v3, v0

    .line 86
    long-to-int p0, v3

    .line 87
    return p0
.end method
