.class public final Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/mli/MliProgress;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MliProgressResult"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$$serializer;,
        Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0019\u0008\u0007\u0018\u0000 22\u00020\u0001:\u000232B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Bs\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008\u0002\u0010\u0015J\'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\"\u001a\u0004\u0008#\u0010$R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\n\u0010%\u001a\u0004\u0008&\u0010\'R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010%\u001a\u0004\u0008(\u0010\'R\u001a\u0010\u000c\u001a\u00020\t8\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010%\u001a\u0004\u0008)\u0010\'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010*\u001a\u0004\u0008+\u0010,R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010-\u001a\u0004\u0008.\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010%\u001a\u0004\u00080\u0010\'R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010%\u001a\u0004\u00081\u0010\'\u00a8\u00064"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "progress",
        "nextRefreshInSeconds",
        "",
        "title",
        "subtitle",
        "actionString",
        "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;",
        "action",
        "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;",
        "itemsToReview",
        "dismissTitle",
        "dismissSubtitle",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IFLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lek/b;Ldk/e;)V",
        "write$Self",
        "F",
        "getProgress",
        "()F",
        "Ljava/lang/Integer;",
        "getNextRefreshInSeconds",
        "()Ljava/lang/Integer;",
        "Ljava/lang/String;",
        "getTitle",
        "()Ljava/lang/String;",
        "getSubtitle",
        "getActionString",
        "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;",
        "getAction",
        "()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;",
        "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;",
        "getItemsToReview",
        "()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;",
        "getDismissTitle",
        "getDismissSubtitle",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$Companion;


# instance fields
.field private final action:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

.field private final actionString:Ljava/lang/String;

.field private final dismissSubtitle:Ljava/lang/String;

.field private final dismissTitle:Ljava/lang/String;

.field private final itemsToReview:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

.field private final nextRefreshInSeconds:Ljava/lang/Integer;

.field private final progress:F

.field private final subtitle:Ljava/lang/String;

