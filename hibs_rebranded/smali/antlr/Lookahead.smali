.class public Lantlr/Lookahead;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field cycle:Ljava/lang/String;

.field epsilonDepth:Lantlr/collections/impl/BitSet;

.field fset:Lantlr/collections/impl/BitSet;

.field hasEpsilon:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 3
    new-instance v0, Lantlr/collections/impl/BitSet;

    invoke-direct {v0}, Lantlr/collections/impl/BitSet;-><init>()V

    iput-object v0, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    return-void
.end method

.method public constructor <init>(Lantlr/collections/impl/BitSet;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 6
    iput-object p1, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Lantlr/Lookahead;-><init>()V

    .line 8
    iput-object p1, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    return-void
.end method

.method public static of(I)Lantlr/Lookahead;
    .locals 2

    .line 1
    new-instance v0, Lantlr/Lookahead;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/Lookahead;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 7
    .line 8
    invoke-virtual {v1, p0}, Lantlr/collections/impl/BitSet;->add(I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lantlr/Lookahead;

    .line 6
    .line 7
    iget-object v1, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 8
    .line 9
    invoke-virtual {v1}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lantlr/collections/impl/BitSet;

    .line 14
    .line 15
    iput-object v1, v0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 16
    .line 17
    iget-object v1, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v1, v0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v1, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lantlr/collections/impl/BitSet;

    .line 30
    .line 31
    iput-object v1, v0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    :cond_0
    return-object v0

    .line 34
    :catch_0
    new-instance v0, Ljava/lang/InternalError;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/InternalError;-><init>()V

    .line 37
    .line 38
    .line 39
    throw v0
.end method

.method public combineWith(Lantlr/Lookahead;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p1}, Lantlr/Lookahead;->containsEpsilon()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v1, p1, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    .line 23
    .line 24
    if-eqz v1, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lantlr/collections/impl/BitSet;->orInPlace(Lantlr/collections/impl/BitSet;)V

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    iget-object v0, p1, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->clone()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Lantlr/collections/impl/BitSet;

    .line 39
    .line 40
    iput-object v0, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    .line 41
    .line 42
    :cond_3
    :goto_0
    iget-object v0, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 43
    .line 44
    iget-object p1, p1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 45
    .line 46
    invoke-virtual {v0, p1}, Lantlr/collections/impl/BitSet;->orInPlace(Lantlr/collections/impl/BitSet;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public containsEpsilon()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 2
    .line 3
    return v0
.end method

.method public intersection(Lantlr/Lookahead;)Lantlr/Lookahead;
    .locals 3

    .line 1
    new-instance v0, Lantlr/Lookahead;

    .line 2
    .line 3
    iget-object v1, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 4
    .line 5
    iget-object v2, p1, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lantlr/collections/impl/BitSet;->and(Lantlr/collections/impl/BitSet;)Lantlr/collections/impl/BitSet;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lantlr/Lookahead;-><init>(Lantlr/collections/impl/BitSet;)V

    .line 12
    .line 13
    .line 14
    iget-boolean v1, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-boolean p1, p1, Lantlr/Lookahead;->hasEpsilon:Z

    .line 19
    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lantlr/Lookahead;->setEpsilon()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-object v0
.end method

.method public nil()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/BitSet;->nil()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-boolean v0, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public resetEpsilon()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 3
    .line 4
    return-void
.end method

.method public setEpsilon()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lantlr/Lookahead;->hasEpsilon:Z

    .line 3
    .line 4
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    const-string v1, ","

    invoke-virtual {v0, v1}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-virtual {p0}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result v2

    const-string v3, ""

    if-eqz v2, :cond_0

    .line 3
    const-string v2, "+<epsilon>"

    goto :goto_0

    :cond_0
    move-object v2, v3

    .line 4
    :goto_0
    iget-object v4, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    if-eqz v4, :cond_1

    .line 5
    new-instance v4, Ljava/lang/StringBuffer;

    const-string v5, "; FOLLOW("

    invoke-direct {v4, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v5, ")"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v4}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_1
    move-object v4, v3

    .line 6
    :goto_1
    iget-object v5, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    if-eqz v5, :cond_2

    .line 7
    new-instance v3, Ljava/lang/StringBuffer;

    const-string v5, "; depths="

    invoke-direct {v3, v5}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    invoke-virtual {v5, v1}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v3}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v3

    .line 8
    :cond_2
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public toString(Ljava/lang/String;Lantlr/CharFormatter;)Ljava/lang/String;
    .locals 4

    .line 9
    iget-object v0, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0, p1, p2}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;Lantlr/CharFormatter;)Ljava/lang/String;

    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lantlr/Lookahead;->containsEpsilon()Z

    move-result p2

    const-string v0, ""

    if-eqz p2, :cond_0

    .line 11
    const-string p2, "+<epsilon>"

    goto :goto_0

    :cond_0
    move-object p2, v0

    .line 12
    :goto_0
    iget-object v1, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    if-eqz v1, :cond_1

    .line 13
    new-instance v1, Ljava/lang/StringBuffer;

    const-string v2, "; FOLLOW("

    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v0

    .line 14
    :goto_1
    iget-object v2, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    if-eqz v2, :cond_2

    .line 15
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v2, "; depths="

    invoke-direct {v0, v2}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    const-string v3, ","

    invoke-virtual {v2, v3}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 16
    :cond_2
    new-instance v2, Ljava/lang/StringBuffer;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljava/lang/String;Lantlr/CharFormatter;Lantlr/Grammar;)Ljava/lang/String;
    .locals 1

    .line 17
    instance-of v0, p3, Lantlr/LexerGrammar;

    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {p0, p1, p2}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/CharFormatter;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 19
    :cond_0
    iget-object p2, p3, Lantlr/Grammar;->tokenManager:Lantlr/TokenManager;

    invoke-interface {p2}, Lantlr/TokenManager;->getVocabulary()Lantlr/collections/impl/Vector;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lantlr/Lookahead;->toString(Ljava/lang/String;Lantlr/collections/impl/Vector;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljava/lang/String;Lantlr/collections/impl/Vector;)Ljava/lang/String;
    .locals 3

    .line 20
    iget-object v0, p0, Lantlr/Lookahead;->fset:Lantlr/collections/impl/BitSet;

    invoke-virtual {v0, p1, p2}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;Lantlr/collections/impl/Vector;)Ljava/lang/String;

    move-result-object p1

    .line 21
    iget-object p2, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    const-string v0, ""

    if-eqz p2, :cond_0

    .line 22
    new-instance p2, Ljava/lang/StringBuffer;

    const-string v1, "; FOLLOW("

    invoke-direct {p2, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lantlr/Lookahead;->cycle:Ljava/lang/String;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    const-string v1, ")"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    move-object p2, v0

    .line 23
    :goto_0
    iget-object v1, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    if-eqz v1, :cond_1

    .line 24
    new-instance v0, Ljava/lang/StringBuffer;

    const-string v1, "; depths="

    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lantlr/Lookahead;->epsilonDepth:Lantlr/collections/impl/BitSet;

    const-string v2, ","

    invoke-virtual {v1, v2}, Lantlr/collections/impl/BitSet;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    .line 25
    :cond_1
    new-instance v1, Ljava/lang/StringBuffer;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
