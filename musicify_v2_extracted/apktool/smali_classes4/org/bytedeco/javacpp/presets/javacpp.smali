.class public Lorg/bytedeco/javacpp/presets/javacpp;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lorg/bytedeco/javacpp/LoadEnabled;


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    global = "org.bytedeco.javacpp.presets.javacpp"
    value = {
        .subannotation Lorg/bytedeco/javacpp/annotation/Platform;
            compiler = {
                "cpp11"
            }
        .end subannotation,
        .subannotation Lorg/bytedeco/javacpp/annotation/Platform;
            preload = {
                "api-ms-win-crt-locale-l1-1-0",
                "api-ms-win-crt-string-l1-1-0",
                "api-ms-win-crt-stdio-l1-1-0",
                "api-ms-win-crt-math-l1-1-0",
                "api-ms-win-crt-heap-l1-1-0",
                "api-ms-win-crt-runtime-l1-1-0",
                "api-ms-win-crt-convert-l1-1-0",
                "api-ms-win-crt-environment-l1-1-0",
                "api-ms-win-crt-time-l1-1-0",
                "api-ms-win-crt-filesystem-l1-1-0",
                "api-ms-win-crt-utility-l1-1-0",
                "api-ms-win-crt-multibyte-l1-1-0",
                "api-ms-win-crt-conio-l1-1-0",
                "api-ms-win-crt-private-l1-1-0",
                "api-ms-win-crt-process-l1-1-0",
                "api-ms-win-core-console-l1-2-0",
                "api-ms-win-core-string-l1-1-0",
                "api-ms-win-core-errorhandling-l1-1-0",
                "api-ms-win-core-timezone-l1-1-0",
                "api-ms-win-core-file-l1-1-0",
                "api-ms-win-core-namedpipe-l1-1-0",
                "api-ms-win-core-handle-l1-1-0",
                "api-ms-win-core-file-l2-1-0",
                "api-ms-win-core-heap-l1-1-0",
                "api-ms-win-core-libraryloader-l1-1-0",
                "api-ms-win-core-synch-l1-1-0",
                "api-ms-win-core-processthreads-l1-1-0",
                "api-ms-win-core-processenvironment-l1-1-0",
                "api-ms-win-core-datetime-l1-1-0",
                "api-ms-win-core-localization-l1-2-0",
                "api-ms-win-core-sysinfo-l1-1-0",
                "api-ms-win-core-synch-l1-2-0",
                "api-ms-win-core-console-l1-1-0",
                "api-ms-win-core-debug-l1-1-0",
                "api-ms-win-core-rtlsupport-l1-1-0",
                "api-ms-win-core-processthreads-l1-1-1",
                "api-ms-win-core-file-l1-2-0",
                "api-ms-win-core-profile-l1-1-0",
                "api-ms-win-core-memory-l1-1-0",
                "api-ms-win-core-util-l1-1-0",
                "api-ms-win-core-interlocked-l1-1-0",
                "ucrtbase",
                "vcruntime140",
                "vcruntime140_1",
                "vcruntime140_threads",
                "msvcp140",
                "msvcp140_1",
                "msvcp140_2",
                "concrt140",
                "vcomp140",
                "libomp140.i386",
                "libomp140.x86_64"
            }
            value = {
                "windows"
            }
        .end subannotation,
        .subannotation Lorg/bytedeco/javacpp/annotation/Platform;
            preloadpath = {
                "C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x86/Microsoft.VC140.CRT/",
                "C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x86/Microsoft.VC140.OpenMP/",
                "C:/Program Files (x86)/Windows Kits/10/Redist/ucrt/DLLs/x86/"
            }
            value = {
                "windows-x86"
            }
        .end subannotation,
        .subannotation Lorg/bytedeco/javacpp/annotation/Platform;
            preloadpath = {
                "C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x64/Microsoft.VC140.CRT/",
                "C:/Program Files (x86)/Microsoft Visual Studio 14.0/VC/redist/x64/Microsoft.VC140.OpenMP/",
                "C:/Program Files (x86)/Windows Kits/10/Redist/ucrt/DLLs/x64/"
            }
            value = {
                "windows-x86_64"
            }
        .end subannotation
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public init(Lorg/bytedeco/javacpp/ClassProperties;)V
    .locals 9

    .line 1
    const-string p0, "windows-x86"

    .line 2
    .line 3
    const-string v0, "windows-x86_64"

    .line 4
    .line 5
    const-string v1, "platform"

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "platform.preloadpath"

    .line 12
    .line 13
    invoke-virtual {p1, v2}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v2, "UniversalCRTSdkDir"

    .line 18
    .line 19
    invoke-static {v2}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "UCRTVersion"

    .line 24
    .line 25
    invoke-static {v3}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x0

    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-lez v5, :cond_2

    .line 37
    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    if-lez v5, :cond_2

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    const-string v5, "\\Redist\\"

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-nez v6, :cond_1

    .line 56
    .line 57
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const-string v6, "\\ucrt\\DLLs\\x86"

    .line 65
    .line 66
    invoke-static {v2, v5, v3, v6}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-interface {p1, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    const-string v6, "\\ucrt\\DLLs\\x64"

    .line 75
    .line 76
    invoke-static {v2, v5, v3, v6}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-interface {p1, v4, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_2
    :goto_0
    const-string v2, "VCToolsRedistDir"

    .line 84
    .line 85
    invoke-static {v2}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    if-eqz v2, :cond_5

    .line 90
    .line 91
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-lez v3, :cond_5

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    const/4 v3, 0x5

    .line 101
    const/4 v5, 0x4

    .line 102
    const/4 v6, 0x3

    .line 103
    const/4 v7, 0x2

    .line 104
    const/4 v8, 0x1

    .line 105
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-nez v0, :cond_4

    .line 110
    .line 111
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p0

    .line 115
    if-nez p0, :cond_3

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    const-string p0, "\\x86\\Microsoft.VC143.CRT"

    .line 119
    .line 120
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-interface {p1, v4, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    const-string p0, "\\x86\\Microsoft.VC143.OpenMP"

    .line 128
    .line 129
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    invoke-interface {p1, v8, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    const-string p0, "\\x86\\Microsoft.VC142.CRT"

    .line 137
    .line 138
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    invoke-interface {p1, v7, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    const-string p0, "\\x86\\Microsoft.VC142.OpenMP"

    .line 146
    .line 147
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-interface {p1, v6, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    const-string p0, "\\x86\\Microsoft.VC141.CRT"

    .line 155
    .line 156
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    invoke-interface {p1, v5, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    const-string p0, "\\x86\\Microsoft.VC141.OpenMP"

    .line 164
    .line 165
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-interface {p1, v3, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_4
    const-string p0, "\\x64\\Microsoft.VC143.CRT"

    .line 174
    .line 175
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p0

    .line 179
    invoke-interface {p1, v4, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    const-string p0, "\\x64\\Microsoft.VC143.OpenMP"

    .line 183
    .line 184
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-interface {p1, v8, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    const-string p0, "\\x64\\Microsoft.VC142.CRT"

    .line 192
    .line 193
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p0

    .line 197
    invoke-interface {p1, v7, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    const-string p0, "\\x64\\Microsoft.VC142.OpenMP"

    .line 201
    .line 202
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-interface {p1, v6, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    const-string p0, "\\x64\\Microsoft.VC141.CRT"

    .line 210
    .line 211
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    invoke-interface {p1, v5, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    const-string p0, "\\x64\\Microsoft.VC141.OpenMP"

    .line 219
    .line 220
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    invoke-interface {p1, v3, p0}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    :cond_5
    :goto_1
    return-void
.end method
