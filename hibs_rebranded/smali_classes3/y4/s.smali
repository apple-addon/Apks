.class public Ly4/s;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RemoteEndPoint"
    .end annotation
.end field

.field private b:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "PlayableMediaTypes"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "PlaylistItemId"
    .end annotation
.end field

.field private d:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "PlaylistIndex"
    .end annotation
.end field

.field private e:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "PlaylistLength"
    .end annotation
.end field

.field private f:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private g:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ServerId"
    .end annotation
.end field

.field private h:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "UserId"
    .end annotation
.end field

.field private i:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "UserName"
    .end annotation
.end field

.field private j:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "UserPrimaryImageTag"
    .end annotation
.end field

.field private k:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Client"
    .end annotation
.end field

.field private l:Lorg/threeten/bp/OffsetDateTime;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LastActivityDate"
    .end annotation
.end field

.field private m:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DeviceName"
    .end annotation
.end field

.field private n:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DeviceType"
    .end annotation
.end field

.field private o:Ly4/d;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "NowPlayingItem"
    .end annotation
.end field

.field private p:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DeviceId"
    .end annotation
.end field

.field private q:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ApplicationVersion"
    .end annotation
.end field

.field private r:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AppIconUrl"
    .end annotation
.end field

.field private s:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportedCommands"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private t:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportsRemoteControl"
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
    iput-object v0, p0, Ly4/s;->a:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Ly4/s;->b:Ljava/util/List;

    .line 8
    .line 9
    iput-object v0, p0, Ly4/s;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Ly4/s;->d:Ljava/lang/Integer;

    .line 12
    .line 13
    iput-object v0, p0, Ly4/s;->e:Ljava/lang/Integer;

    .line 14
    .line 15
    iput-object v0, p0, Ly4/s;->f:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Ly4/s;->g:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Ly4/s;->h:Ljava/lang/String;

    .line 20
    .line 21
    iput-object v0, p0, Ly4/s;->i:Ljava/lang/String;

    .line 22
    .line 23
    iput-object v0, p0, Ly4/s;->j:Ljava/lang/String;

    .line 24
    .line 25
    iput-object v0, p0, Ly4/s;->k:Ljava/lang/String;

    .line 26
    .line 27
    iput-object v0, p0, Ly4/s;->l:Lorg/threeten/bp/OffsetDateTime;

    .line 28
    .line 29
    iput-object v0, p0, Ly4/s;->m:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Ly4/s;->n:Ljava/lang/String;

    .line 32
    .line 33
    iput-object v0, p0, Ly4/s;->o:Ly4/d;

    .line 34
    .line 35
    iput-object v0, p0, Ly4/s;->p:Ljava/lang/String;

    .line 36
    .line 37
    iput-object v0, p0, Ly4/s;->q:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, p0, Ly4/s;->r:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Ly4/s;->s:Ljava/util/List;

    .line 42
    .line 43
    iput-object v0, p0, Ly4/s;->t:Ljava/lang/Boolean;

    .line 44
    .line 45
    return-void
.end method


# virtual methods
.method public A(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public B()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public C(Lorg/threeten/bp/OffsetDateTime;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->l:Lorg/threeten/bp/OffsetDateTime;

    .line 2
    .line 3
    return-object p0
.end method

.method public D(Ly4/d;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->o:Ly4/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public E(Ljava/util/List;)Ly4/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ly4/s;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly4/s;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public F(Ljava/lang/Integer;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public G(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public H(Ljava/lang/Integer;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public I(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public J(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public K(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public L(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public M(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public N(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public O(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public P(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public Q(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public R(Lorg/threeten/bp/OffsetDateTime;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->l:Lorg/threeten/bp/OffsetDateTime;

    .line 2
    .line 3
    return-void
.end method

.method public S(Ly4/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->o:Ly4/d;

    .line 2
    .line 3
    return-void
.end method

.method public T(Ljava/util/List;)V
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
    iput-object p1, p0, Ly4/s;->b:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public U(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public V(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public W(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public X(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public Y(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public Z(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public a(Ljava/lang/String;)Ly4/s;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->b:Ljava/util/List;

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
    iput-object v0, p0, Ly4/s;->b:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Ly4/s;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public a0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public b(Ljava/lang/String;)Ly4/s;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->s:Ljava/util/List;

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
    iput-object v0, p0, Ly4/s;->s:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Ly4/s;->s:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public b0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public c(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public c0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public d(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public d0(Ljava/util/List;)Ly4/s;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ly4/s;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly4/s;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public e0(Ljava/lang/Boolean;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f0(Ljava/lang/Object;)Ljava/lang/String;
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

.method public g(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public g0(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public h0(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public i0(Ljava/lang/String;)Ly4/s;
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/s;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->k:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->m:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Lorg/threeten/bp/OffsetDateTime;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->l:Lorg/threeten/bp/OffsetDateTime;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()Ly4/d;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->o:Ly4/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()Ljava/util/List;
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
    iget-object v0, p0, Ly4/s;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->d:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public w()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->h:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public z()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/s;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
