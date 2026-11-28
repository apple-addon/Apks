.class public Lcom/apple/android/music/data/subscription/RenewalOptions;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private adamId:Ljava/lang/String;

.field private buyParams:Ljava/lang/String;

.field private displayName:Ljava/lang/String;

.field private isDiscounted:Z

.field private isFreeTrial:Z

.field private isSalableSelected:Z

.field private isSharable:Z

.field private isStudent:Z

.field private period:Ljava/lang/String;

.field private price:Ljava/lang/String;

.field private salableAdamId:Ljava/lang/String;

.field private trialOfferPeriod:Ljava/lang/String;

.field private trialPeriod:Ljava/lang/String;

.field private trialPrice:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAdamId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->salableAdamId:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->adamId:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public getBuyParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->displayName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->period:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPrice()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->price:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrialOfferPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->trialOfferPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrialPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->trialPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrialPrice()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->trialPrice:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isDiscounted()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->isDiscounted:Z

    .line 2
    .line 3
    return p0
.end method

.method public isFreeTrial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->isFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public isSalableSelected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->isSalableSelected:Z

    .line 2
    .line 3
    return p0
.end method

.method public isStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->isStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public setBuyParams(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->displayName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPeriod(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->period:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPrice(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->price:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSalableSelected(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/RenewalOptions;->isSalableSelected:Z

    .line 2
    .line 3
    return-void
.end method
