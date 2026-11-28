.class public Lorg/teleal/cling/support/model/MediaInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private currentURI:Ljava/lang/String;

.field private currentURIMetaData:Ljava/lang/String;

.field private mediaDuration:Ljava/lang/String;

.field private nextURI:Ljava/lang/String;

.field private nextURIMetaData:Ljava/lang/String;

.field private numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

.field private playMedium:Lorg/teleal/cling/support/model/StorageMedium;

.field private recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

.field private writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, ""

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 4
    const-string v0, "NOT_IMPLEMENTED"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 6
    new-instance v0, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;-><init>(J)V

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 7
    const-string v0, "00:00:00"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 8
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NONE:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 9
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 10
    sget-object v0, Lorg/teleal/cling/support/model/RecordMediumWriteStatus;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    const-string v0, ""

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 15
    const-string v0, "NOT_IMPLEMENTED"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 16
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 17
    new-instance v0, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;-><init>(J)V

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 18
    const-string v0, "00:00:00"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 19
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NONE:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 20
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 21
    sget-object v0, Lorg/teleal/cling/support/model/RecordMediumWriteStatus;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    .line 22
    iput-object p1, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 23
    iput-object p2, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;Ljava/lang/String;Lorg/teleal/cling/support/model/StorageMedium;)V
    .locals 3

    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 57
    const-string v0, ""

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 58
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 59
    const-string v0, "NOT_IMPLEMENTED"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 60
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 61
    new-instance v0, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;-><init>(J)V

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 62
    const-string v0, "00:00:00"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 63
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NONE:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 64
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 65
    sget-object v0, Lorg/teleal/cling/support/model/RecordMediumWriteStatus;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    .line 66
    iput-object p1, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 67
    iput-object p2, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 68
    iput-object p3, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 69
    iput-object p4, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 70
    iput-object p5, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 71
    iput-object p6, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 72
    iput-object p7, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;Ljava/lang/String;Lorg/teleal/cling/support/model/StorageMedium;Lorg/teleal/cling/support/model/StorageMedium;Lorg/teleal/cling/support/model/RecordMediumWriteStatus;)V
    .locals 3

    .line 73
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 74
    const-string v0, ""

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 75
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 76
    const-string v0, "NOT_IMPLEMENTED"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 77
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 78
    new-instance v0, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;-><init>(J)V

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 79
    const-string v0, "00:00:00"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 80
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NONE:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 81
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 82
    sget-object v0, Lorg/teleal/cling/support/model/RecordMediumWriteStatus;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    .line 83
    iput-object p1, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 84
    iput-object p2, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 85
    iput-object p3, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 86
    iput-object p4, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 87
    iput-object p5, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 88
    iput-object p6, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 89
    iput-object p7, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 90
    iput-object p8, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 91
    iput-object p9, p0, Lorg/teleal/cling/support/model/MediaInfo;->writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;Ljava/lang/String;Lorg/teleal/cling/support/model/StorageMedium;)V
    .locals 3

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    const-string v0, ""

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 26
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 27
    const-string v0, "NOT_IMPLEMENTED"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 28
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 29
    new-instance v0, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;-><init>(J)V

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 30
    const-string v0, "00:00:00"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 31
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NONE:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 32
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 33
    sget-object v0, Lorg/teleal/cling/support/model/RecordMediumWriteStatus;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    .line 34
    iput-object p1, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 35
    iput-object p2, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 36
    iput-object p3, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 37
    iput-object p4, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 38
    iput-object p5, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;Ljava/lang/String;Lorg/teleal/cling/support/model/StorageMedium;Lorg/teleal/cling/support/model/StorageMedium;Lorg/teleal/cling/support/model/RecordMediumWriteStatus;)V
    .locals 3

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    const-string v0, ""

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 41
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 42
    const-string v0, "NOT_IMPLEMENTED"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 43
    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 44
    new-instance v0, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;-><init>(J)V

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 45
    const-string v0, "00:00:00"

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 46
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NONE:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 47
    sget-object v0, Lorg/teleal/cling/support/model/StorageMedium;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/StorageMedium;

    iput-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 48
    sget-object v0, Lorg/teleal/cling/support/model/RecordMediumWriteStatus;->NOT_IMPLEMENTED:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    .line 49
    iput-object p1, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 50
    iput-object p2, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 51
    iput-object p3, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 52
    iput-object p4, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 53
    iput-object p5, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 54
    iput-object p6, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 55
    iput-object p7, p0, Lorg/teleal/cling/support/model/MediaInfo;->writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/teleal/cling/model/action/ActionArgumentValue;",
            ">;)V"
        }
    .end annotation

    .line 11
    const-string v0, "CurrentURI"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    const-string v0, "CurrentURIMetaData"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    const-string v0, "NextURI"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    const-string v0, "NextURIMetaData"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    const-string v0, "NrTracks"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    const-string v0, "MediaDuration"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Ljava/lang/String;

    const-string v0, "PlayMedium"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lorg/teleal/cling/support/model/StorageMedium;->valueOrVendorSpecificOf(Ljava/lang/String;)Lorg/teleal/cling/support/model/StorageMedium;

    move-result-object v8

    const-string v0, "RecordMedium"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {v0}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lorg/teleal/cling/support/model/StorageMedium;->valueOrVendorSpecificOf(Ljava/lang/String;)Lorg/teleal/cling/support/model/StorageMedium;

    move-result-object v9

    const-string v0, "WriteStatus"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/teleal/cling/model/action/ActionArgumentValue;

    invoke-virtual {p1}, Lorg/teleal/cling/model/VariableValue;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Lorg/teleal/cling/support/model/RecordMediumWriteStatus;->valueOrUnknownOf(Ljava/lang/String;)Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    move-result-object v10

    move-object v1, p0

    invoke-direct/range {v1 .. v10}, Lorg/teleal/cling/support/model/MediaInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;Ljava/lang/String;Lorg/teleal/cling/support/model/StorageMedium;Lorg/teleal/cling/support/model/StorageMedium;Lorg/teleal/cling/support/model/RecordMediumWriteStatus;)V

    return-void
.end method


# virtual methods
.method public getCurrentURI()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURI:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentURIMetaData()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->currentURIMetaData:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMediaDuration()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->mediaDuration:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNextURI()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURI:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNextURIMetaData()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->nextURIMetaData:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumberOfTracks()Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->numberOfTracks:Lorg/teleal/cling/model/types/UnsignedIntegerFourBytes;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayMedium()Lorg/teleal/cling/support/model/StorageMedium;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->playMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRecordMedium()Lorg/teleal/cling/support/model/StorageMedium;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->recordMedium:Lorg/teleal/cling/support/model/StorageMedium;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriteStatus()Lorg/teleal/cling/support/model/RecordMediumWriteStatus;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/support/model/MediaInfo;->writeStatus:Lorg/teleal/cling/support/model/RecordMediumWriteStatus;

    .line 2
    .line 3
    return-object v0
.end method
