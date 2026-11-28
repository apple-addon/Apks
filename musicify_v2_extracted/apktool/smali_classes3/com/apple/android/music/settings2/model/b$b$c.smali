.class public final Lcom/apple/android/music/settings2/model/b$b$c;
.super Lcom/apple/android/music/settings2/model/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:Ljava/lang/String;

.field public final f:LSa/M;

.field public final g:Z

.field public final h:Z

.field public final i:Loi/l;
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

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LSa/M;ZZLoi/l;I)V
    .locals 2

    and-int/lit8 v0, p8, 0x4

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object p2, v1

    :cond_0
    and-int/lit8 v0, p8, 0x10

    if-eqz v0, :cond_1

    move-object p3, v1

    :cond_1
    and-int/lit8 p8, p8, 0x20

    if-eqz p8, :cond_2

    move-object p4, v1

    .line 1
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b$b;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/b$b$c;->b:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/b$b$c;->c:Ljava/lang/String;

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/b$b$c;->d:Z

    .line 5
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/b$b$c;->e:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/settings2/model/b$b$c;->f:LSa/M;

    .line 7
    iput-boolean p5, p0, Lcom/apple/android/music/settings2/model/b$b$c;->g:Z

    .line 8
    iput-boolean p6, p0, Lcom/apple/android/music/settings2/model/b$b$c;->h:Z

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/settings2/model/b$b$c;->i:Loi/l;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->b:Ljava/lang/String;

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
    instance-of v0, p1, Lcom/apple/android/music/settings2/model/b$b$c;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lcom/apple/android/music/settings2/model/b$b$c;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/apple/android/music/settings2/model/b$b$c;->b:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$c;->b:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->c:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$c;->c:Ljava/lang/String;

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
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->d:Z

    .line 32
    .line 33
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$c;->d:Z

    .line 34
    .line 35
    if-ne v0, v1, :cond_2

    .line 36
    .line 37
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->e:Ljava/lang/String;

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$c;->e:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->f:LSa/M;

    .line 48
    .line 49
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$c;->f:LSa/M;

    .line 50
    .line 51
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->g:Z

    .line 58
    .line 59
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$c;->g:Z

    .line 60
    .line 61
    if-ne v0, v1, :cond_2

    .line 62
    .line 63
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->h:Z

    .line 64
    .line 65
    iget-boolean p1, p1, Lcom/apple/android/music/settings2/model/b$b$c;->h:Z

    .line 66
    .line 67
    if-ne p0, p1, :cond_2

    .line 68
    .line 69
    :goto_0
    const/4 p0, 0x1

    .line 70
    return p0

    .line 71
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 72
    return p0
.end method

.method public final hashCode()I
    .locals 8

    .line 1
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->d:Z

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->g:Z

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->h:Z

    .line 16
    .line 17
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/b$b$c;->e:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v5, p0, Lcom/apple/android/music/settings2/model/b$b$c;->f:LSa/M;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$c;->b:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/b$b$c;->c:Ljava/lang/String;

    .line 28
    .line 29
    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0
.end method
