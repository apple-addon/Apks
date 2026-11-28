.class public final enum LB3/e;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LB3/e;",
        ">;",
        "Lcom/fasterxml/jackson/core/c;"
    }
.end annotation


# static fields
.field public static final enum d:LB3/e;

.field public static final enum e:LB3/e;

.field public static final enum f:LB3/e;

.field public static final enum g:LB3/e;

.field public static final enum h:LB3/e;

.field public static final enum i:LB3/e;

.field public static final enum j:LB3/e;

.field public static final enum k:LB3/e;

.field public static final enum l:LB3/e;

.field public static final enum m:LB3/e;

.field public static final synthetic n:[LB3/e;


# instance fields
.field public final a:Z

.field public final b:I

.field public final c:Lcom/fasterxml/jackson/core/l$a;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .line 1
    new-instance v0, LB3/e;

    .line 2
    .line 3
    sget-object v1, Lcom/fasterxml/jackson/core/l$a;->d:Lcom/fasterxml/jackson/core/l$a;

    .line 4
    .line 5
    const-string v2, "ALLOW_JAVA_COMMENTS"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v3, v3, v1}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, LB3/e;->d:LB3/e;

    .line 12
    .line 13
    new-instance v1, LB3/e;

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    sget-object v4, Lcom/fasterxml/jackson/core/l$a;->e:Lcom/fasterxml/jackson/core/l$a;

    .line 17
    .line 18
    const-string v5, "ALLOW_YAML_COMMENTS"

    .line 19
    .line 20
    invoke-direct {v1, v5, v2, v3, v4}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 21
    .line 22
    .line 23
    sput-object v1, LB3/e;->e:LB3/e;

    .line 24
    .line 25
    new-instance v4, LB3/e;

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    sget-object v6, Lcom/fasterxml/jackson/core/l$a;->g:Lcom/fasterxml/jackson/core/l$a;

    .line 29
    .line 30
    const-string v7, "ALLOW_SINGLE_QUOTES"

    .line 31
    .line 32
    invoke-direct {v4, v7, v5, v3, v6}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 33
    .line 34
    .line 35
    sput-object v4, LB3/e;->f:LB3/e;

    .line 36
    .line 37
    new-instance v6, LB3/e;

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    sget-object v8, Lcom/fasterxml/jackson/core/l$a;->f:Lcom/fasterxml/jackson/core/l$a;

    .line 41
    .line 42
    const-string v9, "ALLOW_UNQUOTED_FIELD_NAMES"

    .line 43
    .line 44
    invoke-direct {v6, v9, v7, v3, v8}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 45
    .line 46
    .line 47
    sput-object v6, LB3/e;->g:LB3/e;

    .line 48
    .line 49
    new-instance v8, LB3/e;

    .line 50
    .line 51
    const/4 v9, 0x4

    .line 52
    sget-object v10, Lcom/fasterxml/jackson/core/l$a;->h:Lcom/fasterxml/jackson/core/l$a;

    .line 53
    .line 54
    const-string v11, "ALLOW_UNESCAPED_CONTROL_CHARS"

    .line 55
    .line 56
    invoke-direct {v8, v11, v9, v3, v10}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 57
    .line 58
    .line 59
    sput-object v8, LB3/e;->h:LB3/e;

    .line 60
    .line 61
    new-instance v10, LB3/e;

    .line 62
    .line 63
    const/4 v11, 0x5

    .line 64
    sget-object v12, Lcom/fasterxml/jackson/core/l$a;->i:Lcom/fasterxml/jackson/core/l$a;

    .line 65
    .line 66
    const-string v13, "ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER"

    .line 67
    .line 68
    invoke-direct {v10, v13, v11, v3, v12}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 69
    .line 70
    .line 71
    sput-object v10, LB3/e;->i:LB3/e;

    .line 72
    .line 73
    new-instance v12, LB3/e;

    .line 74
    .line 75
    const/4 v13, 0x6

    .line 76
    sget-object v14, Lcom/fasterxml/jackson/core/l$a;->j:Lcom/fasterxml/jackson/core/l$a;

    .line 77
    .line 78
    const-string v15, "ALLOW_LEADING_ZEROS_FOR_NUMBERS"

    .line 79
    .line 80
    invoke-direct {v12, v15, v13, v3, v14}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 81
    .line 82
    .line 83
    sput-object v12, LB3/e;->j:LB3/e;

    .line 84
    .line 85
    new-instance v14, LB3/e;

    .line 86
    .line 87
    const/4 v15, 0x7

    .line 88
    sget-object v13, Lcom/fasterxml/jackson/core/l$a;->k:Lcom/fasterxml/jackson/core/l$a;

    .line 89
    .line 90
    const-string v11, "ALLOW_NON_NUMERIC_NUMBERS"

    .line 91
    .line 92
    invoke-direct {v14, v11, v15, v3, v13}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 93
    .line 94
    .line 95
    sput-object v14, LB3/e;->k:LB3/e;

    .line 96
    .line 97
    new-instance v11, LB3/e;

    .line 98
    .line 99
    const/16 v13, 0x8

    .line 100
    .line 101
    sget-object v15, Lcom/fasterxml/jackson/core/l$a;->l:Lcom/fasterxml/jackson/core/l$a;

    .line 102
    .line 103
    const-string v9, "ALLOW_MISSING_VALUES"

    .line 104
    .line 105
    invoke-direct {v11, v9, v13, v3, v15}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 106
    .line 107
    .line 108
    sput-object v11, LB3/e;->l:LB3/e;

    .line 109
    .line 110
    new-instance v9, LB3/e;

    .line 111
    .line 112
    const/16 v15, 0x9

    .line 113
    .line 114
    sget-object v13, Lcom/fasterxml/jackson/core/l$a;->m:Lcom/fasterxml/jackson/core/l$a;

    .line 115
    .line 116
    const-string v7, "ALLOW_TRAILING_COMMA"

    .line 117
    .line 118
    invoke-direct {v9, v7, v15, v3, v13}, LB3/e;-><init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V

    .line 119
    .line 120
    .line 121
    sput-object v9, LB3/e;->m:LB3/e;

    .line 122
    .line 123
    const/16 v7, 0xa

    .line 124
    .line 125
    new-array v7, v7, [LB3/e;

    .line 126
    .line 127
    aput-object v0, v7, v3

    .line 128
    .line 129
    aput-object v1, v7, v2

    .line 130
    .line 131
    aput-object v4, v7, v5

    .line 132
    .line 133
    const/4 v0, 0x3

    .line 134
    aput-object v6, v7, v0

    .line 135
    .line 136
    const/4 v0, 0x4

    .line 137
    aput-object v8, v7, v0

    .line 138
    .line 139
    const/4 v0, 0x5

    .line 140
    aput-object v10, v7, v0

    .line 141
    .line 142
    const/4 v0, 0x6

    .line 143
    aput-object v12, v7, v0

    .line 144
    .line 145
    const/4 v0, 0x7

    .line 146
    aput-object v14, v7, v0

    .line 147
    .line 148
    const/16 v0, 0x8

    .line 149
    .line 150
    aput-object v11, v7, v0

    .line 151
    .line 152
    aput-object v9, v7, v15

    .line 153
    .line 154
    sput-object v7, LB3/e;->n:[LB3/e;

    .line 155
    .line 156
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZLcom/fasterxml/jackson/core/l$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/fasterxml/jackson/core/l$a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, LB3/e;->a:Z

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    shl-int/2addr p1, p2

    .line 12
    iput p1, p0, LB3/e;->b:I

    .line 13
    .line 14
    iput-object p4, p0, LB3/e;->c:Lcom/fasterxml/jackson/core/l$a;

    .line 15
    .line 16
    return-void
.end method

.method public static d()I
    .locals 6

    .line 1
    invoke-static {}, LB3/e;->values()[LB3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 9
    .line 10
    aget-object v4, v0, v2

    .line 11
    .line 12
    invoke-virtual {v4}, LB3/e;->b()Z

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    invoke-virtual {v4}, LB3/e;->a()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    or-int/2addr v3, v4

    .line 23
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    return v3
.end method

.method public static valueOf(Ljava/lang/String;)LB3/e;
    .locals 1

    .line 1
    const-class v0, LB3/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LB3/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LB3/e;
    .locals 1

    .line 1
    sget-object v0, LB3/e;->n:[LB3/e;

    .line 2
    .line 3
    invoke-virtual {v0}, [LB3/e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LB3/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LB3/e;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LB3/e;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public c(I)Z
    .locals 1

    .line 1
    iget v0, p0, LB3/e;->b:I

    .line 2
    .line 3
    and-int/2addr p1, v0

    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    return p1
.end method

.method public e()Lcom/fasterxml/jackson/core/l$a;
    .locals 1

    .line 1
    iget-object v0, p0, LB3/e;->c:Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    return-object v0
.end method
