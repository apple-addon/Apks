.class public Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/header/LinkHeader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "LinkHeaderBuilder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;",
        "V:",
        "Lcom/sun/jersey/core/header/LinkHeader;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field protected parameters:Ljavax/ws/rs/core/MultivaluedMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/ws/rs/core/MultivaluedMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected rels:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected type:Ljavax/ws/rs/core/MediaType;

.field protected uri:Ljava/net/URI;


# direct methods
.method public constructor <init>(Ljava/net/URI;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->uri:Ljava/net/URI;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public build()Lcom/sun/jersey/core/header/LinkHeader;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/header/LinkHeader;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/header/LinkHeader;-><init>(Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public op(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "op"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->parameter(Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public parameter(Ljava/lang/String;Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "rel"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p2}, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rel(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const-string v0, "type"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-static {p2}, Ljavax/ws/rs/core/MediaType;->valueOf(Ljava/lang/String;)Ljavax/ws/rs/core/MediaType;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 32
    .line 33
    if-nez v0, :cond_2

    .line 34
    .line 35
    new-instance v0, Lcom/sun/jersey/core/util/MultivaluedMapImpl;

    .line 36
    .line 37
    invoke-direct {v0}, Lcom/sun/jersey/core/util/MultivaluedMapImpl;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->parameters:Ljavax/ws/rs/core/MultivaluedMap;

    .line 43
    .line 44
    invoke-interface {v0, p1, p2}, Ljavax/ws/rs/core/MultivaluedMap;->add(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-object p0
.end method

.method public rel(Ljava/lang/String;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v0}, Ljava/util/Set;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, 0x1

    .line 29
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    .line 32
    .line 33
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    new-instance v0, Ljava/util/HashSet;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    .line 42
    .line 43
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    .line 47
    .line 48
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object v0, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->rels:Ljava/util/Set;

    .line 53
    .line 54
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    :goto_0
    return-object p0

    .line 58
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    const-string v0, "rel parameter cannot an empty string or just white space"

    .line 61
    .line 62
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1

    .line 66
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    const-string v0, "rel parameter cannot be null"

    .line 69
    .line 70
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p1
.end method

.method public type(Ljavax/ws/rs/core/MediaType;)Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljavax/ws/rs/core/MediaType;",
            ")TT;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/header/LinkHeader$LinkHeaderBuilder;->type:Ljavax/ws/rs/core/MediaType;

    .line 2
    .line 3
    return-object p0
.end method
