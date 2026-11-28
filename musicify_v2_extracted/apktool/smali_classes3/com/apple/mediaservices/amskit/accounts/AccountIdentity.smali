.class public final Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008B\'\u0008\u0016\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\u0010\u000c\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\rB\u001d\u0008\u0016\u0012\n\u0010\u000c\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00068F\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017R\u0015\u0010\u000c\u001a\u00060\nj\u0002`\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\u0008\u001a\u0010\u0017\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "native",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V",
        "",
        "username",
        "(Ljava/lang/String;)V",
        "altDSID",
        "Lai/z;",
        "Lcom/apple/mediaservices/amskit/accounts/DSID;",
        "dsid",
        "(Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/g;)V",
        "(JLjava/lang/String;Lkotlin/jvm/internal/g;)V",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "getNative$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;",
        "getAltDSID",
        "()Ljava/lang/String;",
        "getDsid-s-VKNKU",
        "()J",
        "getUsername",
        "Companion",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;


# instance fields
.field private final native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->Companion:Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(JLjava/lang/String;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    invoke-direct {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;-><init>(JLjava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/String;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(JLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V
    .locals 1

    const-string v0, "native"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;JLjava/lang/String;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;-><init>(Ljava/lang/String;JLjava/lang/String;)V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Ljava/lang/String;JLjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    check-cast p1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 p1, 0x0

    .line 13
    :goto_0
    if-nez p1, :cond_2

    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    return p0

    .line 17
    :cond_2
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 18
    .line 19
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 20
    .line 21
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public final getAltDSID()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->getAltDSID()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getDsid-s-VKNKU()J
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->getDSID()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getNative$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUsername()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;->native:Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;->getUsername()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
