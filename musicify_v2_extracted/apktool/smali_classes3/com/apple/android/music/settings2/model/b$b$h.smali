.class public final Lcom/apple/android/music/settings2/model/b$b$h;
.super Lcom/apple/android/music/settings2/model/b$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings2/model/b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "h"
.end annotation


# instance fields
.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:Z

.field public final f:Lui/f;

.field public final g:Ljava/lang/String;

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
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

.method public constructor <init>(ILui/f;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/settings2/model/b$b;-><init>()V

    .line 2
    iput p1, p0, Lcom/apple/android/music/settings2/model/b$b$h;->b:I

    .line 3
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/settings2/model/b$b$h;->c:Ljava/lang/String;

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/b$b$h;->d:Z

    .line 5
    iput-boolean p1, p0, Lcom/apple/android/music/settings2/model/b$b$h;->e:Z

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/b$b$h;->f:Lui/f;

    .line 7
    iput-object p3, p0, Lcom/apple/android/music/settings2/model/b$b$h;->g:Ljava/lang/String;

    .line 8
    iput-object p4, p0, Lcom/apple/android/music/settings2/model/b$b$h;->h:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Lcom/apple/android/music/settings2/model/b$b$h;->i:Ljava/lang/String;

    .line 10
    iput-object p6, p0, Lcom/apple/android/music/settings2/model/b$b$h;->j:Ljava/lang/String;

    .line 11
    iput-object p7, p0, Lcom/apple/android/music/settings2/model/b$b$h;->k:Loi/l;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->e:Z

    .line 2
    .line 3
    return p0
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
    instance-of v0, p1, Lcom/apple/android/music/settings2/model/b$b$h;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lcom/apple/android/music/settings2/model/b$b$h;

    .line 10
    .line 11
    iget v0, p1, Lcom/apple/android/music/settings2/model/b$b$h;->b:I

    .line 12
    .line 13
    iget v1, p0, Lcom/apple/android/music/settings2/model/b$b$h;->b:I

    .line 14
    .line 15
    if-ne v1, v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->c:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->c:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->d:Z

    .line 28
    .line 29
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->d:Z

    .line 30
    .line 31
    if-ne v0, v1, :cond_2

    .line 32
    .line 33
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->e:Z

    .line 34
    .line 35
    iget-boolean v1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->e:Z

    .line 36
    .line 37
    if-ne v0, v1, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->f:Lui/f;

    .line 40
    .line 41
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->f:Lui/f;

    .line 42
    .line 43
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->g:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->g:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->h:Ljava/lang/String;

    .line 60
    .line 61
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->h:Ljava/lang/String;

    .line 62
    .line 63
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->i:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->i:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_2

    .line 78
    .line 79
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->j:Ljava/lang/String;

    .line 80
    .line 81
    iget-object p1, p1, Lcom/apple/android/music/settings2/model/b$b$h;->j:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_2

    .line 88
    .line 89
    :goto_0
    const/4 p0, 0x1

    .line 90
    return p0

    .line 91
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 92
    return p0
.end method

.method public final hashCode()I
    .locals 11

    .line 1
    iget v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->b:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->d:Z

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v4

    .line 13
    iget-boolean v0, p0, Lcom/apple/android/music/settings2/model/b$b$h;->e:Z

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    iget-object v7, p0, Lcom/apple/android/music/settings2/model/b$b$h;->g:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v8, p0, Lcom/apple/android/music/settings2/model/b$b$h;->h:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/b$b$h;->c:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    iget-object v6, p0, Lcom/apple/android/music/settings2/model/b$b$h;->f:Lui/f;

    .line 27
    .line 28
    iget-object v9, p0, Lcom/apple/android/music/settings2/model/b$b$h;->i:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v10, p0, Lcom/apple/android/music/settings2/model/b$b$h;->j:Ljava/lang/String;

    .line 31
    .line 32
    filled-new-array/range {v1 .. v10}, [Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    return p0
.end method
