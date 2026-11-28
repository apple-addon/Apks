.class public Lt4/f1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Lt4/e1;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CodecDeviceInfo"
    .end annotation
.end field

.field private b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CodecKind"
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MediaTypeName"
    .end annotation
.end field

.field private d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "VideoMediaType"
    .end annotation
.end field

.field private e:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MinWidth"
    .end annotation
.end field

.field private f:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxWidth"
    .end annotation
.end field

.field private g:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MinHeight"
    .end annotation
.end field

.field private h:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxHeight"
    .end annotation
.end field

.field private i:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "WidthAlignment"
    .end annotation
.end field

.field private j:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HeightAlignment"
    .end annotation
.end field

.field private k:Lt4/S;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxBitRate"
    .end annotation
.end field

.field private l:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportedColorFormats"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsColorFormats;",
            ">;"
        }
    .end annotation
.end field

.field private m:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SupportedColorFormatStrings"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private n:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ProfileAndLevelInformation"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lt4/V;",
            ">;"
        }
    .end annotation
.end field

.field private o:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Direction"
    .end annotation
.end field

.field private q:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Name"
    .end annotation
.end field

.field private r:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Description"
    .end annotation
.end field

.field private s:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "FrameworkCodec"
    .end annotation
.end field

.field private t:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsHardwareCodec"
    .end annotation
.end field

.field private u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SecondaryFramework"
    .end annotation
.end field

.field private v:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SecondaryFrameworkCodec"
    .end annotation
.end field

.field private w:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MaxInstanceCount"
    .end annotation
.end field

.field private x:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsEnabledByDefault"
    .end annotation
.end field

.field private y:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DefaultPriority"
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
    iput-object v0, p0, Lt4/f1;->a:Lt4/e1;

    .line 6
    .line 7
    iput-object v0, p0, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

    .line 8
    .line 9
    iput-object v0, p0, Lt4/f1;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

    .line 12
    .line 13
    iput-object v0, p0, Lt4/f1;->e:Ljava/lang/Integer;

    .line 14
    .line 15
    iput-object v0, p0, Lt4/f1;->f:Ljava/lang/Integer;

    .line 16
    .line 17
    iput-object v0, p0, Lt4/f1;->g:Ljava/lang/Integer;

    .line 18
    .line 19
    iput-object v0, p0, Lt4/f1;->h:Ljava/lang/Integer;

    .line 20
    .line 21
    iput-object v0, p0, Lt4/f1;->i:Ljava/lang/Integer;

    .line 22
    .line 23
    iput-object v0, p0, Lt4/f1;->j:Ljava/lang/Integer;

    .line 24
    .line 25
    iput-object v0, p0, Lt4/f1;->k:Lt4/S;

    .line 26
    .line 27
    iput-object v0, p0, Lt4/f1;->l:Ljava/util/List;

    .line 28
    .line 29
    iput-object v0, p0, Lt4/f1;->m:Ljava/util/List;

    .line 30
    .line 31
    iput-object v0, p0, Lt4/f1;->n:Ljava/util/List;

    .line 32
    .line 33
    iput-object v0, p0, Lt4/f1;->o:Ljava/lang/String;

    .line 34
    .line 35
    iput-object v0, p0, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

    .line 36
    .line 37
    iput-object v0, p0, Lt4/f1;->q:Ljava/lang/String;

    .line 38
    .line 39
    iput-object v0, p0, Lt4/f1;->r:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v0, p0, Lt4/f1;->s:Ljava/lang/String;

    .line 42
    .line 43
    iput-object v0, p0, Lt4/f1;->t:Ljava/lang/Boolean;

    .line 44
    .line 45
    iput-object v0, p0, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

    .line 46
    .line 47
    iput-object v0, p0, Lt4/f1;->v:Ljava/lang/String;

    .line 48
    .line 49
    iput-object v0, p0, Lt4/f1;->w:Ljava/lang/Integer;

    .line 50
    .line 51
    iput-object v0, p0, Lt4/f1;->x:Ljava/lang/Boolean;

    .line 52
    .line 53
    iput-object v0, p0, Lt4/f1;->y:Ljava/lang/Integer;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public A()Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

    .line 2
    .line 3
    return-object v0
