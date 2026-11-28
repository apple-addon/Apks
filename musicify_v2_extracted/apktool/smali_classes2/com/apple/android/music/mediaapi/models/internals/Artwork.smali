.class public final Lcom/apple/android/music/mediaapi/models/internals/Artwork;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;
.implements Landroid/os/Parcelable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;,
        Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;,
        Lcom/apple/android/music/mediaapi/models/internals/Artwork$ImageTrait;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u001c\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008-\u0008\u0087\u0008\u0018\u0000 q2\u00020\u00012\u00020\u0002:\u0004rstqB\u00cd\u0001\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0006\u0012\u0010\u0008\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u0010\u0008\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u0012\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0010\u0008\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0017\u0010\u0018B\u0011\u0008\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0017\u0010\u001aB\u00c3\u0001\u0008\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0000\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\u0008\u0017\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0003\u00a2\u0006\u0004\u0008%\u0010&J\r\u0010\'\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008,\u0010 J\u0012\u0010-\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008-\u0010 J\u0012\u0010.\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008.\u0010 J\u0012\u0010/\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008/\u0010 J\u0012\u00100\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u00080\u0010 J\u0012\u00101\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u00081\u0010 J\u0018\u00102\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rH\u00c6\u0003\u00a2\u0006\u0004\u00082\u00103J\u0018\u00104\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rH\u00c6\u0003\u00a2\u0006\u0004\u00084\u00103J\u0012\u00105\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0004\u00085\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0000H\u00c6\u0003\u00a2\u0006\u0004\u00087\u00108J\u0012\u00109\u001a\u0004\u0018\u00010\u0000H\u00c6\u0003\u00a2\u0006\u0004\u00089\u00108J\u0012\u0010:\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003\u00a2\u0006\u0004\u0008:\u0010;J\u0018\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rH\u00c6\u0003\u00a2\u0006\u0004\u0008<\u00103J\u00d6\u0001\u0010=\u001a\u00020\u00002\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00062\u0010\u0008\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\u0010\u0008\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00002\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00002\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\u0008\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rH\u00c6\u0001\u00a2\u0006\u0004\u0008=\u0010>J\u0010\u0010?\u001a\u00020\u0006H\u00d6\u0001\u00a2\u0006\u0004\u0008?\u0010 J\u0010\u0010@\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\u0008@\u0010(J\u001a\u0010C\u001a\u00020\u00142\u0008\u0010B\u001a\u0004\u0018\u00010AH\u00d6\u0003\u00a2\u0006\u0004\u0008C\u0010DJ\'\u0010L\u001a\u00020$2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0001\u00a2\u0006\u0004\u0008J\u0010KR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010M\u0012\u0004\u0008O\u0010P\u001a\u0004\u0008N\u0010*R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010M\u0012\u0004\u0008R\u0010P\u001a\u0004\u0008Q\u0010*R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010S\u0012\u0004\u0008U\u0010P\u001a\u0004\u0008T\u0010 R\"\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010S\u0012\u0004\u0008W\u0010P\u001a\u0004\u0008V\u0010 R\"\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u0010S\u0012\u0004\u0008Y\u0010P\u001a\u0004\u0008X\u0010 R\"\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\n\u0010S\u0012\u0004\u0008[\u0010P\u001a\u0004\u0008Z\u0010 R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010S\u0012\u0004\u0008]\u0010P\u001a\u0004\u0008\\\u0010 R\"\u0010\u000c\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010S\u0012\u0004\u0008_\u0010P\u001a\u0004\u0008^\u0010 R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010`\u001a\u0004\u0008a\u00103R\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010`\u001a\u0004\u0008b\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010c\u001a\u0004\u0008d\u00106R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010e\u001a\u0004\u0008f\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010e\u001a\u0004\u0008g\u00108R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010h\u0012\u0004\u0008j\u0010P\u001a\u0004\u0008i\u0010;R(\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010`\u0012\u0004\u0008l\u0010P\u001a\u0004\u0008k\u00103R\u001b\u0010p\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008m\u0010n\u001a\u0004\u0008o\u0010 \u00a8\u0006u"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "Ljava/io/Serializable;",
        "Landroid/os/Parcelable;",
        "",
        "width",
        "height",
        "",
        "url",
        "bgColor",
        "textColor1",
        "textColor2",
        "textColor3",
        "textColor4",
        "",
        "imageTraits",
        "textGradient",
        "Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "gradient",
        "darkFlavor",
        "lightFlavor",
        "",
        "hasP3",
        "recommendedCropCodes",
        "<init>",
        "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)V",
        "artworkUrl",
        "(Ljava/lang/String;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;Lfk/k0;)V",
        "toJSON",
        "()Ljava/lang/String;",
        "Landroid/os/Parcel;",
        "dest",
        "flags",
        "",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "component1",
        "()Ljava/lang/Integer;",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "()[Ljava/lang/String;",
        "component10",
        "component11",
        "()Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "component12",
        "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "component13",
        "component14",
        "()Ljava/lang/Boolean;",
        "component15",
        "copy",
        "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "toString",
        "hashCode",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/Integer;",
        "getWidth",
        "getWidth$annotations",
        "()V",
        "getHeight",
        "getHeight$annotations",
        "Ljava/lang/String;",
        "getUrl",
        "getUrl$annotations",
        "getBgColor",
        "getBgColor$annotations",
        "getTextColor1",
        "getTextColor1$annotations",
        "getTextColor2",
        "getTextColor2$annotations",
        "getTextColor3",
        "getTextColor3$annotations",
        "getTextColor4",
        "getTextColor4$annotations",
        "[Ljava/lang/String;",
        "getImageTraits",
        "getTextGradient",
        "Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "getGradient",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "getDarkFlavor",
        "getLightFlavor",
        "Ljava/lang/Boolean;",
        "getHasP3",
        "getHasP3$annotations",
        "getRecommendedCropCodes",
        "getRecommendedCropCodes$annotations",
        "lazyJsonString$delegate",
        "Lai/k;",
        "getLazyJsonString",
        "lazyJsonString",
        "Companion",
        "EditorialFlavor",
        "ImageTrait",
        "$serializer",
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
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;


