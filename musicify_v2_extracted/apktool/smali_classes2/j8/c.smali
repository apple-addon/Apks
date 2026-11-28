.class public final Lj8/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lj8/C;

.field public final b:Lj8/C;

.field public final c:LSb/B3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LSb/B3<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/lang/String;

.field public final e:Lcom/apple/android/music/concerts/z;

.field public final f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

.field public final g:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

.field public final h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

.field public final i:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;


# direct methods
.method public constructor <init>(Lj8/C;Lj8/C;LSb/B3;Ljava/lang/String;Lcom/apple/android/music/concerts/z;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;)V
    .locals 1

    .line 1
    const-string v0, "recentLocationsState"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "searchResultUiState"

    .line 7
    .line 8
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lj8/c;->a:Lj8/C;

    .line 15
    .line 16
    iput-object p2, p0, Lj8/c;->b:Lj8/C;

    .line 17
    .line 18
    iput-object p3, p0, Lj8/c;->c:LSb/B3;

    .line 19
    .line 20
    iput-object p4, p0, Lj8/c;->d:Ljava/lang/String;

    .line 21
    .line 22
    iput-object p5, p0, Lj8/c;->e:Lcom/apple/android/music/concerts/z;

    .line 23
    .line 24
    iput-object p6, p0, Lj8/c;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 25
    .line 26
    iput-object p7, p0, Lj8/c;->g:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 27
    .line 28
    iput-object p8, p0, Lj8/c;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 29
    .line 30
    iput-object p9, p0, Lj8/c;->i:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lj8/c;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lj8/c;

    .line 12
    .line 13
    iget-object v0, p1, Lj8/c;->a:Lj8/C;

    .line 14
    .line 15
    iget-object v1, p0, Lj8/c;->a:Lj8/C;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    iget-object v0, p0, Lj8/c;->b:Lj8/C;

    .line 25
    .line 26
    iget-object v1, p1, Lj8/c;->b:Lj8/C;

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    iget-object v0, p0, Lj8/c;->c:LSb/B3;

    .line 36
    .line 37
    iget-object v1, p1, Lj8/c;->c:LSb/B3;

    .line 38
    .line 39
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_4

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_4
    iget-object v0, p0, Lj8/c;->d:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v1, p1, Lj8/c;->d:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_5

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_5
    iget-object v0, p0, Lj8/c;->e:Lcom/apple/android/music/concerts/z;

    .line 58
    .line 59
    iget-object v1, p1, Lj8/c;->e:Lcom/apple/android/music/concerts/z;

    .line 60
    .line 61
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_6

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_6
    iget-object v0, p0, Lj8/c;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 69
    .line 70
    iget-object v1, p1, Lj8/c;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-nez v0, :cond_7

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_7
    iget-object v0, p0, Lj8/c;->g:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 80
    .line 81
    iget-object v1, p1, Lj8/c;->g:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-nez v0, :cond_8

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_8
    iget-object v0, p0, Lj8/c;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 91
    .line 92
    iget-object v1, p1, Lj8/c;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_9

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_9
    iget-object p0, p0, Lj8/c;->i:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 102
    .line 103
    iget-object p1, p1, Lj8/c;->i:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    if-nez p0, :cond_a

    .line 110
    .line 111
    :goto_0
    const/4 p0, 0x0

    .line 112
    return p0

    .line 113
    :cond_a
    :goto_1
    const/4 p0, 0x1

    .line 114
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lj8/c;->a:Lj8/C;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    move v1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, Lj8/C;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    :goto_0
    mul-int/lit8 v1, v1, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lj8/c;->b:Lj8/C;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move v2, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Lj8/C;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_1
    add-int/2addr v1, v2

    .line 25
    mul-int/lit8 v1, v1, 0x1f

    .line 26
    .line 27
    iget-object v2, p0, Lj8/c;->c:LSb/B3;

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    add-int/2addr v2, v1

    .line 34
    mul-int/lit8 v2, v2, 0x1f

    .line 35
    .line 36
    iget-object v1, p0, Lj8/c;->d:Ljava/lang/String;

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    :goto_2
    add-int/2addr v2, v0

    .line 46
    mul-int/lit8 v2, v2, 0x1f

    .line 47
    .line 48
    iget-object v0, p0, Lj8/c;->e:Lcom/apple/android/music/concerts/z;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    add-int/2addr v0, v2

    .line 55
    mul-int/lit8 v0, v0, 0x1f

    .line 56
    .line 57
    iget-object v1, p0, Lj8/c;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 58
    .line 59
    invoke-virtual {v1}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    add-int/2addr v1, v0

    .line 64
    mul-int/lit8 v1, v1, 0x1f

    .line 65
    .line 66
    iget-object v0, p0, Lj8/c;->g:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 67
    .line 68
    invoke-virtual {v0}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    add-int/2addr v0, v1

    .line 73
    mul-int/lit8 v0, v0, 0x1f

    .line 74
    .line 75
    iget-object v1, p0, Lj8/c;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 76
    .line 77
    invoke-virtual {v1}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    add-int/2addr v1, v0

    .line 82
    mul-int/lit8 v1, v1, 0x1f

    .line 83
    .line 84
    iget-object p0, p0, Lj8/c;->i:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 85
    .line 86
    invoke-virtual {p0}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    add-int/2addr p0, v1

    .line 91
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ConcertHubLocationPickerState(selectedLocationState="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lj8/c;->a:Lj8/C;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", nearbyLocationState="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lj8/c;->b:Lj8/C;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", recentLocationsState="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lj8/c;->c:LSb/B3;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", queryState="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lj8/c;->d:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", searchResultUiState="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lj8/c;->e:Lcom/apple/android/music/concerts/z;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", onQueryChanged="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lj8/c;->f:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$a;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", onLocationSelected="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lj8/c;->g:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$b;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", onFetchNearbyLocation="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lj8/c;->h:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", onClearRecentLocations="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object p0, p0, Lj8/c;->i:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 89
    .line 90
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string p0, ")"

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0
.end method
