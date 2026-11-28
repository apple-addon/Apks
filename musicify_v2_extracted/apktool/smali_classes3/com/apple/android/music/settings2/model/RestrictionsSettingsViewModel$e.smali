.class public final Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:I

.field public final g:I

.field public final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZZZZZIILjava/util/List;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZZZZII",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "movieRatingOptions"

    .line 2
    .line 3
    invoke-static {p8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "showRatingOptions"

    .line 7
    .line 8
    invoke-static {p9, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 15
    .line 16
    iput-boolean p2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->b:Z

    .line 17
    .line 18
    iput-boolean p3, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 19
    .line 20
    iput-boolean p4, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->d:Z

    .line 21
    .line 22
    iput-boolean p5, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->e:Z

    .line 23
    .line 24
    iput p6, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 25
    .line 26
    iput p7, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 27
    .line 28
    iput-object p8, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 29
    .line 30
    iput-object p9, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 31
    .line 32
    return-void
.end method

.method public static a(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;ZZZZZIILjava/util/List;Ljava/util/List;I)Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;
    .locals 10

    .line 1
    move/from16 v0, p10

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-boolean p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 8
    .line 9
    :cond_0
    move v1, p1

    .line 10
    and-int/lit8 p1, v0, 0x2

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-boolean p2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->b:Z

    .line 15
    .line 16
    :cond_1
    move v2, p2

    .line 17
    and-int/lit8 p1, v0, 0x4

    .line 18
    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-boolean p3, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 22
    .line 23
    :cond_2
    move v3, p3

    .line 24
    and-int/lit8 p1, v0, 0x8

    .line 25
    .line 26
    if-eqz p1, :cond_3

    .line 27
    .line 28
    iget-boolean p4, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->d:Z

    .line 29
    .line 30
    :cond_3
    move v4, p4

    .line 31
    and-int/lit8 p1, v0, 0x10

    .line 32
    .line 33
    if-eqz p1, :cond_4

    .line 34
    .line 35
    iget-boolean p5, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->e:Z

    .line 36
    .line 37
    :cond_4
    move v5, p5

    .line 38
    and-int/lit8 p1, v0, 0x20

    .line 39
    .line 40
    if-eqz p1, :cond_5

    .line 41
    .line 42
    iget p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 43
    .line 44
    move v6, p1

    .line 45
    goto :goto_0

    .line 46
    :cond_5
    move/from16 v6, p6

    .line 47
    .line 48
    :goto_0
    and-int/lit8 p1, v0, 0x40

    .line 49
    .line 50
    if-eqz p1, :cond_6

    .line 51
    .line 52
    iget p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 53
    .line 54
    move v7, p1

    .line 55
    goto :goto_1

    .line 56
    :cond_6
    move/from16 v7, p7

    .line 57
    .line 58
    :goto_1
    and-int/lit16 p1, v0, 0x80

    .line 59
    .line 60
    if-eqz p1, :cond_7

    .line 61
    .line 62
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 63
    .line 64
    move-object v8, p1

    .line 65
    goto :goto_2

    .line 66
    :cond_7
    move-object/from16 v8, p8

    .line 67
    .line 68
    :goto_2
    and-int/lit16 p1, v0, 0x100

    .line 69
    .line 70
    if-eqz p1, :cond_8

    .line 71
    .line 72
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 73
    .line 74
    move-object v9, p1

    .line 75
    goto :goto_3

    .line 76
    :cond_8
    move-object/from16 v9, p9

    .line 77
    .line 78
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    const-string p0, "movieRatingOptions"

    .line 82
    .line 83
    invoke-static {v8, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const-string p0, "showRatingOptions"

    .line 87
    .line 88
    invoke-static {v9, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    new-instance v0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 92
    .line 93
    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;-><init>(ZZZZZIILjava/util/List;Ljava/util/List;)V

    .line 94
    .line 95
    .line 96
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
    instance-of v1, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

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
    check-cast p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 14
    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 16
    .line 17
    if-eq v3, v1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->b:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->b:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 28
    .line 29
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 30
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->d:Z

    .line 35
    .line 36
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->d:Z

    .line 37
    .line 38
    if-eq v1, v3, :cond_5

    .line 39
    .line 40
    return v2

    .line 41
    :cond_5
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->e:Z

    .line 42
    .line 43
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->e:Z

    .line 44
    .line 45
    if-eq v1, v3, :cond_6

    .line 46
    .line 47
    return v2

    .line 48
    :cond_6
    iget v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 49
    .line 50
    iget v3, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 51
    .line 52
    if-eq v1, v3, :cond_7

    .line 53
    .line 54
    return v2

    .line 55
    :cond_7
    iget v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 56
    .line 57
    iget v3, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 58
    .line 59
    if-eq v1, v3, :cond_8

    .line 60
    .line 61
    return v2

    .line 62
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 63
    .line 64
    iget-object v3, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 65
    .line 66
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_9

    .line 71
    .line 72
    return v2

    .line 73
    :cond_9
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 74
    .line 75
    iget-object p1, p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 76
    .line 77
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-nez p0, :cond_a

    .line 82
    .line 83
    return v2

    .line 84
    :cond_a
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->b:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->d:Z

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->e:Z

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 35
    .line 36
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 41
    .line 42
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 47
    .line 48
    invoke-static {v0, v1, v2}, LF9/i;->d(IILjava/util/List;)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 53
    .line 54
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    add-int/2addr p0, v0

    .line 59
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "RestrictionsState(isRestrictionsEnabled="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", isExplicitContentAllowed="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->b:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", areMusicVideosAllowed="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->c:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", isProfilesAndPostsAllowed="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->d:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", isMinor="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->e:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", moviesRating="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->f:I

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", showsRating="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->g:I

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", movieRatingOptions="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->h:Ljava/util/List;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", showRatingOptions="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;->i:Ljava/util/List;

    .line 89
    .line 90
    const-string v1, ")"

    .line 91
    .line 92
    invoke-static {v0, p0, v1}, LG4/I;->b(Ljava/lang/StringBuilder;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0
.end method
