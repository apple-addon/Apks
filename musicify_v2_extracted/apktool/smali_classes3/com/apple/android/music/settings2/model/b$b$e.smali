.class public final Lcom/apple/android/music/settings2/model/b$b$e;
.super Lcom/apple/android/music/settings2/model/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field public final b:Z

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Z

.field public final f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "title"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onValueChanged"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b$b;-><init>()V

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/b$b$e;->b:Z

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/b$b$e;->c:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/b$b$e;->d:Ljava/lang/String;

    .line 5
    iput-boolean p4, p0, Lcom/apple/android/music/settings2/model/b$b$e;->e:Z

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/settings2/model/b$b$e;->f:Loi/l;

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;I)V
    .locals 6

    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    move-object v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    const/4 p4, 0x1

    :cond_1
    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move v4, p4

    move-object v5, p5

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/settings2/model/b$b$e;-><init>(ZLjava/lang/String;Ljava/lang/String;ZLoi/l;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$e;->c:Ljava/lang/String;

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
    instance-of v1, p1, Lcom/apple/android/music/settings2/model/b$b$e;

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
    check-cast p1, Lcom/apple/android/music/settings2/model/b$b$e;

    .line 12
    .line 13
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$e;->b:Z

    .line 14
    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/b$b$e;->b:Z

    .line 16
    .line 17
    if-ne v3, v1, :cond_2

    .line 18
    .line 19
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$e;->c:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$e;->c:Ljava/lang/String;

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
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$e;->d:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/b$b$e;->d:Ljava/lang/String;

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
    iget-boolean p1, p1, Lcom/apple/android/music/settings2/model/b$b$e;->e:Z

    .line 40
    .line 41
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b$e;->e:Z

    .line 42
    .line 43
    if-ne p0, p1, :cond_2

    .line 44
    .line 45
    return v0

    .line 46
    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$e;->b:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/b$b$e;->e:Z

    .line 8
    .line 9
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/b$b$e;->c:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$e;->d:Ljava/lang/String;

    .line 16
    .line 17
    filled-new-array {v0, v2, p0, v1}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method