.end method

.method public A0(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->i:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public B()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->v:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()Ljava/util/List;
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
    iget-object v0, p0, Lt4/f1;->m:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsColorFormats;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public E()Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

    .line 2
    .line 3
    return-object v0
.end method

.method public F()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->i:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public G(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->j:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public H(Ljava/lang/String;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public I(Ljava/lang/Boolean;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->x:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public J(Ljava/lang/Boolean;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public K()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->x:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public L()Ljava/lang/Boolean;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public M(Lt4/S;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->k:Lt4/S;

    .line 2
    .line 3
    return-object p0
.end method

.method public N(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->h:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public O(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->w:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public P(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public Q(Ljava/lang/String;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public R(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public S(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public T(Ljava/lang/String;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public U(Ljava/util/List;)Lt4/f1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt4/V;",
            ">;)",
            "Lt4/f1;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/f1;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public V(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

    .line 2
    .line 3
    return-object p0
.end method

.method public W(Ljava/lang/String;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->v:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public X(Lt4/e1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->a:Lt4/e1;

    .line 2
    .line 3
    return-void
.end method

.method public Y(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

    .line 2
    .line 3
    return-void
.end method

.method public Z(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->y:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public a(Lt4/V;)Lt4/f1;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/f1;->n:Ljava/util/List;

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
    iput-object v0, p0, Lt4/f1;->n:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/f1;->n:Ljava/util/List;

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
    iput-object p1, p0, Lt4/f1;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public b(Ljava/lang/String;)Lt4/f1;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/f1;->m:Ljava/util/List;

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
    iput-object v0, p0, Lt4/f1;->m:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/f1;->m:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public b0(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

    .line 2
    .line 3
    return-void
.end method

.method public c(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsColorFormats;)Lt4/f1;
    .locals 1

    .line 1
    iget-object v0, p0, Lt4/f1;->l:Ljava/util/List;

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
    iput-object v0, p0, Lt4/f1;->l:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lt4/f1;->l:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public c0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public d(Lt4/e1;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->a:Lt4/e1;

    .line 2
    .line 3
    return-object p0
.end method

.method public d0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->j:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public e(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

    .line 2
    .line 3
    return-object p0
.end method

.method public e0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->o:Ljava/lang/String;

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
    check-cast p1, Lt4/f1;

    .line 21
    .line 22
    iget-object v2, p0, Lt4/f1;->a:Lt4/e1;

    .line 23
    .line 24
    iget-object v3, p1, Lt4/f1;->a:Lt4/e1;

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
    iget-object v2, p0, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

    .line 33
    .line 34
    iget-object v3, p1, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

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
    iget-object v2, p0, Lt4/f1;->c:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v3, p1, Lt4/f1;->c:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

    .line 53
    .line 54
    iget-object v3, p1, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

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
    iget-object v2, p0, Lt4/f1;->e:Ljava/lang/Integer;

    .line 63
    .line 64
    iget-object v3, p1, Lt4/f1;->e:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/f1;->f:Ljava/lang/Integer;

    .line 73
    .line 74
    iget-object v3, p1, Lt4/f1;->f:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/f1;->g:Ljava/lang/Integer;

    .line 83
    .line 84
    iget-object v3, p1, Lt4/f1;->g:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/f1;->h:Ljava/lang/Integer;

    .line 93
    .line 94
    iget-object v3, p1, Lt4/f1;->h:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/f1;->i:Ljava/lang/Integer;

    .line 103
    .line 104
    iget-object v3, p1, Lt4/f1;->i:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/f1;->j:Ljava/lang/Integer;

    .line 113
    .line 114
    iget-object v3, p1, Lt4/f1;->j:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/f1;->k:Lt4/S;

    .line 123
    .line 124
    iget-object v3, p1, Lt4/f1;->k:Lt4/S;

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
    iget-object v2, p0, Lt4/f1;->l:Ljava/util/List;

    .line 133
    .line 134
    iget-object v3, p1, Lt4/f1;->l:Ljava/util/List;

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
    iget-object v2, p0, Lt4/f1;->m:Ljava/util/List;

    .line 143
    .line 144
    iget-object v3, p1, Lt4/f1;->m:Ljava/util/List;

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
    iget-object v2, p0, Lt4/f1;->n:Ljava/util/List;

    .line 153
    .line 154
    iget-object v3, p1, Lt4/f1;->n:Ljava/util/List;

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
    iget-object v2, p0, Lt4/f1;->o:Ljava/lang/String;

    .line 163
    .line 164
    iget-object v3, p1, Lt4/f1;->o:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

    .line 173
    .line 174
    iget-object v3, p1, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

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
    iget-object v2, p0, Lt4/f1;->q:Ljava/lang/String;

    .line 183
    .line 184
    iget-object v3, p1, Lt4/f1;->q:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/f1;->r:Ljava/lang/String;

    .line 193
    .line 194
    iget-object v3, p1, Lt4/f1;->r:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/f1;->s:Ljava/lang/String;

    .line 203
    .line 204
    iget-object v3, p1, Lt4/f1;->s:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/f1;->t:Ljava/lang/Boolean;

    .line 213
    .line 214
    iget-object v3, p1, Lt4/f1;->t:Ljava/lang/Boolean;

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
    iget-object v2, p0, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

    .line 223
    .line 224
    iget-object v3, p1, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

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
    iget-object v2, p0, Lt4/f1;->v:Ljava/lang/String;

    .line 233
    .line 234
    iget-object v3, p1, Lt4/f1;->v:Ljava/lang/String;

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
    iget-object v2, p0, Lt4/f1;->w:Ljava/lang/Integer;

    .line 243
    .line 244
    iget-object v3, p1, Lt4/f1;->w:Ljava/lang/Integer;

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
    iget-object v2, p0, Lt4/f1;->x:Ljava/lang/Boolean;

    .line 253
    .line 254
    iget-object v3, p1, Lt4/f1;->x:Ljava/lang/Boolean;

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
    iget-object v2, p0, Lt4/f1;->y:Ljava/lang/Integer;

    .line 263
    .line 264
    iget-object p1, p1, Lt4/f1;->y:Ljava/lang/Integer;

    .line 265
    .line 266
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    move-result p1

    .line 270
    if-eqz p1, :cond_2

    .line 271
    .line 272
    goto :goto_0

    .line 273
    :cond_2
    const/4 v0, 0x0

    .line 274
    :goto_0
    return v0

    .line 275
    :cond_3
    :goto_1
    return v1
.end method

.method public f(Ljava/lang/Integer;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->y:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public f0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->x:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public g(Ljava/lang/String;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public g0(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->t:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public h(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

    .line 2
    .line 3
    return-object p0
.end method

.method public h0(Lt4/S;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->k:Lt4/S;

    .line 2
    .line 3
    return-void
.end method

.method public hashCode()I
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lt4/f1;->a:Lt4/e1;

    .line 4
    .line 5
    iget-object v2, v0, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

    .line 6
    .line 7
    iget-object v3, v0, Lt4/f1;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v0, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

    .line 10
    .line 11
    iget-object v5, v0, Lt4/f1;->e:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v0, Lt4/f1;->f:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v7, v0, Lt4/f1;->g:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v8, v0, Lt4/f1;->h:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v9, v0, Lt4/f1;->i:Ljava/lang/Integer;

    .line 20
    .line 21
    iget-object v10, v0, Lt4/f1;->j:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v11, v0, Lt4/f1;->k:Lt4/S;

    .line 24
    .line 25
    iget-object v12, v0, Lt4/f1;->l:Ljava/util/List;

    .line 26
    .line 27
    iget-object v13, v0, Lt4/f1;->m:Ljava/util/List;

    .line 28
    .line 29
    iget-object v14, v0, Lt4/f1;->n:Ljava/util/List;

    .line 30
    .line 31
    iget-object v15, v0, Lt4/f1;->o:Ljava/lang/String;

    .line 32
    .line 33
    move-object/from16 v16, v15

    .line 34
    .line 35
    iget-object v15, v0, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

    .line 36
    .line 37
    move-object/from16 v17, v15

    .line 38
    .line 39
    iget-object v15, v0, Lt4/f1;->q:Ljava/lang/String;

    .line 40
    .line 41
    move-object/from16 v18, v15

    .line 42
    .line 43
    iget-object v15, v0, Lt4/f1;->r:Ljava/lang/String;

    .line 44
    .line 45
    move-object/from16 v19, v15

    .line 46
    .line 47
    iget-object v15, v0, Lt4/f1;->s:Ljava/lang/String;

    .line 48
    .line 49
    move-object/from16 v20, v15

    .line 50
    .line 51
    iget-object v15, v0, Lt4/f1;->t:Ljava/lang/Boolean;

    .line 52
    .line 53
    move-object/from16 v21, v15

    .line 54
    .line 55
    iget-object v15, v0, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

    .line 56
    .line 57
    move-object/from16 v22, v15

    .line 58
    .line 59
    iget-object v15, v0, Lt4/f1;->v:Ljava/lang/String;

    .line 60
    .line 61
    move-object/from16 v23, v15

    .line 62
    .line 63
    iget-object v15, v0, Lt4/f1;->w:Ljava/lang/Integer;

    .line 64
    .line 65
    move-object/from16 v24, v15

    .line 66
    .line 67
    iget-object v15, v0, Lt4/f1;->x:Ljava/lang/Boolean;

    .line 68
    .line 69
    move-object/from16 v25, v15

    .line 70
    .line 71
    iget-object v15, v0, Lt4/f1;->y:Ljava/lang/Integer;

    .line 72
    .line 73
    const/16 v0, 0x19

    .line 74
    .line 75
    new-array v0, v0, [Ljava/lang/Object;

    .line 76
    .line 77
    const/16 v26, 0x0

    .line 78
    .line 79
    aput-object v1, v0, v26

    .line 80
    .line 81
    const/4 v1, 0x1

    .line 82
    aput-object v2, v0, v1

    .line 83
    .line 84
    const/4 v1, 0x2

    .line 85
    aput-object v3, v0, v1

    .line 86
    .line 87
    const/4 v1, 0x3

    .line 88
    aput-object v4, v0, v1

    .line 89
    .line 90
    const/4 v1, 0x4

    .line 91
    aput-object v5, v0, v1

    .line 92
    .line 93
    const/4 v1, 0x5

    .line 94
    aput-object v6, v0, v1

    .line 95
    .line 96
    const/4 v1, 0x6

    .line 97
    aput-object v7, v0, v1

    .line 98
    .line 99
    const/4 v1, 0x7

    .line 100
    aput-object v8, v0, v1

    .line 101
    .line 102
    const/16 v1, 0x8

    .line 103
    .line 104
    aput-object v9, v0, v1

    .line 105
    .line 106
    const/16 v1, 0x9

    .line 107
    .line 108
    aput-object v10, v0, v1

    .line 109
    .line 110
    const/16 v1, 0xa

    .line 111
    .line 112
    aput-object v11, v0, v1

    .line 113
    .line 114
    const/16 v1, 0xb

    .line 115
    .line 116
    aput-object v12, v0, v1

    .line 117
    .line 118
    const/16 v1, 0xc

    .line 119
    .line 120
    aput-object v13, v0, v1

    .line 121
    .line 122
    const/16 v1, 0xd

    .line 123
    .line 124
    aput-object v14, v0, v1

    .line 125
    .line 126
    const/16 v1, 0xe

    .line 127
    .line 128
    aput-object v16, v0, v1

    .line 129
    .line 130
    const/16 v1, 0xf

    .line 131
    .line 132
    aput-object v17, v0, v1

    .line 133
    .line 134
    const/16 v1, 0x10

    .line 135
    .line 136
    aput-object v18, v0, v1

    .line 137
    .line 138
    const/16 v1, 0x11

    .line 139
    .line 140
    aput-object v19, v0, v1

    .line 141
    .line 142
    const/16 v1, 0x12

    .line 143
    .line 144
    aput-object v20, v0, v1

    .line 145
    .line 146
    const/16 v1, 0x13

    .line 147
    .line 148
    aput-object v21, v0, v1

    .line 149
    .line 150
    const/16 v1, 0x14

    .line 151
    .line 152
    aput-object v22, v0, v1

    .line 153
    .line 154
    const/16 v1, 0x15

    .line 155
    .line 156
    aput-object v23, v0, v1

    .line 157
    .line 158
    const/16 v1, 0x16

    .line 159
    .line 160
    aput-object v24, v0, v1

    .line 161
    .line 162
    const/16 v1, 0x17

    .line 163
    .line 164
    aput-object v25, v0, v1

    .line 165
    .line 166
    const/16 v1, 0x18

    .line 167
    .line 168
    aput-object v15, v0, v1

    .line 169
    .line 170
    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    return v0
.end method

.method public i(Ljava/lang/String;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public i0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->h:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public j()Lt4/e1;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->a:Lt4/e1;

    .line 2
    .line 3
    return-object v0
.end method

.method public j0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->w:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public k()Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

    .line 2
    .line 3
    return-object v0
.end method

.method public k0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public l()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->y:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public l0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public m()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public m0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public n()Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

    .line 2
    .line 3
    return-object v0
.end method

.method public n0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public o()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public o0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public p()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->j:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public p0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt4/V;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/f1;->n:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public q()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public q0(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

    .line 2
    .line 3
    return-void
.end method

.method public r()Lt4/S;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->k:Lt4/S;

    .line 2
    .line 3
    return-object v0
.end method

.method public r0(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->v:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public s()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->h:Ljava/lang/Integer;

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
    iput-object p1, p0, Lt4/f1;->m:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public t()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->w:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public t0(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsColorFormats;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/f1;->l:Ljava/util/List;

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
    const-string v1, "class MediaEncodingCodecsVideoCodecsVideoCodecBase {\n"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "    codecDeviceInfo: "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lt4/f1;->a:Lt4/e1;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    codecKind: "

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lt4/f1;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecKinds;

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    mediaTypeName: "

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lt4/f1;->c:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    videoMediaType: "

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    minWidth: "

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lt4/f1;->e:Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    maxWidth: "

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-object v2, p0, Lt4/f1;->f:Ljava/lang/Integer;

    .line 104
    .line 105
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    minHeight: "

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    iget-object v2, p0, Lt4/f1;->g:Ljava/lang/Integer;

    .line 121
    .line 122
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    maxHeight: "

    .line 133
    .line 134
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    iget-object v2, p0, Lt4/f1;->h:Ljava/lang/Integer;

    .line 138
    .line 139
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    widthAlignment: "

    .line 150
    .line 151
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    iget-object v2, p0, Lt4/f1;->i:Ljava/lang/Integer;

    .line 155
    .line 156
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    heightAlignment: "

    .line 167
    .line 168
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    iget-object v2, p0, Lt4/f1;->j:Ljava/lang/Integer;

    .line 172
    .line 173
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    maxBitRate: "

    .line 184
    .line 185
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-object v2, p0, Lt4/f1;->k:Lt4/S;

    .line 189
    .line 190
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    supportedColorFormats: "

    .line 201
    .line 202
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    iget-object v2, p0, Lt4/f1;->l:Ljava/util/List;

    .line 206
    .line 207
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    supportedColorFormatStrings: "

    .line 218
    .line 219
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    iget-object v2, p0, Lt4/f1;->m:Ljava/util/List;

    .line 223
    .line 224
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    profileAndLevelInformation: "

    .line 235
    .line 236
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    .line 238
    .line 239
    iget-object v2, p0, Lt4/f1;->n:Ljava/util/List;

    .line 240
    .line 241
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    id: "

    .line 252
    .line 253
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 254
    .line 255
    .line 256
    iget-object v2, p0, Lt4/f1;->o:Ljava/lang/String;

    .line 257
    .line 258
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    direction: "

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-object v2, p0, Lt4/f1;->p:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsCodecDirections;

    .line 274
    .line 275
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    name: "

    .line 286
    .line 287
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    iget-object v2, p0, Lt4/f1;->q:Ljava/lang/String;

    .line 291
    .line 292
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    description: "

    .line 303
    .line 304
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    iget-object v2, p0, Lt4/f1;->r:Ljava/lang/String;

    .line 308
    .line 309
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    frameworkCodec: "

    .line 320
    .line 321
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 322
    .line 323
    .line 324
    iget-object v2, p0, Lt4/f1;->s:Ljava/lang/String;

    .line 325
    .line 326
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    isHardwareCodec: "

    .line 337
    .line 338
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 339
    .line 340
    .line 341
    iget-object v2, p0, Lt4/f1;->t:Ljava/lang/Boolean;

    .line 342
    .line 343
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    secondaryFramework: "

    .line 354
    .line 355
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 356
    .line 357
    .line 358
    iget-object v2, p0, Lt4/f1;->u:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsSecondaryFrameworks;

    .line 359
    .line 360
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    secondaryFrameworkCodec: "

    .line 371
    .line 372
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 373
    .line 374
    .line 375
    iget-object v2, p0, Lt4/f1;->v:Ljava/lang/String;

    .line 376
    .line 377
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    maxInstanceCount: "

    .line 388
    .line 389
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    iget-object v2, p0, Lt4/f1;->w:Ljava/lang/Integer;

    .line 393
    .line 394
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    isEnabledByDefault: "

    .line 405
    .line 406
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    iget-object v2, p0, Lt4/f1;->x:Ljava/lang/Boolean;

    .line 410
    .line 411
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v2, "    defaultPriority: "

    .line 422
    .line 423
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 424
    .line 425
    .line 426
    iget-object v2, p0, Lt4/f1;->y:Ljava/lang/Integer;

    .line 427
    .line 428
    invoke-virtual {p0, v2}, Lt4/f1;->y0(Ljava/lang/Object;)Ljava/lang/String;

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
    const-string v1, "}"

    .line 439
    .line 440
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    return-object v0
.end method

.method public u()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->f:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public u0(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

    .line 2
    .line 3
    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public v0(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->i:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public w()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public w0(Ljava/util/List;)Lt4/f1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lt4/f1;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/f1;->m:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public x()Ljava/lang/Integer;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->e:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public x0(Ljava/util/List;)Lt4/f1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsColorFormats;",
            ">;)",
            "Lt4/f1;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lt4/f1;->l:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public y()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final y0(Ljava/lang/Object;)Ljava/lang/String;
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

.method public z()Ljava/util/List;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lt4/V;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/f1;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public z0(Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;)Lt4/f1;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/f1;->d:Lcom/auraudio/eby/io/swagger/client/model/EmbyMediaModelEnumsVideoMediaTypes;

    .line 2
    .line 3
    return-object p0
.end method
