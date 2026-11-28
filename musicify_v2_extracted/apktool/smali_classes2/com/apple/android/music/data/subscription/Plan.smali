.class public Lcom/apple/android/music/data/subscription/Plan;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private agreedToPrice:Ljava/lang/String;

.field private displayName:Ljava/lang/String;

.field private expirationDate:Ljava/lang/String;

.field private expirationDateFormattedInShortMonthDayYear:Ljava/lang/String;

.field private expirationTimestamp:J

.field private inGracePeriod:Z

.field private isDiscounted:Z

.field private paidPrice:Ljava/lang/String;

.field private period:Ljava/lang/String;

.field private salableAdamId:Ljava/lang/String;

.field private trialOfferPeriod:Ljava/lang/String;

.field private trialPeriod:Ljava/lang/String;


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
.method public getAgreedToPrice()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->agreedToPrice:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->displayName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpirationDate()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->expirationDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpirationDateFormattedInShortMonthDayYear()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->expirationDateFormattedInShortMonthDayYear:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getExpirationTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/subscription/Plan;->expirationTimestamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getPaidPrice()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->paidPrice:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->period:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSalableAdamId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->salableAdamId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrialOfferPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->trialOfferPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTrialPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/Plan;->trialPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public isDiscounted()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/Plan;->isDiscounted:Z

    .line 2
    .line 3
    return p0
.end method

.method public isInGracePeriod()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/Plan;->inGracePeriod:Z

    .line 2
    .line 3
    return p0
.end method

.method public setExpirationTimestamp(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/data/subscription/Plan;->expirationTimestamp:J

    .line 2
    .line 3
    return-void
.end method
