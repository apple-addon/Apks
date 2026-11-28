.class public final Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:Z

.field public final g:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const/16 v0, 0x7f

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;-><init>(ZI)V

    return-void
.end method

.method public synthetic constructor <init>(ZI)V
    .locals 8

    and-int/lit8 p2, p2, 0x2

    if-eqz p2, :cond_0

    const/4 p1, 0x1

    :cond_0
    move v2, p1

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x1

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v0, p0

    .line 2
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;-><init>(ZZZZZZZ)V

    return-void
.end method

.method public constructor <init>(ZZZZZZZ)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 6
    iput-boolean p3, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 8
    iput-boolean p5, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 9
    iput-boolean p6, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->f:Z

    .line 10
    iput-boolean p7, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->g:Z

    return-void
.end method

.method public static a(Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;ZZZZZI)Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;
    .locals 10

    .line 1
    and-int/lit8 v0, p6, 0x1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 7
    .line 8
    move v3, v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v3, v1

    .line 11
    :goto_0
    and-int/lit8 v0, p6, 0x2

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-boolean p1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 16
    .line 17
    :cond_1
    move v4, p1

    .line 18
    and-int/lit8 p1, p6, 0x4

    .line 19
    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    iget-boolean p2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 23
    .line 24
    :cond_2
    move v5, p2

    .line 25
    and-int/lit8 p1, p6, 0x8

    .line 26
    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    iget-boolean p3, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 30
    .line 31
    :cond_3
    move v6, p3

    .line 32
    and-int/lit8 p1, p6, 0x10

    .line 33
    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    iget-boolean p4, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 37
    .line 38
    :cond_4
    move v7, p4

    .line 39
    and-int/lit8 p1, p6, 0x20

    .line 40
    .line 41
    if-eqz p1, :cond_5

    .line 42
    .line 43
    iget-boolean p5, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->f:Z

    .line 44
    .line 45
    :cond_5
    move v8, p5

    .line 46
    and-int/lit8 p1, p6, 0x40

    .line 47
    .line 48
    if-eqz p1, :cond_6

    .line 49
    .line 50
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->g:Z

    .line 51
    .line 52
    :cond_6
    move v9, v1

    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    new-instance v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 57
    .line 58
    invoke-direct/range {v2 .. v9}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;-><init>(ZZZZZZZ)V

    .line 59
    .line 60
    .line 61
    return-object v2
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
    instance-of v1, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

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
    check-cast p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 14
    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 16
    .line 17
    if-eq v3, v1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 28
    .line 29
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 30
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 35
    .line 36
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 37
    .line 38
    if-eq v1, v3, :cond_5

    .line 39
    .line 40
    return v2

    .line 41
    :cond_5
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 42
    .line 43
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 44
    .line 45
    if-eq v1, v3, :cond_6

    .line 46
    .line 47
    return v2

    .line 48
    :cond_6
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->f:Z

    .line 49
    .line 50
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->f:Z

    .line 51
    .line 52
    if-eq v1, v3, :cond_7

    .line 53
    .line 54
    return v2

    .line 55
    :cond_7
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->g:Z

    .line 56
    .line 57
    iget-boolean p1, p1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->g:Z

    .line 58
    .line 59
    if-eq p0, p1, :cond_8

    .line 60
    .line 61
    return v2

    .line 62
    :cond_8
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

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
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->f:Z

    .line 35
    .line 36
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->g:Z

    .line 41
    .line 42
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    add-int/2addr p0, v0

    .line 47
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "NotificationsState(isServerStateLoaded="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", areDeviceNotificationsEnabled="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->b:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", isNewMusicEnabled="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->c:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", isConcertsEnabled="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->d:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", isFriendsActivityEnabled="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->e:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", areRenewalReceiptsEnabled="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->f:Z

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", areRenewalReceiptsLoaded="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;->g:Z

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
