.class public final Lcom/apple/android/music/settings2/model/b$b$d;
.super Lcom/apple/android/music/settings2/model/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Z

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LSa/Q;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Lkotlin/jvm/internal/k;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/util/List<",
            "LSa/Q;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "entries"

    .line 2
    .line 3
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b$b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/apple/android/music/settings2/model/b$b$d;->b:I

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/b$b$d;->c:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/b$b$d;->d:Ljava/lang/String;

    .line 14
    .line 15
    iput-boolean p4, p0, Lcom/apple/android/music/settings2/model/b$b$d;->e:Z

    .line 16
    .line 17
    iput-object p5, p0, Lcom/apple/android/music/settings2/model/b$b$d;->f:Ljava/util/List;

    .line 18
    .line 19
    check-cast p6, Lkotlin/jvm/internal/k;

    .line 20
    .line 21
    iput-object p6, p0, Lcom/apple/android/music/settings2/model/b$b$d;->g:Lkotlin/jvm/internal/k;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$d;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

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
    instance-of v1, p1, Lcom/apple/android/music/settings2/model/b$b$d;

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
    check-cast p1, Lcom/apple/android/music/settings2/model/b$b$d;

    .line 12
    .line 13
    iget v1, p1, Lcom/apple/android/music/settings2/model/b$b$d;->b:I

    .line 14
    .line 15
    iget v3, p0, Lcom/apple/android/music/settings2/model/b$b$d;->b:I

    .line 16
    .line 17
    if-ne v3, v1, :cond_2

    .line 18
    .line 19
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$d;->c:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$d;->c:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$d;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$d;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$d;->e:Z

    .line 40
    .line 41
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/b$b$d;->e:Z

    .line 42
    .line 43
    if-ne v3, v1, :cond_2

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$d;->f:Ljava/util/List;

    .line 46
    .line 47
    iget-object p1, p1, Lcom/apple/android/music/settings2/model/b$b$d;->f:Ljava/util/List;

    .line 48
    .line 49
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-eqz p0, :cond_2

    .line 54
    .line 55
    return v0

    .line 56
    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/settings2/model/b$b$d;->b:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/b$b$d;->e:Z

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/b$b$d;->f:Ljava/util/List;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$d;->c:Ljava/lang/String;

    .line 16
    .line 17
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$d;->d:Ljava/lang/String;

    .line 18
    .line 19
    filled-new-array {v0, v3, p0, v1, v2}, [Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0
.end method
