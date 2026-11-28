.class public final Lcom/apple/android/music/sdk/SdkLandingViewModel$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/sdk/SdkLandingViewModel;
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

.field public final e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

.field public final f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 7

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    .line 2
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;-><init>(ZZZZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;)V

    return-void
.end method

.method public constructor <init>(ZZZZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a:Z

    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->b:Z

    .line 6
    iput-boolean p3, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->d:Z

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 9
    iput-object p6, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    return-void
.end method

.method public static a(Lcom/apple/android/music/sdk/SdkLandingViewModel$e;ZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;I)Lcom/apple/android/music/sdk/SdkLandingViewModel$e;
    .locals 9

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a:Z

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
    and-int/lit8 v0, p4, 0x2

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-boolean v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->b:Z

    .line 16
    .line 17
    move v4, v0

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move v4, v1

    .line 20
    :goto_1
    and-int/lit8 v0, p4, 0x4

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-boolean p1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 25
    .line 26
    :cond_2
    move v5, p1

    .line 27
    and-int/lit8 p1, p4, 0x8

    .line 28
    .line 29
    if-eqz p1, :cond_3

    .line 30
    .line 31
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->d:Z

    .line 32
    .line 33
    :cond_3
    move v6, v1

    .line 34
    and-int/lit8 p1, p4, 0x10

    .line 35
    .line 36
    if-eqz p1, :cond_4

    .line 37
    .line 38
    iget-object p2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 39
    .line 40
    :cond_4
    move-object v7, p2

    .line 41
    and-int/lit8 p1, p4, 0x20

    .line 42
    .line 43
    if-eqz p1, :cond_5

    .line 44
    .line 45
    iget-object p3, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 46
    .line 47
    :cond_5
    move-object v8, p3

    .line 48
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    new-instance v2, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 52
    .line 53
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;-><init>(ZZZZLcom/apple/android/music/sdk/SdkLandingViewModel$c;Lcom/apple/android/music/sdk/SdkLandingViewModel$b;)V

    .line 54
    .line 55
    .line 56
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
    instance-of v1, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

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
    check-cast p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a:Z

    .line 14
    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a:Z

    .line 16
    .line 17
    if-eq v3, v1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->b:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->b:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 28
    .line 29
    iget-boolean v3, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 30
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->d:Z

    .line 35
    .line 36
    iget-boolean v3, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->d:Z

    .line 37
    .line 38
    if-eq v1, v3, :cond_5

    .line 39
    .line 40
    return v2

    .line 41
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 42
    .line 43
    iget-object v3, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 44
    .line 45
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_6

    .line 50
    .line 51
    return v2

    .line 52
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 55
    .line 56
    if-eq p0, p1, :cond_7

    .line 57
    .line 58
    return v2

    .line 59
    :cond_7
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a:Z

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
    iget-boolean v2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->b:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean v2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-boolean v2, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->d:Z

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v2, 0x0

    .line 29
    iget-object v3, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 30
    .line 31
    if-nez v3, :cond_0

    .line 32
    .line 33
    move v3, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v3}, Lcom/apple/android/music/sdk/SdkLandingViewModel$c;->hashCode()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    :goto_0
    add-int/2addr v0, v3

    .line 40
    mul-int/2addr v0, v1

    .line 41
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 42
    .line 43
    if-nez p0, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    :goto_1
    add-int/2addr v0, v2

    .line 51
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "State(signedIn="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", subscribed="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->b:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", consentRequired="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->c:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", consentGranted="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->d:Z

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", token="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->e:Lcom/apple/android/music/sdk/SdkLandingViewModel$c;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", failure="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/sdk/SdkLandingViewModel$e;->f:Lcom/apple/android/music/sdk/SdkLandingViewModel$b;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p0, ")"

    .line 64
    .line 65
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method
