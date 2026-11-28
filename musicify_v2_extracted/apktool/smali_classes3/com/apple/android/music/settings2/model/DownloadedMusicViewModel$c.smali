.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Z

.field public final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:Z

.field public final f:Z

.field public final g:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 8

    .line 10
    sget-object v3, Lbi/z;->a:Lbi/z;

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    .line 11
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;-><init>(Ljava/util/List;ZLjava/util/Set;ZZZZ)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;ZLjava/util/Set;ZZZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$e;",
            ">;Z",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;ZZZZ)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 6
    iput-boolean p4, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 7
    iput-boolean p5, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 8
    iput-boolean p6, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->f:Z

    .line 9
    iput-boolean p7, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->g:Z

    return-void
.end method

.method public static a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;
    .locals 8

    .line 1
    and-int/lit8 v0, p8, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 6
    .line 7
    :cond_0
    move-object v1, p1

    .line 8
    and-int/lit8 p1, p8, 0x2

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    iget-boolean p2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 13
    .line 14
    :cond_1
    move v2, p2

    .line 15
    and-int/lit8 p1, p8, 0x4

    .line 16
    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-object p3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 20
    .line 21
    :cond_2
    move-object v3, p3

    .line 22
    and-int/lit8 p1, p8, 0x8

    .line 23
    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    iget-boolean p4, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 27
    .line 28
    :cond_3
    move v4, p4

    .line 29
    and-int/lit8 p1, p8, 0x10

    .line 30
    .line 31
    if-eqz p1, :cond_4

    .line 32
    .line 33
    iget-boolean p5, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 34
    .line 35
    :cond_4
    move v5, p5

    .line 36
    and-int/lit8 p1, p8, 0x20

    .line 37
    .line 38
    if-eqz p1, :cond_5

    .line 39
    .line 40
    iget-boolean p6, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->f:Z

    .line 41
    .line 42
    :cond_5
    move v6, p6

    .line 43
    and-int/lit8 p1, p8, 0x40

    .line 44
    .line 45
    if-eqz p1, :cond_6

    .line 46
    .line 47
    iget-boolean p7, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->g:Z

    .line 48
    .line 49
    :cond_6
    move v7, p7

    .line 50
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    const-string p0, "selectedKeys"

    .line 54
    .line 55
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 59
    .line 60
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;-><init>(Ljava/util/List;ZLjava/util/Set;ZZZZ)V

    .line 61
    .line 62
    .line 63
    return-object v0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 25
    .line 26
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 43
    .line 44
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 45
    .line 46
    if-eq v1, v3, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 50
    .line 51
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 52
    .line 53
    if-eq v1, v3, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->f:Z

    .line 57
    .line 58
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->f:Z

    .line 59
    .line 60
    if-eq v1, v3, :cond_7

    .line 61
    .line 62
    return v2

    .line 63
    :cond_7
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->g:Z

    .line 64
    .line 65
    iget-boolean p1, p1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->g:Z

    .line 66
    .line 67
    if-eq p0, p1, :cond_8

    .line 68
    .line 69
    return v2

    .line 70
    :cond_8
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    const/16 v1, 0x1f

    .line 12
    .line 13
    mul-int/2addr v0, v1

    .line 14
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 15
    .line 16
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    add-int/2addr v2, v0

    .line 27
    mul-int/2addr v2, v1

    .line 28
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 29
    .line 30
    invoke-static {v2, v1, v0}, LF9/j;->b(IIZ)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 35
    .line 36
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->f:Z

    .line 41
    .line 42
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->g:Z

    .line 47
    .line 48
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    add-int/2addr p0, v0

    .line 53
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "DownloadedMusicUiState(sections="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a:Ljava/util/List;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", isEditMode="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->b:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", selectedKeys="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->c:Ljava/util/Set;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", isSelectAll="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->d:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", isDeleting="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->e:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", isEmptyDialogShown="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->f:Z

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", isFinished="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->g:Z

    .line 69
    .line 70
    const-string v1, ")"

    .line 71
    .line 72
    invoke-static {v0, p0, v1}, LJ3/h;->b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method
