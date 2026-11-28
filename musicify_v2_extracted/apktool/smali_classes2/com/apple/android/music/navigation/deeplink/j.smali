.class public final Lcom/apple/android/music/navigation/deeplink/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:[Ljava/lang/String;

.field public final b:Lcom/apple/android/music/navigation/deeplink/y;

.field public final c:I

.field public final d:Lcom/apple/android/music/common/z;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/apple/android/music/navigation/deeplink/c;",
            ">;"
        }
    .end annotation
.end field

.field public final g:LN9/a;

.field public final h:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Lcom/apple/android/music/navigation/deeplink/a;

.field public final j:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final k:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Landroid/net/Uri;",
            "Landroid/os/Bundle;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>([Ljava/lang/String;Lcom/apple/android/music/navigation/deeplink/y;ILcom/apple/android/music/common/z;Ljava/lang/String;Ljava/util/Set;LN9/a;Ljava/util/Set;Lcom/apple/android/music/navigation/deeplink/a;Ljava/lang/Class;Loi/r;LD7/l;I)V
    .locals 2

    and-int/lit8 v0, p13, 0x2

    if-eqz v0, :cond_0

    .line 1
    sget-object p2, Lcom/apple/android/music/navigation/deeplink/y;->APP:Lcom/apple/android/music/navigation/deeplink/y;

    :cond_0
    and-int/lit8 v0, p13, 0x4

    if-eqz v0, :cond_1

    const p3, 0x7f0a02f3

    :cond_1
    and-int/lit8 v0, p13, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    move-object p4, v1

    :cond_2
    and-int/lit8 v0, p13, 0x10

    if-eqz v0, :cond_3

    .line 2
    const-string p5, "url"

    :cond_3
    and-int/lit8 v0, p13, 0x20

    if-eqz v0, :cond_4

    .line 3
    sget-object p6, Lbi/z;->a:Lbi/z;

    :cond_4
    and-int/lit8 v0, p13, 0x40

    if-eqz v0, :cond_5

    move-object p7, v1

    :cond_5
    and-int/lit16 v0, p13, 0x80

    if-eqz v0, :cond_6

    move-object p8, v1

    :cond_6
    and-int/lit16 v0, p13, 0x100

    if-eqz v0, :cond_7

    move-object p9, v1

    :cond_7
    and-int/lit16 v0, p13, 0x200

    if-eqz v0, :cond_8

    move-object p10, v1

    :cond_8
    and-int/lit16 v0, p13, 0x400

    if-eqz v0, :cond_9

    .line 4
    new-instance p11, Lcom/apple/android/music/navigation/deeplink/i;

    invoke-direct {p11}, Ljava/lang/Object;-><init>()V

    :cond_9
    and-int/lit16 p13, p13, 0x800

    if-eqz p13, :cond_a

    move-object p12, v1

    .line 5
    :cond_a
    const-string p13, "paths"

    invoke-static {p1, p13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p13, "type"

    invoke-static {p2, p13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/j;->a:[Ljava/lang/String;

    .line 8
    iput-object p2, p0, Lcom/apple/android/music/navigation/deeplink/j;->b:Lcom/apple/android/music/navigation/deeplink/y;

    .line 9
    iput p3, p0, Lcom/apple/android/music/navigation/deeplink/j;->c:I

    .line 10
    iput-object p4, p0, Lcom/apple/android/music/navigation/deeplink/j;->d:Lcom/apple/android/music/common/z;

    .line 11
    iput-object p5, p0, Lcom/apple/android/music/navigation/deeplink/j;->e:Ljava/lang/String;

    .line 12
    iput-object p6, p0, Lcom/apple/android/music/navigation/deeplink/j;->f:Ljava/util/Set;

    .line 13
    iput-object p7, p0, Lcom/apple/android/music/navigation/deeplink/j;->g:LN9/a;

    .line 14
    iput-object p8, p0, Lcom/apple/android/music/navigation/deeplink/j;->h:Ljava/util/Set;

    .line 15
    iput-object p9, p0, Lcom/apple/android/music/navigation/deeplink/j;->i:Lcom/apple/android/music/navigation/deeplink/a;

    .line 16
    iput-object p10, p0, Lcom/apple/android/music/navigation/deeplink/j;->j:Ljava/lang/Class;

    .line 17
    iput-object p11, p0, Lcom/apple/android/music/navigation/deeplink/j;->k:Loi/r;

    .line 18
    iput-object p12, p0, Lcom/apple/android/music/navigation/deeplink/j;->l:Loi/p;

    .line 19
    sget-object p0, Lcom/apple/android/music/navigation/deeplink/y;->COMMERCE:Lcom/apple/android/music/navigation/deeplink/y;

    if-ne p2, p0, :cond_c

    if-eqz p9, :cond_b

    goto :goto_0

    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Commerce routes must specify a commerceAction"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 20
    :cond_c
    :goto_0
    invoke-interface {p6}, Ljava/util/Set;->isEmpty()Z

    move-result p0

    if-nez p0, :cond_e

    if-nez p10, :cond_d

    sget-object p0, Lcom/apple/android/music/navigation/deeplink/y;->APP:Lcom/apple/android/music/navigation/deeplink/y;

    if-eq p2, p0, :cond_e

    sget-object p0, Lcom/apple/android/music/navigation/deeplink/y;->APP_ACTIVITY_LEVEL:Lcom/apple/android/music/navigation/deeplink/y;

    if-ne p2, p0, :cond_d

    goto :goto_1

    :cond_d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "gates are only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_e
    :goto_1
    if-eqz p7, :cond_10

    if-nez p10, :cond_f

    .line 21
    sget-object p0, Lcom/apple/android/music/navigation/deeplink/y;->APP:Lcom/apple/android/music/navigation/deeplink/y;

    if-eq p2, p0, :cond_10

    sget-object p0, Lcom/apple/android/music/navigation/deeplink/y;->APP_ACTIVITY_LEVEL:Lcom/apple/android/music/navigation/deeplink/y;

    if-ne p2, p0, :cond_f

    goto :goto_2

    :cond_f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "handlerOverride is only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_10
    :goto_2
    return-void
.end method
