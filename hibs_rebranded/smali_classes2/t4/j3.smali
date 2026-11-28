.class public Lt4/j3;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private A:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableSyncTranscoding"
    .end annotation
.end field

.field private B:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableMediaConversion"
    .end annotation
.end field

.field private C:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnabledChannels"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private D:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableAllChannels"
    .end annotation
.end field

.field private E:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnabledFolders"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private F:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableAllFolders"
    .end annotation
.end field

.field private G:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "InvalidLoginAttemptCount"
    .end annotation
.end field

.field private H:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnablePublicSharing"
    .end annotation
.end field

.field private I:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BlockedMediaFolders"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private J:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RemoteClientBitrateLimit"
    .end annotation
.end field

.field private K:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AuthenticationProviderId"
    .end annotation
.end field

.field private L:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ExcludedSubFolders"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private M:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SimultaneousStreamLimit"
    .end annotation
.end field

.field private N:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnabledDevices"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private O:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableAllDevices"
    .end annotation
.end field

.field private a:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsAdministrator"
    .end annotation
.end field

.field private b:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsHidden"
    .end annotation
.end field

.field private c:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsHiddenRemotely"
    .end annotation
.end field

.field private d:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsHiddenFromUnusedDevices"
    .end annotation
.end field

.field private e:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsDisabled"
    .end annotation
.end field

.field private f:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxParentalRating"
    .end annotation
.end field

.field private g:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BlockedTags"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private h:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsTagBlockingModeInclusive"
    .end annotation
.end field

.field private i:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IncludeTags"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private j:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableUserPreferenceAccess"
    .end annotation
.end field

.field private k:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AccessSchedules"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lt4/m;",
            ">;"
        }
    .end annotation
.end field

.field private l:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BlockUnratedItems"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/ConfigurationUnratedItem;",
            ">;"
        }
    .end annotation
.end field

.field private m:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableRemoteControlOfOtherUsers"
    .end annotation
.end field

.field private n:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableSharedDeviceControl"
    .end annotation
.end field

.field private o:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableRemoteAccess"
    .end annotation
.end field

.field private p:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableLiveTvManagement"
    .end annotation
.end field

.field private q:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableLiveTvAccess"
    .end annotation
.end field

.field private r:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableMediaPlayback"
    .end annotation
.end field

.field private s:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableAudioPlaybackTranscoding"
    .end annotation
.end field

.field private t:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableVideoPlaybackTranscoding"
    .end annotation
.end field

.field private u:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnablePlaybackRemuxing"
    .end annotation
.end field

.field private v:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableContentDeletion"
    .end annotation
.end field

.field private w:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableContentDeletionFromFolders"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private x:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableContentDownloading"
    .end annotation
.end field

.field private y:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableSubtitleDownloading"
    .end annotation
.end field

