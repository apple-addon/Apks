.class public final enum Lcom/apple/android/music/navigation/deeplink/c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/navigation/deeplink/c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lcom/apple/android/music/navigation/deeplink/c;

.field public static final enum SOCIAL_ENABLED:Lcom/apple/android/music/navigation/deeplink/c;

.field public static final enum SUBSCRIPTION:Lcom/apple/android/music/navigation/deeplink/c;


# instance fields
.field private final isSatisfied:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroidx/fragment/app/t;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final onBlocked:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Landroid/net/Uri;",
            "Landroidx/fragment/app/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lcom/apple/android/music/navigation/deeplink/c;

    .line 2
    .line 3
    new-instance v1, LU/x;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v1, v2}, LU/x;-><init>(I)V

    .line 7
    .line 8
    .line 9
    new-instance v2, LF7/h;

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-direct {v2, v3}, LF7/h;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const-string v3, "SUBSCRIPTION"

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-direct {v0, v3, v4, v1, v2}, Lcom/apple/android/music/navigation/deeplink/c;-><init>(Ljava/lang/String;ILoi/l;Loi/p;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lcom/apple/android/music/navigation/deeplink/c;->SUBSCRIPTION:Lcom/apple/android/music/navigation/deeplink/c;

    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/navigation/deeplink/c;

    .line 24
    .line 25
    new-instance v2, LI/H0;

    .line 26
    .line 27
    const/4 v3, 0x4

    .line 28
    invoke-direct {v2, v3}, LI/H0;-><init>(I)V

    .line 29
    .line 30
    .line 31
    new-instance v3, La9/p;

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    const/4 v5, 0x0

    .line 35
    invoke-direct {v3, v4, v5}, La9/p;-><init>(IB)V

    .line 36
    .line 37
    .line 38
    const-string v4, "SOCIAL_ENABLED"

    .line 39
    .line 40
    const/4 v5, 0x1

    .line 41
    invoke-direct {v1, v4, v5, v2, v3}, Lcom/apple/android/music/navigation/deeplink/c;-><init>(Ljava/lang/String;ILoi/l;Loi/p;)V

    .line 42
    .line 43
    .line 44
    sput-object v1, Lcom/apple/android/music/navigation/deeplink/c;->SOCIAL_ENABLED:Lcom/apple/android/music/navigation/deeplink/c;

    .line 45
    .line 46
    filled-new-array {v0, v1}, [Lcom/apple/android/music/navigation/deeplink/c;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sput-object v0, Lcom/apple/android/music/navigation/deeplink/c;->$VALUES:[Lcom/apple/android/music/navigation/deeplink/c;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Lcom/apple/android/music/navigation/deeplink/c;->$ENTRIES:Lhi/a;

    .line 57
    .line 58
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILoi/l;Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Landroidx/fragment/app/t;",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/p<",
            "-",
            "Landroid/net/Uri;",
            "-",
            "Landroidx/fragment/app/t;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/navigation/deeplink/c;->isSatisfied:Loi/l;

    .line 5
    .line 6
    iput-object p4, p0, Lcom/apple/android/music/navigation/deeplink/c;->onBlocked:Loi/p;

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/navigation/deeplink/c;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/navigation/deeplink/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/navigation/deeplink/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/navigation/deeplink/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/navigation/deeplink/c;->$VALUES:[Lcom/apple/android/music/navigation/deeplink/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/navigation/deeplink/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a(Landroid/net/Uri;Landroidx/fragment/app/t;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/navigation/deeplink/c;->isSatisfied:Loi/l;

    .line 2
    .line 3
    invoke-interface {v0, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/navigation/deeplink/c;->onBlocked:Loi/p;

    .line 18
    .line 19
    invoke-interface {p0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    return p0
.end method
