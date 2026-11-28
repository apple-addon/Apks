.class public Lcom/apple/android/music/model/ContentRating;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private isExplicit:Z

.field private name:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field private rank:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field private ratingType:Ljava/lang/String;

.field private system:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field

.field private value:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation
.end field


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
.method public getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ContentRating;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRank()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ContentRating;->rank:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRatingType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ContentRating;->ratingType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSystem()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ContentRating;->system:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getValue()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/ContentRating;->value:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public isExplicit()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/model/ContentRating;->isExplicit:Z

    .line 2
    .line 3
    return p0
.end method

.method public setExplicit(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/model/ContentRating;->isExplicit:Z

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ContentRating;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRank(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ContentRating;->rank:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRatingType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ContentRating;->ratingType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSystem(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ContentRating;->system:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setValue(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/ContentRating;->value:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
