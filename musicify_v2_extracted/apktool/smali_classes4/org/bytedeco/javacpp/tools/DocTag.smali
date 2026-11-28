.class Lorg/bytedeco/javacpp/tools/DocTag;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field static docTags:[Lorg/bytedeco/javacpp/tools/DocTag;

.field static docTagsStr:[[Ljava/lang/String;


# instance fields
.field pattern:Ljava/util/regex/Pattern;

.field replacement:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    const-string v0, "\\\\"

    .line 2
    .line 3
    filled-new-array {v0, v0}, [Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v0, "@"

    .line 8
    .line 9
    const-string v2, "{@literal @}"

    .line 10
    .line 11
    filled-new-array {v0, v2}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const-string v0, "(?s)f\\[(.*?)[@\\\\]f\\]"

    .line 16
    .line 17
    const-string v3, "<pre>{@code \\\\[$1\\\\]}</pre>"

    .line 18
    .line 19
    filled-new-array {v0, v3}, [Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const-string v0, "(?s)f\\{([^\\}]*)\\}\\s*\\{(.*?)[@\\\\]f\\}"

    .line 24
    .line 25
    const-string v4, "<pre>{@code \\\\begin{$1}$2\\\\end{$1}}</pre>"

    .line 26
    .line 27
    filled-new-array {v0, v4}, [Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    const-string v0, "(?s)f\\$(.*?)[@\\\\]f\\$"

    .line 32
    .line 33
    const-string v5, "{@code $1}"

    .line 34
    .line 35
    filled-new-array {v0, v5}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    const-string v0, "authors?\\b"

    .line 40
    .line 41
    const-string v6, "@author"

    .line 42
    .line 43
    filled-new-array {v0, v6}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const-string v0, "deprecated\\b"

    .line 48
    .line 49
    const-string v7, "@deprecated"

    .line 50
    .line 51
    filled-new-array {v0, v7}, [Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    const-string v0, "(?:exception|throws?)\\b"

    .line 56
    .line 57
    const-string v8, "@throws"

    .line 58
    .line 59
    filled-new-array {v0, v8}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    const-string v0, "param\\s*(\\[[a-z,\\s]+\\])\\s+([a-zA-Z\\$_]+)"

    .line 64
    .line 65
    const-string v9, "@param $2 $1"

    .line 66
    .line 67
    filled-new-array {v0, v9}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v9

    .line 71
    const-string v0, "param\\b"

    .line 72
    .line 73
    const-string v10, "@param"

    .line 74
    .line 75
    filled-new-array {v0, v10}, [Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v10

    .line 79
    const-string v0, "(?:returns?|result)\\b"

    .line 80
    .line 81
    const-string v11, "@return"

    .line 82
    .line 83
    filled-new-array {v0, v11}, [Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v11

    .line 87
    const-string v0, "(?:see|sa)\\b"

    .line 88
    .line 89
    const-string v12, "@see"

    .line 90
    .line 91
    filled-new-array {v0, v12}, [Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v12

    .line 95
    const-string v0, "since\\b"

    .line 96
    .line 97
    const-string v13, "@since"

    .line 98
    .line 99
    filled-new-array {v0, v13}, [Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v13

    .line 103
    const-string v0, "version\\b"

    .line 104
    .line 105
    const-string v14, "@version"

    .line 106
    .line 107
    filled-new-array {v0, v14}, [Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v14

    .line 111
    filled-new-array/range {v1 .. v14}, [[Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    sput-object v0, Lorg/bytedeco/javacpp/tools/DocTag;->docTagsStr:[[Ljava/lang/String;

    .line 116
    .line 117
    const/16 v0, 0xe

    .line 118
    .line 119
    new-array v0, v0, [Lorg/bytedeco/javacpp/tools/DocTag;

    .line 120
    .line 121
    sput-object v0, Lorg/bytedeco/javacpp/tools/DocTag;->docTags:[Lorg/bytedeco/javacpp/tools/DocTag;

    .line 122
    .line 123
    const/4 v0, 0x0

    .line 124
    move v1, v0

    .line 125
    :goto_0
    sget-object v2, Lorg/bytedeco/javacpp/tools/DocTag;->docTagsStr:[[Ljava/lang/String;

    .line 126
    .line 127
    array-length v3, v2

    .line 128
    if-ge v1, v3, :cond_0

    .line 129
    .line 130
    sget-object v3, Lorg/bytedeco/javacpp/tools/DocTag;->docTags:[Lorg/bytedeco/javacpp/tools/DocTag;

    .line 131
    .line 132
    new-instance v4, Lorg/bytedeco/javacpp/tools/DocTag;

    .line 133
    .line 134
    aget-object v2, v2, v1

    .line 135
    .line 136
    aget-object v5, v2, v0

    .line 137
    .line 138
    const/4 v6, 0x1

    .line 139
    aget-object v2, v2, v6

    .line 140
    .line 141
    invoke-direct {v4, v5, v2}, Lorg/bytedeco/javacpp/tools/DocTag;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    aput-object v4, v3, v1

    .line 145
    .line 146
    add-int/lit8 v1, v1, 0x1

    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/DocTag;->pattern:Ljava/util/regex/Pattern;

    .line 9
    .line 10
    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/DocTag;->replacement:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method
