.class public final Lcom/apple/mediaservices/amskit/network/HTTPMetrics;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;,
        Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\u0011\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0010\u000b\n\u0002\u0008\u0016\u0018\u0000 X2\u00020\u0001:\u0002YXB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006R(\u0010\r\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cR(\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R(\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0014\u0010\u0010\"\u0004\u0008\u0015\u0010\u0012R(\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0017\u0010\u0010\"\u0004\u0008\u0018\u0010\u0012R(\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001a\u0010\u0010\"\u0004\u0008\u001b\u0010\u0012R(\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001d\u0010\u0010\"\u0004\u0008\u001e\u0010\u0012R(\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008 \u0010\u0010\"\u0004\u0008!\u0010\u0012R4\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#2\u000e\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R(\u0010+\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008)\u0010\u0010\"\u0004\u0008*\u0010\u0012R(\u0010.\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008,\u0010\u0010\"\u0004\u0008-\u0010\u0012R(\u00101\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008/\u0010\u0010\"\u0004\u00080\u0010\u0012R(\u00107\u001a\u0004\u0018\u0001022\u0008\u0010\u0008\u001a\u0004\u0018\u0001028F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R(\u0010:\u001a\u0004\u0018\u0001022\u0008\u0010\u0008\u001a\u0004\u0018\u0001028F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00088\u00104\"\u0004\u00089\u00106R(\u0010=\u001a\u0004\u0018\u0001022\u0008\u0010\u0008\u001a\u0004\u0018\u0001028F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008;\u00104\"\u0004\u0008<\u00106R(\u0010@\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008>\u0010\u0010\"\u0004\u0008?\u0010\u0012R(\u0010C\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008A\u0010\u0010\"\u0004\u0008B\u0010\u0012R(\u0010I\u001a\u0004\u0018\u00010D2\u0008\u0010\u0008\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR(\u0010L\u001a\u0004\u0018\u00010D2\u0008\u0010\u0008\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008J\u0010F\"\u0004\u0008K\u0010HR(\u0010O\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008M\u0010\n\"\u0004\u0008N\u0010\u000cR(\u0010R\u001a\u0004\u0018\u0001022\u0008\u0010\u0008\u001a\u0004\u0018\u0001028F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u00104\"\u0004\u0008Q\u00106R(\u0010S\u001a\u0004\u0018\u00010D2\u0008\u0010\u0008\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008S\u0010F\"\u0004\u0008T\u0010HR(\u0010W\u001a\u0004\u0018\u00010\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008U\u0010\n\"\u0004\u0008V\u0010\u000c\u00a8\u0006Z"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;",
        "internal",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;",
        "",
        "value",
        "getCellularDataBearerTechnology",
        "()Ljava/lang/String;",
        "setCellularDataBearerTechnology",
        "(Ljava/lang/String;)V",
        "cellularDataBearerTechnology",
        "LHj/a;",
        "getConnectionStartTime-FghU774",
        "()LHj/a;",
        "setConnectionStartTime-BwNAW2A",
        "(LHj/a;)V",
        "connectionStartTime",
        "getConnectionEndTime-FghU774",
        "setConnectionEndTime-BwNAW2A",
        "connectionEndTime",
        "getSecureConnectionStartTime-FghU774",
        "setSecureConnectionStartTime-BwNAW2A",
        "secureConnectionStartTime",
        "getSecureConnectionEndTime-FghU774",
        "setSecureConnectionEndTime-BwNAW2A",
        "secureConnectionEndTime",
        "getDomainLookupStartTime-FghU774",
        "setDomainLookupStartTime-BwNAW2A",
        "domainLookupStartTime",
        "getDomainLookupEndTime-FghU774",
        "setDomainLookupEndTime-BwNAW2A",
        "domainLookupEndTime",
        "",
        "getFormattedDNSAddresses",
        "()[Ljava/lang/String;",
        "setFormattedDNSAddresses",
        "([Ljava/lang/String;)V",
        "formattedDNSAddresses",
        "getFetchStartTime-FghU774",
        "setFetchStartTime-BwNAW2A",
        "fetchStartTime",
        "getRequestStartTime-FghU774",
        "setRequestStartTime-BwNAW2A",
        "requestStartTime",
        "getRequestEndTime-FghU774",
        "setRequestEndTime-BwNAW2A",
        "requestEndTime",
        "Lai/z;",
        "getRequestMessageSize-6VbMDqA",
        "()Lai/z;",
        "setRequestMessageSize-ADd3fzo",
        "(Lai/z;)V",
        "requestMessageSize",
        "getCompressedResponseMessageSize-6VbMDqA",
        "setCompressedResponseMessageSize-ADd3fzo",
        "compressedResponseMessageSize",
        "getUncompressedResponseMessageSize-6VbMDqA",
        "setUncompressedResponseMessageSize-ADd3fzo",
        "uncompressedResponseMessageSize",
        "getResponseStartTime-FghU774",
        "setResponseStartTime-BwNAW2A",
        "responseStartTime",
        "getResponseEndTime-FghU774",
        "setResponseEndTime-BwNAW2A",
        "responseEndTime",
        "",
        "getResponseLoadedFromCache",
        "()Ljava/lang/Boolean;",
        "setResponseLoadedFromCache",
        "(Ljava/lang/Boolean;)V",
        "responseLoadedFromCache",
        "getConnectionReused",
        "setConnectionReused",
        "connectionReused",
        "getResolvedIPAddress",
        "setResolvedIPAddress",
        "resolvedIPAddress",
        "getRedirectCount-6VbMDqA",
        "setRedirectCount-ADd3fzo",
        "redirectCount",
        "isTCPFastOpenEnabled",
        "setTCPFastOpenEnabled",
        "getNetworkProtocolName",
        "setNetworkProtocolName",
        "networkProtocolName",
        "Companion",
        "Internal",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;


# instance fields
.field public final internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->Companion:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getCellularDataBearerTechnology()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->cellularDataBearerTechnology:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getCompressedResponseMessageSize-6VbMDqA()Lai/z;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->compressedResponseMessageSize:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    new-instance p0, Lai/z;

    .line 12
    .line 13
    invoke-direct {p0, v0, v1}, Lai/z;-><init>(J)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getConnectionEndTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionEndTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getConnectionReused()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionReused:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getConnectionStartTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionStartTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getDomainLookupEndTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->domainLookupEndTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getDomainLookupStartTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->domainLookupStartTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getFetchStartTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->fetchStartTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getFormattedDNSAddresses()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->formattedDNSAddresses:[Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getNetworkProtocolName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->networkProtocolName:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getRedirectCount-6VbMDqA()Lai/z;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->redirectCount:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    new-instance p0, Lai/z;

    .line 12
    .line 13
    invoke-direct {p0, v0, v1}, Lai/z;-><init>(J)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getRequestEndTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestEndTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getRequestMessageSize-6VbMDqA()Lai/z;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestMessageSize:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    new-instance p0, Lai/z;

    .line 12
    .line 13
    invoke-direct {p0, v0, v1}, Lai/z;-><init>(J)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final getRequestStartTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestStartTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getResolvedIPAddress()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->resolvedIPAddress:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getResponseEndTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseEndTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getResponseLoadedFromCache()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseLoadedFromCache:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-object p0
.end method

.method public final getResponseStartTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseStartTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getSecureConnectionEndTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->secureConnectionEndTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getSecureConnectionStartTime-FghU774()LHj/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->secureConnectionStartTime:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    sget-object p0, LHj/c;->MILLISECONDS:LHj/c;

    .line 12
    .line 13
    invoke-static {v0, v1, p0}, LGj/a;->v(JLHj/c;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    new-instance p0, LHj/a;

    .line 18
    .line 19
    invoke-direct {p0, v0, v1}, LHj/a;-><init>(J)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public final getUncompressedResponseMessageSize-6VbMDqA()Lai/z;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->uncompressedResponseMessageSize:Ljava/lang/Long;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    new-instance p0, Lai/z;

    .line 12
    .line 13
    invoke-direct {p0, v0, v1}, Lai/z;-><init>(J)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final isTCPFastOpenEnabled()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->isTCPFastOpenEnabled:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-object p0
.end method

.method public final setCellularDataBearerTechnology(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->cellularDataBearerTechnology:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public final setCompressedResponseMessageSize-ADd3fzo(Lai/z;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, Lai/z;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->compressedResponseMessageSize:Ljava/lang/Long;

    .line 14
    .line 15
    return-void
.end method

.method public final setConnectionEndTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionEndTime:Ljava/lang/Long;

    .line 21
    .line 22
    return-void
.end method

.method public final setConnectionReused(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionReused:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-void
.end method

.method public final setConnectionStartTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->connectionStartTime:Ljava/lang/Long;

    .line 21
    .line 22
    return-void
.end method

.method public final setDomainLookupEndTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->domainLookupEndTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setDomainLookupStartTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->domainLookupStartTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setFetchStartTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->fetchStartTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setFormattedDNSAddresses([Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->formattedDNSAddresses:[Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public final setNetworkProtocolName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->networkProtocolName:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public final setRedirectCount-ADd3fzo(Lai/z;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, Lai/z;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->redirectCount:Ljava/lang/Long;

    .line 14
    .line 15
    return-void
.end method

.method public final setRequestEndTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestEndTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setRequestMessageSize-ADd3fzo(Lai/z;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, Lai/z;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestMessageSize:Ljava/lang/Long;

    .line 14
    .line 15
    return-void
.end method

.method public final setRequestStartTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->requestStartTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setResolvedIPAddress(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->resolvedIPAddress:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public final setResponseEndTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseEndTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setResponseLoadedFromCache(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseLoadedFromCache:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-void
.end method

.method public final setResponseStartTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->responseStartTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setSecureConnectionEndTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->secureConnectionEndTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setSecureConnectionStartTime-BwNAW2A(LHj/a;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, LHj/a;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, LHj/a;->n(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->secureConnectionStartTime:Ljava/lang/Long;

    .line 18
    .line 19
    return-void
.end method

.method public final setTCPFastOpenEnabled(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->isTCPFastOpenEnabled:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-void
.end method

.method public final setUncompressedResponseMessageSize-ADd3fzo(Lai/z;)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-wide v0, p1, Lai/z;->a:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;->uncompressedResponseMessageSize:Ljava/lang/Long;

    .line 14
    .line 15
    return-void
.end method
