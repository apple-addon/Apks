.class public final enum Lcom/microsoft/identity/common/internal/dto/CredentialType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/microsoft/identity/common/internal/dto/CredentialType;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum AccessToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum AccessToken_With_AuthScheme:Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum Certificate:Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum Cookie:Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final ID_TOKEN_TYPES:[Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum IdToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum Password:Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum RefreshToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;

.field public static final enum V1IdToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 2
    .line 3
    const-string v1, "RefreshToken"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/microsoft/identity/common/internal/dto/CredentialType;->RefreshToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 10
    .line 11
    new-instance v1, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 12
    .line 13
    const-string v3, "AccessToken"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/microsoft/identity/common/internal/dto/CredentialType;->AccessToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 20
    .line 21
    new-instance v3, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 22
    .line 23
    const-string v5, "IdToken"

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lcom/microsoft/identity/common/internal/dto/CredentialType;->IdToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 30
    .line 31
    new-instance v5, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 32
    .line 33
    const-string v7, "V1IdToken"

    .line 34
    .line 35
    const/4 v8, 0x3

    .line 36
    invoke-direct {v5, v7, v8}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v5, Lcom/microsoft/identity/common/internal/dto/CredentialType;->V1IdToken:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 40
    .line 41
    new-instance v7, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 42
    .line 43
    const-string v9, "Password"

    .line 44
    .line 45
    const/4 v10, 0x4

    .line 46
    invoke-direct {v7, v9, v10}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v7, Lcom/microsoft/identity/common/internal/dto/CredentialType;->Password:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 50
    .line 51
    new-instance v9, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 52
    .line 53
    const-string v11, "Cookie"

    .line 54
    .line 55
    const/4 v12, 0x5

    .line 56
    invoke-direct {v9, v11, v12}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v9, Lcom/microsoft/identity/common/internal/dto/CredentialType;->Cookie:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 60
    .line 61
    new-instance v11, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 62
    .line 63
    const-string v13, "Certificate"

    .line 64
    .line 65
    const/4 v14, 0x6

    .line 66
    invoke-direct {v11, v13, v14}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v11, Lcom/microsoft/identity/common/internal/dto/CredentialType;->Certificate:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 70
    .line 71
    new-instance v13, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 72
    .line 73
    const-string v15, "AccessToken_With_AuthScheme"

    .line 74
    .line 75
    const/4 v14, 0x7

    .line 76
    invoke-direct {v13, v15, v14}, Lcom/microsoft/identity/common/internal/dto/CredentialType;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v13, Lcom/microsoft/identity/common/internal/dto/CredentialType;->AccessToken_With_AuthScheme:Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 80
    .line 81
    const/16 v15, 0x8

    .line 82
    .line 83
    new-array v15, v15, [Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 84
    .line 85
    aput-object v0, v15, v2

    .line 86
    .line 87
    aput-object v1, v15, v4

    .line 88
    .line 89
    aput-object v3, v15, v6

    .line 90
    .line 91
    aput-object v5, v15, v8

    .line 92
    .line 93
    aput-object v7, v15, v10

    .line 94
    .line 95
    aput-object v9, v15, v12

    .line 96
    .line 97
    const/4 v0, 0x6

    .line 98
    aput-object v11, v15, v0

    .line 99
    .line 100
    aput-object v13, v15, v14

    .line 101
    .line 102
    sput-object v15, Lcom/microsoft/identity/common/internal/dto/CredentialType;->$VALUES:[Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 103
    .line 104
    new-array v0, v6, [Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 105
    .line 106
    aput-object v3, v0, v2

    .line 107
    .line 108
    aput-object v5, v0, v4

    .line 109
    .line 110
    sput-object v0, Lcom/microsoft/identity/common/internal/dto/CredentialType;->ID_TOKEN_TYPES:[Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 111
    .line 112
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static fromString(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/dto/CredentialType;
    .locals 5
    .param p0    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    invoke-static {}, Lcom/microsoft/identity/common/internal/dto/CredentialType;->values()[Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/microsoft/identity/common/internal/dto/CredentialType;
    .locals 1

    .line 1
    const-class v0, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static valueSet()Ljava/util/Set;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/microsoft/identity/common/internal/dto/CredentialType;->values()[Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    array-length v2, v1

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v2, :cond_0

    .line 13
    .line 14
    aget-object v4, v1, v3

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-interface {v0, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
.end method

.method public static values()[Lcom/microsoft/identity/common/internal/dto/CredentialType;
    .locals 1

    .line 1
    sget-object v0, Lcom/microsoft/identity/common/internal/dto/CredentialType;->$VALUES:[Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/microsoft/identity/common/internal/dto/CredentialType;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/microsoft/identity/common/internal/dto/CredentialType;

    .line 8
    .line 9
    return-object v0
.end method
