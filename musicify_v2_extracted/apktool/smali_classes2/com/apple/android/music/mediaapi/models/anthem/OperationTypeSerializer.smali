.class public final Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;
.super Lgk/j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgk/j<",
        "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;",
        "Lgk/j;",
        "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
        "<init>",
        "()V",
        "Lgk/l;",
        "element",
        "Lbk/b;",
        "selectDeserializer",
        "(Lgk/l;)Lbk/b;",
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/mediaapi/models/anthem/Operation;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lgk/j;-><init>(Lvi/d;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public selectDeserializer(Lgk/l;)Lbk/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lgk/l;",
            ")",
            "Lbk/b<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Operation;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "element"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lgk/m;->k(Lgk/l;)Lgk/y;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "action"

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    check-cast p0, Lgk/l;

    .line 17
    .line 18
    if-eqz p0, :cond_0

    .line 19
    .line 20
    invoke-static {p0}, Lgk/m;->l(Lgk/l;)Lgk/B;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lgk/m;->i(Lgk/B;)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    :goto_0
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->ADD:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-ne v0, p1, :cond_2

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;

    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;->serializer()Lbk/c;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :cond_2
    :goto_1
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->MOVE:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    if-nez p0, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-ne v0, p1, :cond_4

    .line 66
    .line 67
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation$Companion;

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation$Companion;->serializer()Lbk/c;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :cond_4
    :goto_2
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->REMOVE:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p0, :cond_5

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-ne v0, p1, :cond_6

    .line 88
    .line 89
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation$Companion;

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveOperation$Companion;->serializer()Lbk/c;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_6
    :goto_3
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->REMOVE_ALL:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-nez p0, :cond_7

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_7
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-ne v0, p1, :cond_8

    .line 110
    .line 111
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;->serializer()Lbk/c;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0

    .line 118
    :cond_8
    :goto_4
    sget-object p1, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->RENAME_UPDATE:Lcom/apple/android/music/mediaapi/models/anthem/OperationType;

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/anthem/OperationType;->getActionType()I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eqz p0, :cond_9

    .line 125
    .line 126
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-ne v0, p1, :cond_9

    .line 131
    .line 132
    sget-object p0, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation;->Companion:Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation$Companion;

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/anthem/UpdateOperation$Companion;->serializer()Lbk/c;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0

    .line 139
    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 140
    .line 141
    new-instance v0, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    const-string v1, "unknown action type "

    .line 144
    .line 145
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p1
.end method
