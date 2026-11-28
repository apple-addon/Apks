.class final Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/api/uri/UriTemplateParser$CharacterIterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/uri/UriTemplateParser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "StringCharacterIterator"
.end annotation


# instance fields
.field private pos:I

.field private s:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->s:Ljava/lang/String;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->pos:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->pos:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->s:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public next()C
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->s:Ljava/lang/String;

    .line 8
    .line 9
    iget v1, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->pos:I

    .line 10
    .line 11
    add-int/lit8 v2, v1, 0x1

    .line 12
    .line 13
    iput v2, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->pos:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public peek()C
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->s:Ljava/lang/String;

    .line 8
    .line 9
    iget v1, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->pos:I

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public pos()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/sun/jersey/api/uri/UriTemplateParser$StringCharacterIterator;->pos:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 9
    .line 10
    const-string v1, "Iterator not used yet."

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw v0
.end method
