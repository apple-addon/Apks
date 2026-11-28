.class public final Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0080\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0008\u0010\u0008\u001a\u0004\u0018\u00010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;",
        "",
        "<init>",
        "()V",
        "fromNative",
        "Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;",
        "native",
        "Lcom/apple/mediaservices/amskit/bindings/AgeSignals;",
        "googleAgeSignals",
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromNative(Lcom/apple/mediaservices/amskit/bindings/AgeSignals;Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;
    .locals 1

    .line 1
    const-string p0, "native"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AgeSignals;->under13()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AgeSignals;->under18OrCountrysEquivalent()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-direct {p0, v0, p1, p2}, Lcom/apple/mediaservices/amskit/ageassurance/AgeSignals;-><init>(ZZLcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
