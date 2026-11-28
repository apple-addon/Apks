.class public final Lze/E;
.super Loe/a;
.source "MusicApp"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lze/E;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:LJe/J;

.field public final b:LJe/J;

.field public final c:LJe/J;

.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lze/F;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lze/E;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    new-instance v0, LJe/N;

    .line 9
    .line 10
    const-wide/16 v1, 0x1

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, LJe/N;-><init>(J)V

    .line 13
    .line 14
    .line 15
    new-instance v0, LJe/N;

    .line 16
    .line 17
    const-wide/16 v1, 0x2

    .line 18
    .line 19
    invoke-direct {v0, v1, v2}, LJe/N;-><init>(J)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LJe/N;

    .line 23
    .line 24
    const-wide/16 v1, 0x3

    .line 25
    .line 26
    invoke-direct {v0, v1, v2}, LJe/N;-><init>(J)V

    .line 27
    .line 28
    .line 29
    new-instance v0, LJe/N;

    .line 30
    .line 31
    const-wide/16 v1, 0x4

    .line 32
    .line 33
    invoke-direct {v0, v1, v2}, LJe/N;-><init>(J)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>(LJe/J;LJe/J;LJe/J;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Loe/a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lze/E;->a:LJe/J;

    .line 5
    .line 6
    iput-object p2, p0, Lze/E;->b:LJe/J;

    .line 7
    .line 8
    iput-object p3, p0, Lze/E;->c:LJe/J;

    .line 9
    .line 10
    iput p4, p0, Lze/E;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lze/E;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    check-cast p1, Lze/E;

    .line 7
    .line 8
    iget-object v0, p1, Lze/E;->a:LJe/J;

    .line 9
    .line 10
    iget-object v1, p0, Lze/E;->a:LJe/J;

    .line 11
    .line 12
    invoke-static {v1, v0}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lze/E;->b:LJe/J;

    .line 19
    .line 20
    iget-object v1, p1, Lze/E;->b:LJe/J;

    .line 21
    .line 22
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lze/E;->c:LJe/J;

    .line 29
    .line 30
    iget-object v1, p1, Lze/E;->c:LJe/J;

    .line 31
    .line 32
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    iget p0, p0, Lze/E;->d:I

    .line 39
    .line 40
    iget p1, p1, Lze/E;->d:I

    .line 41
    .line 42
    if-ne p0, p1, :cond_1

    .line 43
    .line 44
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 47
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, Lze/E;->d:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lze/E;->b:LJe/J;

    .line 8
    .line 9
    iget-object v2, p0, Lze/E;->c:LJe/J;

    .line 10
    .line 11
    iget-object p0, p0, Lze/E;->a:LJe/J;

    .line 12
    .line 13
    filled-new-array {p0, v1, v2, v0}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lze/E;->a:LJe/J;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    move-object v1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, LJe/K;->u()[B

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/j;->e([B)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Lze/E;->b:LJe/J;

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    move-object v2, v0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    invoke-virtual {v2}, LJe/K;->u()[B

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    :goto_1
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/j;->e([B)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    iget-object v3, p0, Lze/E;->c:LJe/J;

    .line 31
    .line 32
    if-nez v3, :cond_2

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    invoke-virtual {v3}, LJe/K;->u()[B

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    :goto_2
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/j;->e([B)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v3, "HmacSecretExtension{coseKeyAgreement="

    .line 44
    .line 45
    const-string v4, ", saltEnc="

    .line 46
    .line 47
    const-string v5, ", saltAuth="

    .line 48
    .line 49
    invoke-static {v3, v1, v4, v2, v5}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v0, ", getPinUvAuthProtocol="

    .line 57
    .line 58
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    iget p0, p0, Lze/E;->d:I

    .line 62
    .line 63
    const-string v0, "}"

    .line 64
    .line 65
    invoke-static {p0, v0, v1}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    const/16 p2, 0x4f45

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/h0;->x(Landroid/os/Parcel;I)I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x0

    .line 8
    iget-object v1, p0, Lze/E;->a:LJe/J;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    move-object v1, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {v1}, LJe/K;->u()[B

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    :goto_0
    const/4 v2, 0x1

    .line 19
    invoke-static {p1, v2, v1}, Lcom/google/android/gms/internal/measurement/h0;->l(Landroid/os/Parcel;I[B)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lze/E;->b:LJe/J;

    .line 23
    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    move-object v1, v0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {v1}, LJe/K;->u()[B

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_1
    const/4 v2, 0x2

    .line 33
    invoke-static {p1, v2, v1}, Lcom/google/android/gms/internal/measurement/h0;->l(Landroid/os/Parcel;I[B)V

    .line 34
    .line 35
    .line 36
    iget-object v1, p0, Lze/E;->c:LJe/J;

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {v1}, LJe/K;->u()[B

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :goto_2
    const/4 v1, 0x3

    .line 46
    invoke-static {p1, v1, v0}, Lcom/google/android/gms/internal/measurement/h0;->l(Landroid/os/Parcel;I[B)V

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x4

    .line 50
    invoke-static {p1, v0, v0}, Lcom/google/android/gms/internal/measurement/h0;->w(Landroid/os/Parcel;II)V

    .line 51
    .line 52
    .line 53
    iget p0, p0, Lze/E;->d:I

    .line 54
    .line 55
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/h0;->y(Landroid/os/Parcel;I)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
