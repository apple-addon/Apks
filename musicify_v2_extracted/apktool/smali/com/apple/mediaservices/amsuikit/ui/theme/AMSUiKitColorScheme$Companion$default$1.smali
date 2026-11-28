.class final synthetic Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;
.super Lkotlin/jvm/internal/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion;->default(ZLvi/n;Lz0/n;II)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme$Companion$default$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    const-string v0, "getSystemBlue-0d7_KjU()J"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-class v2, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 5
    .line 6
    const-string v3, "systemBlue"

    .line 7
    .line 8
    invoke-direct {p0, v2, v3, v0, v1}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getSystemBlue-0d7_KjU()J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    new-instance v0, LV0/y;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LV0/y;-><init>(J)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
