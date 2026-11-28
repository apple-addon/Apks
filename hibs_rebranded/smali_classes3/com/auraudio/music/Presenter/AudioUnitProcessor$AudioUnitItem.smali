.class public final Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AudioUnitProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AudioUnitItem"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;,
        Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;
    }
.end annotation


# instance fields
.field public detail:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;",
            ">;"
        }
    .end annotation
.end field

.field public featureEnabled:Z

.field public iconProcessor:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;

.field public iconRes:I

.field private onClickListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;

.field public title:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->detail:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->featureEnabled:Z

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->title:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 8
    .line 9
    invoke-static {v1}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public onClick()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->onClickListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;->onClick()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public putDetailItem(Ljava/lang/String;Ljava/lang/Object;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, p2, v0}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->putDetailItem(Ljava/lang/String;Ljava/lang/Object;Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;

    move-result-object p1

    return-object p1
.end method

.method public putDetailItem(Ljava/lang/String;Ljava/lang/Object;Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 1

    .line 2
    new-instance v0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;

    invoke-direct {v0, p1, p2, p3}, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;-><init>(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 3
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->detail:Ljava/util/List;

    invoke-interface {p3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->detail:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 5
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->detail:Ljava/util/List;

    invoke-interface {p3, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v0

    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;

    .line 6
    iput-object p1, p3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;->name:Ljava/lang/String;

    .line 7
    iput-object p2, p3, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$AudioUnitDetailItem;->value:Ljava/lang/Object;

    :goto_0
    return-object p0
.end method

.method public setFeatureEnabled(Z)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->featureEnabled:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public setIconProcessor(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->iconProcessor:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$IconProcessor;

    .line 2
    .line 3
    return-object p0
.end method

.method public setIconRes(I)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->iconRes:I

    .line 2
    .line 3
    return-object p0
.end method

.method public setOnClickListener(Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;)Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem;->onClickListener:Lcom/auraudio/music/Presenter/AudioUnitProcessor$AudioUnitItem$OnClickListener;

    .line 2
    .line 3
    return-object p0
.end method
