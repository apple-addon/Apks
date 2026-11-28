.class Lantlr/BlockContext;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field altNum:I

.field block:Lantlr/AlternativeBlock;

.field blockEnd:Lantlr/BlockEndElement;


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
.method public addAlternativeElement(Lantlr/AlternativeElement;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lantlr/Alternative;->addElement(Lantlr/AlternativeElement;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public currentAlt()Lantlr/Alternative;
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 2
    .line 3
    iget-object v0, v0, Lantlr/AlternativeBlock;->alternatives:Lantlr/collections/impl/Vector;

    .line 4
    .line 5
    iget v1, p0, Lantlr/BlockContext;->altNum:I

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lantlr/collections/impl/Vector;->elementAt(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lantlr/Alternative;

    .line 12
    .line 13
    return-object v0
.end method

.method public currentElement()Lantlr/AlternativeElement;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lantlr/BlockContext;->currentAlt()Lantlr/Alternative;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Lantlr/Alternative;->tail:Lantlr/AlternativeElement;

    .line 6
    .line 7
    return-object v0
.end method
