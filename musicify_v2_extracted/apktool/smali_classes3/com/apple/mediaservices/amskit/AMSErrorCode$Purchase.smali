.class public final enum Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;
.super Ljava/lang/Enum;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/AMSErrorCode;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/AMSErrorCode;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Purchase"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;",
        ">;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\rj\u0002\u0008\t\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;",
        "Lcom/apple/mediaservices/amskit/AMSErrorCode;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;II)V",
        "getValue",
        "()I",
        "PurchaseFailed",
        "category",
        "Lcom/apple/mediaservices/amskit/AMSException$Category;",
        "getCategory",
        "()Lcom/apple/mediaservices/amskit/AMSException$Category;",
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

.field private static final synthetic $VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

.field public static final enum PurchaseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;


# instance fields
.field private final value:I


# direct methods
.method private static final synthetic $values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->PurchaseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 2
    .line 3
    filled-new-array {v0}, [Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 2
    .line 3
    const/16 v1, 0x514

    .line 4
    .line 5
    const-string v2, "PurchaseFailed"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v1}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;-><init>(Ljava/lang/String;II)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->PurchaseFailed:Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->$values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->$ENTRIES:Lhi/a;

    .line 24
    .line 25
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->value:I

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
            "Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->$ENTRIES:Lhi/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->$VALUES:[Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getCategory()Lcom/apple/mediaservices/amskit/AMSException$Category;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/AMSException$Category;->Purchase:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 2
    .line 3
    return-object p0
.end method

.method public getValue()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;->value:I

    .line 2
    .line 3
    return p0
.end method
