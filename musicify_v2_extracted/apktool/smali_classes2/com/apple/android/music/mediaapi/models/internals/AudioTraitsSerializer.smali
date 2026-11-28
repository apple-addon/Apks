.class public final Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lbk/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lbk/c<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;",
        "Lbk/c;",
        "",
        "<init>",
        "()V",
        "",
        "audioTrait",
        "Lcom/apple/android/music/model/AudioCapability;",
        "audioTraitFromCatalogAudioTrait",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;I)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Ljava/lang/Integer;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;

    .line 7
    .line 8
    const-string v0, "AudioTraits"

    .line 9
    .line 10
    sget-object v1, Ldk/d$f;->a:Ldk/d$f;

    .line 11
    .line 12
    invoke-static {v0, v1}, Ldk/h;->a(Ljava/lang/String;Ldk/d;)Lfk/g0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;->descriptor:Ldk/e;

    .line 17
    .line 18
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final audioTraitFromCatalogAudioTrait(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;
    .locals 0

    .line 1
    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string p1, "toLowerCase(...)"

    .line 8
    .line 9
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    sparse-switch p1, :sswitch_data_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :sswitch_0
    const-string p1, "lossy-stereo"

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->StereoLossy:Lcom/apple/android/music/model/AudioCapability;

    .line 30
    .line 31
    return-object p0

    .line 32
    :sswitch_1
    const-string p1, "atmos"

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-nez p0, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->DolbyAtmos:Lcom/apple/android/music/model/AudioCapability;

    .line 42
    .line 43
    return-object p0

    .line 44
    :sswitch_2
    const-string p1, "surround"

    .line 45
    .line 46
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_2

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->Surround:Lcom/apple/android/music/model/AudioCapability;

    .line 54
    .line 55
    return-object p0

    .line 56
    :sswitch_3
    const-string p1, "hi-res-lossless"

    .line 57
    .line 58
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-nez p0, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_3
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 66
    .line 67
    return-object p0

    .line 68
    :sswitch_4
    const-string p1, "lossless"

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_4

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->Lossless:Lcom/apple/android/music/model/AudioCapability;

    .line 78
    .line 79
    return-object p0

    .line 80
    :sswitch_5
    const-string p1, "spatial"

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    if-nez p0, :cond_5

    .line 87
    .line 88
    :goto_0
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_5
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->Spatial:Lcom/apple/android/music/model/AudioCapability;

    .line 92
    .line 93
    return-object p0

    .line 94
    nop

    .line 95
    :sswitch_data_0
    .sparse-switch
        -0x77e762fc -> :sswitch_5
        -0x7268e0c4 -> :sswitch_4
        -0x67ea60eb -> :sswitch_3
        -0x5f9c9ac2 -> :sswitch_2
        0x58d49fe -> :sswitch_1
        0x568d2bef -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public deserialize(Lek/c;)Ljava/lang/Integer;
    .locals 2

    const-string p0, "decoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of p0, p1, Lgk/k;

    if-eqz p0, :cond_0

    check-cast p1, Lgk/k;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    invoke-virtual {p0}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    .line 3
    :cond_1
    invoke-interface {p1}, Lgk/k;->A()Lgk/l;

    move-result-object p0

    .line 4
    instance-of p1, p0, Lgk/d;

    if-eqz p1, :cond_3

    .line 5
    sget-object p1, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    invoke-virtual {p1}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    move-result p1

    .line 6
    check-cast p0, Ljava/lang/Iterable;

    .line 7
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgk/l;

    .line 8
    instance-of v1, v0, Lgk/B;

    if-eqz v1, :cond_2

    .line 9
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;

    check-cast v0, Lgk/B;

    invoke-virtual {v0}, Lgk/B;->d()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;->audioTraitFromCatalogAudioTrait(Ljava/lang/String;)Lcom/apple/android/music/model/AudioCapability;

    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    move-result v0

    or-int/2addr p1, v0

    goto :goto_1

    .line 11
    :cond_3
    instance-of p1, p0, Lgk/B;

    if-eqz p1, :cond_4

    check-cast p0, Lgk/B;

    invoke-static {p0}, Lgk/m;->h(Lgk/B;)I

    move-result p1

    goto :goto_2

    .line 12
    :cond_4
    sget-object p0, Lcom/apple/android/music/model/AudioCapability;->Undefined:Lcom/apple/android/music/model/AudioCapability;

    invoke-virtual {p0}, Lcom/apple/android/music/model/AudioCapability;->getValue()I

    move-result p1

    :cond_5
    :goto_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;->deserialize(Lek/c;)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method public getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public serialize(Lek/d;I)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p1, p2}, Lek/d;->x0(I)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/AudioTraitsSerializer;->serialize(Lek/d;I)V

    return-void
.end method
