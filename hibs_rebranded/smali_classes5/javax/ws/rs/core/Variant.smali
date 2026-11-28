.class public Ljavax/ws/rs/core/Variant;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ljavax/ws/rs/core/Variant$VariantListBuilder;
    }
.end annotation


# instance fields
.field private encoding:Ljava/lang/String;

.field private language:Ljava/util/Locale;

.field private mediaType:Ljavax/ws/rs/core/MediaType;


# direct methods
.method public constructor <init>(Ljavax/ws/rs/core/MediaType;Ljava/util/Locale;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_1

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string p2, "mediaType, language, encoding all null"

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1

    .line 19
    :cond_1
    :goto_0
    iput-object p3, p0, Ljavax/ws/rs/core/Variant;->encoding:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p2, p0, Ljavax/ws/rs/core/Variant;->language:Ljava/util/Locale;

    .line 22
    .line 23
    iput-object p1, p0, Ljavax/ws/rs/core/Variant;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 24
    .line 25
    return-void
.end method

.method public static varargs encodings([Ljava/lang/String;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 1

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/Variant$VariantListBuilder;->newInstance()Ljavax/ws/rs/core/Variant$VariantListBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Variant$VariantListBuilder;->encodings([Ljava/lang/String;)Ljavax/ws/rs/core/Variant$VariantListBuilder;

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static varargs languages([Ljava/util/Locale;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 1

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/Variant$VariantListBuilder;->newInstance()Ljavax/ws/rs/core/Variant$VariantListBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Variant$VariantListBuilder;->languages([Ljava/util/Locale;)Ljavax/ws/rs/core/Variant$VariantListBuilder;

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static varargs mediaTypes([Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Variant$VariantListBuilder;
    .locals 1

    .line 1
    invoke-static {}, Ljavax/ws/rs/core/Variant$VariantListBuilder;->newInstance()Ljavax/ws/rs/core/Variant$VariantListBuilder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Ljavax/ws/rs/core/Variant$VariantListBuilder;->mediaTypes([Ljavax/ws/rs/core/MediaType;)Ljavax/ws/rs/core/Variant$VariantListBuilder;

    .line 6
    .line 7
    .line 8
    return-object v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eq v1, v2, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    check-cast p1, Ljavax/ws/rs/core/Variant;

    .line 17
    .line 18
    iget-object v1, p0, Ljavax/ws/rs/core/Variant;->language:Ljava/util/Locale;

    .line 19
    .line 20
    iget-object v2, p1, Ljavax/ws/rs/core/Variant;->language:Ljava/util/Locale;

    .line 21
    .line 22
    if-eq v1, v2, :cond_3

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_3

    .line 31
    .line 32
    :cond_2
    return v0

    .line 33
    :cond_3
    iget-object v1, p0, Ljavax/ws/rs/core/Variant;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 34
    .line 35
    iget-object v2, p1, Ljavax/ws/rs/core/Variant;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 36
    .line 37
    if-eq v1, v2, :cond_5

    .line 38
    .line 39
    if-eqz v1, :cond_4

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljavax/ws/rs/core/MediaType;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_5

    .line 46
    .line 47
    :cond_4
    return v0

    .line 48
    :cond_5
    iget-object v1, p0, Ljavax/ws/rs/core/Variant;->encoding:Ljava/lang/String;

    .line 49
    .line 50
    iget-object p1, p1, Ljavax/ws/rs/core/Variant;->encoding:Ljava/lang/String;

    .line 51
    .line 52
    if-eq v1, p1, :cond_7

    .line 53
    .line 54
    if-eqz v1, :cond_6

    .line 55
    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_7

    .line 61
    .line 62
    :cond_6
    return v0

    .line 63
    :cond_7
    const/4 p1, 0x1

    .line 64
    return p1
.end method

.method public getEncoding()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/Variant;->encoding:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLanguage()Ljava/util/Locale;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/Variant;->language:Ljava/util/Locale;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMediaType()Ljavax/ws/rs/core/MediaType;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/Variant;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Ljavax/ws/rs/core/Variant;->language:Ljava/util/Locale;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/Locale;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    const/16 v2, 0xcb

    .line 13
    .line 14
    add-int/2addr v2, v0

    .line 15
    mul-int/lit8 v2, v2, 0x1d

    .line 16
    .line 17
    iget-object v0, p0, Ljavax/ws/rs/core/Variant;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljavax/ws/rs/core/MediaType;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_1
    add-int/2addr v2, v0

    .line 28
    mul-int/lit8 v2, v2, 0x1d

    .line 29
    .line 30
    iget-object v0, p0, Ljavax/ws/rs/core/Variant;->encoding:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    :cond_2
    add-int/2addr v2, v1

    .line 39
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Variant[mediaType="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/io/StringWriter;->append(Ljava/lang/CharSequence;)Ljava/io/StringWriter;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Ljavax/ws/rs/core/Variant;->mediaType:Ljavax/ws/rs/core/MediaType;

    .line 12
    .line 13
    const-string v2, "null"

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    move-object v1, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v1}, Ljavax/ws/rs/core/MediaType;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :goto_0
    invoke-virtual {v0, v1}, Ljava/io/StringWriter;->append(Ljava/lang/CharSequence;)Ljava/io/StringWriter;

    .line 24
    .line 25
    .line 26
    const-string v1, ", language="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/io/StringWriter;->append(Ljava/lang/CharSequence;)Ljava/io/StringWriter;

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Ljavax/ws/rs/core/Variant;->language:Ljava/util/Locale;

    .line 32
    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    move-object v1, v2

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    invoke-virtual {v1}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    :goto_1
    invoke-virtual {v0, v1}, Ljava/io/StringWriter;->append(Ljava/lang/CharSequence;)Ljava/io/StringWriter;

    .line 42
    .line 43
    .line 44
    const-string v1, ", encoding="

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/io/StringWriter;->append(Ljava/lang/CharSequence;)Ljava/io/StringWriter;

    .line 47
    .line 48
    .line 49
    iget-object v1, p0, Ljavax/ws/rs/core/Variant;->encoding:Ljava/lang/String;

    .line 50
    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move-object v2, v1

    .line 55
    :goto_2
    invoke-virtual {v0, v2}, Ljava/io/StringWriter;->append(Ljava/lang/CharSequence;)Ljava/io/StringWriter;

    .line 56
    .line 57
    .line 58
    const-string v1, "]"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/io/StringWriter;->append(Ljava/lang/CharSequence;)Ljava/io/StringWriter;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0
.end method
