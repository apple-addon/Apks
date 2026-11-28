.class public final enum LC8/h$a;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC8/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LC8/h$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[LC8/h$a;

.field public static final enum NONE:LC8/h$a;

.field public static final enum ON_COLLECTIONS_DOWNLOADING_REFRESH:LC8/h$a;

.field public static final enum ON_COLLECTION_DOWNLOADED:LC8/h$a;

.field public static final enum ON_COLLECTION_DOWNLOADING:LC8/h$a;

.field public static final enum ON_DOWNLOAD_AUDIO_ANALYSIS:LC8/h$a;

.field public static final enum ON_DOWNLOAD_LYRICS:LC8/h$a;

.field public static final enum ON_ITEMS_ADDED:LC8/h$a;

.field public static final enum ON_ITEM_ADDED:LC8/h$a;

.field public static final enum ON_ITEM_PAUSED:LC8/h$a;

.field public static final enum ON_ITEM_REMOVED:LC8/h$a;

.field public static final enum ON_QUEUE_CHANGED:LC8/h$a;

.field public static final enum ON_QUEUE_CLEARED:LC8/h$a;

.field public static final enum ON_QUEUE_CONSUMED:LC8/h$a;

.field public static final enum ON_QUEUE_RESTORED:LC8/h$a;

.field public static final enum ON_START_SANITIZER:LC8/h$a;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    new-instance v0, LC8/h$a;

    .line 2
    .line 3
    const-string v1, "NONE"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LC8/h$a;->NONE:LC8/h$a;

    .line 10
    .line 11
    new-instance v1, LC8/h$a;

    .line 12
    .line 13
    const-string v2, "ON_QUEUE_RESTORED"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LC8/h$a;->ON_QUEUE_RESTORED:LC8/h$a;

    .line 20
    .line 21
    new-instance v2, LC8/h$a;

    .line 22
    .line 23
    const-string v3, "ON_QUEUE_CHANGED"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LC8/h$a;->ON_QUEUE_CHANGED:LC8/h$a;

    .line 30
    .line 31
    new-instance v3, LC8/h$a;

    .line 32
    .line 33
    const-string v4, "ON_QUEUE_CONSUMED"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LC8/h$a;->ON_QUEUE_CONSUMED:LC8/h$a;

    .line 40
    .line 41
    new-instance v4, LC8/h$a;

    .line 42
    .line 43
    const-string v5, "ON_COLLECTION_DOWNLOADING"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v4, LC8/h$a;->ON_COLLECTION_DOWNLOADING:LC8/h$a;

    .line 50
    .line 51
    new-instance v5, LC8/h$a;

    .line 52
    .line 53
    const-string v6, "ON_COLLECTIONS_DOWNLOADING_REFRESH"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v5, LC8/h$a;->ON_COLLECTIONS_DOWNLOADING_REFRESH:LC8/h$a;

    .line 60
    .line 61
    new-instance v6, LC8/h$a;

    .line 62
    .line 63
    const-string v7, "ON_COLLECTION_DOWNLOADED"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v6, LC8/h$a;->ON_COLLECTION_DOWNLOADED:LC8/h$a;

    .line 70
    .line 71
    new-instance v7, LC8/h$a;

    .line 72
    .line 73
    const-string v8, "ON_ITEM_ADDED"

    .line 74
    .line 75
    const/4 v9, 0x7

    .line 76
    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v7, LC8/h$a;->ON_ITEM_ADDED:LC8/h$a;

    .line 80
    .line 81
    new-instance v8, LC8/h$a;

    .line 82
    .line 83
    const-string v9, "ON_ITEMS_ADDED"

    .line 84
    .line 85
    const/16 v10, 0x8

    .line 86
    .line 87
    invoke-direct {v8, v9, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v8, LC8/h$a;->ON_ITEMS_ADDED:LC8/h$a;

    .line 91
    .line 92
    new-instance v9, LC8/h$a;

    .line 93
    .line 94
    const-string v10, "ON_ITEM_REMOVED"

    .line 95
    .line 96
    const/16 v11, 0x9

    .line 97
    .line 98
    invoke-direct {v9, v10, v11}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v9, LC8/h$a;->ON_ITEM_REMOVED:LC8/h$a;

    .line 102
    .line 103
    new-instance v10, LC8/h$a;

    .line 104
    .line 105
    const-string v11, "ON_QUEUE_CLEARED"

    .line 106
    .line 107
    const/16 v12, 0xa

    .line 108
    .line 109
    invoke-direct {v10, v11, v12}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v10, LC8/h$a;->ON_QUEUE_CLEARED:LC8/h$a;

    .line 113
    .line 114
    new-instance v11, LC8/h$a;

    .line 115
    .line 116
    const-string v12, "ON_START_SANITIZER"

    .line 117
    .line 118
    const/16 v13, 0xb

    .line 119
    .line 120
    invoke-direct {v11, v12, v13}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v11, LC8/h$a;->ON_START_SANITIZER:LC8/h$a;

    .line 124
    .line 125
    new-instance v12, LC8/h$a;

    .line 126
    .line 127
    const-string v13, "ON_ITEM_PAUSED"

    .line 128
    .line 129
    const/16 v14, 0xc

    .line 130
    .line 131
    invoke-direct {v12, v13, v14}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 132
    .line 133
    .line 134
    sput-object v12, LC8/h$a;->ON_ITEM_PAUSED:LC8/h$a;

    .line 135
    .line 136
    new-instance v13, LC8/h$a;

    .line 137
    .line 138
    const-string v14, "ON_DOWNLOAD_AUDIO_ANALYSIS"

    .line 139
    .line 140
    const/16 v15, 0xd

    .line 141
    .line 142
    invoke-direct {v13, v14, v15}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 143
    .line 144
    .line 145
    sput-object v13, LC8/h$a;->ON_DOWNLOAD_AUDIO_ANALYSIS:LC8/h$a;

    .line 146
    .line 147
    new-instance v14, LC8/h$a;

    .line 148
    .line 149
    const-string v15, "ON_DOWNLOAD_LYRICS"

    .line 150
    .line 151
    move-object/from16 v16, v0

    .line 152
    .line 153
    const/16 v0, 0xe

    .line 154
    .line 155
    invoke-direct {v14, v15, v0}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 156
    .line 157
    .line 158
    sput-object v14, LC8/h$a;->ON_DOWNLOAD_LYRICS:LC8/h$a;

    .line 159
    .line 160
    move-object/from16 v0, v16

    .line 161
    .line 162
    filled-new-array/range {v0 .. v14}, [LC8/h$a;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    sput-object v0, LC8/h$a;->$VALUES:[LC8/h$a;

    .line 167
    .line 168
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    sput-object v0, LC8/h$a;->$ENTRIES:Lhi/a;

    .line 173
    .line 174
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LC8/h$a;
    .locals 1

    .line 1
    const-class v0, LC8/h$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LC8/h$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LC8/h$a;
    .locals 1

    .line 1
    sget-object v0, LC8/h$a;->$VALUES:[LC8/h$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LC8/h$a;

    .line 8
    .line 9
    return-object v0
.end method
