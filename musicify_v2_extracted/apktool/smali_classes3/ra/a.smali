.class public final Lra/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

.field public b:D

.field public c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

.field public d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

.field public e:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lra/a;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 5

    .line 2
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;->PlaybackStateProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 3
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;->RepeatModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 4
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->ShuffleModeProtobuf_Unknown:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 5
    sget-object v2, Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;->None:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 6
    const-string v3, "state"

    invoke-static {p1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "repeatMode"

    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "shuffleMode"

    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "autoPlayMode"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    const-wide/16 v3, 0x0

    .line 9
    iput-wide v3, p0, Lra/a;->b:D

    .line 10
    iput-object v0, p0, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 11
    iput-object v1, p0, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 12
    iput-object v2, p0, Lra/a;->e:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lra/a;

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
    check-cast p1, Lra/a;

    .line 12
    .line 13
    iget-object v1, p0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 14
    .line 15
    iget-object v3, p1, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-wide v3, p0, Lra/a;->b:D

    .line 21
    .line 22
    iget-wide v5, p1, Lra/a;->b:D

    .line 23
    .line 24
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 32
    .line 33
    iget-object v3, p1, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 34
    .line 35
    if-eq v1, v3, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget-object v1, p0, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 39
    .line 40
    iget-object v3, p1, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 41
    .line 42
    if-eq v1, v3, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    iget-object p0, p0, Lra/a;->e:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 46
    .line 47
    iget-object p1, p1, Lra/a;->e:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 48
    .line 49
    if-eq p0, p1, :cond_6

    .line 50
    .line 51
    return v2

    .line 52
    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-wide v1, p0, Lra/a;->b:D

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Double;->hashCode(D)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object v0, p0, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v1, p0, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    mul-int/lit8 v1, v1, 0x1f

    .line 35
    .line 36
    iget-object p0, p0, Lra/a;->e:Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;

    .line 37
    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    add-int/2addr p0, v1

    .line 43
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lra/a;->a:Lcom/apple/android/music/remoteclient/generated/PlaybackStateProtobuf;

    .line 2
    .line 3
    iget-wide v1, p0, Lra/a;->b:D

    .line 4
    .line 5
    iget-object v3, p0, Lra/a;->c:Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;

    .line 6
    .line 7
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object p0, p0, Lra/a;->d:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, " rate:"

    .line 26
    .line 27
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, " repeat:"

    .line 34
    .line 35
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v0, " shuffle:"

    .line 39
    .line 40
    invoke-static {v4, v3, v0, p0}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
