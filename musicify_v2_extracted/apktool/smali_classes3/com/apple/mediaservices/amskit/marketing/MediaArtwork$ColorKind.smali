.class public final Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ColorKind"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0086\u0008\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\t\u0010\u0008\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;",
        "",
        "value",
        "",
        "<init>",
        "(Ljava/lang/String;)V",
        "getValue",
        "()Ljava/lang/String;",
        "component1",
        "copy",
        "equals",
        "",
        "other",
        "hashCode",
        "",
        "toString",
        "Companion",
        "AMSKit_fullRelease"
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind$Companion;

.field private static final background:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

.field private static final text1:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

.field private static final text2:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

.field private static final text3:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

.field private static final text4:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->Companion:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind$Companion;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$ColorKinds;->Background()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->background:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 23
    .line 24
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$ColorKinds;->Text1()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text1:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 38
    .line 39
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$ColorKinds;->Text2()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text2:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 53
    .line 54
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 55
    .line 56
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$ColorKinds;->Text3()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text3:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 68
    .line 69
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 70
    .line 71
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$ColorKinds;->Text4()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text4:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 83
    .line 84
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic access$getBackground$cp()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->background:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getText1$cp()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text1:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getText2$cp()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text2:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getText3$cp()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text3:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getText4$cp()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->text4:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->copy(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;
    .locals 0

    .line 1
    const-string p0, "value"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final getValue()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ColorKind(value="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->value:Ljava/lang/String;

    .line 9
    .line 10
    const/16 v1, 0x29

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
