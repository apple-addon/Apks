.class public final Lcom/apple/android/music/settings2/model/b$b$a;
.super Lcom/apple/android/music/settings2/model/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Z

.field public final i:Loi/a;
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

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;I)V
    .locals 0

    and-int/lit8 p7, p7, 0x40

    if-eqz p7, :cond_0

    const/4 p5, 0x0

    .line 1
    :cond_0
    const-string p7, "title"

    invoke-static {p1, p7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p7, "usersInitials"

    invoke-static {p3, p7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b$b;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->b:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/b$b$a;->c:Ljava/lang/String;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->d:Z

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/b$b$a;->e:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/settings2/model/b$b$a;->f:Ljava/lang/String;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/settings2/model/b$b$a;->g:Ljava/lang/String;

    .line 9
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->h:Z

    .line 10
    iput-object p6, p0, Lcom/apple/android/music/settings2/model/b$b$a;->i:Loi/a;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    check-cast p1, Lcom/apple/android/music/settings2/model/b$b$a;

    .line 11
    .line 12
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$a;->b:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/b$b$a;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->c:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p1, Lcom/apple/android/music/settings2/model/b$b$a;->c:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-boolean v1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->d:Z

    .line 33
    .line 34
    iget-boolean v2, p1, Lcom/apple/android/music/settings2/model/b$b$a;->d:Z

    .line 35
    .line 36
    if-ne v1, v2, :cond_2

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->e:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v2, p1, Lcom/apple/android/music/settings2/model/b$b$a;->e:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->f:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v2, p1, Lcom/apple/android/music/settings2/model/b$b$a;->f:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/b$b$a;->g:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v2, p1, Lcom/apple/android/music/settings2/model/b$b$a;->g:Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_2

    .line 67
    .line 68
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b$a;->h:Z

    .line 69
    .line 70
    iget-boolean p1, p1, Lcom/apple/android/music/settings2/model/b$b$a;->h:Z

    .line 71
    .line 72
    if-ne p0, p1, :cond_2

    .line 73
    .line 74
    return v0

    .line 75
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 76
    return p0
.end method

.method public final hashCode()I
    .locals 10

    .line 1
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$a;->d:Z

    .line 4
    .line 5
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$a;->h:Z

    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v8

    .line 15
    iget-object v5, p0, Lcom/apple/android/music/settings2/model/b$b$a;->f:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v6, p0, Lcom/apple/android/music/settings2/model/b$b$a;->g:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$a;->b:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/b$b$a;->c:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/b$b$a;->e:Ljava/lang/String;

    .line 24
    .line 25
    move-object v7, v1

    .line 26
    move-object v9, v1

    .line 27
    filled-new-array/range {v0 .. v9}, [Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    return p0
.end method
