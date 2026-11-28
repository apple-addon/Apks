.class public final enum Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/settings/events/MediaTransferStatusEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum CANCELLED:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum FAIL_FILE_NOT_FOUND:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum FAIL_IOEXCEPTION:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum FAIL_NO_SPACE:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum FAIL_WRONGFOLDER:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum PARTIAL_SUCCESS:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum SUCCESS:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

.field public static final enum SUCCESS_NO_CONTENT:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;


# instance fields
.field private statusMessageId:I

.field private statusTitleId:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 2
    .line 3
    const-string v1, "SUCCESS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const v3, 0x7f1406da

    .line 7
    .line 8
    .line 9
    invoke-direct {v0, v2, v3, v1, v3}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    sput-object v0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->SUCCESS:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    const v4, 0x7f1406db

    .line 18
    .line 19
    .line 20
    const-string v5, "SUCCESS_NO_CONTENT"

    .line 21
    .line 22
    invoke-direct {v1, v2, v4, v5, v4}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    sput-object v1, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->SUCCESS_NO_CONTENT:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 26
    .line 27
    new-instance v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 28
    .line 29
    const/4 v4, 0x2

    .line 30
    const v5, 0x7f1406d9

    .line 31
    .line 32
    .line 33
    const-string v6, "PARTIAL_SUCCESS"

    .line 34
    .line 35
    invoke-direct {v2, v4, v3, v6, v5}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    sput-object v2, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->PARTIAL_SUCCESS:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 41
    .line 42
    const v4, 0x7f1404c7

    .line 43
    .line 44
    .line 45
    const v5, 0x7f1404c6

    .line 46
    .line 47
    .line 48
    const-string v6, "FAIL_NO_SPACE"

    .line 49
    .line 50
    const/4 v7, 0x3

    .line 51
    invoke-direct {v3, v7, v4, v6, v5}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 52
    .line 53
    .line 54
    sput-object v3, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_NO_SPACE:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 55
    .line 56
    new-instance v4, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 57
    .line 58
    const v5, 0x7f1404c5

    .line 59
    .line 60
    .line 61
    const v6, 0x7f1404c4

    .line 62
    .line 63
    .line 64
    const-string v7, "FAIL_FILE_NOT_FOUND"

    .line 65
    .line 66
    const/4 v8, 0x4

    .line 67
    invoke-direct {v4, v8, v5, v7, v6}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 68
    .line 69
    .line 70
    sput-object v4, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_FILE_NOT_FOUND:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 71
    .line 72
    new-instance v5, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 73
    .line 74
    const-string v6, "FAIL_IOEXCEPTION"

    .line 75
    .line 76
    const/4 v7, 0x5

    .line 77
    const v8, 0x7f1404c9

    .line 78
    .line 79
    .line 80
    const v9, 0x7f1404c8

    .line 81
    .line 82
    .line 83
    invoke-direct {v5, v7, v8, v6, v9}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 84
    .line 85
    .line 86
    sput-object v5, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_IOEXCEPTION:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 87
    .line 88
    new-instance v6, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 89
    .line 90
    const-string v7, "FAIL_WRONGFOLDER"

    .line 91
    .line 92
    const/4 v10, 0x6

    .line 93
    invoke-direct {v6, v10, v8, v7, v9}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 94
    .line 95
    .line 96
    sput-object v6, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->FAIL_WRONGFOLDER:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 97
    .line 98
    new-instance v7, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 99
    .line 100
    const v8, 0x7f1406d8

    .line 101
    .line 102
    .line 103
    const v9, 0x7f1406d7

    .line 104
    .line 105
    .line 106
    const-string v10, "CANCELLED"

    .line 107
    .line 108
    const/4 v11, 0x7

    .line 109
    invoke-direct {v7, v11, v8, v10, v9}, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;-><init>(IILjava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v7, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->CANCELLED:Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 113
    .line 114
    filled-new-array/range {v0 .. v7}, [Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sput-object v0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->$VALUES:[Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 119
    .line 120
    return-void
.end method

.method public constructor <init>(IILjava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p3, p1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p2, p0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->statusTitleId:I

    .line 5
    .line 6
    iput p4, p0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->statusMessageId:I

    .line 7
    .line 8
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->$VALUES:[Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->statusMessageId:I

    .line 2
    .line 3
    return p0
.end method

.method public final e()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->statusTitleId:I

    .line 2
    .line 3
    return p0
.end method

.method public final g(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/settings/events/MediaTransferStatusEvent$a;->statusTitleId:I

    .line 2
    .line 3
    return-void
.end method
