.class public final Lcom/apple/android/music/settings2/model/b$b$g;
.super Lcom/apple/android/music/settings2/model/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:Ljava/lang/String;

.field public final e:Z

.field public final f:Z

.field public final g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZZLoi/a;I)V
    .locals 2

    and-int/lit8 v0, p7, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 v0, p7, 0x8

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    move p4, v1

    :cond_1
    and-int/lit8 p7, p7, 0x10

    if-eqz p7, :cond_2

    move p5, v1

    .line 1
    :cond_2
    const-string p7, "title"

    invoke-static {p1, p7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b$b;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/b$b$g;->b:Ljava/lang/String;

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/settings2/model/b$b$g;->c:Z

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/b$b$g;->d:Ljava/lang/String;

    .line 6
    iput-boolean p4, p0, Lcom/apple/android/music/settings2/model/b$b$g;->e:Z

    .line 7
    iput-boolean p5, p0, Lcom/apple/android/music/settings2/model/b$b$g;->f:Z

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/settings2/model/b$b$g;->g:Loi/a;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$g;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b$g;->f:Z

    .line 2
    .line 3
    return p0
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
    instance-of v1, p1, Lcom/apple/android/music/settings2/model/b$b$g;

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
    check-cast p1, Lcom/apple/android/music/settings2/model/b$b$g;

    .line 12
    .line 13
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$g;->b:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$g;->b:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$g;->c:Z

    .line 24
    .line 25
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/b$b$g;->c:Z

    .line 26
    .line 27
    if-ne v3, v1, :cond_2

    .line 28
    .line 29
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$g;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$g;->d:Ljava/lang/String;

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
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$g;->e:Z

    .line 40
    .line 41
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/b$b$g;->e:Z

    .line 42
    .line 43
    if-ne v3, v1, :cond_2

    .line 44
    .line 45
    iget-boolean p1, p1, Lcom/apple/android/music/settings2/model/b$b$g;->f:Z

    .line 46
    .line 47
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b$g;->f:Z

    .line 48
    .line 49
    if-ne p0, p1, :cond_2

    .line 50
    .line 51
    return v0

    .line 52
    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$g;->c:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/b$b$g;->e:Z

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-boolean v2, p0, Lcom/apple/android/music/settings2/model/b$b$g;->f:Z

    .line 14
    .line 15
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$g;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$g;->d:Ljava/lang/String;

    .line 22
    .line 23
    filled-new-array {v3, v0, p0, v1, v2}, [Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
.end method
