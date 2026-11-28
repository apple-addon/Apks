.class public final Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J)\u0010\u0011\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\r\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;",
        "",
        "under13",
        "",
        "under18OrCountrysEquivalent",
        "googleAgeSignals",
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;",
        "<init>",
        "(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V",
        "getUnder13",
        "()Z",
        "getUnder18OrCountrysEquivalent",
        "getGoogleAgeSignals",
        "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
        "",
        "Companion",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;


# instance fields
.field private final googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

.field private final under13:Z

.field private final under18OrCountrysEquivalent:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->Companion:Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->copy(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;-><init>(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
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
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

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
    check-cast p1, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 30
    .line 31
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    return v0
.end method

.method public final getGoogleAgeSignals()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUnder13()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getUnder18OrCountrysEquivalent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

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
    iget-boolean v2, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 17
    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    :goto_0
    add-int/2addr v0, p0

    .line 27
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AgeSignals(under13="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under13:Z

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", under18OrCountrysEquivalent="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-boolean v1, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->under18OrCountrysEquivalent:Z

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", googleAgeSignals="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;->googleAgeSignals:Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 p0, 0x29

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method
