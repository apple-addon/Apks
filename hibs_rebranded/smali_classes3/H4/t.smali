.class public LH4/t;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:I = 0x0

.field public static final f:I = 0x1

.field public static final g:I = 0x2

.field public static final h:I = 0x3

.field public static final i:I = 0x4

.field public static final j:I = 0x5

.field public static final k:I = 0x6

.field public static final l:I = 0x7

.field public static final m:I = 0x8

.field public static final n:I = 0x9

.field public static final o:I = 0xa

.field public static final p:I = 0xb

.field public static final q:I = 0xc

.field public static final r:I = 0xd

.field public static final s:I = 0xe

.field public static final t:I = 0xf

.field public static final u:I = 0x10


# instance fields
.field public a:Ljava/lang/String;

.field public b:I

.field public c:Lcom/hiby/music/sdk/net/smb/SmbDevice;

.field public d:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LH4/t;->b:I

    .line 5
    .line 6
    iput-object p2, p0, LH4/t;->a:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;
    .locals 1

    .line 1
    iget-object v0, p0, LH4/t;->d:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lcom/hiby/music/sdk/net/smb/SmbDevice;
    .locals 1

    .line 1
    iget-object v0, p0, LH4/t;->c:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH4/t;->d:Lcom/auraudio/music/smartplayer/mediaprovider/ServerItemManager$ServerItem;

    .line 2
    .line 3
    return-void
.end method

.method public d(Lcom/hiby/music/sdk/net/smb/SmbDevice;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH4/t;->c:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 2
    .line 3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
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
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    check-cast p1, LH4/t;

    .line 20
    .line 21
    iget v2, p0, LH4/t;->b:I

    .line 22
    .line 23
    iget v3, p1, LH4/t;->b:I

    .line 24
    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    iget-object v2, p0, LH4/t;->a:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p1, LH4/t;->a:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    iget-object v2, p0, LH4/t;->c:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 38
    .line 39
    iget-object p1, p1, LH4/t;->c:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 40
    .line 41
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    const/4 v0, 0x0

    .line 49
    :goto_0
    return v0

    .line 50
    :cond_3
    :goto_1
    return v1
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, LH4/t;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget v1, p0, LH4/t;->b:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LH4/t;->c:Lcom/hiby/music/sdk/net/smb/SmbDevice;

    .line 10
    .line 11
    const/4 v3, 0x3

    .line 12
    new-array v3, v3, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-object v0, v3, v4

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    aput-object v1, v3, v0

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    aput-object v2, v3, v0

    .line 22
    .line 23
    invoke-static {v3}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    return v0
.end method
