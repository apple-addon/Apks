.class public final Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:I

.field public f:I

.field public g:I

.field public final h:Z

.field public i:Landroidx/databinding/ViewDataBinding;

.field public final j:Landroidx/databinding/ViewDataBinding;

.field public k:Ljava/util/ArrayList;

.field public l:Ljava/lang/Integer;

.field public m:Z

.field public final n:Ljava/util/LinkedHashMap;

.field public o:Landroid/animation/Animator;

.field public final p:LF/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/b<",
            "Landroid/animation/Animator;",
            ">;"
        }
    .end annotation
.end field

.field public q:Z


# direct methods
.method public constructor <init>(IILjava/lang/String;IIIIZLandroidx/databinding/ViewDataBinding;Landroidx/databinding/ViewDataBinding;)V
    .locals 1

    const-string v0, "wordText"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 2
    iput p2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 3
    iput-object p3, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 4
    iput p4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 5
    iput p5, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    .line 6
    iput p6, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->f:I

    .line 7
    iput p7, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 8
    iput-boolean p8, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 9
    iput-object p9, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    .line 10
    iput-object p10, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    .line 11
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->n:Ljava/util/LinkedHashMap;

    .line 12
    new-instance p1, LF/b;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LF/b;-><init>(Ljava/lang/Object;)V

    .line 13
    iput-object p1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->p:LF/b;

    return-void
.end method

.method public synthetic constructor <init>(IILjava/lang/String;IIZLq8/K9;Lq8/I9;I)V
    .locals 13

    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_0

    .line 14
    const-string v1, ""

    move-object v5, v1

    goto :goto_0

    :cond_0
    move-object/from16 v5, p3

    :goto_0
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    move v6, v1

    goto :goto_1

    :cond_1
    move/from16 v6, p4

    .line 15
    :goto_1
    invoke-static {v5}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v9

    and-int/lit16 v1, v0, 0x100

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    move-object v11, v2

    goto :goto_2

    :cond_2
    move-object/from16 v11, p7

    :goto_2
    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_3

    move-object v12, v2

    goto :goto_3

    :cond_3
    move-object/from16 v12, p8

    :goto_3
    move/from16 v8, p5

    move-object v2, p0

    move v3, p1

    move v4, p2

    move/from16 v7, p5

    move/from16 v10, p6

    .line 16
    invoke-direct/range {v2 .. v12}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;-><init>(IILjava/lang/String;IIIIZLandroidx/databinding/ViewDataBinding;Landroidx/databinding/ViewDataBinding;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->q:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->p:LF/b;

    .line 5
    .line 6
    invoke-virtual {v0}, LF/b;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_5

    .line 11
    .line 12
    iget v1, v0, LF/b;->c:I

    .line 13
    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 15
    .line 16
    if-ltz v1, :cond_5

    .line 17
    .line 18
    :goto_0
    add-int/lit8 v2, v1, -0x1

    .line 19
    .line 20
    iget-object v3, v0, LF/b;->b:[Ljava/lang/Object;

    .line 21
    .line 22
    aget-object v3, v3, v1

    .line 23
    .line 24
    check-cast v3, Landroid/animation/Animator;

    .line 25
    .line 26
    instance-of v4, v3, LN7/c;

    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    move-object v4, v3

    .line 32
    check-cast v4, LN7/c;

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    move-object v4, v5

    .line 36
    :goto_1
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-interface {v4}, LN7/c;->getTag()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    :cond_1
    const-string v4, "KARAOKE_WORD_LIFT_TAG"

    .line 43
    .line 44
    invoke-static {v5, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_3

    .line 49
    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    invoke-virtual {v3}, Landroid/animation/Animator;->cancel()V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget v3, v0, LF/b;->c:I

    .line 56
    .line 57
    if-ge v1, v3, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0, v1}, LF/b;->d(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    :cond_3
    if-gez v2, :cond_4

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    move v1, v2

    .line 66
    goto :goto_0

    .line 67
    :cond_5
    :goto_2
    const/4 v0, 0x0

    .line 68
    iput-boolean v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->q:Z

    .line 69
    .line 70
    return-void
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
    instance-of v1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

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
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 12
    .line 13
    iget v1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 14
    .line 15
    iget v3, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 16
    .line 17
    if-eq v3, v1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 21
    .line 22
    iget v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 39
    .line 40
    iget v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 41
    .line 42
    if-eq v1, v3, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    iget v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    .line 46
    .line 47
    iget v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    .line 48
    .line 49
    if-eq v1, v3, :cond_6

    .line 50
    .line 51
    return v2

    .line 52
    :cond_6
    iget v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->f:I

    .line 53
    .line 54
    iget v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->f:I

    .line 55
    .line 56
    if-eq v1, v3, :cond_7

    .line 57
    .line 58
    return v2

    .line 59
    :cond_7
    iget v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 60
    .line 61
    iget v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 62
    .line 63
    if-eq v1, v3, :cond_8

    .line 64
    .line 65
    return v2

    .line 66
    :cond_8
    iget-boolean v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 67
    .line 68
    iget-boolean v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 69
    .line 70
    if-eq v1, v3, :cond_9

    .line 71
    .line 72
    return v2

    .line 73
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    .line 74
    .line 75
    iget-object v3, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    .line 76
    .line 77
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_a

    .line 82
    .line 83
    return v2

    .line 84
    :cond_a
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    .line 85
    .line 86
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    .line 87
    .line 88
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-nez p0, :cond_b

    .line 93
    .line 94
    return v2

    .line 95
    :cond_b
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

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
    iget v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 23
    .line 24
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    .line 29
    .line 30
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->f:I

    .line 35
    .line 36
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 41
    .line 42
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-boolean v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 47
    .line 48
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget-object v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    if-nez v2, :cond_0

    .line 56
    .line 57
    move v2, v3

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    :goto_0
    add-int/2addr v0, v2

    .line 64
    mul-int/2addr v0, v1

    .line 65
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    .line 66
    .line 67
    if-nez p0, :cond_1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    :goto_1
    add-int/2addr v0, v3

    .line 75
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->f:I

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->g:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->i:Landroidx/databinding/ViewDataBinding;

    .line 6
    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v4, "WordProperties(lineId="

    .line 10
    .line 11
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 15
    .line 16
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v4, ", wordId="

    .line 20
    .line 21
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 25
    .line 26
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v4, ", wordText="

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->c:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v4, ", begin="

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->d:I

    .line 45
    .line 46
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v4, ", duration="

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget v4, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    .line 55
    .line 56
    const-string v5, ", cumulativeDuration="

    .line 57
    .line 58
    const-string v6, ", cumulativeWordLength="

    .line 59
    .line 60
    invoke-static {v3, v4, v5, v0, v6}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    const-string v0, ", isBackground="

    .line 67
    .line 68
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    iget-boolean v0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 72
    .line 73
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    const-string v0, ", wordBinding="

    .line 77
    .line 78
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v0, ", bgWordBinding="

    .line 85
    .line 86
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    iget-object p0, p0, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->j:Landroidx/databinding/ViewDataBinding;

    .line 90
    .line 91
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string p0, ")"

    .line 95
    .line 96
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method
