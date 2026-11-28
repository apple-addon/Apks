.class public Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/scanning/Scanner;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;
    }
.end annotation


# instance fields
.field private final classloader:Ljava/lang/ClassLoader;

.field private final packages:[Ljava/lang/String;

.field private final scanners:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/ClassLoader;[Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->packages:[Ljava/lang/String;

    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->classloader:Ljava/lang/ClassLoader;

    .line 5
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->scanners:Ljava/util/Map;

    .line 6
    new-instance p1, Lcom/sun/jersey/core/spi/scanning/uri/JarZipSchemeScanner;

    invoke-direct {p1}, Lcom/sun/jersey/core/spi/scanning/uri/JarZipSchemeScanner;-><init>()V

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->add(Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;)V

    .line 7
    new-instance p1, Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner;

    invoke-direct {p1}, Lcom/sun/jersey/core/spi/scanning/uri/FileSchemeScanner;-><init>()V

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->add(Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;)V

    .line 8
    new-instance p1, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner;

    invoke-direct {p1}, Lcom/sun/jersey/core/spi/scanning/uri/VfsSchemeScanner;-><init>()V

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->add(Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;)V

    .line 9
    const-class p1, Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;

    invoke-static {p1}, Lcom/sun/jersey/spi/service/ServiceFinder;->find(Ljava/lang/Class;)Lcom/sun/jersey/spi/service/ServiceFinder;

    move-result-object p1

    invoke-virtual {p1}, Lcom/sun/jersey/spi/service/ServiceFinder;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;

    .line 10
    invoke-direct {p0, p2}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->add(Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>([Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->getContextClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-direct {p0, v0, p1}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;-><init>(Ljava/lang/ClassLoader;[Ljava/lang/String;)V

    return-void
.end method

.method private add(Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;->getSchemes()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/String;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->scanners:Ljava/util/Map;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v2, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method private scan(Ljava/net/URI;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    .locals 2

    .line 7
    iget-object v0, p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->scanners:Ljava/util/Map;

    invoke-virtual {p1}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;

    if-eqz v0, :cond_0

    .line 8
    invoke-interface {v0, p1, p2}, Lcom/sun/jersey/core/spi/scanning/uri/UriSchemeScanner;->scan(Ljava/net/URI;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V

    return-void

    .line 9
    :cond_0
    new-instance p2, Lcom/sun/jersey/core/spi/scanning/ScannerException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "The URI scheme "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/net/URI;->getScheme()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " of the URI "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not supported. Package scanning deployment is not"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " supported for such URIs."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\nTry using a different deployment mechanism such as"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " explicitly declaring root resource and provider classes"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " using an extension of javax.ws.rs.core.Application"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Lcom/sun/jersey/core/spi/scanning/ScannerException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public static setResourcesProvider(Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/SecurityException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->access$100(Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private toExternalForm(Ljava/net/URL;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p1}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-lez v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    add-int/lit8 v1, v1, 0x2

    .line 36
    .line 37
    add-int/2addr v0, v1

    .line 38
    :cond_0
    invoke-virtual {p1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    add-int/2addr v0, v1

    .line 53
    :cond_1
    invoke-virtual {p1}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    add-int/2addr v0, v1

    .line 70
    :cond_2
    invoke-virtual {p1}, Ljava/net/URL;->getRef()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    if-eqz v1, :cond_3

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/net/URL;->getRef()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    add-int/lit8 v1, v1, 0x1

    .line 85
    .line 86
    add-int/2addr v0, v1

    .line 87
    :cond_3
    new-instance v1, Ljava/lang/StringBuffer;

    .line 88
    .line 89
    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 97
    .line 98
    .line 99
    const-string v0, ":"

    .line 100
    .line 101
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_4

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-lez v0, :cond_4

    .line 119
    .line 120
    const-string v0, "//"

    .line 121
    .line 122
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1}, Ljava/net/URL;->getAuthority()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 130
    .line 131
    .line 132
    :cond_4
    invoke-virtual {p1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    if-eqz v0, :cond_5

    .line 137
    .line 138
    invoke-virtual {p1}, Ljava/net/URL;->getPath()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->PATH:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 143
    .line 144
    invoke-static {v0, v2}, Lcom/sun/jersey/api/uri/UriComponent;->contextualEncode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 149
    .line 150
    .line 151
    :cond_5
    invoke-virtual {p1}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_6

    .line 156
    .line 157
    const/16 v0, 0x3f

    .line 158
    .line 159
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/net/URL;->getQuery()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    sget-object v2, Lcom/sun/jersey/api/uri/UriComponent$Type;->QUERY:Lcom/sun/jersey/api/uri/UriComponent$Type;

    .line 167
    .line 168
    invoke-static {v0, v2}, Lcom/sun/jersey/api/uri/UriComponent;->contextualEncode(Ljava/lang/String;Lcom/sun/jersey/api/uri/UriComponent$Type;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 173
    .line 174
    .line 175
    :cond_6
    invoke-virtual {p1}, Ljava/net/URL;->getRef()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    if-eqz v0, :cond_7

    .line 180
    .line 181
    const-string v0, "#"

    .line 182
    .line 183
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/net/URL;->getRef()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {v1, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 191
    .line 192
    .line 193
    :cond_7
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    return-object p1
.end method

.method private toURI(Ljava/net/URL;)Ljava/net/URI;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/URISyntaxException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p1}, Ljava/net/URL;->toURI()Ljava/net/URI;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Ljava/net/URISyntaxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p1

    .line 6
    :catch_0
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->toExternalForm(Ljava/net/URL;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method


# virtual methods
.method public scan(Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->packages:[Ljava/lang/String;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 2
    :try_start_0
    invoke-static {}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->access$000()Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;

    move-result-object v4

    const/16 v5, 0x2e

    const/16 v6, 0x2f

    invoke-virtual {v3, v5, v6}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    move-result-object v3

    iget-object v5, p0, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->classloader:Ljava/lang/ClassLoader;

    invoke-virtual {v4, v3, v5}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner$ResourcesProvider;->getResources(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/util/Enumeration;

    move-result-object v3

    .line 3
    :goto_1
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v4, :cond_0

    .line 4
    :try_start_1
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/net/URL;

    invoke-direct {p0, v4}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->toURI(Ljava/net/URL;)Ljava/net/URI;

    move-result-object v4

    invoke-direct {p0, v4, p1}, Lcom/sun/jersey/core/spi/scanning/PackageNamesScanner;->scan(Ljava/net/URI;Lcom/sun/jersey/core/spi/scanning/ScannerListener;)V
    :try_end_1
    .catch Ljava/net/URISyntaxException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :catch_1
    move-exception p1

    .line 5
    :try_start_2
    new-instance v0, Lcom/sun/jersey/core/spi/scanning/ScannerException;

    const-string v1, "Error when converting a URL to a URI"

    invoke-direct {v0, v1, p1}, Lcom/sun/jersey/core/spi/scanning/ScannerException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 6
    :goto_2
    new-instance v0, Lcom/sun/jersey/core/spi/scanning/ScannerException;

    const-string v1, "IO error when package scanning jar"

    invoke-direct {v0, v1, p1}, Lcom/sun/jersey/core/spi/scanning/ScannerException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_1
    return-void
.end method
