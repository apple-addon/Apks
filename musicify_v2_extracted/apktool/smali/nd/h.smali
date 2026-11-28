.class public final Lnd/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final i:[C


# instance fields
.field public a:I

.field public b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "[C>;"
        }
    .end annotation
.end field

.field public c:Z

.field public d:I

.field public e:[C

.field public f:I

.field public g:Ljava/lang/String;

.field public h:[C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [C

    .line 3
    .line 4
    sput-object v0, Lnd/h;->i:[C

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()[C
    .locals 2

    .line 1
    iget-object v0, p0, Lnd/h;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lnd/h;->b:Ljava/util/ArrayList;

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lnd/h;->c:Z

    .line 14
    .line 15
    iget-object v0, p0, Lnd/h;->b:Ljava/util/ArrayList;

    .line 16
    .line 17
    iget-object v1, p0, Lnd/h;->e:[C

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lnd/h;->e:[C

    .line 23
    .line 24
    array-length v0, v0

    .line 25
    iget v1, p0, Lnd/h;->d:I

    .line 26
    .line 27
    add-int/2addr v1, v0

    .line 28
    iput v1, p0, Lnd/h;->d:I

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    iput v1, p0, Lnd/h;->f:I

    .line 32
    .line 33
    shr-int/lit8 v1, v0, 0x1

    .line 34
    .line 35
    add-int/2addr v0, v1

    .line 36
    const/16 v1, 0x3e8

    .line 37
    .line 38
    if-ge v0, v1, :cond_1

    .line 39
    .line 40
    :goto_0
    move v0, v1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/high16 v1, 0x40000

    .line 43
    .line 44
    if-le v0, v1, :cond_2

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    :goto_1
    new-array v0, v0, [C

    .line 48
    .line 49
    iput-object v0, p0, Lnd/h;->e:[C

    .line 50
    .line 51
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lnd/h;->g:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    iget-object v0, p0, Lnd/h;->h:[C

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/lang/String;-><init>([C)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lnd/h;->g:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    iget v0, p0, Lnd/h;->a:I

    .line 18
    .line 19
    const-string v1, ""

    .line 20
    .line 21
    if-ltz v0, :cond_1

    .line 22
    .line 23
    iput-object v1, p0, Lnd/h;->g:Ljava/lang/String;

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    iget v0, p0, Lnd/h;->d:I

    .line 27
    .line 28
    iget v2, p0, Lnd/h;->f:I

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    new-instance v1, Ljava/lang/String;

    .line 37
    .line 38
    iget-object v0, p0, Lnd/h;->e:[C

    .line 39
    .line 40
    invoke-direct {v1, v0, v3, v2}, Ljava/lang/String;-><init>([CII)V

    .line 41
    .line 42
    .line 43
    :goto_0
    iput-object v1, p0, Lnd/h;->g:Ljava/lang/String;

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    add-int/2addr v0, v2

    .line 49
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lnd/h;->b:Ljava/util/ArrayList;

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    move v2, v3

    .line 61
    :goto_1
    if-ge v2, v0, :cond_4

    .line 62
    .line 63
    iget-object v4, p0, Lnd/h;->b:Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    check-cast v4, [C

    .line 70
    .line 71
    array-length v5, v4

    .line 72
    invoke-virtual {v1, v4, v3, v5}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    add-int/lit8 v2, v2, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_4
    iget-object v0, p0, Lnd/h;->e:[C

    .line 79
    .line 80
    iget v2, p0, Lnd/h;->f:I

    .line 81
    .line 82
    invoke-virtual {v1, v0, v3, v2}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    iput-object v0, p0, Lnd/h;->g:Ljava/lang/String;

    .line 90
    .line 91
    :cond_5
    :goto_2
    iget-object p0, p0, Lnd/h;->g:Ljava/lang/String;

    .line 92
    .line 93
    return-object p0
.end method
