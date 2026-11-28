.class public final Lvd/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:Ljava/util/regex/Pattern;

.field public static final B:Ljava/util/regex/Pattern;

.field public static final C:Ljava/util/regex/Pattern;

.field public static final D:Ljava/util/regex/Pattern;

.field public static final E:Ljava/util/regex/Pattern;

.field public static final F:Ljava/util/regex/Pattern;

.field public static final G:Ljava/util/regex/Pattern;

.field public static final H:Ljava/util/regex/Pattern;

.field public static final I:Ljava/util/regex/Pattern;

.field public static final J:Ljava/util/regex/Pattern;

.field public static final K:Ljava/util/regex/Pattern;

.field public static final L:Ljava/util/regex/Pattern;

.field public static final M:Ljava/util/regex/Pattern;

.field public static final N:Ljava/util/regex/Pattern;

.field public static final O:Ljava/util/regex/Pattern;

.field public static final P:Ljava/util/regex/Pattern;

.field public static final Q:Ljava/util/regex/Pattern;

.field public static final R:Ljava/util/regex/Pattern;

.field public static final S:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final T:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final U:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static V:LA9/g; = null

.field public static final a:Ljava/util/logging/Logger;

.field public static final b:Ljava/lang/String; = "Empty lines not allowed. Will ignore."

.field public static final c:Ljava/lang/String; = "Unparseable line. Will ignore."

.field public static final d:Ljava/lang/String; = "Invalid catalog number."

.field public static final e:Ljava/lang/String; = "Noncompliant file type."

.field public static final f:Ljava/lang/String; = "No flags specified."

.field public static final g:Ljava/lang/String; = "Noncompliant flag(s) specified."

.field public static final h:Ljava/lang/String; = "Wrong number of digits in number."

.field public static final i:Ljava/lang/String; = "ISRC code has noncompliant format."

.field public static final j:Ljava/lang/String; = "The field is too long to burn as CD-TEXT. The maximum length is 80."

.field public static final k:Ljava/lang/String; = "Noncompliant data type specified."

.field public static final l:Ljava/lang/String; = "Token has wrong case. Uppercase was expected."

.field public static final m:Ljava/lang/String; = "Position has invalid frame value. Should be 00-74."

.field public static final n:Ljava/lang/String; = "Position has invalid seconds value. Should be 00-59."

.field public static final o:Ljava/lang/String; = "Datum appears too often."

.field public static final p:Ljava/lang/String; = "A FILE datum must come before everything else except REM and CATALOG."

.field public static final q:Ljava/lang/String; = "A FLAGS datum must come after a TRACK, but before any INDEX of that TRACK."

.field public static final r:Ljava/lang/String; = "Datum must appear in FILE, but no FILE specified."

.field public static final s:Ljava/lang/String; = "Datum must appear in TRACK, but no TRACK specified."

.field public static final t:Ljava/lang/String; = "Invalid index number. First number must be 0 or 1; all next ones sequential."

.field public static final u:Ljava/lang/String; = "Invalid position. First index must have position 00:00:00"

.field public static final v:Ljava/lang/String; = "An ISRC datum must come after TRACK, but before any INDEX of TRACK."

.field public static final w:Ljava/lang/String; = "A PREGAP datum must come after TRACK, but before any INDEX of that TRACK."

.field public static final x:Ljava/lang/String; = "A POSTGAP datum must come after all INDEX data of a TRACK."

.field public static final y:Ljava/lang/String; = "Invalid track number. First number must be 1; all next ones sequential."

