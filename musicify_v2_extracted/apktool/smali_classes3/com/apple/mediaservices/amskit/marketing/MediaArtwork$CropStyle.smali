.class public final Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CropStyle"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001a\u0010\u0008\u001a\u00020\t2\u0008\u0010\n\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\r\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u0088\u0001\u0002\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;",
        "",
        "value",
        "",
        "constructor-impl",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "getValue",
        "()Ljava/lang/String;",
        "equals",
        "",
        "other",
        "equals-impl",
        "(Ljava/lang/String;Ljava/lang/Object;)Z",
        "hashCode",
        "",
        "hashCode-impl",
        "(Ljava/lang/String;)I",
        "toString",
        "toString-impl",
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

.annotation runtime Lni/b;
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle$Companion;

.field private static final boundedBox:Ljava/lang/String;

.field private static final constrainedHeight:Ljava/lang/String;

.field private static final constrainedWidth:Ljava/lang/String;

.field private static final fCCrop270:Ljava/lang/String;

.field private static final fCCrop44:Ljava/lang/String;

.field private static final iconMask:Ljava/lang/String;

.field private static final sourceSize:Ljava/lang/String;

.field private static final specificRectangle:Ljava/lang/String;

.field private static final squareCenterCrop:Ljava/lang/String;

.field private static final tahomaPhoneProductPage:Ljava/lang/String;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->Companion:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle$Companion;

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->BoundedBox()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->boundedBox:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->ConstrainedHeight()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constrainedHeight:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->ConstrainedWidth()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constrainedWidth:Ljava/lang/String;

    .line 50
    .line 51
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->FCCrop270()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->fCCrop270:Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->FCCrop44()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->fCCrop44:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->IconMask()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->iconMask:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->SourceSize()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->sourceSize:Ljava/lang/String;

    .line 106
    .line 107
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->SpecificRectangle()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->specificRectangle:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->SquareCenterCrop()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->squareCenterCrop:Ljava/lang/String;

    .line 134
    .line 135
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;->TahomaPhoneProductPage()Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/StringView;->getString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->tahomaPhoneProductPage:Ljava/lang/String;

    .line 148
    .line 149
    return-void
.end method

.method private synthetic constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic access$getBoundedBox$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->boundedBox:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getConstrainedHeight$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constrainedHeight:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getConstrainedWidth$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->constrainedWidth:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getFCCrop270$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->fCCrop270:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getFCCrop44$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->fCCrop44:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getIconMask$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->iconMask:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSourceSize$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->sourceSize:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSpecificRectangle$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->specificRectangle:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getSquareCenterCrop$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->squareCenterCrop:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTahomaPhoneProductPage$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->tahomaPhoneProductPage:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic box-impl(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static constructor-impl(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public static equals-impl(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->unbox-impl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 p0, 0x1

    .line 21
    return p0
.end method

.method public static final equals-impl0(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static hashCode-impl(Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static toString-impl(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "CropStyle(value="

    .line 2
    .line 3
    const/16 v1, 0x29

    .line 4
    .line 5
    invoke-static {v1, v0, p0}, LJ3/J;->c(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->value:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->equals-impl(Ljava/lang/String;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getValue()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->value:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->hashCode-impl(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->value:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->toString-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final synthetic unbox-impl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
