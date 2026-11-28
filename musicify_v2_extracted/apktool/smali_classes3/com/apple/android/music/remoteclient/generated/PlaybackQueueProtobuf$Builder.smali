.class public final Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
.super Lcom/google/protobuf/I$b;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/I$b<",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;",
        ">;",
        "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobufOrBuilder;"
    }
.end annotation


# instance fields
.field private bitField0_:I

.field private contentItemBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private contentItem_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private contextBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

.field private homeUserIdentifiers_:Lcom/google/protobuf/Q;

.field private location_:I

.field private participantsBuilder_:Lcom/google/protobuf/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private participants_:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;"
        }
    .end annotation
.end field

.field private queueIdentifier_:Ljava/lang/Object;

.field private requestID_:Ljava/lang/Object;

.field private resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation
.end field

.field private resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

.field private sendingPlaybackQueueTransaction_:Z


# direct methods
.method private constructor <init>()V
    .locals 2

    .line 3
    invoke-direct {p0}, Lcom/google/protobuf/I$b;-><init>()V

    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 5
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 6
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 8
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;-><init>()V

    return-void
.end method

.method private constructor <init>(Lcom/google/protobuf/I$c;)V
    .locals 1

    .line 10
    invoke-direct {p0, p1}, Lcom/google/protobuf/I$b;-><init>(Lcom/google/protobuf/I$c;)V

    .line 11
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 12
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 15
    sget-object p1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->maybeForceBuilderInitialization()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/protobuf/I$c;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;-><init>(Lcom/google/protobuf/I$c;)V

    return-void
.end method

