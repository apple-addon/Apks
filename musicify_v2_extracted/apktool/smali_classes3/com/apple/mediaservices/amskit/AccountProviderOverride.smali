.class public final Lcom/apple/mediaservices/amskit/AccountProviderOverride;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\t\u0010\u000c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AccountProviderOverride;",
        "",
        "accountProvider",
        "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;",
        "accountChangedSubject",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V",
        "getAccountProvider",
        "()Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;",
        "getAccountChangedSubject",
        "()Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;",
        "component1",
        "component2",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "",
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


# instance fields
.field private final accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

.field private final accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V
    .locals 1

    const-string v0, "accountProvider"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accountChangedSubject"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    new-instance p2, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    invoke-direct {p2}, Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;-><init>()V

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/AccountProviderOverride;-><init>(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amskit/AccountProviderOverride;Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/AccountProviderOverride;
    .locals 0

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->copy(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)Lcom/apple/mediaservices/amskit/AccountProviderOverride;
    .locals 0

    .line 1
    const-string p0, "accountProvider"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "accountChangedSubject"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/AccountProviderOverride;-><init>(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V

    .line 14
    .line 15
    .line 16
    return-object p0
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
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/AccountProviderOverride;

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
    check-cast p1, Lcom/apple/mediaservices/amskit/AccountProviderOverride;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 25
    .line 26
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 27
    .line 28
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public final getAccountChangedSubject()Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAccountProvider()Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "AccountProviderOverride(accountProvider="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountProvider:Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", accountChangedSubject="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/AccountProviderOverride;->accountChangedSubject:Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const/16 p0, 0x29

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