.field private final title:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->Companion:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$Companion;

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;->Companion:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;->serializer()Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const/16 v2, 0x9

    .line 16
    .line 17
    new-array v2, v2, [Lbk/c;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aput-object v1, v2, v3

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    aput-object v1, v2, v3

    .line 24
    .line 25
    const/4 v3, 0x2

    .line 26
    aput-object v1, v2, v3

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    aput-object v1, v2, v3

    .line 30
    .line 31
    const/4 v3, 0x4

    .line 32
    aput-object v1, v2, v3

    .line 33
    .line 34
    const/4 v3, 0x5

    .line 35
    aput-object v0, v2, v3

    .line 36
    .line 37
    const/4 v0, 0x6

    .line 38
    aput-object v1, v2, v0

    .line 39
    .line 40
    const/4 v0, 0x7

    .line 41
    aput-object v1, v2, v0

    .line 42
    .line 43
    const/16 v0, 0x8

    .line 44
    .line 45
    aput-object v1, v2, v0

    .line 46
    .line 47
    sput-object v2, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->$childSerializers:[Lbk/c;

    .line 48
    .line 49
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, -0x40800000    # -1.0f

    .line 2
    iput v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->progress:F

    .line 3
    const-string v0, ""

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->title:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->subtitle:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->actionString:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(IFLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p11, p1, 0x1

    if-nez p11, :cond_0

    const/high16 p2, -0x40800000    # -1.0f

    :cond_0
    iput p2, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->progress:F

    and-int/lit8 p2, p1, 0x2

    const/4 p11, 0x0

    if-nez p2, :cond_1

    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->nextRefreshInSeconds:Ljava/lang/Integer;

    goto :goto_0

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->nextRefreshInSeconds:Ljava/lang/Integer;

    :goto_0
    and-int/lit8 p2, p1, 0x4

    const-string p3, ""

    if-nez p2, :cond_2

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->title:Ljava/lang/String;

    goto :goto_1

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->title:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->subtitle:Ljava/lang/String;

    goto :goto_2

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->subtitle:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->actionString:Ljava/lang/String;

    goto :goto_3

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->actionString:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->action:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    goto :goto_4

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->action:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    :goto_4
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->itemsToReview:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

    goto :goto_5

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->itemsToReview:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

    :goto_5
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissTitle:Ljava/lang/String;

    goto :goto_6

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissTitle:Ljava/lang/String;

    :goto_6
    and-int/lit16 p1, p1, 0x100

    if-nez p1, :cond_8

    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissSubtitle:Ljava/lang/String;

    return-void

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissSubtitle:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->$childSerializers:[Lbk/c;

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
    iget v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->progress:F

    .line 11
    .line 12
    const/high16 v2, -0x40800000    # -1.0f

    .line 13
    .line 14
    invoke-static {v1, v2}, Ljava/lang/Float;->compare(FF)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    :goto_0
    iget v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->progress:F

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-interface {p1, p2, v2, v1}, Lek/b;->D(Ldk/e;IF)V

    .line 24
    .line 25
    .line 26
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->nextRefreshInSeconds:Ljava/lang/Integer;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    :goto_1
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 38
    .line 39
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->nextRefreshInSeconds:Ljava/lang/Integer;

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const-string v2, ""

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->title:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_5

    .line 61
    .line 62
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->title:Ljava/lang/String;

    .line 63
    .line 64
    const/4 v3, 0x2

    .line 65
    invoke-interface {p1, p2, v3, v1}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_6

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->subtitle:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_7

    .line 82
    .line 83
    :goto_3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->subtitle:Ljava/lang/String;

    .line 84
    .line 85
    const/4 v3, 0x3

    .line 86
    invoke-interface {p1, p2, v3, v1}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_8

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->actionString:Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-nez v1, :cond_9

    .line 103
    .line 104
    :goto_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->actionString:Ljava/lang/String;

    .line 105
    .line 106
    const/4 v2, 0x4

    .line 107
    invoke-interface {p1, p2, v2, v1}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 108
    .line 109
    .line 110
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_a

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->action:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 118
    .line 119
    if-eqz v1, :cond_b

    .line 120
    .line 121
    :goto_5
    const/4 v1, 0x5

    .line 122
    aget-object v0, v0, v1

    .line 123
    .line 124
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->action:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 125
    .line 126
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    if-eqz v0, :cond_c

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->itemsToReview:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

    .line 137
    .line 138
    if-eqz v0, :cond_d

    .line 139
    .line 140
    :goto_6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$$serializer;

    .line 141
    .line 142
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->itemsToReview:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

    .line 143
    .line 144
    const/4 v2, 0x6

    .line 145
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 149
    .line 150
    .line 151
    move-result v0

    .line 152
    if-eqz v0, :cond_e

    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissTitle:Ljava/lang/String;

    .line 156
    .line 157
    if-eqz v0, :cond_f

    .line 158
    .line 159
    :goto_7
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 160
    .line 161
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissTitle:Ljava/lang/String;

    .line 162
    .line 163
    const/4 v2, 0x7

    .line 164
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_10

    .line 172
    .line 173
    goto :goto_8

    .line 174
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissSubtitle:Ljava/lang/String;

    .line 175
    .line 176
    if-eqz v0, :cond_11

    .line 177
    .line 178
    :goto_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 179
    .line 180
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissSubtitle:Ljava/lang/String;

    .line 181
    .line 182
    const/16 v1, 0x8

    .line 183
    .line 184
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_11
    return-void
.end method


# virtual methods
.method public final getAction()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->action:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActionString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->actionString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDismissSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissSubtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDismissTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->dismissTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemsToReview()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->itemsToReview:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNextRefreshInSeconds()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->nextRefreshInSeconds:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProgress()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->progress:F

    .line 2
    .line 3
    return p0
.end method

.method public final getSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->subtitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
