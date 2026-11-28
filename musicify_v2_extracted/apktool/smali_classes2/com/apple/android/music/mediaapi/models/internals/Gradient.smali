.class public final Lcom/apple/android/music/mediaapi/models/internals/Gradient;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Gradient$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\u0008\u0087\u0008\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0002;:B+\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB9\u0008\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u0008\u0010\u000eJ\'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001d\u0010\u001b\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001e\u00a2\u0006\u0004\u0008\u001b\u0010 J\u001d\u0010$\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\n\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\n\u00a2\u0006\u0004\u0008&\u0010\'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010)J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010\u001cJ4\u0010,\u001a\u00020\u00002\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0004\u0008,\u0010-J\u0010\u0010.\u001a\u00020\u0006H\u00d6\u0001\u00a2\u0006\u0004\u0008.\u0010\u001cJ\u0010\u0010/\u001a\u00020\nH\u00d6\u0001\u00a2\u0006\u0004\u0008/\u0010\'J\u001a\u00103\u001a\u0002022\u0008\u00101\u001a\u0004\u0018\u000100H\u00d6\u0003\u00a2\u0006\u0004\u00083\u00104R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u00105\u001a\u0004\u00086\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u00105\u001a\u0004\u00087\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u00108\u001a\u0004\u00089\u0010\u001c\u00a8\u0006<"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "Landroid/os/Parcelable;",
        "Ljava/io/Serializable;",
        "",
        "y1",
        "y2",
        "",
        "color",
        "<init>",
        "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lgk/l;",
        "toJsonElement",
        "()Lgk/l;",
        "toJSON",
        "()Ljava/lang/String;",
        "Ljava/lang/Appendable;",
        "Lkotlin/text/Appendable;",
        "writer",
        "(Ljava/lang/Appendable;)V",
        "Landroid/os/Parcel;",
        "dest",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "component1",
        "()Ljava/lang/Float;",
        "component2",
        "component3",
        "copy",
        "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
        "toString",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/Float;",
        "getY1",
        "getY2",
        "Ljava/lang/String;",
        "getColor",
        "Companion",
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
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/mediaapi/models/internals/Gradient;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;


# instance fields
.field private final color:Ljava/lang/String;

.field private final y1:Ljava/lang/Float;

.field private final y2:Ljava/lang/Float;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Creator;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Creator;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;-><init>(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Lfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p5, p1, 0x1

    if-nez p5, :cond_0

    const/4 p2, 0x0

    .line 3
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    .line 4
    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    and-int/lit8 p2, p1, 0x2

    const/4 p5, 0x0

    if-nez p2, :cond_1

    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    goto :goto_0

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    :goto_0
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_2

    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    return-void

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    .line 6
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    :cond_0
    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;-><init>(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/models/internals/Gradient;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->copy(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Gradient;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    :goto_0
    sget-object v0, Lfk/B;->a:Lfk/B;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    :goto_1
    sget-object v0, Lfk/B;->a:Lfk/B;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_4

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 56
    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 60
    .line 61
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 62
    .line 63
    const/4 v1, 0x2

    .line 64
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_5
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;-><init>(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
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
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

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
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 36
    .line 37
    iget-object p1, p1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    if-nez p0, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    return v0
.end method

.method public final getColor()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getY1()Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getY2()Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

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
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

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
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 28
    .line 29
    if-nez p0, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    :goto_2
    add-int/2addr v0, v1

    .line 37
    return v0
.end method

.method public final toJSON()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->toJsonElement()Lgk/l;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public final toJSON(Ljava/lang/Appendable;)V
    .locals 0

    if-nez p1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->toJSON()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    return-void
.end method

.method public final toJsonElement()Lgk/l;
    .locals 3

    .line 1
    new-instance v0, Lgk/z;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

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
    const-string v2, "y1"

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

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
    const-string v2, "y2"

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 57
    .line 58
    if-eqz p0, :cond_4

    .line 59
    .line 60
    invoke-static {p0}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    if-nez p0, :cond_5

    .line 65
    .line 66
    :cond_4
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 67
    .line 68
    :cond_5
    const-string v1, "color"

    .line 69
    .line 70
    invoke-virtual {v0, p0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v3, "Gradient(y1="

    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, ", y2="

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", color="

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ")"

    .line 31
    .line 32
    invoke-static {v2, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    const-string p2, "dest"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y1:Ljava/lang/Float;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    .line 24
    .line 25
    .line 26
    :goto_0
    iget-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->y2:Ljava/lang/Float;

    .line 27
    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    .line 42
    .line 43
    .line 44
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->color:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
