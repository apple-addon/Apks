.class public Ly4/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private A:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TranscodingSubProtocol"
    .end annotation
.end field

.field private B:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TranscodingContainer"
    .end annotation
.end field

.field private C:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AnalyzeDurationMs"
    .end annotation
.end field

.field private D:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ReadAtNativeFramerate"
    .end annotation
.end field

.field private E:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DefaultAudioStreamIndex"
    .end annotation
.end field

.field private F:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DefaultSubtitleStreamIndex"
    .end annotation
.end field

.field private G:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ItemId"
    .end annotation
.end field

.field private H:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ServerId"
    .end annotation
.end field

.field private a:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Path"
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "EncoderPath"
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Container"
    .end annotation
.end field

.field private e:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Size"
    .end annotation
.end field

.field private f:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Name"
    .end annotation
.end field

.field private g:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SortName"
    .end annotation
.end field

.field private h:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsRemote"
    .end annotation
.end field

.field private i:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RunTimeTicks"
    .end annotation
.end field

.field private j:Ljava/lang/Long;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ContainerStartTimeTicks"
    .end annotation
.end field

.field private k:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportsTranscoding"
    .end annotation
.end field

.field private l:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportsDirectStream"
    .end annotation
.end field

.field private m:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportsDirectPlay"
    .end annotation
.end field

.field private n:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsInfiniteStream"
    .end annotation
.end field

.field private o:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RequiresOpening"
    .end annotation
.end field

.field private p:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "OpenToken"
    .end annotation
.end field

.field private q:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RequiresClosing"
    .end annotation
.end field

.field private r:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LiveStreamId"
    .end annotation
.end field

.field private s:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BufferMs"
    .end annotation
.end field

.field private t:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RequiresLooping"
    .end annotation
.end field

.field private u:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportsProbing"
    .end annotation
.end field

.field private v:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Formats"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private w:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Bitrate"
    .end annotation
.end field

.field private x:Ljava/util/Map;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RequiredHttpHeaders"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private y:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DirectStreamUrl"
    .end annotation
.end field

.field private z:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TranscodingUrl"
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
    iput-object v0, p0, Ly4/p;->a:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Ly4/p;->b:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Ly4/p;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Ly4/p;->d:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Ly4/p;->e:Ljava/lang/Long;

    .line 14
    .line 15
    iput-object v0, p0, Ly4/p;->f:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Ly4/p;->g:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Ly4/p;->h:Ljava/lang/Boolean;

    .line 20
    .line 21
    iput-object v0, p0, Ly4/p;->i:Ljava/lang/Long;

    .line 22
    .line 23
    iput-object v0, p0, Ly4/p;->j:Ljava/lang/Long;

    .line 24
    .line 25
    iput-object v0, p0, Ly4/p;->k:Ljava/lang/Boolean;

    .line 26
    .line 27
    iput-object v0, p0, Ly4/p;->l:Ljava/lang/Boolean;

    .line 28
    .line 29
    iput-object v0, p0, Ly4/p;->m:Ljava/lang/Boolean;

    .line 30
    .line 31
    iput-object v0, p0, Ly4/p;->n:Ljava/lang/Boolean;

    .line 32
    .line 33
    iput-object v0, p0, Ly4/p;->o:Ljava/lang/Boolean;

    .line 34
    .line 35
    iput-object v0, p0, Ly4/p;->p:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v0, p0, Ly4/p;->q:Ljava/lang/Boolean;

    .line 38
    .line 39
    iput-object v0, p0, Ly4/p;->r:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Ly4/p;->s:Ljava/lang/Integer;

    .line 42
    .line 43
    iput-object v0, p0, Ly4/p;->t:Ljava/lang/Boolean;

    .line 44
    .line 45
    iput-object v0, p0, Ly4/p;->u:Ljava/lang/Boolean;

    .line 46
    .line 47
    iput-object v0, p0, Ly4/p;->v:Ljava/util/List;

    .line 48
    .line 49
    iput-object v0, p0, Ly4/p;->w:Ljava/lang/Integer;

    .line 50
    .line 51
    iput-object v0, p0, Ly4/p;->x:Ljava/util/Map;

    .line 52
    .line 53
    iput-object v0, p0, Ly4/p;->y:Ljava/lang/String;

    .line 54
    .line 55
    iput-object v0, p0, Ly4/p;->z:Ljava/lang/String;

    .line 56
    .line 57
    iput-object v0, p0, Ly4/p;->A:Ljava/lang/String;

    .line 58
    .line 59
    iput-object v0, p0, Ly4/p;->B:Ljava/lang/String;

    .line 60
    .line 61
    iput-object v0, p0, Ly4/p;->C:Ljava/lang/Integer;

    .line 62
    .line 63
    iput-object v0, p0, Ly4/p;->D:Ljava/lang/Boolean;

    .line 64
    .line 65
    iput-object v0, p0, Ly4/p;->E:Ljava/lang/Integer;

    .line 66
    .line 67
    iput-object v0, p0, Ly4/p;->F:Ljava/lang/Integer;

    .line 68
    .line 69
    iput-object v0, p0, Ly4/p;->G:Ljava/lang/String;

    .line 70
    .line 71
    iput-object v0, p0, Ly4/p;->H:Ljava/lang/String;

    .line 72
    .line 73
    return-void
