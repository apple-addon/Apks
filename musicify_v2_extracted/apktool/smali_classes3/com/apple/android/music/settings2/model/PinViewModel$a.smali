.class public final Lcom/apple/android/music/settings2/model/PinViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/PinViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/model/PinViewModel$a$a;
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

.field public final c:Z

.field public final d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/apple/android/music/settings2/model/PinViewModel$a;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 1

    .line 7
    sget-object p1, Lcom/apple/android/music/settings2/model/PinViewModel$b;->UNLOCK:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    const/4 v0, 0x0

    .line 8
    invoke-direct {p0, v0, p1, v0, v0}, Lcom/apple/android/music/settings2/model/PinViewModel$a;-><init>(ZLcom/apple/android/music/settings2/model/PinViewModel$b;ZI)V

    return-void
.end method

.method public constructor <init>(ZLcom/apple/android/music/settings2/model/PinViewModel$b;ZI)V
    .locals 1

    const-string v0, "stage"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a:Z

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->c:Z

    .line 6
    iput p4, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    return-void
.end method

.method public static a(Lcom/apple/android/music/settings2/model/PinViewModel$a;Lcom/apple/android/music/settings2/model/PinViewModel$b;ZII)Lcom/apple/android/music/settings2/model/PinViewModel$a;
    .locals 2

    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a:Z

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p4, 0x2

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 14
    .line 15
    :cond_1
    and-int/lit8 p4, p4, 0x8

    .line 16
    .line 17
    if-eqz p4, :cond_2

    .line 18
    .line 19
    iget p3, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 20
    .line 21
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    const-string p0, "stage"

    .line 25
    .line 26
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 30
    .line 31
    invoke-direct {p0, v0, p1, p2, p3}, Lcom/apple/android/music/settings2/model/PinViewModel$a;-><init>(ZLcom/apple/android/music/settings2/model/PinViewModel$b;ZI)V

    .line 32
    .line 33
    .line 34
    return-object p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 10
    .line 11
    iget-boolean v0, p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a:Z

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a:Z

    .line 14
    .line 15
    if-eq v1, v0, :cond_2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 19
    .line 20
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 21
    .line 22
    if-eq v0, v1, :cond_3

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_3
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->c:Z

    .line 26
    .line 27
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;->c:Z

    .line 28
    .line 29
    if-eq v0, v1, :cond_4

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_4
    iget p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 33
    .line 34
    iget p1, p1, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 35
    .line 36
    if-eq p0, p1, :cond_5

    .line 37
    .line 38
    :goto_0
    const/4 p0, 0x0

    .line 39
    return p0

    .line 40
    :cond_5
    :goto_1
    const/4 p0, 0x1

    .line 41
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a:Z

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
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->c:Z

    .line 19
    .line 20
    invoke-static {v2, v1, v0}, LF9/j;->b(IIZ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 25
    .line 26
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    add-int/2addr p0, v0

    .line 31
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "PinUiState(isDialogOpen="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", stage="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", isError="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->c:Z

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", entryAttempt="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget p0, p0, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 39
    .line 40
    const-string v1, ")"

    .line 41
    .line 42
    invoke-static {p0, v1, v0}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method
