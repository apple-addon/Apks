.class public Lcom/sun/jersey/core/spi/factory/ResponseImpl;
.super Ljavax/ws/rs/core/Response;
.source "SourceFile"


# instance fields
.field private final entity:Ljava/lang/Object;

.field private final entityType:Ljava/lang/reflect/Type;

.field private final headers:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final statusType:Ljavax/ws/rs/core/Response$StatusType;


# direct methods
.method public constructor <init>(ILcom/sun/jersey/core/header/OutBoundHeaders;Ljava/lang/Object;Ljava/lang/reflect/Type;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljavax/ws/rs/core/Response;-><init>()V

    .line 7
    invoke-static {p1}, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->toStatusType(I)Ljavax/ws/rs/core/Response$StatusType;

    move-result-object p1

    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 8
    iput-object p2, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->headers:Ljavax/ws/rs/core/MultivaluedMap;

    .line 9
    iput-object p3, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->entity:Ljava/lang/Object;

    .line 10
    iput-object p4, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->entityType:Ljava/lang/reflect/Type;

    return-void
.end method

.method public constructor <init>(Ljavax/ws/rs/core/Response$StatusType;Lcom/sun/jersey/core/header/OutBoundHeaders;Ljava/lang/Object;Ljava/lang/reflect/Type;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljavax/ws/rs/core/Response;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->headers:Ljavax/ws/rs/core/MultivaluedMap;

    .line 4
    iput-object p3, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->entity:Ljava/lang/Object;

    .line 5
    iput-object p4, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->entityType:Ljava/lang/reflect/Type;

    return-void
.end method

.method public static toFamilyCode(I)Ljavax/ws/rs/core/Response$Status$Family;
    .locals 1

    .line 1
    div-int/lit8 p0, p0, 0x64

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_4

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    sget-object p0, Ljavax/ws/rs/core/Response$Status$Family;->OTHER:Ljavax/ws/rs/core/Response$Status$Family;

    .line 19
    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Ljavax/ws/rs/core/Response$Status$Family;->SERVER_ERROR:Ljavax/ws/rs/core/Response$Status$Family;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    sget-object p0, Ljavax/ws/rs/core/Response$Status$Family;->CLIENT_ERROR:Ljavax/ws/rs/core/Response$Status$Family;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_2
    sget-object p0, Ljavax/ws/rs/core/Response$Status$Family;->REDIRECTION:Ljavax/ws/rs/core/Response$Status$Family;

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_3
    sget-object p0, Ljavax/ws/rs/core/Response$Status$Family;->SUCCESSFUL:Ljavax/ws/rs/core/Response$Status$Family;

    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_4
    sget-object p0, Ljavax/ws/rs/core/Response$Status$Family;->INFORMATIONAL:Ljavax/ws/rs/core/Response$Status$Family;

    .line 34
    .line 35
    return-object p0
.end method

.method public static toStatusType(I)Ljavax/ws/rs/core/Response$StatusType;
    .locals 1

    .line 1
    const/16 v0, 0xcc

    .line 2
    .line 3
    if-eq p0, v0, :cond_f

    .line 4
    .line 5
    const/16 v0, 0x12d

    .line 6
    .line 7
    if-eq p0, v0, :cond_e

    .line 8
    .line 9
    const/16 v0, 0x133

    .line 10
    .line 11
    if-eq p0, v0, :cond_d

    .line 12
    .line 13
    const/16 v0, 0x196

    .line 14
    .line 15
    if-eq p0, v0, :cond_c

    .line 16
    .line 17
    const/16 v0, 0x19c

    .line 18
    .line 19
    if-eq p0, v0, :cond_b

    .line 20
    .line 21
    const/16 v0, 0x19f

    .line 22
    .line 23
    if-eq p0, v0, :cond_a

    .line 24
    .line 25
    const/16 v0, 0x1f4

    .line 26
    .line 27
    if-eq p0, v0, :cond_9

    .line 28
    .line 29
    const/16 v0, 0x1f7

    .line 30
    .line 31
    if-eq p0, v0, :cond_8

    .line 32
    .line 33
    const/16 v0, 0x12f

    .line 34
    .line 35
    if-eq p0, v0, :cond_7

    .line 36
    .line 37
    const/16 v0, 0x130

    .line 38
    .line 39
    if-eq p0, v0, :cond_6

    .line 40
    .line 41
    const/16 v0, 0x190

    .line 42
    .line 43
    if-eq p0, v0, :cond_5

    .line 44
    .line 45
    const/16 v0, 0x191

    .line 46
    .line 47
    if-eq p0, v0, :cond_4

    .line 48
    .line 49
    const/16 v0, 0x193

    .line 50
    .line 51
    if-eq p0, v0, :cond_3

    .line 52
    .line 53
    const/16 v0, 0x194

    .line 54
    .line 55
    if-eq p0, v0, :cond_2

    .line 56
    .line 57
    const/16 v0, 0x199

    .line 58
    .line 59
    if-eq p0, v0, :cond_1

    .line 60
    .line 61
    const/16 v0, 0x19a

    .line 62
    .line 63
    if-eq p0, v0, :cond_0

    .line 64
    .line 65
    packed-switch p0, :pswitch_data_0

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/sun/jersey/core/spi/factory/ResponseImpl$1;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/spi/factory/ResponseImpl$1;-><init>(I)V

    .line 71
    .line 72
    .line 73
    return-object v0

    .line 74
    :pswitch_0
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->ACCEPTED:Ljavax/ws/rs/core/Response$Status;

    .line 75
    .line 76
    return-object p0

    .line 77
    :pswitch_1
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->CREATED:Ljavax/ws/rs/core/Response$Status;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_2
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->OK:Ljavax/ws/rs/core/Response$Status;

    .line 81
    .line 82
    return-object p0

    .line 83
    :cond_0
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->GONE:Ljavax/ws/rs/core/Response$Status;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_1
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->CONFLICT:Ljavax/ws/rs/core/Response$Status;

    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_2
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->NOT_FOUND:Ljavax/ws/rs/core/Response$Status;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_3
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->FORBIDDEN:Ljavax/ws/rs/core/Response$Status;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_4
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->UNAUTHORIZED:Ljavax/ws/rs/core/Response$Status;

    .line 96
    .line 97
    return-object p0

    .line 98
    :cond_5
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->BAD_REQUEST:Ljavax/ws/rs/core/Response$Status;

    .line 99
    .line 100
    return-object p0

    .line 101
    :cond_6
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->NOT_MODIFIED:Ljavax/ws/rs/core/Response$Status;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_7
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->SEE_OTHER:Ljavax/ws/rs/core/Response$Status;

    .line 105
    .line 106
    return-object p0

    .line 107
    :cond_8
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->SERVICE_UNAVAILABLE:Ljavax/ws/rs/core/Response$Status;

    .line 108
    .line 109
    return-object p0

    .line 110
    :cond_9
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->INTERNAL_SERVER_ERROR:Ljavax/ws/rs/core/Response$Status;

    .line 111
    .line 112
    return-object p0

    .line 113
    :cond_a
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->UNSUPPORTED_MEDIA_TYPE:Ljavax/ws/rs/core/Response$Status;

    .line 114
    .line 115
    return-object p0

    .line 116
    :cond_b
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->PRECONDITION_FAILED:Ljavax/ws/rs/core/Response$Status;

    .line 117
    .line 118
    return-object p0

    .line 119
    :cond_c
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->NOT_ACCEPTABLE:Ljavax/ws/rs/core/Response$Status;

    .line 120
    .line 121
    return-object p0

    .line 122
    :cond_d
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->TEMPORARY_REDIRECT:Ljavax/ws/rs/core/Response$Status;

    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_e
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->MOVED_PERMANENTLY:Ljavax/ws/rs/core/Response$Status;

    .line 126
    .line 127
    return-object p0

    .line 128
    :cond_f
    sget-object p0, Ljavax/ws/rs/core/Response$Status;->NO_CONTENT:Ljavax/ws/rs/core/Response$Status;

    .line 129
    .line 130
    return-object p0

    .line 131
    :pswitch_data_0
    .packed-switch 0xc8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public getEntity()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->entity:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEntityType()Ljava/lang/reflect/Type;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->entityType:Ljava/lang/reflect/Type;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMetadata()Ljavax/ws/rs/core/MultivaluedMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->headers:Ljavax/ws/rs/core/MultivaluedMap;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStatus()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 2
    .line 3
    invoke-interface {v0}, Ljavax/ws/rs/core/Response$StatusType;->getStatusCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getStatusType()Ljavax/ws/rs/core/Response$StatusType;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ResponseImpl;->statusType:Ljavax/ws/rs/core/Response$StatusType;

    .line 2
    .line 3
    return-object v0
.end method
