.class Lantlr/TreeBlockContext;
.super Lantlr/BlockContext;
.source "SourceFile"


# instance fields
.field protected nextElementIsRoot:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lantlr/BlockContext;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lantlr/TreeBlockContext;->nextElementIsRoot:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public addAlternativeElement(Lantlr/AlternativeElement;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lantlr/BlockContext;->block:Lantlr/AlternativeBlock;

    .line 2
    .line 3
    check-cast v0, Lantlr/TreeElement;

    .line 4
    .line 5
    iget-boolean v1, p0, Lantlr/TreeBlockContext;->nextElementIsRoot:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast p1, Lantlr/GrammarAtom;

    .line 10
    .line 11
    iput-object p1, v0, Lantlr/TreeElement;->root:Lantlr/GrammarAtom;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lantlr/TreeBlockContext;->nextElementIsRoot:Z

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-super {p0, p1}, Lantlr/BlockContext;->addAlternativeElement(Lantlr/AlternativeElement;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method