.method private buildPartial0(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->location_:I

    .line 8
    .line 9
    invoke-static {p1, v1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->k(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;I)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    and-int/lit8 v2, v0, 0x4

    .line 16
    .line 17
    if-eqz v2, :cond_2

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 20
    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 31
    .line 32
    :goto_1
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->i(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)V

    .line 33
    .line 34
    .line 35
    or-int/lit8 v1, v1, 0x2

    .line 36
    .line 37
    :cond_2
    and-int/lit8 v2, v0, 0x8

    .line 38
    .line 39
    if-eqz v2, :cond_3

    .line 40
    .line 41
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 42
    .line 43
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->n(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    or-int/lit8 v1, v1, 0x4

    .line 47
    .line 48
    :cond_3
    and-int/lit8 v2, v0, 0x10

    .line 49
    .line 50
    if-eqz v2, :cond_5

    .line 51
    .line 52
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 53
    .line 54
    if-nez v2, :cond_4

    .line 55
    .line 56
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_4
    invoke-virtual {v2}, Lcom/google/protobuf/C0;->b()Lcom/google/protobuf/a;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    check-cast v2, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 64
    .line 65
    :goto_2
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->o(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 66
    .line 67
    .line 68
    or-int/lit8 v1, v1, 0x8

    .line 69
    .line 70
    :cond_5
    and-int/lit8 v2, v0, 0x20

    .line 71
    .line 72
    if-eqz v2, :cond_6

    .line 73
    .line 74
    iget-boolean v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->sendingPlaybackQueueTransaction_:Z

    .line 75
    .line 76
    invoke-static {p1, v2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->p(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Z)V

    .line 77
    .line 78
    .line 79
    or-int/lit8 v1, v1, 0x10

    .line 80
    .line 81
    :cond_6
    and-int/lit8 v0, v0, 0x40

    .line 82
    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->m(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    or-int/lit8 v1, v1, 0x20

    .line 91
    .line 92
    :cond_7
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->a(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)I

    .line 93
    .line 94
    .line 95
    move-result p0

    .line 96
    or-int/2addr p0, v1

    .line 97
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->g(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;I)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method private buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 18
    .line 19
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 20
    .line 21
    and-int/lit8 v0, v0, -0x3

    .line 22
    .line 23
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 26
    .line 27
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->h(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 39
    .line 40
    if-nez v0, :cond_3

    .line 41
    .line 42
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 43
    .line 44
    and-int/lit16 v0, v0, 0x80

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 49
    .line 50
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 55
    .line 56
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 57
    .line 58
    and-int/lit16 v0, v0, -0x81

    .line 59
    .line 60
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 61
    .line 62
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 63
    .line 64
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Ljava/util/List;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->g()Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {p1, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->l(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Ljava/util/List;)V

    .line 73
    .line 74
    .line 75
    :goto_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 76
    .line 77
    and-int/lit16 v0, v0, 0x100

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 82
    .line 83
    invoke-interface {v0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 88
    .line 89
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 90
    .line 91
    and-int/lit16 v0, v0, -0x101

    .line 92
    .line 93
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 94
    .line 95
    :cond_4
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 96
    .line 97
    invoke-static {p1, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->j(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;Lcom/google/protobuf/Q;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method private ensureContentItemIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit8 v0, v0, 0x2

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureHomeUserIdentifiersIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x100

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/google/protobuf/P;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lcom/google/protobuf/P;-><init>(Lcom/google/protobuf/Q;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit16 v0, v0, 0x100

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private ensureParticipantsIsMutable()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0x80

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 15
    .line 16
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 17
    .line 18
    or-int/lit16 v0, v0, 0x80

    .line 19
    .line 20
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private getContentItemFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v2, v2, 0x2

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method private getContextFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method public static final getDescriptor()Lcom/google/protobuf/q$b;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object v0
.end method

.method private getParticipantsFieldBuilder()Lcom/google/protobuf/z0;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/z0<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/z0;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 8
    .line 9
    iget v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit16 v2, v2, 0x80

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/google/protobuf/z0;-><init>(Ljava/util/List;ZLcom/google/protobuf/I$c;Z)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 33
    .line 34
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 35
    .line 36
    return-object p0
.end method

.method private getResolvedPlayerPathFieldBuilder()Lcom/google/protobuf/C0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/protobuf/C0<",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;",
            "Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/google/protobuf/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getResolvedPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->getParentForChildren()Lcom/google/protobuf/I$c;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->isClean()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    invoke-direct {v0, v1, v2, v3}, Lcom/google/protobuf/C0;-><init>(Lcom/google/protobuf/a;Lcom/google/protobuf/a$b;Z)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 26
    .line 27
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 28
    .line 29
    return-object p0
.end method

.method private maybeForceBuilderInitialization()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->access$000()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemFieldBuilder()Lcom/google/protobuf/z0;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContextFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getResolvedPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getParticipantsFieldBuilder()Lcom/google/protobuf/z0;

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method


# virtual methods
.method public addAllContentItem(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addAllHomeUserIdentifiers(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureHomeUserIdentifiersIsMutable()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 5
    .line 6
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public addAllParticipants(Ljava/lang/Iterable;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;)",
            "Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/google/protobuf/b$a;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public addContentItem(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addContentItem(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addContentItem(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addContentItem(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addContentItemBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public addContentItemBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public addHomeUserIdentifiers(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureHomeUserIdentifiersIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addHomeUserIdentifiersBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureHomeUserIdentifiersIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public addParticipants(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 19
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 21
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addParticipants(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 10
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->e(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addParticipants(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 13
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 14
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 17
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addParticipants(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    return-object p0
.end method

.method public addParticipantsBuilder()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getParticipantsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 2
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object v0

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/protobuf/z0;->d(Lcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public addParticipantsBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getParticipantsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object p0

    .line 5
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object v0

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/protobuf/z0;->c(ILcom/google/protobuf/I;)Lcom/google/protobuf/a$a;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    return-object p0
.end method

.method public addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->addRepeatedField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
    .locals 1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    .line 5
    :cond_0
    invoke-static {p0}, Lcom/google/protobuf/a$a;->newUninitializedMessageException(Lcom/google/protobuf/d0;)Lcom/google/protobuf/K0;

    move-result-object p0

    throw p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic build()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
    .locals 2

    .line 3
    new-instance v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    invoke-direct {v0, p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;-><init>(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;)V

    .line 4
    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->buildPartialRepeatedFields(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 5
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->buildPartial0(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)V

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onBuilt()V

    return-object v0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic buildPartial()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->buildPartial()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 4

    .line 5
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clear()Lcom/google/protobuf/I$b;

    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 7
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->location_:I

    .line 8
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    .line 9
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    goto :goto_0

    .line 10
    :cond_0
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 11
    invoke-virtual {v1}, Lcom/google/protobuf/z0;->h()V

    .line 12
    :goto_0
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    and-int/lit8 v1, v1, -0x3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 13
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 14
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    if-eqz v1, :cond_1

    .line 15
    iput-object v2, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 16
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 17
    :cond_1
    const-string v1, ""

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 18
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 19
    iget-object v3, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    if-eqz v3, :cond_2

    .line 20
    iput-object v2, v3, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 21
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 22
    :cond_2
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->sendingPlaybackQueueTransaction_:Z

    .line 23
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 24
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_3

    .line 25
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    goto :goto_1

    .line 26
    :cond_3
    iput-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 27
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 28
    :goto_1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    and-int/lit16 v1, v0, -0x81

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 29
    sget-object v1, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    and-int/lit16 v0, v0, -0x181

    .line 30
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clear()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clear()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearContentItem()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit8 v0, v0, -0x3

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x5

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearField(Lcom/google/protobuf/q$g;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearField(Lcom/google/protobuf/q$g;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearHomeUserIdentifiers()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/protobuf/P;->c:Lcom/google/protobuf/P;

    .line 2
    .line 3
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit16 v0, v0, -0x101

    .line 8
    .line 9
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public clearLocation()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x2

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->location_:I

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clearOneof(Lcom/google/protobuf/q$k;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clearOneof(Lcom/google/protobuf/q$k;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public clearParticipants()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 6
    .line 7
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 8
    .line 9
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 10
    .line 11
    and-int/lit16 v0, v0, -0x81

    .line 12
    .line 13
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 16
    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->h()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public clearQueueIdentifier()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getQueueIdentifier()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x41

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearRequestID()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getRequestID()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 10
    .line 11
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 12
    .line 13
    and-int/lit8 v0, v0, -0x9

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public clearResolvedPlayerPath()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x11

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iput-object v0, v1, Lcom/google/protobuf/C0;->a:Lcom/google/protobuf/a$b;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public clearSendingPlaybackQueueTransaction()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, -0x21

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->sendingPlaybackQueueTransaction_:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 7
    invoke-super {p0}, Lcom/google/protobuf/I$b;->clone()Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/I$b;
    .locals 0

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/b$a;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/d0$a;
    .locals 0

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->clone()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public getContentItem(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getContentItemBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getContentItemBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getContentItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getContentItemList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getContentItemOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getContentItemOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getContextBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x4

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContextFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getContextOrBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;
    .locals 0

    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/d0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getDefaultInstanceForType()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptorForType()Lcom/google/protobuf/q$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueProtobuf_descriptor:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getHomeUserIdentifiers(I)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public getHomeUserIdentifiersBytes(I)Lcom/google/protobuf/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/google/protobuf/Q;->t(I)Lcom/google/protobuf/h;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getHomeUserIdentifiersCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getHomeUserIdentifiersList()Lcom/google/protobuf/w0;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    invoke-interface {p0}, Lcom/google/protobuf/Q;->o()Lcom/google/protobuf/Q;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic getHomeUserIdentifiersList()Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getHomeUserIdentifiersList()Lcom/google/protobuf/w0;

    move-result-object p0

    return-object p0
.end method

.method public getLocation()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->location_:I

    .line 2
    .line 3
    return p0
.end method

.method public getParticipants(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    invoke-virtual {v0, p1, p0}, Lcom/google/protobuf/z0;->m(IZ)Lcom/google/protobuf/a;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 20
    .line 21
    return-object p0
.end method

.method public getParticipantsBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getParticipantsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/protobuf/z0;->k(I)Lcom/google/protobuf/a$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;

    .line 10
    .line 11
    return-object p0
.end method

.method public getParticipantsBuilderList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getParticipantsFieldBuilder()Lcom/google/protobuf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/z0;->l()Lcom/google/protobuf/z0$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public getParticipantsCount()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    iget-object p0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public getParticipantsList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->n()Lcom/google/protobuf/z0$b;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getParticipantsOrBuilder(I)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->o(I)Lcom/google/protobuf/j0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getParticipantsOrBuilderList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/z0;->p()Lcom/google/protobuf/z0$c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getQueueIdentifier()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getQueueIdentifierBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getRequestID()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Lcom/google/protobuf/h;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/protobuf/K;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/google/protobuf/h;->B(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Lcom/google/protobuf/h;->r()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 25
    .line 26
    :cond_0
    return-object v1

    .line 27
    :cond_1
    check-cast v0, Ljava/lang/String;

    .line 28
    .line 29
    return-object v0
.end method

.method public getRequestIDBytes()Lcom/google/protobuf/h;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, Ljava/lang/String;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/google/protobuf/h;->g(Ljava/lang/String;)Lcom/google/protobuf/h$h;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    check-cast v0, Lcom/google/protobuf/h;

    .line 17
    .line 18
    return-object v0
.end method

.method public getResolvedPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->e()Lcom/google/protobuf/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 19
    .line 20
    return-object p0
.end method

.method public getResolvedPlayerPathBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    or-int/lit8 v0, v0, 0x10

    .line 4
    .line 5
    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getResolvedPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 19
    .line 20
    return-object p0
.end method

.method public getResolvedPlayerPathOrBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/google/protobuf/C0;->f()Lcom/google/protobuf/j0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufOrBuilder;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 13
    .line 14
    if-nez p0, :cond_1

    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :cond_1
    return-object p0
.end method

.method public getSendingPlaybackQueueTransaction()Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->sendingPlaybackQueueTransaction_:Z

    .line 2
    .line 3
    return p0
.end method

.method public hasContext()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x4

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasLocation()Z
    .locals 1

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    and-int/2addr p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method public hasQueueIdentifier()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x40

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasRequestID()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x8

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasResolvedPlayerPath()Z
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x10

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public hasSendingPlaybackQueueTransaction()Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget p0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 2
    .line 3
    and-int/lit8 p0, p0, 0x20

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public internalGetFieldAccessorTable()Lcom/google/protobuf/I$f;
    .locals 2

    .line 1
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/MRPlaybackQueueProto;->internal_static_PlaybackQueueProtobuf_fieldAccessorTable:Lcom/google/protobuf/I$f;

    .line 2
    .line 3
    const-class v0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    .line 4
    .line 5
    const-class v1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 6
    .line 7
    invoke-virtual {p0, v0, v1}, Lcom/google/protobuf/I$f;->c(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final isInitialized()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public mergeContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContextBuilder()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x4

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 3

    .line 10
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hasLocation()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getLocation()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setLocation(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 13
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    const/4 v1, 0x0

    if-nez v0, :cond_3

    .line 14
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 16
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 17
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x3

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 18
    :cond_2
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 19
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 20
    :goto_0
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_2

    .line 21
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    .line 22
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 23
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 24
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    .line 25
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 26
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 27
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 28
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 29
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    and-int/lit8 v0, v0, -0x3

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 30
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->access$100()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 31
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContentItemFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v0

    goto :goto_1

    :cond_4
    move-object v0, v1

    :goto_1
    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    goto :goto_2

    .line 32
    :cond_5
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->b(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 33
    :cond_6
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hasContext()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 34
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getContext()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 35
    :cond_7
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hasRequestID()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 36
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->f(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 37
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 38
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 39
    :cond_8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hasResolvedPlayerPath()Z

    move-result v0

    if-eqz v0, :cond_9

    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getResolvedPlayerPath()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeResolvedPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 41
    :cond_9
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hasSendingPlaybackQueueTransaction()Z

    move-result v0

    if-eqz v0, :cond_a

    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getSendingPlaybackQueueTransaction()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setSendingPlaybackQueueTransaction(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 43
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->hasQueueIdentifier()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 44
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->e(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 45
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v0, v0, 0x40

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 46
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 47
    :cond_b
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_d

    .line 48
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    .line 49
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_c

    .line 50
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 51
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto :goto_3

    .line 52
    :cond_c
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 53
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 54
    :goto_3
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    goto :goto_4

    .line 55
    :cond_d
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    .line 56
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 57
    iget-object v0, v0, Lcom/google/protobuf/z0;->b:Ljava/util/List;

    .line 58
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 59
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 60
    iput-object v1, v0, Lcom/google/protobuf/z0;->a:Lcom/google/protobuf/I$c;

    .line 61
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 62
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 63
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x81

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 64
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->access$200()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 65
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getParticipantsFieldBuilder()Lcom/google/protobuf/z0;

    move-result-object v1

    :cond_e
    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    goto :goto_4

    .line 66
    :cond_f
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->d(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/protobuf/z0;->b(Ljava/lang/Iterable;)V

    .line 67
    :cond_10
    :goto_4
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_12

    .line 68
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 69
    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 70
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    and-int/lit16 v0, v0, -0x101

    iput v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto :goto_5

    .line 71
    :cond_11
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureHomeUserIdentifiersIsMutable()V

    .line 72
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    invoke-static {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->c(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/google/protobuf/Q;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 73
    :goto_5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 74
    :cond_12
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;->getUnknownFields()Lcom/google/protobuf/M0;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    .line 75
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 7
    instance-of v0, p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    if-eqz v0, :cond_0

    .line 8
    check-cast p1, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0

    .line 9
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/a$a;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;

    return-object p0
.end method

.method public mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 76
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    :cond_0
    :goto_0
    if-nez v0, :cond_d

    .line 77
    :try_start_0
    invoke-virtual {p1}, Lcom/google/protobuf/i;->F()I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    const/16 v3, 0x8

    if-eq v1, v3, :cond_c

    const/16 v4, 0x12

    if-eq v1, v4, :cond_a

    const/16 v4, 0x1a

    if-eq v1, v4, :cond_9

    const/16 v4, 0x22

    if-eq v1, v4, :cond_8

    const/16 v3, 0x2a

    if-eq v1, v3, :cond_7

    const/16 v3, 0x30

    if-eq v1, v3, :cond_6

    const/16 v3, 0x3a

    if-eq v1, v3, :cond_5

    const/16 v3, 0x42

    if-eq v1, v3, :cond_3

    const/16 v3, 0x4a

    if-eq v1, v3, :cond_2

    .line 78
    invoke-super {p0, p1, p2, v1}, Lcom/google/protobuf/I$b;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/x;I)Z

    move-result v1

    if-nez v1, :cond_0

    :cond_1
    move v0, v2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_2

    :catch_0
    move-exception p1

    goto/16 :goto_1

    .line 79
    :cond_2
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    .line 80
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureHomeUserIdentifiersIsMutable()V

    .line 81
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    invoke-interface {v2, v1}, Lcom/google/protobuf/Q;->G(Lcom/google/protobuf/h;)V

    goto :goto_0

    .line 82
    :cond_3
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 83
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 84
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_4

    .line 85
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 86
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 87
    :cond_4
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto :goto_0

    .line 88
    :cond_5
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 89
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x40

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 90
    :cond_6
    invoke-virtual {p1}, Lcom/google/protobuf/i;->l()Z

    move-result v1

    iput-boolean v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->sendingPlaybackQueueTransaction_:Z

    .line 91
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x20

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto :goto_0

    .line 92
    :cond_7
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getResolvedPlayerPathFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 93
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 94
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x10

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 95
    :cond_8
    invoke-virtual {p1}, Lcom/google/protobuf/i;->m()Lcom/google/protobuf/h$h;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 96
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v3

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 97
    :cond_9
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getContextFieldBuilder()Lcom/google/protobuf/C0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/protobuf/C0;->d()Lcom/google/protobuf/a$a;

    move-result-object v1

    .line 98
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->w(Lcom/google/protobuf/g0$a;Lcom/google/protobuf/x;)V

    .line 99
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 v1, v1, 0x4

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    goto/16 :goto_0

    .line 100
    :cond_a
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;->PARSER:Lcom/google/protobuf/s0;

    .line 101
    invoke-virtual {p1, v1, p2}, Lcom/google/protobuf/i;->v(Lcom/google/protobuf/s0;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0;

    move-result-object v1

    check-cast v1, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    .line 102
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    if-nez v2, :cond_b

    .line 103
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 104
    iget-object v2, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 105
    :cond_b
    invoke-virtual {v2, v1}, Lcom/google/protobuf/z0;->f(Lcom/google/protobuf/a;)V

    goto/16 :goto_0

    .line 106
    :cond_c
    invoke-virtual {p1}, Lcom/google/protobuf/i;->t()I

    move-result v1

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->location_:I

    .line 107
    iget v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/2addr v1, v2

    iput v1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I
    :try_end_0
    .catch Lcom/google/protobuf/L; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_0

    .line 108
    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/protobuf/L;->i()Ljava/io/IOException;

    move-result-object p1

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    :goto_2
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 110
    throw p1

    .line 111
    :cond_d
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/a$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/d0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/d0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/d0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/google/protobuf/g0$a;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeFrom(Lcom/google/protobuf/i;Lcom/google/protobuf/x;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public mergeResolvedPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    .line 7
    and-int/lit8 v0, v0, 0x10

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->getDefaultInstance()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->getResolvedPlayerPathBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->mergeFrom(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->g(Lcom/google/protobuf/a;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 36
    .line 37
    or-int/lit8 p1, p1, 0x10

    .line 38
    .line 39
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 42
    .line 43
    .line 44
    return-object p0
.end method

.method public final mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 4
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/a$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->mergeUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public removeContentItem(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public removeParticipants(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/z0;->s(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public setContentItem(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setContentItem(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItemBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureContentItemIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contentItem_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setContext(Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->contextBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->context_:Lcom/apple/android/music/remoteclient/generated/PlaybackQueueContextProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I$b;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setField(Lcom/google/protobuf/q$g;Ljava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setHomeUserIdentifiers(ILjava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureHomeUserIdentifiersIsMutable()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->homeUserIdentifiers_:Lcom/google/protobuf/Q;

    .line 8
    .line 9
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setLocation(I)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->location_:I

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public setParticipants(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 9
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setParticipants(ILcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participantsBuilder_:Lcom/google/protobuf/z0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->ensureParticipantsIsMutable()V

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->participants_:Ljava/util/List;

    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0

    .line 6
    :cond_0
    invoke-virtual {v0, p1, p2}, Lcom/google/protobuf/z0;->t(ILcom/google/protobuf/a;)V

    return-object p0
.end method

.method public setQueueIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setQueueIdentifierBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->queueIdentifier_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x40

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/google/protobuf/I$b;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setRepeatedField(Lcom/google/protobuf/q$g;ILjava/lang/Object;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public setRequestID(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setRequestIDBytes(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->requestID_:Ljava/lang/Object;

    .line 5
    .line 6
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 7
    .line 8
    or-int/lit8 p1, p1, 0x8

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method

.method public setResolvedPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 10
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 11
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setResolvedPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPathBuilder_:Lcom/google/protobuf/C0;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->resolvedPlayerPath_:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/protobuf/C0;->i(Lcom/google/protobuf/a;)V

    .line 5
    :goto_0
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    or-int/lit8 p1, p1, 0x10

    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 6
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    return-object p0
.end method

.method public setSendingPlaybackQueueTransaction(Z)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->sendingPlaybackQueueTransaction_:Z

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x20

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->bitField0_:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/I$b;->onChanged()V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public final setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;
    .locals 0

    .line 3
    invoke-super {p0, p1}, Lcom/google/protobuf/I$b;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/I$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic setUnknownFields(Lcom/google/protobuf/M0;)Lcom/google/protobuf/d0$a;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;->setUnknownFields(Lcom/google/protobuf/M0;)Lcom/apple/android/music/remoteclient/generated/PlaybackQueueProtobuf$Builder;

    move-result-object p0

    return-object p0
.end method
