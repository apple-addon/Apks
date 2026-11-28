.class Lantlr/preprocessor/Option;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected enclosingGrammar:Lantlr/preprocessor/Grammar;

.field protected name:Ljava/lang/String;

.field protected rhs:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lantlr/preprocessor/Grammar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/preprocessor/Option;->name:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lantlr/preprocessor/Option;->rhs:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p0, p3}, Lantlr/preprocessor/Option;->setEnclosingGrammar(Lantlr/preprocessor/Grammar;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getEnclosingGrammar()Lantlr/preprocessor/Grammar;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Option;->enclosingGrammar:Lantlr/preprocessor/Grammar;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Option;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRHS()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/preprocessor/Option;->rhs:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setEnclosingGrammar(Lantlr/preprocessor/Grammar;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Option;->enclosingGrammar:Lantlr/preprocessor/Grammar;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Option;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setRHS(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/preprocessor/Option;->rhs:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    const-string v1, "\t"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lantlr/preprocessor/Option;->name:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    const-string v1, "="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lantlr/preprocessor/Option;->rhs:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method
