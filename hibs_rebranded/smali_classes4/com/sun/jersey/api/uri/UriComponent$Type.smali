.class public final enum Lcom/sun/jersey/api/uri/UriComponent$Type;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/uri/UriComponent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "Type"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/sun/jersey/api/uri/UriComponent$Type;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum AUTHORITY:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum FRAGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum HOST:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum PATH_SEGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum PORT:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum QUERY:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum SCHEME:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum UNRESERVED:Lcom/sun/jersey/api/uri/UriComponent$Type;

.field public static final enum USER_INFO:Lcom/sun/jersey/api/uri/UriComponent$Type;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 2
    .line 3
    const-string v1, "UNRESERVED"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->UNRESERVED:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 10
    .line 11
    new-instance v1, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 12
    .line 13
    const-string v3, "SCHEME"

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    invoke-direct {v1, v3, v4}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lcom/sun/jersey/api/uri/UriComponent$Type;->SCHEME:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 20
    .line 21
    new-instance v3, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 22
    .line 23
    const-string v5, "AUTHORITY"

    .line 24
    .line 25
    const/4 v6, 0x2

    .line 26
    invoke-direct {v3, v5, v6}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v3, Lcom/sun/jersey/api/uri/UriComponent$Type;->AUTHORITY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 30
    .line 31
    new-instance v5, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 32
    .line 33
    const-string v7, "USER_INFO"

    .line 34
    .line 35
    const/4 v8, 0x3

    .line 36
    invoke-direct {v5, v7, v8}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v5, Lcom/sun/jersey/api/uri/UriComponent$Type;->USER_INFO:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 40
    .line 41
    new-instance v7, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 42
    .line 43
    const-string v9, "HOST"

    .line 44
    .line 45
    const/4 v10, 0x4

    .line 46
    invoke-direct {v7, v9, v10}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sput-object v7, Lcom/sun/jersey/api/uri/UriComponent$Type;->HOST:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 50
    .line 51
    new-instance v9, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 52
    .line 53
    const-string v11, "PORT"

    .line 54
    .line 55
    const/4 v12, 0x5

    .line 56
    invoke-direct {v9, v11, v12}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    sput-object v9, Lcom/sun/jersey/api/uri/UriComponent$Type;->PORT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 60
    .line 61
    new-instance v11, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 62
    .line 63
    const-string v13, "PATH"

    .line 64
    .line 65
    const/4 v14, 0x6

    .line 66
    invoke-direct {v11, v13, v14}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    sput-object v11, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 70
    .line 71
    new-instance v13, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 72
    .line 73
    const-string v15, "PATH_SEGMENT"

    .line 74
    .line 75
    const/4 v14, 0x7

    .line 76
    invoke-direct {v13, v15, v14}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 77
    .line 78
    .line 79
    sput-object v13, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH_SEGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 80
    .line 81
    new-instance v15, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 82
    .line 83
    const-string v14, "MATRIX_PARAM"

    .line 84
    .line 85
    const/16 v12, 0x8

    .line 86
    .line 87
    invoke-direct {v15, v14, v12}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 88
    .line 89
    .line 90
    sput-object v15, Lcom/sun/jersey/api/uri/UriComponent$Type;->MATRIX_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 91
    .line 92
    new-instance v14, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 93
    .line 94
    const-string v12, "QUERY"

    .line 95
    .line 96
    const/16 v10, 0x9

    .line 97
    .line 98
    invoke-direct {v14, v12, v10}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    sput-object v14, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 102
    .line 103
    new-instance v12, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 104
    .line 105
    const-string v10, "QUERY_PARAM"

    .line 106
    .line 107
    const/16 v8, 0xa

    .line 108
    .line 109
    invoke-direct {v12, v10, v8}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 110
    .line 111
    .line 112
    sput-object v12, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY_PARAM:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 113
    .line 114
    new-instance v10, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 115
    .line 116
    const-string v8, "FRAGMENT"

    .line 117
    .line 118
    const/16 v6, 0xb

    .line 119
    .line 120
    invoke-direct {v10, v8, v6}, Lcom/sun/jersey/api/uri/UriComponent$Type;-><init>(Ljava/lang/String;I)V

    .line 121
    .line 122
    .line 123
    sput-object v10, Lcom/sun/jersey/api/uri/UriComponent$Type;->FRAGMENT:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 124
    .line 125
    const/16 v8, 0xc

    .line 126
    .line 127
    new-array v8, v8, [Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 128
    .line 129
    aput-object v0, v8, v2

    .line 130
    .line 131
    aput-object v1, v8, v4

    .line 132
    .line 133
    const/4 v0, 0x2

    .line 134
    aput-object v3, v8, v0

    .line 135
    .line 136
    const/4 v0, 0x3

    .line 137
    aput-object v5, v8, v0

    .line 138
    .line 139
    const/4 v0, 0x4

    .line 140
    aput-object v7, v8, v0

    .line 141
    .line 142
    const/4 v0, 0x5

    .line 143
    aput-object v9, v8, v0

    .line 144
    .line 145
    const/4 v0, 0x6

    .line 146
    aput-object v11, v8, v0

    .line 147
    .line 148
    const/4 v0, 0x7

    .line 149
    aput-object v13, v8, v0

    .line 150
    .line 151
    const/16 v0, 0x8

    .line 152
    .line 153
    aput-object v15, v8, v0

    .line 154
    .line 155
    const/16 v0, 0x9

    .line 156
    .line 157
    aput-object v14, v8, v0

    .line 158
    .line 159
    const/16 v0, 0xa

    .line 160
    .line 161
    aput-object v12, v8, v0

    .line 162
    .line 163
    aput-object v10, v8, v6

    .line 164
    .line 165
    sput-object v8, Lcom/sun/jersey/api/uri/UriComponent$Type;->$VALUES:[Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 166
    .line 167
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/sun/jersey/api/uri/UriComponent$Type;
    .locals 1

    .line 1
    const-class v0, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/sun/jersey/api/uri/UriComponent$Type;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/api/uri/UriComponent$Type;->$VALUES:[Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/sun/jersey/api/uri/UriComponent$Type;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 8
    .line 9
    return-object v0
.end method
