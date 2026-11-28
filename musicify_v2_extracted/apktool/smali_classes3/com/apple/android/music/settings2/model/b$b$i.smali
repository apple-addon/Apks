.class public final Lcom/apple/android/music/settings2/model/b$b$i;
.super Lcom/apple/android/music/settings2/model/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "i"
.end annotation


# instance fields
.field public final b:LSa/N;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LSa/N<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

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
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LSa/N;Ljava/lang/String;Ljava/lang/String;Loi/l;I)V
    .locals 1

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x10

    if-eqz p5, :cond_1

    .line 1
    new-instance p4, LI/Y0;

    const/4 p5, 0x4

    invoke-direct {p4, p5}, LI/Y0;-><init>(I)V

    .line 2
    :cond_1
    const-string p5, "onValueChanged"

    invoke-static {p4, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b$b;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/b$b$i;->b:LSa/N;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/b$b$i;->c:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/b$b$i;->d:Ljava/lang/String;

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/b$b$i;->e:Z

    .line 8
    iput-object p4, p0, Lcom/apple/android/music/settings2/model/b$b$i;->f:Loi/l;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$i;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/apple/android/music/settings2/model/b$b$i;->b:LSa/N;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$i;->b:LSa/N;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$i;->c:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$i;->c:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$i;->d:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$i;->d:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b$i;->e:Z

    .line 42
    .line 43
    iget-boolean p1, p1, Lcom/apple/android/music/settings2/model/b$b$i;->e:Z

    .line 44
    .line 45
    if-ne p0, p1, :cond_2

    .line 46
    .line 47
    :goto_0
    const/4 p0, 0x1

    .line 48
    return p0

    .line 49
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 50
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$i;->e:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$i;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/b$b$i;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$i;->b:LSa/N;

    .line 12
    .line 13
    filled-new-array {p0, v1, v2, v0}, [Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method