.end method


# virtual methods
.method public A()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public A0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public B()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly4/p;->x:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public B0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->D:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public C()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->i:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public C0(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly4/p;->x:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public D()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public D0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public E()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->e:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public E0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public F()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public F0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public G()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public G0(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->i:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public H()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->A:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public H0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public I()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public I0(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->e:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public J(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public J0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public K(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public K0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public L()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public L0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public M()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->h:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public M0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public N()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->D:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public N0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->k:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public O(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->h:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public O0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public P()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public P0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->A:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public Q()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public Q0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public R()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public R0(Ljava/lang/Long;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->e:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public S()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public S0(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public T()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public T0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->m:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public U()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public U0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->l:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public V()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->k:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public V0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->u:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public W(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->G:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public W0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->k:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public X(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public X0(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public Y(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public Y0(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->A:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public Z(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public Z0(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public a(Ljava/lang/String;)Ly4/p;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->v:Ljava/util/List;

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
    iput-object v0, p0, Ly4/p;->v:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Ly4/p;->v:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public a0(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Ljava/lang/Integer;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->C:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public b0(Ljava/lang/String;Ljava/lang/String;)Ly4/p;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->x:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Ly4/p;->x:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Ly4/p;->x:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public c(Ljava/lang/Integer;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->w:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public c0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->D:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(Ljava/lang/Integer;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->s:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public d0(Ljava/util/Map;)Ly4/p;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ly4/p;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly4/p;->x:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public e0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->q:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Ljava/lang/Long;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->j:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public f0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Ljava/lang/Integer;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->E:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public g0(Ljava/lang/Boolean;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->o:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/Integer;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->F:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public h0(Ljava/lang/Long;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->i:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public i0(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->H:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public j(Ljava/lang/String;)Ly4/p;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public j0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->C:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public k(Ljava/util/List;)Ly4/p;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ly4/p;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly4/p;->v:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public k0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->w:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public l()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->C:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->s:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public m()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->w:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public m0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public n()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->s:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public n0(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->j:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->E:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public p()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->j:Ljava/lang/Long;

    .line 2
    .line 3
    return-object v0
.end method

.method public p0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->F:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public q()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->E:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public q0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public r()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->F:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public r0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s0(Ljava/util/List;)V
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
    iput-object p1, p0, Ly4/p;->v:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public t0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public u()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ly4/p;->v:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public u0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->n:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public v0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->h:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public w()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->G:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public w0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->G:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public x()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public x0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public y()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public y0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public z()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/p;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public z0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/p;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
