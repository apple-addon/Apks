.class public final enum Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Style"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\u0008\n\u0008\u0086\u0081\u0002\u0018\u0000 \u000c2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000cB\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007j\u0002\u0008\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
        "",
        "internal",
        "",
        "<init>",
        "(Ljava/lang/String;IB)V",
        "getInternal$AMSKit_fullRelease",
        "()B",
        "RoundedButtons",
        "Alert",
        "AlertLarge",
        "AlertOnboardingKit",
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
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

.field public static final enum Alert:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

.field public static final enum AlertLarge:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

.field public static final enum AlertOnboardingKit:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

.field public static final Companion:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;

.field public static final enum RoundedButtons:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;


# instance fields
.field private final internal:B


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->RoundedButtons:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->Alert:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 4
    .line 5
    sget-object v2, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->AlertLarge:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 6
    .line 7
    sget-object v3, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->AlertOnboardingKit:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 2
    .line 3
    const-string v1, "RoundedButtons"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;-><init>(Ljava/lang/String;IB)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->RoundedButtons:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 10
    .line 11
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 12
    .line 13
    const-string v1, "Alert"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;-><init>(Ljava/lang/String;IB)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->Alert:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 20
    .line 21
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 22
    .line 23
    const-string v1, "AlertLarge"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;-><init>(Ljava/lang/String;IB)V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->AlertLarge:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 30
    .line 31
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 32
    .line 33
    const-string v1, "AlertOnboardingKit"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;-><init>(Ljava/lang/String;IB)V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->AlertOnboardingKit:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->$values()[Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->$ENTRIES:Lhi/a;

    .line 52
    .line 53
    new-instance v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->Companion:Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style$Companion;

    .line 60
    .line 61
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IB)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(B)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-byte p3, p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->internal:B

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lhi/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lhi/a<",
            "Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->$VALUES:[Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getInternal$AMSKit_fullRelease()B
    .locals 0

    .line 1
    iget-byte p0, p0, Lcom/apple/mediaservices/amskit/webcontainers/INavigationBar$Style;->internal:B

    .line 2
    .line 3
    return p0
.end method
