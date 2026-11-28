.class public final Lׅ/b61;
.super Lׅ/j01;
.source "_"


# instance fields
.field public final synthetic H:Landroid/net/Uri;

.field public final synthetic K:Lׅ/fs;

.field public final synthetic Р:J


# direct methods
.method public constructor <init>(Lׅ/fs;Landroid/net/Uri;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/b61;->K:Lׅ/fs;

    .line 2
    .line 3
    iput-object p2, p0, Lׅ/b61;->H:Landroid/net/Uri;

    .line 4
    .line 5
    iput-wide p3, p0, Lׅ/b61;->Р:J

    .line 6
    .line 7
    invoke-direct {p0}, Lׅ/j01;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    check-cast p1, Lׅ/em0;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/b61;->K:Lׅ/fs;

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/fs;->B:Lׅ/mg1;

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/b61;->H:Landroid/net/Uri;

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Lׅ/mg1;->y(Landroid/net/Uri;)Lׅ/ci1;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    new-instance v3, Lׅ/tj1;

    .line 16
    .line 17
    invoke-direct {v3, v1, v2}, Lׅ/tj1;-><init>(Lׅ/ci1;Landroid/net/Uri;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-eqz v3, :cond_2

    .line 23
    .line 24
    iget-object v1, v3, Lׅ/tj1;->В:Lׅ/ci1;

    .line 25
    .line 26
    instance-of v2, v1, Lׅ/bi1;

    .line 27
    .line 28
    iget-wide v3, p0, Lׅ/b61;->Р:J

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    check-cast v1, Lׅ/bi1;

    .line 33
    .line 34
    iget-object v0, v0, Lׅ/fs;->В:Lcom/auris/audioplayer/rest/RestProvider;

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/auris/audioplayer/rest/RestProvider;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-interface {v1, v0, v3, v4}, Lׅ/bi1;->M0(Landroid/database/sqlite/SQLiteDatabase;J)J

    .line 41
    .line 42
    .line 43
    move-result-wide v3

    .line 44
    :cond_1
    const-wide/16 v0, 0x0

    .line 45
    .line 46
    cmp-long v2, v3, v0

    .line 47
    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    filled-new-array {v0}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p1, Lׅ/em0;->p:[Ljava/lang/String;

    .line 59
    .line 60
    :cond_2
    const/4 p1, 0x1

    .line 61
    return p1
.end method