.field private z:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EnableSubtitleManagement"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 6
    .line 7
    iput-object v0, p0, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 8
    .line 9
    iput-object v0, p0, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 10
    .line 11
    iput-object v0, p0, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 12
    .line 13
    iput-object v0, p0, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 14
    .line 15
    iput-object v0, p0, Lt4/j3;->f:Ljava/lang/Integer;

    .line 16
    .line 17
    iput-object v0, p0, Lt4/j3;->g:Ljava/util/List;

    .line 18
    .line 19
    iput-object v0, p0, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 20
    .line 21
    iput-object v0, p0, Lt4/j3;->i:Ljava/util/List;

    .line 22
    .line 23
    iput-object v0, p0, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 24
    .line 25
    iput-object v0, p0, Lt4/j3;->k:Ljava/util/List;

    .line 26
    .line 27
    iput-object v0, p0, Lt4/j3;->l:Ljava/util/List;

    .line 28
    .line 29
    iput-object v0, p0, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 30
    .line 31
    iput-object v0, p0, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 32
    .line 33
    iput-object v0, p0, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 34
    .line 35
    iput-object v0, p0, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 36
    .line 37
    iput-object v0, p0, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 38
    .line 39
    iput-object v0, p0, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 40
    .line 41
    iput-object v0, p0, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 42
    .line 43
    iput-object v0, p0, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 44
    .line 45
    iput-object v0, p0, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 46
    .line 47
    iput-object v0, p0, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 48
    .line 49
    iput-object v0, p0, Lt4/j3;->w:Ljava/util/List;

    .line 50
    .line 51
    iput-object v0, p0, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 52
    .line 53
    iput-object v0, p0, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 54
    .line 55
    iput-object v0, p0, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 56
    .line 57
    iput-object v0, p0, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 58
    .line 59
    iput-object v0, p0, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 60
    .line 61
    iput-object v0, p0, Lt4/j3;->C:Ljava/util/List;

    .line 62
    .line 63
    iput-object v0, p0, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 64
    .line 65
    iput-object v0, p0, Lt4/j3;->E:Ljava/util/List;

    .line 66
    .line 67
    iput-object v0, p0, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 68
    .line 69
    iput-object v0, p0, Lt4/j3;->G:Ljava/lang/Integer;

    .line 70
    .line 71
    iput-object v0, p0, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 72
    .line 73
    iput-object v0, p0, Lt4/j3;->I:Ljava/util/List;

    .line 74
    .line 75
    iput-object v0, p0, Lt4/j3;->J:Ljava/lang/Integer;

    .line 76
    .line 77
    iput-object v0, p0, Lt4/j3;->K:Ljava/lang/String;

    .line 78
    .line 79
    iput-object v0, p0, Lt4/j3;->L:Ljava/util/List;

    .line 80
    .line 81
    iput-object v0, p0, Lt4/j3;->M:Ljava/lang/Integer;

    .line 82
    .line 83
    iput-object v0, p0, Lt4/j3;->N:Ljava/util/List;

    .line 84
    .line 85
    iput-object v0, p0, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 86
    .line 87
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public A0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public A1(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->J:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public B(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public B0(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public B1(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->M:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public C(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public C0(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public C1(Ljava/lang/Integer;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->M:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public D(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public D0(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final D1(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "null"

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "\n"

    .line 11
    .line 12
    const-string v1, "\n    "

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public E(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public E0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public F(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public F0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public G(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public G0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public H(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public H0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public I(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public I0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public J(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public J0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public K(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->C:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public K0(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public L(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->N:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public L0(Ljava/lang/Integer;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public M(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->E:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public M0(Ljava/lang/Integer;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->J:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public N(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->L:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public N0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt4/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->k:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public O()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt4/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public O0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->K:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public P()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->K:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public P0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/ConfigurationUnratedItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->l:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public Q()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/ConfigurationUnratedItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public Q0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->I:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public R()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->I:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public R0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->g:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public S()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public S0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public T()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->w:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public T0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public U()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->C:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public U0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public V()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->N:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public V0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public W()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->E:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public W0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public X()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->L:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public X0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->w:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public Y()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public Y0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public Z()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->G:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public Z0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public a(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt4/m;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->k:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public a0()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public a1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public b(Lt4/m;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->k:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->k:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->k:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public b0()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->J:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public b1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public c(Lcom/auraudio/eby/io/swagger/client/model/ConfigurationUnratedItem;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->l:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->l:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->l:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public c0()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->M:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public c1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public d(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->I:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->I:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->I:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public d0(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public d1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public e(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->g:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->g:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->g:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public e0(Ljava/lang/Integer;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->G:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public e1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
    .line 20
    :cond_1
    check-cast p1, Lt4/j3;

    .line 21
    .line 22
    iget-object v2, p0, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 23
    .line 24
    iget-object v3, p1, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    iget-object v2, p0, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 33
    .line 34
    iget-object v3, p1, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    iget-object v2, p0, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 43
    .line 44
    iget-object v3, p1, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    iget-object v2, p0, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 53
    .line 54
    iget-object v3, p1, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_2

    .line 61
    .line 62
    iget-object v2, p0, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 63
    .line 64
    iget-object v3, p1, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-eqz v2, :cond_2

    .line 71
    .line 72
    iget-object v2, p0, Lt4/j3;->f:Ljava/lang/Integer;

    .line 73
    .line 74
    iget-object v3, p1, Lt4/j3;->f:Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    iget-object v2, p0, Lt4/j3;->g:Ljava/util/List;

    .line 83
    .line 84
    iget-object v3, p1, Lt4/j3;->g:Ljava/util/List;

    .line 85
    .line 86
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_2

    .line 91
    .line 92
    iget-object v2, p0, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 93
    .line 94
    iget-object v3, p1, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_2

    .line 101
    .line 102
    iget-object v2, p0, Lt4/j3;->i:Ljava/util/List;

    .line 103
    .line 104
    iget-object v3, p1, Lt4/j3;->i:Ljava/util/List;

    .line 105
    .line 106
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-eqz v2, :cond_2

    .line 111
    .line 112
    iget-object v2, p0, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 113
    .line 114
    iget-object v3, p1, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-eqz v2, :cond_2

    .line 121
    .line 122
    iget-object v2, p0, Lt4/j3;->k:Ljava/util/List;

    .line 123
    .line 124
    iget-object v3, p1, Lt4/j3;->k:Ljava/util/List;

    .line 125
    .line 126
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eqz v2, :cond_2

    .line 131
    .line 132
    iget-object v2, p0, Lt4/j3;->l:Ljava/util/List;

    .line 133
    .line 134
    iget-object v3, p1, Lt4/j3;->l:Ljava/util/List;

    .line 135
    .line 136
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_2

    .line 141
    .line 142
    iget-object v2, p0, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 143
    .line 144
    iget-object v3, p1, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 145
    .line 146
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_2

    .line 151
    .line 152
    iget-object v2, p0, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 153
    .line 154
    iget-object v3, p1, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 155
    .line 156
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_2

    .line 161
    .line 162
    iget-object v2, p0, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 163
    .line 164
    iget-object v3, p1, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v2

    .line 170
    if-eqz v2, :cond_2

    .line 171
    .line 172
    iget-object v2, p0, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 173
    .line 174
    iget-object v3, p1, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 175
    .line 176
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-eqz v2, :cond_2

    .line 181
    .line 182
    iget-object v2, p0, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 183
    .line 184
    iget-object v3, p1, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_2

    .line 191
    .line 192
    iget-object v2, p0, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 193
    .line 194
    iget-object v3, p1, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 195
    .line 196
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_2

    .line 201
    .line 202
    iget-object v2, p0, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 203
    .line 204
    iget-object v3, p1, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 205
    .line 206
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-eqz v2, :cond_2

    .line 211
    .line 212
    iget-object v2, p0, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 213
    .line 214
    iget-object v3, p1, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 215
    .line 216
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    if-eqz v2, :cond_2

    .line 221
    .line 222
    iget-object v2, p0, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 223
    .line 224
    iget-object v3, p1, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 225
    .line 226
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    if-eqz v2, :cond_2

    .line 231
    .line 232
    iget-object v2, p0, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 233
    .line 234
    iget-object v3, p1, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 235
    .line 236
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v2

    .line 240
    if-eqz v2, :cond_2

    .line 241
    .line 242
    iget-object v2, p0, Lt4/j3;->w:Ljava/util/List;

    .line 243
    .line 244
    iget-object v3, p1, Lt4/j3;->w:Ljava/util/List;

    .line 245
    .line 246
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v2

    .line 250
    if-eqz v2, :cond_2

    .line 251
    .line 252
    iget-object v2, p0, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 253
    .line 254
    iget-object v3, p1, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 255
    .line 256
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    if-eqz v2, :cond_2

    .line 261
    .line 262
    iget-object v2, p0, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 263
    .line 264
    iget-object v3, p1, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 265
    .line 266
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result v2

    .line 270
    if-eqz v2, :cond_2

    .line 271
    .line 272
    iget-object v2, p0, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 273
    .line 274
    iget-object v3, p1, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 275
    .line 276
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v2

    .line 280
    if-eqz v2, :cond_2

    .line 281
    .line 282
    iget-object v2, p0, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 283
    .line 284
    iget-object v3, p1, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 285
    .line 286
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    if-eqz v2, :cond_2

    .line 291
    .line 292
    iget-object v2, p0, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 293
    .line 294
    iget-object v3, p1, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 295
    .line 296
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    if-eqz v2, :cond_2

    .line 301
    .line 302
    iget-object v2, p0, Lt4/j3;->C:Ljava/util/List;

    .line 303
    .line 304
    iget-object v3, p1, Lt4/j3;->C:Ljava/util/List;

    .line 305
    .line 306
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v2

    .line 310
    if-eqz v2, :cond_2

    .line 311
    .line 312
    iget-object v2, p0, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 313
    .line 314
    iget-object v3, p1, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 315
    .line 316
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-eqz v2, :cond_2

    .line 321
    .line 322
    iget-object v2, p0, Lt4/j3;->E:Ljava/util/List;

    .line 323
    .line 324
    iget-object v3, p1, Lt4/j3;->E:Ljava/util/List;

    .line 325
    .line 326
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    if-eqz v2, :cond_2

    .line 331
    .line 332
    iget-object v2, p0, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 333
    .line 334
    iget-object v3, p1, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 335
    .line 336
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result v2

    .line 340
    if-eqz v2, :cond_2

    .line 341
    .line 342
    iget-object v2, p0, Lt4/j3;->G:Ljava/lang/Integer;

    .line 343
    .line 344
    iget-object v3, p1, Lt4/j3;->G:Ljava/lang/Integer;

    .line 345
    .line 346
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 347
    .line 348
    .line 349
    move-result v2

    .line 350
    if-eqz v2, :cond_2

    .line 351
    .line 352
    iget-object v2, p0, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 353
    .line 354
    iget-object v3, p1, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 355
    .line 356
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_2

    .line 361
    .line 362
    iget-object v2, p0, Lt4/j3;->I:Ljava/util/List;

    .line 363
    .line 364
    iget-object v3, p1, Lt4/j3;->I:Ljava/util/List;

    .line 365
    .line 366
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v2

    .line 370
    if-eqz v2, :cond_2

    .line 371
    .line 372
    iget-object v2, p0, Lt4/j3;->J:Ljava/lang/Integer;

    .line 373
    .line 374
    iget-object v3, p1, Lt4/j3;->J:Ljava/lang/Integer;

    .line 375
    .line 376
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 377
    .line 378
    .line 379
    move-result v2

    .line 380
    if-eqz v2, :cond_2

    .line 381
    .line 382
    iget-object v2, p0, Lt4/j3;->K:Ljava/lang/String;

    .line 383
    .line 384
    iget-object v3, p1, Lt4/j3;->K:Ljava/lang/String;

    .line 385
    .line 386
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v2

    .line 390
    if-eqz v2, :cond_2

    .line 391
    .line 392
    iget-object v2, p0, Lt4/j3;->L:Ljava/util/List;

    .line 393
    .line 394
    iget-object v3, p1, Lt4/j3;->L:Ljava/util/List;

    .line 395
    .line 396
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    if-eqz v2, :cond_2

    .line 401
    .line 402
    iget-object v2, p0, Lt4/j3;->M:Ljava/lang/Integer;

    .line 403
    .line 404
    iget-object v3, p1, Lt4/j3;->M:Ljava/lang/Integer;

    .line 405
    .line 406
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    if-eqz v2, :cond_2

    .line 411
    .line 412
    iget-object v2, p0, Lt4/j3;->N:Ljava/util/List;

    .line 413
    .line 414
    iget-object v3, p1, Lt4/j3;->N:Ljava/util/List;

    .line 415
    .line 416
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 417
    .line 418
    .line 419
    move-result v2

    .line 420
    if-eqz v2, :cond_2

    .line 421
    .line 422
    iget-object v2, p0, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 423
    .line 424
    iget-object p1, p1, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 425
    .line 426
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result p1

    .line 430
    if-eqz p1, :cond_2

    .line 431
    .line 432
    goto :goto_0

    .line 433
    :cond_2
    const/4 v0, 0x0

    .line 434
    :goto_0
    return v0

    .line 435
    :cond_3
    :goto_1
    return v1
.end method

.method public f(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->w:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->w:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->w:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public f0(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public f1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public g(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->C:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->C:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->C:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public g0(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public g1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public h(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->N:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->N:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->N:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public h0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public h1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public hashCode()I
    .locals 43

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object v2, v0, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 6
    .line 7
    iget-object v3, v0, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 8
    .line 9
    iget-object v4, v0, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 10
    .line 11
    iget-object v5, v0, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v6, v0, Lt4/j3;->f:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v7, v0, Lt4/j3;->g:Ljava/util/List;

    .line 16
    .line 17
    iget-object v8, v0, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v9, v0, Lt4/j3;->i:Ljava/util/List;

    .line 20
    .line 21
    iget-object v10, v0, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 22
    .line 23
    iget-object v11, v0, Lt4/j3;->k:Ljava/util/List;

    .line 24
    .line 25
    iget-object v12, v0, Lt4/j3;->l:Ljava/util/List;

    .line 26
    .line 27
    iget-object v13, v0, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 28
    .line 29
    iget-object v14, v0, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 30
    .line 31
    iget-object v15, v0, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 32
    .line 33
    move-object/from16 v16, v15

    .line 34
    .line 35
    iget-object v15, v0, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 36
    .line 37
    move-object/from16 v17, v15

    .line 38
    .line 39
    iget-object v15, v0, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 40
    .line 41
    move-object/from16 v18, v15

    .line 42
    .line 43
    iget-object v15, v0, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 44
    .line 45
    move-object/from16 v19, v15

    .line 46
    .line 47
    iget-object v15, v0, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 48
    .line 49
    move-object/from16 v20, v15

    .line 50
    .line 51
    iget-object v15, v0, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 52
    .line 53
    move-object/from16 v21, v15

    .line 54
    .line 55
    iget-object v15, v0, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 56
    .line 57
    move-object/from16 v22, v15

    .line 58
    .line 59
    iget-object v15, v0, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 60
    .line 61
    move-object/from16 v23, v15

    .line 62
    .line 63
    iget-object v15, v0, Lt4/j3;->w:Ljava/util/List;

    .line 64
    .line 65
    move-object/from16 v24, v15

    .line 66
    .line 67
    iget-object v15, v0, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 68
    .line 69
    move-object/from16 v25, v15

    .line 70
    .line 71
    iget-object v15, v0, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 72
    .line 73
    move-object/from16 v26, v15

    .line 74
    .line 75
    iget-object v15, v0, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 76
    .line 77
    move-object/from16 v27, v15

    .line 78
    .line 79
    iget-object v15, v0, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 80
    .line 81
    move-object/from16 v28, v15

    .line 82
    .line 83
    iget-object v15, v0, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 84
    .line 85
    move-object/from16 v29, v15

    .line 86
    .line 87
    iget-object v15, v0, Lt4/j3;->C:Ljava/util/List;

    .line 88
    .line 89
    move-object/from16 v30, v15

    .line 90
    .line 91
    iget-object v15, v0, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 92
    .line 93
    move-object/from16 v31, v15

    .line 94
    .line 95
    iget-object v15, v0, Lt4/j3;->E:Ljava/util/List;

    .line 96
    .line 97
    move-object/from16 v32, v15

    .line 98
    .line 99
    iget-object v15, v0, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 100
    .line 101
    move-object/from16 v33, v15

    .line 102
    .line 103
    iget-object v15, v0, Lt4/j3;->G:Ljava/lang/Integer;

    .line 104
    .line 105
    move-object/from16 v34, v15

    .line 106
    .line 107
    iget-object v15, v0, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 108
    .line 109
    move-object/from16 v35, v15

    .line 110
    .line 111
    iget-object v15, v0, Lt4/j3;->I:Ljava/util/List;

    .line 112
    .line 113
    move-object/from16 v36, v15

    .line 114
    .line 115
    iget-object v15, v0, Lt4/j3;->J:Ljava/lang/Integer;

    .line 116
    .line 117
    move-object/from16 v37, v15

    .line 118
    .line 119
    iget-object v15, v0, Lt4/j3;->K:Ljava/lang/String;

    .line 120
    .line 121
    move-object/from16 v38, v15

    .line 122
    .line 123
    iget-object v15, v0, Lt4/j3;->L:Ljava/util/List;

    .line 124
    .line 125
    move-object/from16 v39, v15

    .line 126
    .line 127
    iget-object v15, v0, Lt4/j3;->M:Ljava/lang/Integer;

    .line 128
    .line 129
    move-object/from16 v40, v15

    .line 130
    .line 131
    iget-object v15, v0, Lt4/j3;->N:Ljava/util/List;

    .line 132
    .line 133
    move-object/from16 v41, v15

    .line 134
    .line 135
    iget-object v15, v0, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 136
    .line 137
    const/16 v0, 0x29

    .line 138
    .line 139
    new-array v0, v0, [Ljava/lang/Object;

    .line 140
    .line 141
    const/16 v42, 0x0

    .line 142
    .line 143
    aput-object v1, v0, v42

    .line 144
    .line 145
    const/4 v1, 0x1

    .line 146
    aput-object v2, v0, v1

    .line 147
    .line 148
    const/4 v1, 0x2

    .line 149
    aput-object v3, v0, v1

    .line 150
    .line 151
    const/4 v1, 0x3

    .line 152
    aput-object v4, v0, v1

    .line 153
    .line 154
    const/4 v1, 0x4

    .line 155
    aput-object v5, v0, v1

    .line 156
    .line 157
    const/4 v1, 0x5

    .line 158
    aput-object v6, v0, v1

    .line 159
    .line 160
    const/4 v1, 0x6

    .line 161
    aput-object v7, v0, v1

    .line 162
    .line 163
    const/4 v1, 0x7

    .line 164
    aput-object v8, v0, v1

    .line 165
    .line 166
    const/16 v1, 0x8

    .line 167
    .line 168
    aput-object v9, v0, v1

    .line 169
    .line 170
    const/16 v1, 0x9

    .line 171
    .line 172
    aput-object v10, v0, v1

    .line 173
    .line 174
    const/16 v1, 0xa

    .line 175
    .line 176
    aput-object v11, v0, v1

    .line 177
    .line 178
    const/16 v1, 0xb

    .line 179
    .line 180
    aput-object v12, v0, v1

    .line 181
    .line 182
    const/16 v1, 0xc

    .line 183
    .line 184
    aput-object v13, v0, v1

    .line 185
    .line 186
    const/16 v1, 0xd

    .line 187
    .line 188
    aput-object v14, v0, v1

    .line 189
    .line 190
    const/16 v1, 0xe

    .line 191
    .line 192
    aput-object v16, v0, v1

    .line 193
    .line 194
    const/16 v1, 0xf

    .line 195
    .line 196
    aput-object v17, v0, v1

    .line 197
    .line 198
    const/16 v1, 0x10

    .line 199
    .line 200
    aput-object v18, v0, v1

    .line 201
    .line 202
    const/16 v1, 0x11

    .line 203
    .line 204
    aput-object v19, v0, v1

    .line 205
    .line 206
    const/16 v1, 0x12

    .line 207
    .line 208
    aput-object v20, v0, v1

    .line 209
    .line 210
    const/16 v1, 0x13

    .line 211
    .line 212
    aput-object v21, v0, v1

    .line 213
    .line 214
    const/16 v1, 0x14

    .line 215
    .line 216
    aput-object v22, v0, v1

    .line 217
    .line 218
    const/16 v1, 0x15

    .line 219
    .line 220
    aput-object v23, v0, v1

    .line 221
    .line 222
    const/16 v1, 0x16

    .line 223
    .line 224
    aput-object v24, v0, v1

    .line 225
    .line 226
    const/16 v1, 0x17

    .line 227
    .line 228
    aput-object v25, v0, v1

    .line 229
    .line 230
    const/16 v1, 0x18

    .line 231
    .line 232
    aput-object v26, v0, v1

    .line 233
    .line 234
    const/16 v1, 0x19

    .line 235
    .line 236
    aput-object v27, v0, v1

    .line 237
    .line 238
    const/16 v1, 0x1a

    .line 239
    .line 240
    aput-object v28, v0, v1

    .line 241
    .line 242
    const/16 v1, 0x1b

    .line 243
    .line 244
    aput-object v29, v0, v1

    .line 245
    .line 246
    const/16 v1, 0x1c

    .line 247
    .line 248
    aput-object v30, v0, v1

    .line 249
    .line 250
    const/16 v1, 0x1d

    .line 251
    .line 252
    aput-object v31, v0, v1

    .line 253
    .line 254
    const/16 v1, 0x1e

    .line 255
    .line 256
    aput-object v32, v0, v1

    .line 257
    .line 258
    const/16 v1, 0x1f

    .line 259
    .line 260
    aput-object v33, v0, v1

    .line 261
    .line 262
    const/16 v1, 0x20

    .line 263
    .line 264
    aput-object v34, v0, v1

    .line 265
    .line 266
    const/16 v1, 0x21

    .line 267
    .line 268
    aput-object v35, v0, v1

    .line 269
    .line 270
    const/16 v1, 0x22

    .line 271
    .line 272
    aput-object v36, v0, v1

    .line 273
    .line 274
    const/16 v1, 0x23

    .line 275
    .line 276
    aput-object v37, v0, v1

    .line 277
    .line 278
    const/16 v1, 0x24

    .line 279
    .line 280
    aput-object v38, v0, v1

    .line 281
    .line 282
    const/16 v1, 0x25

    .line 283
    .line 284
    aput-object v39, v0, v1

    .line 285
    .line 286
    const/16 v1, 0x26

    .line 287
    .line 288
    aput-object v40, v0, v1

    .line 289
    .line 290
    const/16 v1, 0x27

    .line 291
    .line 292
    aput-object v41, v0, v1

    .line 293
    .line 294
    const/16 v1, 0x28

    .line 295
    .line 296
    aput-object v15, v0, v1

    .line 297
    .line 298
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    return v0
.end method

.method public i(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->E:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->E:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->E:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public i0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public i1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public j(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->L:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->L:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->L:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public j0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public j1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public k(Ljava/lang/String;)Lt4/j3;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/j3;->i:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lt4/j3;->i:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/j3;->i:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public k0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public k1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public l(Ljava/lang/String;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->K:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public l0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public l1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public m(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/ConfigurationUnratedItem;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public m0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public m1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public n(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->I:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public n0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public n1(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->C:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public o(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public o0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public o1(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->N:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public p(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public p0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public p1(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->E:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public q(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public q0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public q1(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->L:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public r(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public r0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public r1(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->i:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public s(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public s0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public s1(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->G:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public t(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public t0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public t1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "class UsersUserPolicy {\n"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "    isAdministrator: "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lt4/j3;->a:Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "\n"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "    isHidden: "

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v2, "    isHiddenRemotely: "

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, "    isHiddenFromUnusedDevices: "

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v2, "    isDisabled: "

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, "    maxParentalRating: "

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-object v2, p0, Lt4/j3;->f:Ljava/lang/Integer;

    .line 104
    .line 105
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v2, "    blockedTags: "

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget-object v2, p0, Lt4/j3;->g:Ljava/util/List;

    .line 121
    .line 122
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v2, "    isTagBlockingModeInclusive: "

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 138
    .line 139
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v2, "    includeTags: "

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget-object v2, p0, Lt4/j3;->i:Ljava/util/List;

    .line 155
    .line 156
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v2, "    enableUserPreferenceAccess: "

    .line 167
    .line 168
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-object v2, p0, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v2, "    accessSchedules: "

    .line 184
    .line 185
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lt4/j3;->k:Ljava/util/List;

    .line 189
    .line 190
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const-string v2, "    blockUnratedItems: "

    .line 201
    .line 202
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    iget-object v2, p0, Lt4/j3;->l:Ljava/util/List;

    .line 206
    .line 207
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    const-string v2, "    enableRemoteControlOfOtherUsers: "

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    iget-object v2, p0, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    const-string v2, "    enableSharedDeviceControl: "

    .line 235
    .line 236
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    iget-object v2, p0, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 240
    .line 241
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    const-string v2, "    enableRemoteAccess: "

    .line 252
    .line 253
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    iget-object v2, p0, Lt4/j3;->o:Ljava/lang/Boolean;

    .line 257
    .line 258
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const-string v2, "    enableLiveTvManagement: "

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-object v2, p0, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 274
    .line 275
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v2

    .line 279
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    const-string v2, "    enableLiveTvAccess: "

    .line 286
    .line 287
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    iget-object v2, p0, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 291
    .line 292
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    const-string v2, "    enableMediaPlayback: "

    .line 303
    .line 304
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    iget-object v2, p0, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 308
    .line 309
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 317
    .line 318
    .line 319
    const-string v2, "    enableAudioPlaybackTranscoding: "

    .line 320
    .line 321
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    iget-object v2, p0, Lt4/j3;->s:Ljava/lang/Boolean;

    .line 325
    .line 326
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object v2

    .line 330
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    const-string v2, "    enableVideoPlaybackTranscoding: "

    .line 337
    .line 338
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    iget-object v2, p0, Lt4/j3;->t:Ljava/lang/Boolean;

    .line 342
    .line 343
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    const-string v2, "    enablePlaybackRemuxing: "

    .line 354
    .line 355
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    iget-object v2, p0, Lt4/j3;->u:Ljava/lang/Boolean;

    .line 359
    .line 360
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v2

    .line 364
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    .line 369
    .line 370
    const-string v2, "    enableContentDeletion: "

    .line 371
    .line 372
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    iget-object v2, p0, Lt4/j3;->v:Ljava/lang/Boolean;

    .line 376
    .line 377
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 382
    .line 383
    .line 384
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 385
    .line 386
    .line 387
    const-string v2, "    enableContentDeletionFromFolders: "

    .line 388
    .line 389
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    iget-object v2, p0, Lt4/j3;->w:Ljava/util/List;

    .line 393
    .line 394
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v2

    .line 398
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    .line 400
    .line 401
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    .line 403
    .line 404
    const-string v2, "    enableContentDownloading: "

    .line 405
    .line 406
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    iget-object v2, p0, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 410
    .line 411
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v2

    .line 415
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    const-string v2, "    enableSubtitleDownloading: "

    .line 422
    .line 423
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    iget-object v2, p0, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 427
    .line 428
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 436
    .line 437
    .line 438
    const-string v2, "    enableSubtitleManagement: "

    .line 439
    .line 440
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    iget-object v2, p0, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 444
    .line 445
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v2

    .line 449
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    const-string v2, "    enableSyncTranscoding: "

    .line 456
    .line 457
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 458
    .line 459
    .line 460
    iget-object v2, p0, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 461
    .line 462
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v2

    .line 466
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 470
    .line 471
    .line 472
    const-string v2, "    enableMediaConversion: "

    .line 473
    .line 474
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 475
    .line 476
    .line 477
    iget-object v2, p0, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 478
    .line 479
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v2

    .line 483
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 484
    .line 485
    .line 486
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 487
    .line 488
    .line 489
    const-string v2, "    enabledChannels: "

    .line 490
    .line 491
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    iget-object v2, p0, Lt4/j3;->C:Ljava/util/List;

    .line 495
    .line 496
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    move-result-object v2

    .line 500
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 501
    .line 502
    .line 503
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    .line 505
    .line 506
    const-string v2, "    enableAllChannels: "

    .line 507
    .line 508
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 509
    .line 510
    .line 511
    iget-object v2, p0, Lt4/j3;->D:Ljava/lang/Boolean;

    .line 512
    .line 513
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    const-string v2, "    enabledFolders: "

    .line 524
    .line 525
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    iget-object v2, p0, Lt4/j3;->E:Ljava/util/List;

    .line 529
    .line 530
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 538
    .line 539
    .line 540
    const-string v2, "    enableAllFolders: "

    .line 541
    .line 542
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 543
    .line 544
    .line 545
    iget-object v2, p0, Lt4/j3;->F:Ljava/lang/Boolean;

    .line 546
    .line 547
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object v2

    .line 551
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 552
    .line 553
    .line 554
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 555
    .line 556
    .line 557
    const-string v2, "    invalidLoginAttemptCount: "

    .line 558
    .line 559
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 560
    .line 561
    .line 562
    iget-object v2, p0, Lt4/j3;->G:Ljava/lang/Integer;

    .line 563
    .line 564
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v2

    .line 568
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 569
    .line 570
    .line 571
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 572
    .line 573
    .line 574
    const-string v2, "    enablePublicSharing: "

    .line 575
    .line 576
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 577
    .line 578
    .line 579
    iget-object v2, p0, Lt4/j3;->H:Ljava/lang/Boolean;

    .line 580
    .line 581
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object v2

    .line 585
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 586
    .line 587
    .line 588
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 589
    .line 590
    .line 591
    const-string v2, "    blockedMediaFolders: "

    .line 592
    .line 593
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 594
    .line 595
    .line 596
    iget-object v2, p0, Lt4/j3;->I:Ljava/util/List;

    .line 597
    .line 598
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 603
    .line 604
    .line 605
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 606
    .line 607
    .line 608
    const-string v2, "    remoteClientBitrateLimit: "

    .line 609
    .line 610
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 611
    .line 612
    .line 613
    iget-object v2, p0, Lt4/j3;->J:Ljava/lang/Integer;

    .line 614
    .line 615
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 616
    .line 617
    .line 618
    move-result-object v2

    .line 619
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 620
    .line 621
    .line 622
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 623
    .line 624
    .line 625
    const-string v2, "    authenticationProviderId: "

    .line 626
    .line 627
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    iget-object v2, p0, Lt4/j3;->K:Ljava/lang/String;

    .line 631
    .line 632
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 633
    .line 634
    .line 635
    move-result-object v2

    .line 636
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 637
    .line 638
    .line 639
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 640
    .line 641
    .line 642
    const-string v2, "    excludedSubFolders: "

    .line 643
    .line 644
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 645
    .line 646
    .line 647
    iget-object v2, p0, Lt4/j3;->L:Ljava/util/List;

    .line 648
    .line 649
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v2

    .line 653
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 654
    .line 655
    .line 656
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 657
    .line 658
    .line 659
    const-string v2, "    simultaneousStreamLimit: "

    .line 660
    .line 661
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 662
    .line 663
    .line 664
    iget-object v2, p0, Lt4/j3;->M:Ljava/lang/Integer;

    .line 665
    .line 666
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    const-string v2, "    enabledDevices: "

    .line 677
    .line 678
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 679
    .line 680
    .line 681
    iget-object v2, p0, Lt4/j3;->N:Ljava/util/List;

    .line 682
    .line 683
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v2

    .line 687
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 688
    .line 689
    .line 690
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 691
    .line 692
    .line 693
    const-string v2, "    enableAllDevices: "

    .line 694
    .line 695
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 696
    .line 697
    .line 698
    iget-object v2, p0, Lt4/j3;->O:Ljava/lang/Boolean;

    .line 699
    .line 700
    invoke-virtual {p0, v2}, Lt4/j3;->D1(Ljava/lang/Object;)Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v2

    .line 704
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 705
    .line 706
    .line 707
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 708
    .line 709
    .line 710
    const-string v1, "}"

    .line 711
    .line 712
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 713
    .line 714
    .line 715
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    return-object v0
.end method

.method public u(Ljava/util/List;)Lt4/j3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/j3;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/j3;->w:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public u0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public u1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->e:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public v(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->x:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public v0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public v1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->b:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public w(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public w0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->y:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public w1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->d:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public x(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->p:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public x0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->z:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public x1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->c:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public y(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->B:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public y0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->A:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public y1(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->h:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public z(Ljava/lang/Boolean;)Lt4/j3;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->r:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public z0()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/j3;->j:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public z1(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/j3;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
