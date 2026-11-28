.class Lantlr/Alternative;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected cache:[Lantlr/Lookahead;

.field private doAutoGen:Z

.field protected exceptionSpec:Lantlr/ExceptionSpec;

.field head:Lantlr/AlternativeElement;

.field protected lookaheadDepth:I

.field protected semPred:Ljava/lang/String;

.field protected synPred:Lantlr/SynPredBlock;

.field tail:Lantlr/AlternativeElement;

.field protected treeSpecifier:Lantlr/Token;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/Alternative;->treeSpecifier:Lantlr/Token;

    return-void
.end method

.method public constructor <init>(Lantlr/AlternativeElement;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lantlr/Alternative;->treeSpecifier:Lantlr/Token;

    .line 5
    invoke-virtual {p0, p1}, Lantlr/Alternative;->addElement(Lantlr/AlternativeElement;)V

    return-void
.end method


# virtual methods
.method public addElement(Lantlr/AlternativeElement;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iput-object p1, p0, Lantlr/Alternative;->tail:Lantlr/AlternativeElement;

    .line 6
    .line 7
    iput-object p1, p0, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lantlr/Alternative;->tail:Lantlr/AlternativeElement;

    .line 11
    .line 12
    iput-object p1, v0, Lantlr/AlternativeElement;->next:Lantlr/AlternativeElement;

    .line 13
    .line 14
    iput-object p1, p0, Lantlr/Alternative;->tail:Lantlr/AlternativeElement;

    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public atStart()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Alternative;->head:Lantlr/AlternativeElement;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public getAutoGen()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lantlr/Alternative;->doAutoGen:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lantlr/Alternative;->treeSpecifier:Lantlr/Token;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public getTreeSpecifier()Lantlr/Token;
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/Alternative;->treeSpecifier:Lantlr/Token;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAutoGen(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lantlr/Alternative;->doAutoGen:Z

    .line 2
    .line 3
    return-void
.end method