# instance fields
.field private final bgColor:Ljava/lang/String;

.field private final darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

.field private final gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

.field private final hasP3:Ljava/lang/Boolean;

.field private final height:Ljava/lang/Integer;

.field private final imageTraits:[Ljava/lang/String;

.field private final lazyJsonString$delegate:Lai/k;

.field private final lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

.field private final recommendedCropCodes:[Ljava/lang/String;

.field private final textColor1:Ljava/lang/String;

.field private final textColor2:Ljava/lang/String;

.field private final textColor3:Ljava/lang/String;

.field private final textColor4:Ljava/lang/String;

.field private final textGradient:[Ljava/lang/String;

.field private final url:Ljava/lang/String;

.field private final width:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Creator;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Creator;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    new-instance v0, Lfk/i0;

    .line 17
    .line 18
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 19
    .line 20
    const-class v3, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    sget-object v5, Lfk/o0;->a:Lfk/o0;

    .line 27
    .line 28
    invoke-direct {v0, v4, v5}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 29
    .line 30
    .line 31
    new-instance v4, Lfk/i0;

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    invoke-direct {v4, v6, v5}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 38
    .line 39
    .line 40
    new-instance v6, Lfk/i0;

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v6, v2, v5}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 47
    .line 48
    .line 49
    const/16 v2, 0xf

    .line 50
    .line 51
    new-array v2, v2, [Lbk/c;

    .line 52
    .line 53
    const/4 v3, 0x0

    .line 54
    aput-object v1, v2, v3

    .line 55
    .line 56
    const/4 v3, 0x1

    .line 57
    aput-object v1, v2, v3

    .line 58
    .line 59
    const/4 v3, 0x2

    .line 60
    aput-object v1, v2, v3

    .line 61
    .line 62
    const/4 v3, 0x3

    .line 63
    aput-object v1, v2, v3

    .line 64
    .line 65
    const/4 v3, 0x4

    .line 66
    aput-object v1, v2, v3

    .line 67
    .line 68
    const/4 v3, 0x5

    .line 69
    aput-object v1, v2, v3

    .line 70
    .line 71
    const/4 v3, 0x6

    .line 72
    aput-object v1, v2, v3

    .line 73
    .line 74
    const/4 v3, 0x7

    .line 75
    aput-object v1, v2, v3

    .line 76
    .line 77
    const/16 v3, 0x8

    .line 78
    .line 79
    aput-object v0, v2, v3

    .line 80
    .line 81
    const/16 v0, 0x9

    .line 82
    .line 83
    aput-object v4, v2, v0

    .line 84
    .line 85
    const/16 v0, 0xa

    .line 86
    .line 87
    aput-object v1, v2, v0

    .line 88
    .line 89
    const/16 v0, 0xb

    .line 90
    .line 91
    aput-object v1, v2, v0

    .line 92
    .line 93
    const/16 v0, 0xc

    .line 94
    .line 95
    aput-object v1, v2, v0

    .line 96
    .line 97
    const/16 v0, 0xd

    .line 98
    .line 99
    aput-object v1, v2, v0

    .line 100
    .line 101
    const/16 v0, 0xe

    .line 102
    .line 103
    aput-object v6, v2, v0

    .line 104
    .line 105
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->$childSerializers:[Lbk/c;

    .line 106
    .line 107
    return-void
.end method

.method public constructor <init>()V
    .locals 18

    .line 1
    const/16 v16, 0x7fff

    const/16 v17, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v17}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;Lfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    goto :goto_c

    :cond_c
    move-object/from16 p2, p14

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    goto :goto_d

    :cond_d
    move-object/from16 p2, p15

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    :goto_d
    and-int/lit16 p1, p1, 0x4000

    if-nez p1, :cond_e

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    goto :goto_e

    :cond_e
    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 3
    :goto_e
    new-instance p1, LO/l;

    const/16 p2, 0x8

    invoke-direct {p1, p0, p2}, LO/l;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lazyJsonString$delegate:Lai/k;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 6
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 7
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 8
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 10
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 11
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 12
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 13
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 14
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 15
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 16
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 17
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 18
    iput-object p14, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 19
    iput-object p15, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 20
    new-instance p1, LSa/t;

    const/16 p2, 0x8

    invoke-direct {p1, p0, p2}, LSa/t;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lazyJsonString$delegate:Lai/k;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 16

    move/from16 v0, p16

    and-int/lit8 v1, v0, 0x1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    move-object v3, v2

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_2

    move-object v4, v2

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v0, 0x8

    if-eqz v5, :cond_3

    move-object v5, v2

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    move-object v6, v2

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    move-object v7, v2

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_6

    move-object v8, v2

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_7

    move-object v9, v2

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    move-object v10, v2

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v0, 0x200

    if-eqz v11, :cond_9

    move-object v11, v2

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v0, 0x400

    if-eqz v12, :cond_a

    move-object v12, v2

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_b

    move-object v13, v2

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v0, 0x1000

    if-eqz v14, :cond_c

    move-object v14, v2

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v0, 0x2000

    if-eqz v15, :cond_d

    move-object v15, v2

    goto :goto_d

    :cond_d
    move-object/from16 v15, p14

    :goto_d
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_e

    move-object/from16 p16, v2

    :goto_e
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    goto :goto_f

    :cond_e
    move-object/from16 p16, p15

    goto :goto_e

    .line 21
    :goto_f
    invoke-direct/range {p1 .. p16}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 19

    const-string v0, "artworkUrl"

    move-object/from16 v4, p1

    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v17, 0x7800

    const/16 v18, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    move-object/from16 v1, p0

    .line 22
    invoke-direct/range {v1 .. v18}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method private static final _init_$lambda$29(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Lgk/z;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    :cond_0
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 25
    .line 26
    :cond_1
    const-string v2, "width"

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    :cond_2
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 50
    .line 51
    :cond_3
    const-string v2, "height"

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-nez v1, :cond_5

    .line 65
    .line 66
    :cond_4
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 67
    .line 68
    :cond_5
    const-string v2, "url"

    .line 69
    .line 70
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-nez v1, :cond_7

    .line 82
    .line 83
    :cond_6
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 84
    .line 85
    :cond_7
    const-string v2, "bgColor"

    .line 86
    .line 87
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 91
    .line 92
    if-eqz v1, :cond_8

    .line 93
    .line 94
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-nez v1, :cond_9

    .line 99
    .line 100
    :cond_8
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 101
    .line 102
    :cond_9
    const-string v2, "textColor1"

    .line 103
    .line 104
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 105
    .line 106
    .line 107
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v1, :cond_a

    .line 110
    .line 111
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-nez v1, :cond_b

    .line 116
    .line 117
    :cond_a
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 118
    .line 119
    :cond_b
    const-string v2, "textColor2"

    .line 120
    .line 121
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 122
    .line 123
    .line 124
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 125
    .line 126
    if-eqz v1, :cond_c

    .line 127
    .line 128
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-nez v1, :cond_d

    .line 133
    .line 134
    :cond_c
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 135
    .line 136
    :cond_d
    const-string v2, "textColor3"

    .line 137
    .line 138
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 139
    .line 140
    .line 141
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 142
    .line 143
    if-eqz v1, :cond_e

    .line 144
    .line 145
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    if-nez v1, :cond_f

    .line 150
    .line 151
    :cond_e
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 152
    .line 153
    :cond_f
    const-string v2, "textColor4"

    .line 154
    .line 155
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 156
    .line 157
    .line 158
    new-instance v1, Lgk/e;

    .line 159
    .line 160
    invoke-direct {v1}, Lgk/e;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-static {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->_init_$lambda$29$lambda$28$lambda$24(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1}, Lgk/e;->b()Lgk/d;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    const-string v2, "imageTraits"

    .line 171
    .line 172
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 173
    .line 174
    .line 175
    new-instance v1, Lgk/e;

    .line 176
    .line 177
    invoke-direct {v1}, Lgk/e;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-static {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->_init_$lambda$29$lambda$28$lambda$26(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Lgk/e;->b()Lgk/d;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    const-string v2, "textGradient"

    .line 188
    .line 189
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 190
    .line 191
    .line 192
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 193
    .line 194
    if-eqz p0, :cond_10

    .line 195
    .line 196
    const-string v1, "gradient"

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->toJsonElement()Lgk/l;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-virtual {v0, p0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 203
    .line 204
    .line 205
    :cond_10
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    return-object p0
.end method

.method private static final _init_$lambda$29$lambda$28$lambda$24(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    array-length v0, p0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    .line 14
    aget-object v2, p0, v1

    .line 15
    .line 16
    invoke-static {v2}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1, v2}, Lgk/e;->a(Lgk/l;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method

.method private static final _init_$lambda$29$lambda$28$lambda$26(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    array-length v0, p0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    .line 14
    aget-object v2, p0, v1

    .line 15
    .line 16
    invoke-static {v2}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1, v2}, Lgk/e;->a(Lgk/l;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->_init_$lambda$29(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lazyJsonString_delegate$lambda$14(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    move/from16 v1, p16

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-object v11, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-object v12, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-object v13, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-object v14, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    iget-object v15, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    goto :goto_d

    :cond_d
    move-object/from16 v15, p14

    :goto_d
    and-int/lit16 v1, v1, 0x4000

    if-eqz v1, :cond_e

    iget-object v1, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    move-object/from16 p16, v1

    :goto_e
    move-object/from16 p1, v0

    move-object/from16 p2, v2

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    goto :goto_f

    :cond_e
    move-object/from16 p16, p15

    goto :goto_e

    :goto_f
    invoke-virtual/range {p1 .. p16}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->copy(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic getBgColor$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getHasP3$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getHeight$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final getLazyJsonString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lazyJsonString$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public static synthetic getRecommendedCropCodes$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTextColor1$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTextColor2$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTextColor3$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTextColor4$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getUrl$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getWidth$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static final lazyJsonString_delegate$lambda$14(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Lgk/z;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    :cond_0
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 25
    .line 26
    :cond_1
    const-string v2, "width"

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, Lgk/m;->b(Ljava/lang/Number;)Lgk/B;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-nez v1, :cond_3

    .line 48
    .line 49
    :cond_2
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 50
    .line 51
    :cond_3
    const-string v2, "height"

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 54
    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-nez v1, :cond_5

    .line 65
    .line 66
    :cond_4
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 67
    .line 68
    :cond_5
    const-string v2, "url"

    .line 69
    .line 70
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 71
    .line 72
    .line 73
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    if-nez v1, :cond_7

    .line 82
    .line 83
    :cond_6
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 84
    .line 85
    :cond_7
    const-string v2, "bgColor"

    .line 86
    .line 87
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 91
    .line 92
    if-eqz v1, :cond_8

    .line 93
    .line 94
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-nez v1, :cond_9

    .line 99
    .line 100
    :cond_8
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 101
    .line 102
    :cond_9
    const-string v2, "textColor1"

    .line 103
    .line 104
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 105
    .line 106
    .line 107
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v1, :cond_a

    .line 110
    .line 111
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    if-nez v1, :cond_b

    .line 116
    .line 117
    :cond_a
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 118
    .line 119
    :cond_b
    const-string v2, "textColor2"

    .line 120
    .line 121
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 122
    .line 123
    .line 124
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 125
    .line 126
    if-eqz v1, :cond_c

    .line 127
    .line 128
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    if-nez v1, :cond_d

    .line 133
    .line 134
    :cond_c
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 135
    .line 136
    :cond_d
    const-string v2, "textColor3"

    .line 137
    .line 138
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 139
    .line 140
    .line 141
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 142
    .line 143
    if-eqz v1, :cond_e

    .line 144
    .line 145
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    if-nez v1, :cond_f

    .line 150
    .line 151
    :cond_e
    sget-object v1, Lgk/w;->INSTANCE:Lgk/w;

    .line 152
    .line 153
    :cond_f
    const-string v2, "textColor4"

    .line 154
    .line 155
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 156
    .line 157
    .line 158
    new-instance v1, Lgk/e;

    .line 159
    .line 160
    invoke-direct {v1}, Lgk/e;-><init>()V

    .line 161
    .line 162
    .line 163
    invoke-static {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lazyJsonString_delegate$lambda$14$lambda$13$lambda$9(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v1}, Lgk/e;->b()Lgk/d;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    const-string v2, "imageTraits"

    .line 171
    .line 172
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 173
    .line 174
    .line 175
    new-instance v1, Lgk/e;

    .line 176
    .line 177
    invoke-direct {v1}, Lgk/e;-><init>()V

    .line 178
    .line 179
    .line 180
    invoke-static {p0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lazyJsonString_delegate$lambda$14$lambda$13$lambda$11(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v1}, Lgk/e;->b()Lgk/d;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    const-string v2, "textGradient"

    .line 188
    .line 189
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 190
    .line 191
    .line 192
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 193
    .line 194
    if-eqz p0, :cond_10

    .line 195
    .line 196
    const-string v1, "gradient"

    .line 197
    .line 198
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->toJsonElement()Lgk/l;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    invoke-virtual {v0, p0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 203
    .line 204
    .line 205
    :cond_10
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    return-object p0
.end method

.method private static final lazyJsonString_delegate$lambda$14$lambda$13$lambda$11(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    array-length v0, p0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    .line 14
    aget-object v2, p0, v1

    .line 15
    .line 16
    invoke-static {v2}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1, v2}, Lgk/e;->a(Lgk/l;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method

.method private static final lazyJsonString_delegate$lambda$14$lambda$13$lambda$9(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lgk/e;)Lkotlin/Unit;
    .locals 3

    .line 1
    const-string v0, "$this$putJsonArray"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    array-length v0, p0

    .line 11
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    .line 14
    aget-object v2, p0, v1

    .line 15
    .line 16
    invoke-static {v2}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {p1, v2}, Lgk/e;->a(Lgk/l;)V

    .line 21
    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v3, 0x2

    .line 57
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 74
    .line 75
    const/4 v3, 0x3

    .line 76
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 91
    .line 92
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 93
    .line 94
    const/4 v3, 0x4

    .line 95
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 106
    .line 107
    if-eqz v1, :cond_b

    .line 108
    .line 109
    :goto_5
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 112
    .line 113
    const/4 v3, 0x5

    .line 114
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 125
    .line 126
    if-eqz v1, :cond_d

    .line 127
    .line 128
    :goto_6
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 129
    .line 130
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 131
    .line 132
    const/4 v3, 0x6

    .line 133
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_e

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz v1, :cond_f

    .line 146
    .line 147
    :goto_7
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 148
    .line 149
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 150
    .line 151
    const/4 v3, 0x7

    .line 152
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_10

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 163
    .line 164
    if-eqz v1, :cond_11

    .line 165
    .line 166
    :goto_8
    const/16 v1, 0x8

    .line 167
    .line 168
    aget-object v2, v0, v1

    .line 169
    .line 170
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 171
    .line 172
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_12

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v1, :cond_13

    .line 185
    .line 186
    :goto_9
    const/16 v1, 0x9

    .line 187
    .line 188
    aget-object v2, v0, v1

    .line 189
    .line 190
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 191
    .line 192
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_14

    .line 200
    .line 201
    goto :goto_a

    .line 202
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 203
    .line 204
    if-eqz v1, :cond_15

    .line 205
    .line 206
    :goto_a
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Gradient$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Gradient$$serializer;

    .line 207
    .line 208
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 209
    .line 210
    const/16 v3, 0xa

    .line 211
    .line 212
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-eqz v1, :cond_16

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_16
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 223
    .line 224
    if-eqz v1, :cond_17

    .line 225
    .line 226
    :goto_b
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    .line 227
    .line 228
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 229
    .line 230
    const/16 v3, 0xb

    .line 231
    .line 232
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_18

    .line 240
    .line 241
    goto :goto_c

    .line 242
    :cond_18
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 243
    .line 244
    if-eqz v1, :cond_19

    .line 245
    .line 246
    :goto_c
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$$serializer;

    .line 247
    .line 248
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 249
    .line 250
    const/16 v3, 0xc

    .line 251
    .line 252
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_19
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_1a

    .line 260
    .line 261
    goto :goto_d

    .line 262
    :cond_1a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 263
    .line 264
    if-eqz v1, :cond_1b

    .line 265
    .line 266
    :goto_d
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 267
    .line 268
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 269
    .line 270
    const/16 v3, 0xd

    .line 271
    .line 272
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    :cond_1b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_1c

    .line 280
    .line 281
    goto :goto_e

    .line 282
    :cond_1c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 283
    .line 284
    if-eqz v1, :cond_1d

    .line 285
    .line 286
    :goto_e
    const/16 v1, 0xe

    .line 287
    .line 288
    aget-object v0, v0, v1

    .line 289
    .line 290
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 291
    .line 292
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    :cond_1d
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component11()Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component12()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component13()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component14()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component15()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component8()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component9()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 16

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-object/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v12, p12

    .line 26
    .line 27
    move-object/from16 v13, p13

    .line 28
    .line 29
    move-object/from16 v14, p14

    .line 30
    .line 31
    move-object/from16 v15, p15

    .line 32
    .line 33
    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;-><init>(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/Boolean;[Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public final describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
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
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    return v2

    .line 79
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_8

    .line 88
    .line 89
    return v2

    .line 90
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_9

    .line 99
    .line 100
    return v2

    .line 101
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 102
    .line 103
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_a

    .line 110
    .line 111
    return v2

    .line 112
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 113
    .line 114
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_b

    .line 121
    .line 122
    return v2

    .line 123
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 124
    .line 125
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 126
    .line 127
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_c

    .line 132
    .line 133
    return v2

    .line 134
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 135
    .line 136
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 137
    .line 138
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-nez v1, :cond_d

    .line 143
    .line 144
    return v2

    .line 145
    :cond_d
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 146
    .line 147
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 148
    .line 149
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-nez v1, :cond_e

    .line 154
    .line 155
    return v2

    .line 156
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 157
    .line 158
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 159
    .line 160
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    if-nez v1, :cond_f

    .line 165
    .line 166
    return v2

    .line 167
    :cond_f
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 168
    .line 169
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    if-nez p0, :cond_10

    .line 176
    .line 177
    return v2

    .line 178
    :cond_10
    return v0
.end method

.method public final getBgColor()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDarkFlavor()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHasP3()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHeight()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getImageTraits()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLightFlavor()Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecommendedCropCodes()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTextColor1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTextColor2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTextColor3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTextColor4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTextGradient()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWidth()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_1
    add-int/2addr v0, v2

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    move v2, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :goto_2
    add-int/2addr v0, v2

    .line 38
    mul-int/lit8 v0, v0, 0x1f

    .line 39
    .line 40
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 41
    .line 42
    if-nez v2, :cond_3

    .line 43
    .line 44
    move v2, v1

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    :goto_3
    add-int/2addr v0, v2

    .line 51
    mul-int/lit8 v0, v0, 0x1f

    .line 52
    .line 53
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 54
    .line 55
    if-nez v2, :cond_4

    .line 56
    .line 57
    move v2, v1

    .line 58
    goto :goto_4

    .line 59
    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    :goto_4
    add-int/2addr v0, v2

    .line 64
    mul-int/lit8 v0, v0, 0x1f

    .line 65
    .line 66
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 67
    .line 68
    if-nez v2, :cond_5

    .line 69
    .line 70
    move v2, v1

    .line 71
    goto :goto_5

    .line 72
    :cond_5
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    :goto_5
    add-int/2addr v0, v2

    .line 77
    mul-int/lit8 v0, v0, 0x1f

    .line 78
    .line 79
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 80
    .line 81
    if-nez v2, :cond_6

    .line 82
    .line 83
    move v2, v1

    .line 84
    goto :goto_6

    .line 85
    :cond_6
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    :goto_6
    add-int/2addr v0, v2

    .line 90
    mul-int/lit8 v0, v0, 0x1f

    .line 91
    .line 92
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 93
    .line 94
    if-nez v2, :cond_7

    .line 95
    .line 96
    move v2, v1

    .line 97
    goto :goto_7

    .line 98
    :cond_7
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    :goto_7
    add-int/2addr v0, v2

    .line 103
    mul-int/lit8 v0, v0, 0x1f

    .line 104
    .line 105
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 106
    .line 107
    if-nez v2, :cond_8

    .line 108
    .line 109
    move v2, v1

    .line 110
    goto :goto_8

    .line 111
    :cond_8
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    :goto_8
    add-int/2addr v0, v2

    .line 116
    mul-int/lit8 v0, v0, 0x1f

    .line 117
    .line 118
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 119
    .line 120
    if-nez v2, :cond_9

    .line 121
    .line 122
    move v2, v1

    .line 123
    goto :goto_9

    .line 124
    :cond_9
    invoke-static {v2}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    :goto_9
    add-int/2addr v0, v2

    .line 129
    mul-int/lit8 v0, v0, 0x1f

    .line 130
    .line 131
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 132
    .line 133
    if-nez v2, :cond_a

    .line 134
    .line 135
    move v2, v1

    .line 136
    goto :goto_a

    .line 137
    :cond_a
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->hashCode()I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    :goto_a
    add-int/2addr v0, v2

    .line 142
    mul-int/lit8 v0, v0, 0x1f

    .line 143
    .line 144
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 145
    .line 146
    if-nez v2, :cond_b

    .line 147
    .line 148
    move v2, v1

    .line 149
    goto :goto_b

    .line 150
    :cond_b
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hashCode()I

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    :goto_b
    add-int/2addr v0, v2

    .line 155
    mul-int/lit8 v0, v0, 0x1f

    .line 156
    .line 157
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 158
    .line 159
    if-nez v2, :cond_c

    .line 160
    .line 161
    move v2, v1

    .line 162
    goto :goto_c

    .line 163
    :cond_c
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hashCode()I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    :goto_c
    add-int/2addr v0, v2

    .line 168
    mul-int/lit8 v0, v0, 0x1f

    .line 169
    .line 170
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 171
    .line 172
    if-nez v2, :cond_d

    .line 173
    .line 174
    move v2, v1

    .line 175
    goto :goto_d

    .line 176
    :cond_d
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    :goto_d
    add-int/2addr v0, v2

    .line 181
    mul-int/lit8 v0, v0, 0x1f

    .line 182
    .line 183
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 184
    .line 185
    if-nez p0, :cond_e

    .line 186
    .line 187
    goto :goto_e

    .line 188
    :cond_e
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    :goto_e
    add-int/2addr v0, v1

    .line 193
    return v0
.end method

.method public final toJSON()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getLazyJsonString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v9}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v9

    .line 25
    iget-object v10, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v10}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v10

    .line 31
    iget-object v11, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 32
    .line 33
    iget-object v12, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 34
    .line 35
    iget-object v13, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 36
    .line 37
    iget-object v14, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 38
    .line 39
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    new-instance v15, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    move-object/from16 p0, v0

    .line 48
    .line 49
    const-string v0, "Artwork(width="

    .line 50
    .line 51
    invoke-direct {v15, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v0, ", height="

    .line 58
    .line 59
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v0, ", url="

    .line 66
    .line 67
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v0, ", bgColor="

    .line 71
    .line 72
    const-string v1, ", textColor1="

    .line 73
    .line 74
    invoke-static {v15, v3, v0, v4, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const-string v0, ", textColor2="

    .line 78
    .line 79
    const-string v1, ", textColor3="

    .line 80
    .line 81
    invoke-static {v15, v5, v0, v6, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    const-string v0, ", textColor4="

    .line 85
    .line 86
    const-string v1, ", imageTraits="

    .line 87
    .line 88
    invoke-static {v15, v7, v0, v8, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v0, ", textGradient="

    .line 92
    .line 93
    const-string v1, ", gradient="

    .line 94
    .line 95
    invoke-static {v15, v9, v0, v10, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v0, ", darkFlavor="

    .line 102
    .line 103
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v0, ", lightFlavor="

    .line 110
    .line 111
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v15, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v0, ", hasP3="

    .line 118
    .line 119
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v0, ", recommendedCropCodes="

    .line 126
    .line 127
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v0, ")"

    .line 131
    .line 132
    move-object/from16 v1, p0

    .line 133
    .line 134
    invoke-static {v15, v1, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    const-string v0, "dest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->width:Ljava/lang/Integer;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->height:Ljava/lang/Integer;

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 42
    .line 43
    .line 44
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->url:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->bgColor:Ljava/lang/String;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor1:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor2:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor3:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textColor4:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->imageTraits:[Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->textGradient:[Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->gradient:Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 85
    .line 86
    if-nez v0, :cond_2

    .line 87
    .line 88
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 89
    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_2
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->writeToParcel(Landroid/os/Parcel;I)V

    .line 96
    .line 97
    .line 98
    :goto_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->darkFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 99
    .line 100
    if-nez v0, :cond_3

    .line 101
    .line 102
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 103
    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_3
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->writeToParcel(Landroid/os/Parcel;I)V

    .line 110
    .line 111
    .line 112
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->lightFlavor:Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 113
    .line 114
    if-nez v0, :cond_4

    .line 115
    .line 116
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_4
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->writeToParcel(Landroid/os/Parcel;I)V

    .line 124
    .line 125
    .line 126
    :goto_4
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->hasP3:Ljava/lang/Boolean;

    .line 127
    .line 128
    if-nez p2, :cond_5

    .line 129
    .line 130
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 131
    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_5
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 138
    .line 139
    .line 140
    move-result p2

    .line 141
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 142
    .line 143
    .line 144
    :goto_5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->recommendedCropCodes:[Ljava/lang/String;

    .line 145
    .line 146
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeStringArray([Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    return-void
.end method
