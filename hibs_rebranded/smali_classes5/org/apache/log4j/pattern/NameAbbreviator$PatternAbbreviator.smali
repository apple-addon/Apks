.class Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviator;
.super Lorg/apache/log4j/pattern/NameAbbreviator;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/apache/log4j/pattern/NameAbbreviator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PatternAbbreviator"
.end annotation


# instance fields
.field private final fragments:[Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lorg/apache/log4j/pattern/NameAbbreviator;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    new-array v0, v0, [Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;

    .line 15
    .line 16
    iput-object v0, p0, Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviator;->fragments:[Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    const-string v0, "fragments must have at least one element"

    .line 25
    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method


# virtual methods
.method public abbreviate(ILjava/lang/StringBuffer;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviator;->fragments:[Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;

    .line 3
    .line 4
    array-length v1, v1

    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge p1, v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviator;->fragments:[Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;

    .line 16
    .line 17
    aget-object v1, v1, v0

    .line 18
    .line 19
    invoke-virtual {v1, p2, p1}, Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;->abbreviate(Ljava/lang/StringBuffer;I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviator;->fragments:[Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;

    .line 27
    .line 28
    array-length v1, v0

    .line 29
    add-int/lit8 v1, v1, -0x1

    .line 30
    .line 31
    aget-object v0, v0, v1

    .line 32
    .line 33
    :goto_1
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->length()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-ge p1, v1, :cond_1

    .line 38
    .line 39
    if-ltz p1, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0, p2, p1}, Lorg/apache/log4j/pattern/NameAbbreviator$PatternAbbreviatorFragment;->abbreviate(Ljava/lang/StringBuffer;I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    return-void
.end method
