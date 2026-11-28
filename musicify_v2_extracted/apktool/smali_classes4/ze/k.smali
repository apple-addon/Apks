.class public final Lze/k;
.super Loe/a;
.source "MusicApp"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lze/k;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lze/n;

.field public final b:LJe/J;

.field public final c:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-object v0, LJe/L;->a:LJe/O;

    .line 2
    .line 3
    sget-object v1, LJe/L;->b:LJe/O;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v2, v0}, LJe/s;->q(I[Ljava/lang/Object;)LJe/s;

    .line 11
    .line 12
    .line 13
    new-instance v0, Lze/J;

    .line 14
    .line 15
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lze/k;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 19
    .line 20
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;[BLjava/util/ArrayList;)V
    .locals 1

    .line 1
    sget-object v0, LJe/K;->b:LJe/J;

    .line 2
    array-length v0, p2

    invoke-static {v0, p2}, LJe/K;->s(I[B)LJe/J;

    move-result-object p2

    .line 3
    invoke-direct {p0}, Loe/a;-><init>()V

    .line 4
    invoke-static {p1}, Lne/m;->h(Ljava/lang/Object;)V

    .line 5
    :try_start_0
    invoke-static {p1}, Lze/n;->a(Ljava/lang/String;)Lze/n;

    move-result-object p1

    iput-object p1, p0, Lze/k;->a:Lze/n;
    :try_end_0
    .catch Lze/n$a; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    iput-object p2, p0, Lze/k;->b:LJe/J;

    iput-object p3, p0, Lze/k;->c:Ljava/util/ArrayList;

    return-void

    :catch_0
    move-exception p0

    .line 7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 8
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    throw p1
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lze/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    check-cast p1, Lze/k;

    .line 7
    .line 8
    iget-object v0, p1, Lze/k;->a:Lze/n;

    .line 9
    .line 10
    iget-object v1, p0, Lze/k;->a:Lze/n;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object v0, p0, Lze/k;->b:LJe/J;

    .line 20
    .line 21
    iget-object v1, p1, Lze/k;->b:LJe/J;

    .line 22
    .line 23
    invoke-static {v0, v1}, Lne/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object p0, p0, Lze/k;->c:Ljava/util/ArrayList;

    .line 31
    .line 32
    iget-object p1, p1, Lze/k;->c:Ljava/util/ArrayList;

    .line 33
    .line 34
    if-nez p0, :cond_3

    .line 35
    .line 36
    if-eqz p1, :cond_5

    .line 37
    .line 38
    :cond_3
    if-eqz p0, :cond_6

    .line 39
    .line 40
    if-nez p1, :cond_4

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_4
    invoke-interface {p0, p1}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_6

    .line 48
    .line 49
    invoke-interface {p1, p0}, Ljava/util/List;->containsAll(Ljava/util/Collection;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_6

    .line 54
    .line 55
    :cond_5
    const/4 p0, 0x1

    .line 56
    return p0

    .line 57
    :cond_6
    :goto_0
    const/4 p0, 0x0

    .line 58
    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lze/k;->b:LJe/J;

    .line 2
    .line 3
    iget-object v1, p0, Lze/k;->c:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object p0, p0, Lze/k;->a:Lze/n;

    .line 6
    .line 7
    filled-new-array {p0, v0, v1}, [Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lze/k;->a:Lze/n;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lze/k;->b:LJe/J;

    .line 8
    .line 9
    invoke-virtual {v1}, LJe/K;->u()[B

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/j;->e([B)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object p0, p0, Lze/k;->c:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    const-string v2, "PublicKeyCredentialDescriptor{\n type="

    .line 24
    .line 25
    const-string v3, ", \n id="

    .line 26
    .line 27
    const-string v4, ", \n transports="

    .line 28
    .line 29
    invoke-static {v2, v0, v3, v1, v4}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "}"

    .line 34
    .line 35
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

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
    iget-object v0, p0, Lze/k;->a:Lze/n;

    .line 8
    .line 9
    invoke-virtual {v0}, Lze/n;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-static {p1, v1, v0}, Lcom/google/android/gms/internal/measurement/h0;->s(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lze/k;->b:LJe/J;

    .line 18
    .line 19
    invoke-virtual {v0}, LJe/K;->u()[B

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const/4 v1, 0x3

    .line 24
    invoke-static {p1, v1, v0}, Lcom/google/android/gms/internal/measurement/h0;->l(Landroid/os/Parcel;I[B)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    iget-object p0, p0, Lze/k;->c:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-static {p1, v0, p0}, Lcom/google/android/gms/internal/measurement/h0;->v(Landroid/os/Parcel;ILjava/util/List;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1, p2}, Lcom/google/android/gms/internal/measurement/h0;->y(Landroid/os/Parcel;I)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
