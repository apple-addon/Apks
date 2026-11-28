.class public interface abstract Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;,
        Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008v\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005\u0082\u0001\u0002\u0008\t\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\n\u00c0\u0006\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult;",
        "Lcom/apple/mediaservices/amskit/ageassurance/ExternalAgeSignalsResult;",
        "googleSignals",
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;",
        "getGoogleSignals",
        "()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;",
        "Shared",
        "NotShared",
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$NotShared;",
        "Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignalsResult$Shared;",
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


# virtual methods
.method public abstract getGoogleSignals()Lcom/apple/mediaservices/amskit/ageassurance/GoogleAgeSignals;
.end method