.field public static final z:Ljava/lang/String; = "Invalid year. Should be a number from 1 to 9999 (inclusive)."


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    const-class v0, Lvd/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    const-string v0, "^(\\d*):(\\d*):(\\d*)$"

    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lvd/b;->A:Ljava/util/regex/Pattern;

    .line 20
    .line 21
    const-string v0, "^\\d{13}$"

    .line 22
    .line 23
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lvd/b;->B:Ljava/util/regex/Pattern;

    .line 28
    .line 29
    const-string v0, "^FILE\\s+((?:\"[^\"]*\")|\\S+)\\s+(\\S+)\\s*$"

    .line 30
    .line 31
    const/4 v1, 0x2

    .line 32
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sput-object v0, Lvd/b;->C:Ljava/util/regex/Pattern;

    .line 37
    .line 38
    const-string v0, "^FILE\\s+((?:\"[^\"]*\")|\\S+)$"

    .line 39
    .line 40
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lvd/b;->D:Ljava/util/regex/Pattern;

    .line 45
    .line 46
    const-string v0, "^CDTEXTFILE\\s+((?:\"[^\"]*\")|\\S+)\\s*$"

    .line 47
    .line 48
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sput-object v0, Lvd/b;->E:Ljava/util/regex/Pattern;

    .line 53
    .line 54
    const-string v0, "^FLAGS(\\s+\\w+)*\\s*$"

    .line 55
    .line 56
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    sput-object v0, Lvd/b;->F:Ljava/util/regex/Pattern;

    .line 61
    .line 62
    const-string v0, "^INDEX\\s+(\\d+)\\s+(\\d*:\\d*:\\d*)\\s*$"

    .line 63
    .line 64
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lvd/b;->G:Ljava/util/regex/Pattern;

    .line 69
    .line 70
    const-string v0, "^\\w{5}\\d{7}$"

    .line 71
    .line 72
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    sput-object v0, Lvd/b;->H:Ljava/util/regex/Pattern;

    .line 77
    .line 78
    const-string v0, "^PERFORMER\\s+((?:\"[^\"]*\")|\\S+)\\s*$"

    .line 79
    .line 80
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    sput-object v0, Lvd/b;->I:Ljava/util/regex/Pattern;

    .line 85
    .line 86
    const-string v0, "^POSTGAP\\s+(\\d*:\\d*:\\d*)\\s*$"

    .line 87
    .line 88
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    sput-object v0, Lvd/b;->J:Ljava/util/regex/Pattern;

    .line 93
    .line 94
    const-string v0, "^PREGAP\\s+(\\d*:\\d*:\\d*)\\s*$"

    .line 95
    .line 96
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    sput-object v0, Lvd/b;->K:Ljava/util/regex/Pattern;

    .line 101
    .line 102
    const-string v0, "^(REM\\s+COMMENT)\\s+((?:\"[^\"]*\")|\\S+)\\s*$"

    .line 103
    .line 104
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sput-object v0, Lvd/b;->L:Ljava/util/regex/Pattern;

    .line 109
    .line 110
    const-string v0, "^(REM\\s+DATE)\\s+(\\d+)\\s*$"

    .line 111
    .line 112
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    sput-object v0, Lvd/b;->M:Ljava/util/regex/Pattern;

    .line 117
    .line 118
    const-string v0, "^(REM\\s+DISCID)\\s+((?:\"[^\"]*\")|\\S+)\\s*$"

    .line 119
    .line 120
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    sput-object v0, Lvd/b;->N:Ljava/util/regex/Pattern;

    .line 125
    .line 126
    const-string v0, "^(REM\\s+GENRE)\\s+((?:\"[^\"]*\")|\\S+)\\s*$"

    .line 127
    .line 128
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    sput-object v0, Lvd/b;->O:Ljava/util/regex/Pattern;

    .line 133
    .line 134
    const-string v0, "^SONGWRITER\\s+((?:\"[^\"]*\")|\\S+)\\s*$"

    .line 135
    .line 136
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    sput-object v0, Lvd/b;->P:Ljava/util/regex/Pattern;

    .line 141
    .line 142
    const-string v0, "^TITLE\\s+((?:\"[^\"]*\")|\\S+)\\s*$"

    .line 143
    .line 144
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    sput-object v0, Lvd/b;->Q:Ljava/util/regex/Pattern;

    .line 149
    .line 150
    const-string v0, "TRACK\\s+(\\d+)\\s+(\\S+)\\s*$"

    .line 151
    .line 152
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    sput-object v0, Lvd/b;->R:Ljava/util/regex/Pattern;

    .line 157
    .line 158
    new-instance v0, Ljava/util/TreeSet;

    .line 159
    .line 160
    const-string v6, "APE"

    .line 161
    .line 162
    const-string v7, "FLAC"

    .line 163
    .line 164
    const-string v1, "BINARY"

    .line 165
    .line 166
    const-string v2, "MOTOROLA"

    .line 167
    .line 168
    const-string v3, "AIFF"

    .line 169
    .line 170
    const-string v4, "WAVE"

    .line 171
    .line 172
    const-string v5, "MP3"

    .line 173
    .line 174
    filled-new-array/range {v1 .. v7}, [Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-direct {v0, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 183
    .line 184
    .line 185
    sput-object v0, Lvd/b;->S:Ljava/util/Set;

    .line 186
    .line 187
    new-instance v0, Ljava/util/TreeSet;

    .line 188
    .line 189
    const-string v1, "SCMS"

    .line 190
    .line 191
    const-string v2, "DATA"

    .line 192
    .line 193
    const-string v3, "DCP"

    .line 194
    .line 195
    const-string v4, "4CH"

    .line 196
    .line 197
    const-string v5, "PRE"

    .line 198
    .line 199
    filled-new-array {v3, v4, v5, v1, v2}, [Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-direct {v0, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 208
    .line 209
    .line 210
    sput-object v0, Lvd/b;->T:Ljava/util/Set;

    .line 211
    .line 212
    new-instance v0, Ljava/util/TreeSet;

    .line 213
    .line 214
    const-string v7, "CDI/2336"

    .line 215
    .line 216
    const-string v8, "CDI/2352"

    .line 217
    .line 218
    const-string v1, "AUDIO"

    .line 219
    .line 220
    const-string v2, "CDG"

    .line 221
    .line 222
    const-string v3, "MODE1/2048"

    .line 223
    .line 224
    const-string v4, "MODE1/2352"

    .line 225
    .line 226
    const-string v5, "MODE2/2336"

    .line 227
    .line 228
    const-string v6, "MODE2/2352"

    .line 229
    .line 230
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-direct {v0, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Collection;)V

    .line 239
    .line 240
    .line 241
    sput-object v0, Lvd/b;->U:Ljava/util/Set;

    .line 242
    .line 243
    const/4 v0, 0x0

    .line 244
    sput-object v0, Lvd/b;->V:LA9/g;

    .line 245
    .line 246
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 5
    .line 6
    const-class v1, Lwd/a;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const-string v3, "FileSelector(File)"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v3}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v2, "jwbroek.cuelib.CueParser should not be initialized"

    .line 18
    .line 19
    invoke-virtual {v0, v2}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static A(Lvd/l;)V
    .locals 6

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parsePregap(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->K:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "PREGAP"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_2

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Lvd/p;->k()Lvd/o;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-eqz v5, :cond_0

    .line 47
    .line 48
    const-string v5, "Datum appears too often."

    .line 49
    .line 50
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-virtual {v4}, Lvd/p;->d()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    if-lez v5, :cond_1

    .line 62
    .line 63
    const-string v5, "A PREGAP datum must come after TRACK, but before any INDEX of that TRACK."

    .line 64
    .line 65
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    const/4 v5, 0x1

    .line 69
    invoke-virtual {v2, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {p0, v2}, Lvd/b;->y(Lvd/l;Ljava/lang/String;)Lvd/o;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {v4, p0}, Lvd/p;->t(Lvd/o;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    const-string v2, "Unparseable line. Will ignore."

    .line 82
    .line 83
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method

.method public static B(Lvd/l;)V
    .locals 5

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseRem(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "REM"

    .line 15
    .line 16
    invoke-static {p0, v2}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_4

    .line 21
    .line 22
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v4, 0x3

    .line 27
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    const/16 v4, 0x43

    .line 41
    .line 42
    if-eq v2, v4, :cond_3

    .line 43
    .line 44
    const/16 v4, 0x44

    .line 45
    .line 46
    if-eq v2, v4, :cond_1

    .line 47
    .line 48
    const/16 v4, 0x47

    .line 49
    .line 50
    if-eq v2, v4, :cond_0

    .line 51
    .line 52
    const/16 v4, 0x67

    .line 53
    .line 54
    if-eq v2, v4, :cond_0

    .line 55
    .line 56
    const/16 v4, 0x63

    .line 57
    .line 58
    if-eq v2, v4, :cond_3

    .line 59
    .line 60
    const/16 v4, 0x64

    .line 61
    .line 62
    if-eq v2, v4, :cond_1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    sget-object v2, Lvd/b;->O:Ljava/util/regex/Pattern;

    .line 66
    .line 67
    invoke-static {p0, v2}, Lvd/b;->b(Lvd/l;Ljava/util/regex/Pattern;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_5

    .line 72
    .line 73
    invoke-static {p0}, Lvd/b;->F(Lvd/l;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    sget-object v2, Lvd/b;->M:Ljava/util/regex/Pattern;

    .line 78
    .line 79
    invoke-static {p0, v2}, Lvd/b;->b(Lvd/l;Ljava/util/regex/Pattern;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-eqz v2, :cond_2

    .line 84
    .line 85
    invoke-static {p0}, Lvd/b;->D(Lvd/l;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    sget-object v2, Lvd/b;->N:Ljava/util/regex/Pattern;

    .line 90
    .line 91
    invoke-static {p0, v2}, Lvd/b;->b(Lvd/l;Ljava/util/regex/Pattern;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_5

    .line 96
    .line 97
    invoke-static {p0}, Lvd/b;->E(Lvd/l;)V

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_3
    sget-object v2, Lvd/b;->L:Ljava/util/regex/Pattern;

    .line 102
    .line 103
    invoke-static {p0, v2}, Lvd/b;->b(Lvd/l;Ljava/util/regex/Pattern;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_5

    .line 108
    .line 109
    invoke-static {p0}, Lvd/b;->C(Lvd/l;)V

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_4
    const-string v2, "Unparseable line. Will ignore."

    .line 114
    .line 115
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_5
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    return-void
.end method

.method public static C(Lvd/l;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseRemComment(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->L:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    const/16 v5, 0x22

    .line 41
    .line 42
    if-ne v4, v5, :cond_0

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v6, 0x1

    .line 49
    sub-int/2addr v4, v6

    .line 50
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-ne v4, v5, :cond_0

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    sub-int/2addr v4, v6

    .line 61
    invoke-virtual {v2, v6, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    :cond_0
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0, v2}, Lvd/c;->r(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const-string v2, "Unparseable line. Will ignore."

    .line 74
    .line 75
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static D(Lvd/l;)V
    .locals 5

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseRemDate(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->M:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_2

    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v4, 0x1

    .line 40
    if-lt v2, v4, :cond_0

    .line 41
    .line 42
    const/16 v4, 0x270f

    .line 43
    .line 44
    if-le v2, v4, :cond_1

    .line 45
    .line 46
    :cond_0
    const-string v4, "Invalid year. Should be a number from 1 to 9999 (inclusive)."

    .line 47
    .line 48
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0, v2}, Lvd/c;->x(I)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    const-string v2, "Unparseable line. Will ignore."

    .line 60
    .line 61
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method

.method public static E(Lvd/l;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseRemDiscid(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->N:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    const/16 v5, 0x22

    .line 41
    .line 42
    if-ne v4, v5, :cond_0

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v6, 0x1

    .line 49
    sub-int/2addr v4, v6

    .line 50
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-ne v4, v5, :cond_0

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    sub-int/2addr v4, v6

    .line 61
    invoke-virtual {v2, v6, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    :cond_0
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0, v2}, Lvd/c;->s(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const-string v2, "Unparseable line. Will ignore."

    .line 74
    .line 75
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static F(Lvd/l;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseRemGenre(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->O:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    const/4 v4, 0x2

    .line 31
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    const/16 v5, 0x22

    .line 41
    .line 42
    if-ne v4, v5, :cond_0

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v6, 0x1

    .line 49
    sub-int/2addr v4, v6

    .line 50
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    if-ne v4, v5, :cond_0

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    sub-int/2addr v4, v6

    .line 61
    invoke-virtual {v2, v6, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    :cond_0
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0, v2}, Lvd/c;->t(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    const-string v2, "Unparseable line. Will ignore."

    .line 74
    .line 75
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public static G(Lvd/l;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseSongwriter(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->P:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "SONGWRITER"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_6

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_6

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const/16 v6, 0x22

    .line 49
    .line 50
    if-ne v5, v6, :cond_0

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    sub-int/2addr v5, v4

    .line 57
    invoke-virtual {v2, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    const/16 v5, 0x50

    .line 66
    .line 67
    if-le v4, v5, :cond_1

    .line 68
    .line 69
    const-string v4, "The field is too long to burn as CD-TEXT. The maximum length is 80."

    .line 70
    .line 71
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Lvd/c;->h()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    const-string v5, "Datum appears too often."

    .line 87
    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    invoke-static {p0}, Lvd/b;->h(Lvd/l;)Lvd/j;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v4}, Lvd/j;->e()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_2

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_2
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v4}, Lvd/p;->l()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    if-eqz v6, :cond_3

    .line 114
    .line 115
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {v4, v2}, Lvd/p;->u(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v4}, Lvd/c;->m()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    if-eqz v4, :cond_5

    .line 131
    .line 132
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0, v2}, Lvd/c;->v(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    const-string v2, "Unparseable line. Will ignore."

    .line 144
    .line 145
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public static H(Lvd/l;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseTitle(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->Q:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "TITLE"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_6

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_6

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const/16 v6, 0x22

    .line 49
    .line 50
    if-ne v5, v6, :cond_0

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    sub-int/2addr v5, v4

    .line 57
    invoke-virtual {v2, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    const/16 v5, 0x50

    .line 66
    .line 67
    if-le v4, v5, :cond_1

    .line 68
    .line 69
    const-string v4, "The field is too long to burn as CD-TEXT. The maximum length is 80."

    .line 70
    .line 71
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Lvd/c;->h()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    const-string v5, "Datum appears too often."

    .line 87
    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    invoke-static {p0}, Lvd/b;->h(Lvd/l;)Lvd/j;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v4}, Lvd/j;->e()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_2

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_2
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v4}, Lvd/p;->m()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    if-eqz v6, :cond_3

    .line 114
    .line 115
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {v4, v2}, Lvd/p;->v(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v4}, Lvd/c;->n()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    if-eqz v4, :cond_5

    .line 131
    .line 132
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0, v2}, Lvd/c;->w(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    const-string v2, "Unparseable line. Will ignore."

    .line 144
    .line 145
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public static I(Lvd/l;)V
    .locals 8

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseTrack(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->R:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "TRACK"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_5

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_5

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    const/4 v6, 0x2

    .line 48
    if-eq v5, v6, :cond_0

    .line 49
    .line 50
    const-string v5, "Wrong number of digits in number."

    .line 51
    .line 52
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    invoke-virtual {v2, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    sget-object v6, Lvd/b;->U:Ljava/util/Set;

    .line 68
    .line 69
    invoke-interface {v6, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-nez v6, :cond_1

    .line 74
    .line 75
    const-string v6, "Noncompliant data type specified."

    .line 76
    .line 77
    invoke-static {p0, v6}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 81
    .line 82
    .line 83
    move-result-object v6

    .line 84
    invoke-virtual {v6}, Lvd/c;->c()Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    if-eqz v7, :cond_2

    .line 93
    .line 94
    if-ne v5, v4, :cond_3

    .line 95
    .line 96
    :cond_2
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    if-nez v7, :cond_4

    .line 101
    .line 102
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    sub-int/2addr v7, v4

    .line 107
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Lvd/p;

    .line 112
    .line 113
    invoke-virtual {v4}, Lvd/p;->g()I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    add-int/lit8 v6, v5, -0x1

    .line 118
    .line 119
    if-eq v4, v6, :cond_4

    .line 120
    .line 121
    :cond_3
    const-string v4, "Invalid track number. First number must be 1; all next ones sequential."

    .line 122
    .line 123
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    invoke-static {p0}, Lvd/b;->h(Lvd/l;)Lvd/j;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {p0}, Lvd/j;->e()Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    new-instance v6, Lvd/p;

    .line 135
    .line 136
    invoke-direct {v6, p0, v5, v2}, Lvd/p;-><init>(Lvd/j;ILjava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_5
    const-string v2, "Unparseable line. Will ignore."

    .line 144
    .line 145
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public static J(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-lt v0, v1, :cond_0

    .line 9
    .line 10
    const-string v0, "\ufeff"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_0
    return-object p0
.end method

.method public static K(Lvd/l;Ljava/lang/String;)Z
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x2

    .line 10
    new-array v3, v3, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    aput-object p0, v3, v4

    .line 14
    .line 15
    const/4 v5, 0x1

    .line 16
    aput-object p1, v3, v5

    .line 17
    .line 18
    const-string v6, "startsWith(LineOfInput,String)"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v6, v3}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v0, p0, v6, p1}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    return v5

    .line 43
    :cond_0
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    invoke-virtual {v2, v4, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-virtual {v2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    const-string p1, "Token has wrong case. Uppercase was expected."

    .line 62
    .line 63
    invoke-static {p0, p1}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {v0, p0, v6, p1}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return v5

    .line 76
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {v0, p0, v6, p1}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return v4
.end method

.method public static a(Lvd/l;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p0, p1}, Lvd/c;->b(Lvd/l;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static b(Lvd/l;Ljava/util/regex/Pattern;)Z
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const/4 v3, 0x2

    .line 10
    new-array v3, v3, [Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    aput-object p0, v3, v4

    .line 14
    .line 15
    const/4 v5, 0x1

    .line 16
    aput-object p1, v3, v5

    .line 17
    .line 18
    const-string v6, "contains(LineOfInput,Pattern)"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v6, v3}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {p1, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->find()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->groupCount()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-lez v2, :cond_0

    .line 42
    .line 43
    invoke-virtual {p1, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {p1, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {v2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_0

    .line 60
    .line 61
    const-string p1, "Token has wrong case. Uppercase was expected."

    .line 62
    .line 63
    invoke-static {p0, p1}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {v0, p0, v6, p1}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    return v5

    .line 76
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 81
    .line 82
    invoke-virtual {v0, p0, v6, p1}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    return v4
.end method

.method public static c()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "zh"

    .line 10
    .line 11
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_2

    .line 16
    .line 17
    const-string v1, "cn"

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    const-string v0, "GB18030"

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string v1, "tw"

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    const-string v1, "hk"

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    :cond_1
    const-string v0, "Big5"

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    const-string v1, "ko"

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    const-string v0, "Windows 949"

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_3
    const-string v1, "jp"

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    const-string v0, "Shift-JIS"

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_4
    const/4 v0, 0x0

    .line 90
    :goto_0
    if-nez v0, :cond_5

    .line 91
    .line 92
    const-string v0, "UTF-8"

    .line 93
    .line 94
    :cond_5
    return-object v0
.end method

.method public static d(Ljava/lang/String;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lorg/mozilla/universalchardet/UniversalDetector;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v2}, Lorg/mozilla/universalchardet/UniversalDetector;-><init>(Lorg/mozilla/universalchardet/CharsetListener;)V

    .line 10
    .line 11
    .line 12
    const/16 v2, 0x400

    .line 13
    .line 14
    new-array v2, v2, [B

    .line 15
    .line 16
    :goto_0
    invoke-virtual {v0, v2}, Ljava/io/FileInputStream;->read([B)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-lez v3, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Lorg/mozilla/universalchardet/UniversalDetector;->isDone()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v1, v2, v4, v3}, Lorg/mozilla/universalchardet/UniversalDetector;->handleData([BII)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v1}, Lorg/mozilla/universalchardet/UniversalDetector;->dataEnd()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Lorg/mozilla/universalchardet/UniversalDetector;->getDetectedCharset()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-nez v0, :cond_1

    .line 41
    .line 42
    invoke-static {}, Lxd/a;->f()Lxd/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0, p0}, Lxd/a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :cond_1
    return-object v0
.end method

.method public static e(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "."

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, -0x1

    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static f(Ljava/io/InputStream;I)Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LA9/g;->b()LA9/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lvd/b;->V:LA9/g;

    .line 10
    .line 11
    invoke-static {}, LA9/p;->a()LA9/k;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 16
    .line 17
    .line 18
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 19
    .line 20
    invoke-static {}, LA9/m;->b()LA9/m;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 25
    .line 26
    .line 27
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 28
    .line 29
    invoke-static {}, LA9/a;->a()LA9/k;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 34
    .line 35
    .line 36
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 37
    .line 38
    new-instance v1, LA9/o;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-direct {v1, v2}, LA9/o;-><init>(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    const/4 v0, 0x0

    .line 48
    :try_start_0
    sget-object v1, Lvd/b;->V:LA9/g;

    .line 49
    .line 50
    invoke-virtual {v1, p0, p1}, LA9/g;->x2(Ljava/io/InputStream;I)Ljava/nio/charset/Charset;

    .line 51
    .line 52
    .line 53
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception p0

    .line 56
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 57
    .line 58
    .line 59
    move-object p0, v0

    .line 60
    :goto_0
    if-eqz p0, :cond_1

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0

    .line 67
    :cond_1
    return-object v0
.end method

.method public static g(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LA9/g;->b()LA9/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lvd/b;->V:LA9/g;

    .line 10
    .line 11
    invoke-static {}, LA9/p;->a()LA9/k;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 16
    .line 17
    .line 18
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 19
    .line 20
    invoke-static {}, LA9/m;->b()LA9/m;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 25
    .line 26
    .line 27
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 28
    .line 29
    invoke-static {}, LA9/a;->a()LA9/k;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 34
    .line 35
    .line 36
    sget-object v0, Lvd/b;->V:LA9/g;

    .line 37
    .line 38
    new-instance v1, LA9/o;

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-direct {v1, v2}, LA9/o;-><init>(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, LA9/g;->a(LA9/k;)Z

    .line 45
    .line 46
    .line 47
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 48
    .line 49
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    :try_start_0
    sget-object v1, Lvd/b;->V:LA9/g;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/io/File;->toURI()Ljava/net/URI;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Ljava/net/URI;->toURL()Ljava/net/URL;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v1, v0}, LA9/g;->H1(Ljava/net/URL;)Ljava/nio/charset/Charset;

    .line 64
    .line 65
    .line 66
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    goto :goto_0

    .line 68
    :catch_0
    move-exception v0

    .line 69
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 70
    .line 71
    .line 72
    move-object v0, p0

    .line 73
    :goto_0
    if-eqz v0, :cond_1

    .line 74
    .line 75
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    :cond_1
    return-object p0
.end method

.method public static h(Lvd/l;)Lvd/j;
    .locals 6

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getLastFileData(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lvd/c;->h()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    new-instance v4, Lvd/j;

    .line 29
    .line 30
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-direct {v4, v5}, Lvd/j;-><init>(Lvd/c;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    const-string v4, "Datum must appear in FILE, but no FILE specified."

    .line 41
    .line 42
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    add-int/lit8 p0, p0, -0x1

    .line 50
    .line 51
    invoke-interface {v2, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    check-cast p0, Lvd/j;

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-object p0
.end method

.method public static i(Lvd/l;)Lvd/p;
    .locals 6

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "getLastTrackData(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lvd/b;->h(Lvd/l;)Lvd/j;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Lvd/j;->e()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    new-instance v5, Lvd/p;

    .line 29
    .line 30
    invoke-direct {v5, v2}, Lvd/p;-><init>(Lvd/j;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    const-string v2, "Datum must appear in TRACK, but no TRACK specified."

    .line 37
    .line 38
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    add-int/lit8 p0, p0, -0x1

    .line 46
    .line 47
    invoke-interface {v4, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lvd/p;

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object p0
.end method

.method public static j(C)Z
    .locals 4

    .line 1
    const-string v0, "MS950"

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    sget-object v2, Ljava/lang/Character$UnicodeBlock;->CJK_UNIFIED_IDEOGRAPHS:Ljava/lang/Character$UnicodeBlock;

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    sget-object v2, Ljava/lang/Character$UnicodeBlock;->CJK_COMPATIBILITY_IDEOGRAPHS:Ljava/lang/Character$UnicodeBlock;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    sget-object v2, Ljava/lang/Character$UnicodeBlock;->CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A:Ljava/lang/Character$UnicodeBlock;

    .line 25
    .line 26
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 31
    .line 32
    return v3

    .line 33
    :cond_0
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, ""

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    new-instance v1, Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-direct {v1, v2, v0}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    return p0

    .line 64
    :catch_0
    return v3
.end method

.method public static k([Ljava/lang/String;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "main(String[])"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    new-instance p0, Lvd/e;

    .line 15
    .line 16
    invoke-direct {p0}, Lvd/e;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v0, Lvd/b$a;

    .line 20
    .line 21
    invoke-direct {v0}, Lvd/b$a;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    new-instance v4, Ljava/io/File;

    .line 30
    .line 31
    const-string v5, "user.dir"

    .line 32
    .line 33
    invoke-static {v5}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4, v0}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v2, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception p0

    .line 55
    goto :goto_3

    .line 56
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    check-cast v2, Ljava/io/File;

    .line 71
    .line 72
    sget-object v4, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 73
    .line 74
    new-instance v5, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v6, "Processing file: \'"

    .line 80
    .line 81
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v6, "\'"

    .line 92
    .line 93
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v4, v5}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v2}, Lvd/b;->l(Ljava/io/File;)Lvd/c;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    if-nez v2, :cond_1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_1
    invoke-virtual {v2}, Lvd/c;->j()Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_2

    .line 123
    .line 124
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v5

    .line 128
    check-cast v5, Lvd/m;

    .line 129
    .line 130
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 131
    .line 132
    invoke-virtual {v6, v5}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_2
    sget-object v4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 137
    .line 138
    new-instance v5, Lvd/d;

    .line 139
    .line 140
    invoke-direct {v5}, Lvd/d;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v5, v2}, Lvd/d;->g(Lvd/c;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    invoke-virtual {v4, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0, v2, v4}, Lvd/e;->i(Lvd/c;Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 151
    .line 152
    .line 153
    goto :goto_1

    .line 154
    :goto_3
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 155
    .line 156
    sget-object v2, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    .line 157
    .line 158
    invoke-static {v0, v2, p0}, Lxd/b;->d(Ljava/util/logging/Logger;Ljava/util/logging/Level;Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    :cond_3
    sget-object p0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 162
    .line 163
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p0, v0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public static l(Ljava/io/File;)Lvd/c;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_1

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    const-class v1, Lvd/b;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    const-string v3, "parse(File)"

    .line 20
    .line 21
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-static {v2}, Lvd/g;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    new-instance v4, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v5, "guessEncoding:"

    .line 38
    .line 39
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const-string v5, "CueParser"

    .line 50
    .line 51
    invoke-static {v5, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 52
    .line 53
    .line 54
    const-string v4, ","

    .line 55
    .line 56
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    invoke-static {}, Lvd/b;->c()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const-string v4, "Big5"

    .line 68
    .line 69
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    const-string v6, "GB18030"

    .line 74
    .line 75
    if-eqz v4, :cond_2

    .line 76
    .line 77
    move-object v2, v6

    .line 78
    goto :goto_0

    .line 79
    :cond_2
    const-string v4, "GBK"

    .line 80
    .line 81
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-nez v4, :cond_3

    .line 86
    .line 87
    const-string v4, "gbk"

    .line 88
    .line 89
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-nez v4, :cond_3

    .line 94
    .line 95
    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-nez v4, :cond_3

    .line 100
    .line 101
    const-string v4, "gb18030"

    .line 102
    .line 103
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    if-nez v4, :cond_3

    .line 108
    .line 109
    const-string v4, "UTF"

    .line 110
    .line 111
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-nez v4, :cond_3

    .line 116
    .line 117
    const-string v4, "utf"

    .line 118
    .line 119
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    if-nez v4, :cond_3

    .line 124
    .line 125
    const-string v4, "Unicode"

    .line 126
    .line 127
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    if-nez v4, :cond_3

    .line 132
    .line 133
    const-string v4, "GB2312"

    .line 134
    .line 135
    invoke-virtual {v2, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-nez v4, :cond_3

    .line 140
    .line 141
    invoke-static {}, Lvd/b;->c()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    new-instance v4, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 148
    .line 149
    .line 150
    const-string v6, "guessEncoding by locale:"

    .line 151
    .line 152
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-static {v5, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 163
    .line 164
    .line 165
    :cond_3
    :goto_0
    new-instance v4, Lvd/q;

    .line 166
    .line 167
    new-instance v5, Ljava/io/InputStreamReader;

    .line 168
    .line 169
    new-instance v6, Ljava/io/FileInputStream;

    .line 170
    .line 171
    invoke-direct {v6, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 172
    .line 173
    .line 174
    invoke-direct {v5, v6, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {v4, v5, v2}, Lvd/q;-><init>(Ljava/io/Reader;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-static {v4}, Lvd/b;->o(Ljava/io/LineNumberReader;)Lvd/c;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v0, v1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    return-object p0

    .line 192
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 193
    return-object p0
.end method

.method public static m(Ljava/io/File;Ljava/lang/String;)Lvd/c;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lvd/b;->l(Ljava/io/File;)Lvd/c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    if-eqz p0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 22
    .line 23
    const-class v1, Lvd/b;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v3, "parse(File)"

    .line 30
    .line 31
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    new-instance v2, Lvd/q;

    .line 35
    .line 36
    new-instance v4, Ljava/io/InputStreamReader;

    .line 37
    .line 38
    new-instance v5, Ljava/io/FileInputStream;

    .line 39
    .line 40
    invoke-direct {v5, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v4, v5, p1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v2, v4, p1}, Lvd/q;-><init>(Ljava/io/Reader;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v2}, Lvd/b;->o(Ljava/io/LineNumberReader;)Lvd/c;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {v0, p1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 62
    return-object p0
.end method

.method public static n(Ljava/io/InputStream;Ljava/lang/String;)Lvd/c;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parse(InputStream)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    new-instance v2, Lvd/q;

    .line 15
    .line 16
    new-instance v4, Ljava/io/InputStreamReader;

    .line 17
    .line 18
    invoke-direct {v4, p0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v2, v4, p1}, Lvd/q;-><init>(Ljava/io/Reader;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v2}, Lvd/b;->o(Ljava/io/LineNumberReader;)Lvd/c;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v0, p1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public static o(Ljava/io/LineNumberReader;)Lvd/c;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "Closing input reader."

    .line 2
    .line 3
    sget-object v1, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 4
    .line 5
    const-class v2, Lvd/b;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v4, "parse(LineNumberReader)"

    .line 12
    .line 13
    invoke-virtual {v1, v3, v4, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    const-string v3, "Parsing cue sheet."

    .line 17
    .line 18
    invoke-virtual {v1, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lvd/c;

    .line 22
    .line 23
    invoke-direct {v1}, Lvd/c;-><init>()V

    .line 24
    .line 25
    .line 26
    :try_start_0
    invoke-virtual {p0}, Ljava/io/LineNumberReader;->readLine()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    :goto_0
    if-eqz v3, :cond_11

    .line 31
    .line 32
    sget-object v5, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 33
    .line 34
    const-string v6, "Processing input line."

    .line 35
    .line 36
    invoke-virtual {v5, v6}, Ljava/util/logging/Logger;->finest(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v3}, Lvd/b;->J(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    new-instance v5, Lvd/l;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/io/LineNumberReader;->getLineNumber()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    invoke-direct {v5, v6, v3, v1}, Lvd/l;-><init>(ILjava/lang/String;Lvd/c;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-nez v6, :cond_0

    .line 61
    .line 62
    const-string v3, "Empty lines not allowed. Will ignore."

    .line 63
    .line 64
    invoke-static {v5, v3}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    goto/16 :goto_1

    .line 68
    .line 69
    :catchall_0
    move-exception v1

    .line 70
    goto/16 :goto_2

    .line 71
    .line 72
    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    const/4 v7, 0x2

    .line 77
    const-string v8, "Unparseable line. Will ignore."

    .line 78
    .line 79
    if-ge v6, v7, :cond_1

    .line 80
    .line 81
    :try_start_1
    invoke-static {v5, v8}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    goto/16 :goto_1

    .line 85
    .line 86
    :cond_1
    const/4 v6, 0x0

    .line 87
    invoke-virtual {v3, v6}, Ljava/lang/String;->charAt(I)C

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    const/16 v7, 0x43

    .line 92
    .line 93
    const/4 v9, 0x1

    .line 94
    if-eq v6, v7, :cond_e

    .line 95
    .line 96
    const/16 v7, 0x46

    .line 97
    .line 98
    const/16 v10, 0x69

    .line 99
    .line 100
    const/16 v11, 0x49

    .line 101
    .line 102
    if-eq v6, v7, :cond_b

    .line 103
    .line 104
    if-eq v6, v11, :cond_8

    .line 105
    .line 106
    const/16 v7, 0x50

    .line 107
    .line 108
    const/16 v12, 0x72

    .line 109
    .line 110
    const/16 v13, 0x52

    .line 111
    .line 112
    if-eq v6, v7, :cond_4

    .line 113
    .line 114
    const/16 v7, 0x63

    .line 115
    .line 116
    if-eq v6, v7, :cond_e

    .line 117
    .line 118
    const/16 v7, 0x66

    .line 119
    .line 120
    if-eq v6, v7, :cond_b

    .line 121
    .line 122
    if-eq v6, v10, :cond_8

    .line 123
    .line 124
    const/16 v7, 0x70

    .line 125
    .line 126
    if-eq v6, v7, :cond_4

    .line 127
    .line 128
    packed-switch v6, :pswitch_data_0

    .line 129
    .line 130
    .line 131
    packed-switch v6, :pswitch_data_1

    .line 132
    .line 133
    .line 134
    invoke-static {v5, v8}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    goto/16 :goto_1

    .line 138
    .line 139
    :pswitch_0
    invoke-virtual {v3, v9}, Ljava/lang/String;->charAt(I)C

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    if-eq v3, v11, :cond_3

    .line 144
    .line 145
    if-eq v3, v13, :cond_2

    .line 146
    .line 147
    if-eq v3, v10, :cond_3

    .line 148
    .line 149
    if-eq v3, v12, :cond_2

    .line 150
    .line 151
    invoke-static {v5, v8}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto/16 :goto_1

    .line 155
    .line 156
    :cond_2
    invoke-static {v5}, Lvd/b;->I(Lvd/l;)V

    .line 157
    .line 158
    .line 159
    goto/16 :goto_1

    .line 160
    .line 161
    :cond_3
    invoke-static {v5}, Lvd/b;->H(Lvd/l;)V

    .line 162
    .line 163
    .line 164
    goto/16 :goto_1

    .line 165
    .line 166
    :pswitch_1
    invoke-static {v5}, Lvd/b;->G(Lvd/l;)V

    .line 167
    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :pswitch_2
    invoke-static {v5}, Lvd/b;->B(Lvd/l;)V

    .line 172
    .line 173
    .line 174
    goto/16 :goto_1

    .line 175
    .line 176
    :cond_4
    invoke-virtual {v3, v9}, Ljava/lang/String;->charAt(I)C

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    const/16 v6, 0x45

    .line 181
    .line 182
    if-eq v3, v6, :cond_7

    .line 183
    .line 184
    const/16 v6, 0x4f

    .line 185
    .line 186
    if-eq v3, v6, :cond_6

    .line 187
    .line 188
    if-eq v3, v13, :cond_5

    .line 189
    .line 190
    const/16 v6, 0x65

    .line 191
    .line 192
    if-eq v3, v6, :cond_7

    .line 193
    .line 194
    const/16 v6, 0x6f

    .line 195
    .line 196
    if-eq v3, v6, :cond_6

    .line 197
    .line 198
    if-eq v3, v12, :cond_5

    .line 199
    .line 200
    invoke-static {v5, v8}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    goto/16 :goto_1

    .line 204
    .line 205
    :cond_5
    invoke-static {v5}, Lvd/b;->A(Lvd/l;)V

    .line 206
    .line 207
    .line 208
    goto/16 :goto_1

    .line 209
    .line 210
    :cond_6
    invoke-static {v5}, Lvd/b;->z(Lvd/l;)V

    .line 211
    .line 212
    .line 213
    goto/16 :goto_1

    .line 214
    .line 215
    :cond_7
    invoke-static {v5}, Lvd/b;->x(Lvd/l;)V

    .line 216
    .line 217
    .line 218
    goto :goto_1

    .line 219
    :cond_8
    invoke-virtual {v3, v9}, Ljava/lang/String;->charAt(I)C

    .line 220
    .line 221
    .line 222
    move-result v3

    .line 223
    const/16 v6, 0x4e

    .line 224
    .line 225
    if-eq v3, v6, :cond_a

    .line 226
    .line 227
    const/16 v6, 0x53

    .line 228
    .line 229
    if-eq v3, v6, :cond_9

    .line 230
    .line 231
    const/16 v6, 0x6e

    .line 232
    .line 233
    if-eq v3, v6, :cond_a

    .line 234
    .line 235
    const/16 v6, 0x73

    .line 236
    .line 237
    if-eq v3, v6, :cond_9

    .line 238
    .line 239
    invoke-static {v5, v8}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    goto :goto_1

    .line 243
    :cond_9
    invoke-static {v5}, Lvd/b;->w(Lvd/l;)V

    .line 244
    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_a
    invoke-static {v5}, Lvd/b;->v(Lvd/l;)V

    .line 248
    .line 249
    .line 250
    goto :goto_1

    .line 251
    :cond_b
    invoke-virtual {v3, v9}, Ljava/lang/String;->charAt(I)C

    .line 252
    .line 253
    .line 254
    move-result v3

    .line 255
    if-eq v3, v11, :cond_d

    .line 256
    .line 257
    const/16 v6, 0x4c

    .line 258
    .line 259
    if-eq v3, v6, :cond_c

    .line 260
    .line 261
    if-eq v3, v10, :cond_d

    .line 262
    .line 263
    const/16 v6, 0x6c

    .line 264
    .line 265
    if-eq v3, v6, :cond_c

    .line 266
    .line 267
    invoke-static {v5, v8}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_c
    invoke-static {v5}, Lvd/b;->u(Lvd/l;)V

    .line 272
    .line 273
    .line 274
    goto :goto_1

    .line 275
    :cond_d
    invoke-static {v5}, Lvd/b;->t(Lvd/l;)V

    .line 276
    .line 277
    .line 278
    goto :goto_1

    .line 279
    :cond_e
    invoke-virtual {v3, v9}, Ljava/lang/String;->charAt(I)C

    .line 280
    .line 281
    .line 282
    move-result v3

    .line 283
    const/16 v6, 0x41

    .line 284
    .line 285
    if-eq v3, v6, :cond_10

    .line 286
    .line 287
    const/16 v6, 0x44

    .line 288
    .line 289
    if-eq v3, v6, :cond_f

    .line 290
    .line 291
    const/16 v6, 0x61

    .line 292
    .line 293
    if-eq v3, v6, :cond_10

    .line 294
    .line 295
    const/16 v6, 0x64

    .line 296
    .line 297
    if-eq v3, v6, :cond_f

    .line 298
    .line 299
    invoke-static {v5, v8}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    goto :goto_1

    .line 303
    :cond_f
    invoke-static {v5}, Lvd/b;->s(Lvd/l;)V

    .line 304
    .line 305
    .line 306
    goto :goto_1

    .line 307
    :cond_10
    invoke-static {v5}, Lvd/b;->r(Lvd/l;)V

    .line 308
    .line 309
    .line 310
    :goto_1
    invoke-virtual {p0}, Ljava/io/LineNumberReader;->readLine()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 314
    goto/16 :goto_0

    .line 315
    .line 316
    :cond_11
    sget-object v3, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 317
    .line 318
    invoke-virtual {v3, v0}, Ljava/util/logging/Logger;->finest(Ljava/lang/String;)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p0}, Ljava/io/Reader;->close()V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 325
    .line 326
    .line 327
    move-result-object p0

    .line 328
    invoke-virtual {v3, p0, v4, v1}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 329
    .line 330
    .line 331
    return-object v1

    .line 332
    :goto_2
    sget-object v2, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 333
    .line 334
    invoke-virtual {v2, v0}, Ljava/util/logging/Logger;->finest(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p0}, Ljava/io/Reader;->close()V

    .line 338
    .line 339
    .line 340
    throw v1

    .line 341
    :pswitch_data_0
    .packed-switch 0x52
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    :pswitch_data_1
    .packed-switch 0x72
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static p(Ljava/lang/String;)Lvd/c;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, Lvd/g;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {v0, p0}, Lvd/b;->n(Ljava/io/InputStream;Ljava/lang/String;)Lvd/c;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

.method public static q(Ljava/lang/String;Ljava/lang/String;)Lvd/c;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lvd/b;->p(Ljava/lang/String;)Lvd/c;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, p1}, Lvd/b;->n(Ljava/io/InputStream;Ljava/lang/String;)Lvd/c;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method

.method public static r(Lvd/l;)V
    .locals 5

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseCatalog(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "CATALOG"

    .line 15
    .line 16
    invoke-static {p0, v2}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v4, 0x7

    .line 27
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sget-object v4, Lvd/b;->B:Ljava/util/regex/Pattern;

    .line 36
    .line 37
    invoke-virtual {v4, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_0

    .line 46
    .line 47
    const-string v4, "Invalid catalog number."

    .line 48
    .line 49
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4}, Lvd/c;->d()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    if-eqz v4, :cond_1

    .line 61
    .line 62
    const-string v4, "Datum appears too often."

    .line 63
    .line 64
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0, v2}, Lvd/c;->p(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    const-string v2, "Unparseable line. Will ignore."

    .line 76
    .line 77
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public static s(Lvd/l;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseCdTextFile(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->E:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "CDTEXTFILE"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_2

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Lvd/c;->e()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    if-eqz v4, :cond_0

    .line 47
    .line 48
    const-string v4, "Datum appears too often."

    .line 49
    .line 50
    invoke-virtual {v0, v4}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    invoke-virtual {v5, p0, v4}, Lvd/c;->b(Lvd/l;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    const/4 v4, 0x1

    .line 61
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-lez v5, :cond_1

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    const/16 v6, 0x22

    .line 77
    .line 78
    if-ne v5, v6, :cond_1

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    sub-int/2addr v5, v4

    .line 85
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-ne v5, v6, :cond_1

    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    sub-int/2addr v5, v4

    .line 96
    invoke-virtual {v2, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    :cond_1
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0, v2}, Lvd/c;->q(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_2
    const-string v2, "Unparseable line. Will ignore."

    .line 109
    .line 110
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public static t(Lvd/l;)V
    .locals 10

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseFile(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v4, Lvd/b;->C:Ljava/util/regex/Pattern;

    .line 19
    .line 20
    invoke-virtual {v4, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    sget-object v5, Lvd/b;->D:Ljava/util/regex/Pattern;

    .line 25
    .line 26
    invoke-virtual {v5, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    const-string v7, "FILE"

    .line 39
    .line 40
    invoke-static {p0, v7}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_8

    .line 45
    .line 46
    if-nez v5, :cond_0

    .line 47
    .line 48
    if-eqz v6, :cond_8

    .line 49
    .line 50
    :cond_0
    const/4 v7, 0x0

    .line 51
    const/16 v8, 0x22

    .line 52
    .line 53
    const/4 v9, 0x1

    .line 54
    if-eqz v5, :cond_4

    .line 55
    .line 56
    sget-object v2, Lvd/b;->S:Ljava/util/Set;

    .line 57
    .line 58
    const/4 v5, 0x2

    .line 59
    invoke-virtual {v4, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v6

    .line 63
    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-nez v6, :cond_2

    .line 68
    .line 69
    invoke-virtual {v4, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-virtual {v6}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_1

    .line 82
    .line 83
    const-string v2, "Token has wrong case. Uppercase was expected."

    .line 84
    .line 85
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    const-string v2, "Noncompliant file type."

    .line 90
    .line 91
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    :goto_0
    invoke-virtual {v4, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-lez v6, :cond_3

    .line 103
    .line 104
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    if-ne v6, v8, :cond_3

    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    sub-int/2addr v6, v9

    .line 115
    invoke-virtual {v2, v6}, Ljava/lang/String;->charAt(I)C

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    if-ne v6, v8, :cond_3

    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    sub-int/2addr v6, v9

    .line 126
    invoke-virtual {v2, v9, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    :cond_3
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 131
    .line 132
    .line 133
    move-result-object v6

    .line 134
    invoke-virtual {v6}, Lvd/c;->h()Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    new-instance v7, Lvd/j;

    .line 139
    .line 140
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    invoke-virtual {v4, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    invoke-direct {v7, p0, v2, v4}, Lvd/j;-><init>(Lvd/c;Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :cond_4
    if-eqz v6, :cond_9

    .line 160
    .line 161
    invoke-virtual {v2, v9}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-lez v4, :cond_5

    .line 170
    .line 171
    invoke-virtual {v2, v7}, Ljava/lang/String;->charAt(I)C

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    if-ne v4, v8, :cond_5

    .line 176
    .line 177
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    sub-int/2addr v4, v9

    .line 182
    invoke-virtual {v2, v4}, Ljava/lang/String;->charAt(I)C

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    if-ne v4, v8, :cond_5

    .line 187
    .line 188
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 189
    .line 190
    .line 191
    move-result v4

    .line 192
    sub-int/2addr v4, v9

    .line 193
    invoke-virtual {v2, v9, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    :cond_5
    invoke-static {v2}, Lvd/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    if-eqz v4, :cond_6

    .line 202
    .line 203
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 204
    .line 205
    .line 206
    move-result v5

    .line 207
    if-eqz v5, :cond_7

    .line 208
    .line 209
    :cond_6
    const-string v4, "WAVE"

    .line 210
    .line 211
    :cond_7
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 212
    .line 213
    .line 214
    move-result-object v5

    .line 215
    invoke-virtual {v5}, Lvd/c;->h()Ljava/util/List;

    .line 216
    .line 217
    .line 218
    move-result-object v5

    .line 219
    new-instance v6, Lvd/j;

    .line 220
    .line 221
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    invoke-direct {v6, p0, v2, v4}, Lvd/j;-><init>(Lvd/c;Ljava/lang/String;Ljava/lang/String;)V

    .line 230
    .line 231
    .line 232
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    goto :goto_1

    .line 236
    :cond_8
    const-string v2, "Unparseable line. Will ignore."

    .line 237
    .line 238
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    :cond_9
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    return-void
.end method

.method public static u(Lvd/l;)V
    .locals 6

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseFlags(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lvd/b;->F:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v2, "FLAGS"

    .line 25
    .line 26
    invoke-static {p0, v2}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_4

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_4

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    if-nez v4, :cond_0

    .line 44
    .line 45
    const-string v0, "No flags specified."

    .line 46
    .line 47
    invoke-static {p0, v0}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v4}, Lvd/p;->d()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-lez v5, :cond_1

    .line 64
    .line 65
    const-string v5, "A FLAGS datum must come after a TRACK, but before any INDEX of that TRACK."

    .line 66
    .line 67
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-virtual {v4}, Lvd/p;->b()Ljava/util/Set;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-nez v5, :cond_2

    .line 79
    .line 80
    const-string v5, "Datum appears too often."

    .line 81
    .line 82
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    new-instance v5, Ljava/util/Scanner;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-direct {v5, v0}, Ljava/util/Scanner;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :goto_0
    invoke-virtual {v5}, Ljava/util/Scanner;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    invoke-virtual {v5}, Ljava/util/Scanner;->next()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    sget-object v2, Lvd/b;->T:Ljava/util/Set;

    .line 105
    .line 106
    invoke-interface {v2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v2

    .line 110
    if-nez v2, :cond_3

    .line 111
    .line 112
    const-string v2, "Noncompliant flag(s) specified."

    .line 113
    .line 114
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    invoke-interface {v4, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_4
    const-string v0, "Unparseable line. Will ignore."

    .line 122
    .line 123
    invoke-static {p0, v0}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_5
    :goto_1
    sget-object p0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 127
    .line 128
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {p0, v0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-void
.end method

.method public static v(Lvd/l;)V
    .locals 9

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseIndex(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->G:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "INDEX"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_7

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_7

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    const/4 v6, 0x2

    .line 48
    if-eq v5, v6, :cond_0

    .line 49
    .line 50
    const-string v5, "Wrong number of digits in number."

    .line 51
    .line 52
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_0
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-virtual {v5}, Lvd/p;->d()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_1

    .line 68
    .line 69
    invoke-virtual {v5}, Lvd/p;->j()Lvd/o;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    if-eqz v5, :cond_1

    .line 74
    .line 75
    const-string v5, "A POSTGAP datum must come after all INDEX data of a TRACK."

    .line 76
    .line 77
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    if-eqz v8, :cond_2

    .line 93
    .line 94
    if-gt v5, v4, :cond_3

    .line 95
    .line 96
    :cond_2
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    .line 97
    .line 98
    .line 99
    move-result v8

    .line 100
    if-nez v8, :cond_4

    .line 101
    .line 102
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    sub-int/2addr v8, v4

    .line 107
    invoke-interface {v7, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Lvd/k;

    .line 112
    .line 113
    invoke-virtual {v4}, Lvd/k;->a()I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    add-int/lit8 v8, v5, -0x1

    .line 118
    .line 119
    if-eq v4, v8, :cond_4

    .line 120
    .line 121
    :cond_3
    const-string v4, "Invalid index number. First number must be 0 or 1; all next ones sequential."

    .line 122
    .line 123
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    invoke-static {p0}, Lvd/b;->h(Lvd/l;)Lvd/j;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    invoke-virtual {v4}, Lvd/j;->a()Ljava/util/List;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    invoke-virtual {v2, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-static {p0, v2}, Lvd/b;->y(Lvd/l;Ljava/lang/String;)Lvd/o;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    if-eqz v4, :cond_6

    .line 147
    .line 148
    invoke-virtual {v2}, Lvd/o;->b()I

    .line 149
    .line 150
    .line 151
    move-result v4

    .line 152
    if-nez v4, :cond_5

    .line 153
    .line 154
    invoke-virtual {v2}, Lvd/o;->c()I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    if-nez v4, :cond_5

    .line 159
    .line 160
    invoke-virtual {v2}, Lvd/o;->a()I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    if-eqz v4, :cond_6

    .line 165
    .line 166
    :cond_5
    const-string v4, "Invalid position. First index must have position 00:00:00"

    .line 167
    .line 168
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    :cond_6
    new-instance p0, Lvd/k;

    .line 172
    .line 173
    invoke-direct {p0, v5, v2}, Lvd/k;-><init>(ILvd/o;)V

    .line 174
    .line 175
    .line 176
    invoke-interface {v7, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_7
    const-string v2, "Unparseable line. Will ignore."

    .line 181
    .line 182
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    return-void
.end method

.method public static w(Lvd/l;)V
    .locals 6

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parseIsrc(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const-string v2, "ISRC"

    .line 15
    .line 16
    invoke-static {p0, v2}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_3

    .line 21
    .line 22
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const/4 v4, 0x4

    .line 27
    invoke-virtual {v2, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sget-object v4, Lvd/b;->H:Ljava/util/regex/Pattern;

    .line 36
    .line 37
    invoke-virtual {v4, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_0

    .line 46
    .line 47
    const-string v4, "ISRC code has noncompliant format."

    .line 48
    .line 49
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4}, Lvd/p;->d()Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-lez v5, :cond_1

    .line 65
    .line 66
    const-string v5, "An ISRC datum must come after TRACK, but before any INDEX of TRACK."

    .line 67
    .line 68
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    invoke-virtual {v4}, Lvd/p;->e()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    if-eqz v5, :cond_2

    .line 76
    .line 77
    const-string v5, "Datum appears too often."

    .line 78
    .line 79
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    invoke-virtual {v4, v2}, Lvd/p;->o(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_3
    const-string v2, "Unparseable line. Will ignore."

    .line 87
    .line 88
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public static x(Lvd/l;)V
    .locals 7

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parsePerformer(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->I:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "PERFORMER"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_6

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_6

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    invoke-virtual {v2, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-virtual {v2, v5}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    const/16 v6, 0x22

    .line 49
    .line 50
    if-ne v5, v6, :cond_0

    .line 51
    .line 52
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    sub-int/2addr v5, v4

    .line 57
    invoke-virtual {v2, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    const/16 v5, 0x50

    .line 66
    .line 67
    if-le v4, v5, :cond_1

    .line 68
    .line 69
    const-string v4, "The field is too long to burn as CD-TEXT. The maximum length is 80."

    .line 70
    .line 71
    invoke-static {p0, v4}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :cond_1
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Lvd/c;->h()Ljava/util/List;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    const-string v5, "Datum appears too often."

    .line 87
    .line 88
    if-eqz v4, :cond_4

    .line 89
    .line 90
    invoke-static {p0}, Lvd/b;->h(Lvd/l;)Lvd/j;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v4}, Lvd/j;->e()Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_2

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_2
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-virtual {v4}, Lvd/p;->i()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    if-eqz v6, :cond_3

    .line 114
    .line 115
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    invoke-virtual {v4, v2}, Lvd/p;->r(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v4}, Lvd/c;->l()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    if-eqz v4, :cond_5

    .line 131
    .line 132
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :cond_5
    invoke-virtual {p0}, Lvd/l;->a()Lvd/c;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0, v2}, Lvd/c;->u(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    const-string v2, "Unparseable line. Will ignore."

    .line 144
    .line 145
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    return-void
.end method

.method public static y(Lvd/l;Ljava/lang/String;)Lvd/o;
    .locals 9

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parsePosition(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->A:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {v2, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_4

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    invoke-virtual {p1, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const/4 v4, 0x2

    .line 32
    invoke-virtual {p1, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    const/4 v6, 0x3

    .line 37
    invoke-virtual {p1, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-ne v2, v4, :cond_0

    .line 58
    .line 59
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-ne v2, v4, :cond_0

    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eq p1, v4, :cond_1

    .line 70
    .line 71
    :cond_0
    const-string p1, "Wrong number of digits in number."

    .line 72
    .line 73
    invoke-static {p0, p1}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    const/16 p1, 0x3b

    .line 77
    .line 78
    if-le v7, p1, :cond_2

    .line 79
    .line 80
    const-string p1, "Position has invalid seconds value. Should be 00-59."

    .line 81
    .line 82
    invoke-static {p0, p1}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    const/16 p1, 0x4a

    .line 86
    .line 87
    if-le v8, p1, :cond_3

    .line 88
    .line 89
    const-string p1, "Position has invalid frame value. Should be 00-74."

    .line 90
    .line 91
    invoke-static {p0, p1}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    new-instance p0, Lvd/o;

    .line 95
    .line 96
    invoke-direct {p0, v6, v7, v8}, Lvd/o;-><init>(III)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {v0, p1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    return-object p0

    .line 107
    :cond_4
    const-string p1, "Unparseable line. Will ignore."

    .line 108
    .line 109
    invoke-static {p0, p1}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance p0, Lvd/o;

    .line 113
    .line 114
    invoke-direct {p0}, Lvd/o;-><init>()V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v0, p1, v3, p0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    return-object p0
.end method

.method public static z(Lvd/l;)V
    .locals 6

    .line 1
    sget-object v0, Lvd/b;->a:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-class v1, Lvd/b;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    const-string v3, "parsePostgap(LineOfInput)"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, p0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object v2, Lvd/b;->J:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    invoke-virtual {p0}, Lvd/l;->b()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    invoke-virtual {v2, v4}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v4, "POSTGAP"

    .line 25
    .line 26
    invoke-static {p0, v4}, Lvd/b;->K(Lvd/l;Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 37
    .line 38
    invoke-static {p0}, Lvd/b;->i(Lvd/l;)Lvd/p;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Lvd/p;->j()Lvd/o;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-eqz v5, :cond_0

    .line 47
    .line 48
    const-string v5, "Datum appears too often."

    .line 49
    .line 50
    invoke-static {p0, v5}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    const/4 v5, 0x1

    .line 54
    invoke-virtual {v2, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {p0, v2}, Lvd/b;->y(Lvd/l;Ljava/lang/String;)Lvd/o;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v4, p0}, Lvd/p;->s(Lvd/o;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const-string v2, "Unparseable line. Will ignore."

    .line 67
    .line 68
    invoke-static {p0, v2}, Lvd/b;->a(Lvd/l;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    :goto_0
    invoke-virtual {v1}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v0, p0, v3}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method
