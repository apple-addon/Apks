.class public Lcom/apple/android/music/common/ActivityViewModel;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "ActivityViewModel"

.field private static final UNINITIALIZED_TRACK_COUNT:I = -0x1


# instance fields
.field private initialTrackCountForSubsession:I

.field private postInvoiceAction:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/common/ActivityViewModel;->initialTrackCountForSubsession:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/16 v1, 0x2e

    .line 13
    .line 14
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAttributeValue(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/ActivityViewModel;Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/ActivityViewModel;->lambda$getEditSessionItemsProcessedConsumer$0(Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private lambda$getEditSessionItemsProcessedConsumer$0(Lcom/apple/android/medialibrary/playlist/events/f;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/apple/android/medialibrary/playlist/events/f;->a:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/medialibrary/playlist/events/f$a;->ANTHEM:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    move-object v0, p1

    .line 11
    check-cast v0, LG9/t;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v2, "Rationale: "

    .line 16
    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v2, v0, LG9/t;->e:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v2, ",Query: "

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, LG9/t;->f:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v2, ", SE Size:  "

    .line 36
    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v0, v0, LG9/t;->d:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    sget-object v1, Lcom/apple/android/medialibrary/playlist/events/f$a;->PROCESSING_COMPLETE:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 51
    .line 52
    if-ne v0, v1, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    sget-object v1, Lcom/apple/android/medialibrary/playlist/events/f$a;->ITEMS_PROCESSED:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 56
    .line 57
    if-ne v0, v1, :cond_3

    .line 58
    .line 59
    move-object v0, p1

    .line 60
    check-cast v0, Lcom/apple/android/medialibrary/playlist/events/c;

    .line 61
    .line 62
    iget v1, p0, Lcom/apple/android/music/common/ActivityViewModel;->initialTrackCountForSubsession:I

    .line 63
    .line 64
    const/4 v2, -0x1

    .line 65
    if-ne v1, v2, :cond_2

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/ActivityViewModel;->initializeSubsessionTrackCount()V

    .line 68
    .line 69
    .line 70
    :cond_2
    iget v1, p0, Lcom/apple/android/music/common/ActivityViewModel;->initialTrackCountForSubsession:I

    .line 71
    .line 72
    iget v0, v0, Lcom/apple/android/medialibrary/playlist/events/c;->b:I

    .line 73
    .line 74
    sub-int/2addr v0, v1

    .line 75
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/16 v1, 0x2e

    .line 80
    .line 81
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->setAndPostAttributeChange(ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_0
    const/16 v0, 0x3a

    .line 85
    .line 86
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method


# virtual methods
.method public getDefaultValue(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/library/model/LibraryState;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-super {p0, p1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->getDefaultValue(Ljava/lang/Class;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public getEditSessionItemsProcessedConsumer()LDh/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LDh/e<",
            "Lcom/apple/android/medialibrary/playlist/events/f;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LJ4/j0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, LJ4/j0;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public initializeSubsessionTrackCount()V
    .locals 3

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    const-class v1, LJ9/a;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, LJ9/a;

    .line 16
    .line 17
    invoke-interface {v0}, LJ9/a;->numOfItems()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, Lcom/apple/android/music/common/ActivityViewModel;->initialTrackCountForSubsession:I

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    iput v0, p0, Lcom/apple/android/music/common/ActivityViewModel;->initialTrackCountForSubsession:I

    .line 26
    .line 27
    return-void
.end method

.method public popPostInvoiceAction()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/ActivityViewModel;->postInvoiceAction:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public pushPostInvoiceAction(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/ActivityViewModel;->postInvoiceAction:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
