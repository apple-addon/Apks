.class Lantlr/RuleSymbol;
.super Lantlr/GrammarSymbol;
.source "SourceFile"


# instance fields
.field access:Ljava/lang/String;

.field block:Lantlr/RuleBlock;

.field comment:Ljava/lang/String;

.field defined:Z

.field references:Lantlr/collections/impl/Vector;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lantlr/GrammarSymbol;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lantlr/collections/impl/Vector;

    .line 5
    .line 6
    invoke-direct {p1}, Lantlr/collections/impl/Vector;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public addReference(Lantlr/RuleRefElement;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getBlock()Lantlr/RuleBlock;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 2
    .line 3
    return-object v0
.end method

.method public getReference(I)Lantlr/RuleRefElement;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lantlr/RuleRefElement;

    .line 8
    .line 9
    return-object p1
.end method

.method public isDefined()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/RuleSymbol;->defined:Z

    .line 2
    .line 3
    return v0
.end method

.method public numReferences()I
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/RuleSymbol;->references:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0}, Lantlr/collections/impl/Vector;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setBlock(Lantlr/RuleBlock;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lantlr/RuleSymbol;->block:Lantlr/RuleBlock;

    .line 2
    .line 3
    return-void
.end method

.method public setDefined()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lantlr/RuleSymbol;->defined:Z

    .line 3
    .line 4
    return-void
.end method
