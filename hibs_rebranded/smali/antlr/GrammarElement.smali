.class abstract Lantlr/GrammarElement;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final AUTO_GEN_BANG:I = 0x3

.field public static final AUTO_GEN_CARET:I = 0x2

.field public static final AUTO_GEN_NONE:I = 0x1


# instance fields
.field protected column:I

.field protected grammar:Lantlr/Grammar;

.field protected line:I


# direct methods
.method public constructor <init>(Lantlr/Grammar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    const/4 p1, -0x1

    .line 3
    iput p1, p0, Lantlr/GrammarElement;->line:I

    .line 4
    iput p1, p0, Lantlr/GrammarElement;->column:I

    return-void
.end method

.method public constructor <init>(Lantlr/Grammar;Lantlr/Token;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lantlr/GrammarElement;->grammar:Lantlr/Grammar;

    .line 7
    invoke-virtual {p2}, Lantlr/Token;->getLine()I

    move-result p1

    iput p1, p0, Lantlr/GrammarElement;->line:I

    .line 8
    invoke-virtual {p2}, Lantlr/Token;->getColumn()I

    move-result p1

    iput p1, p0, Lantlr/GrammarElement;->column:I

    return-void
.end method


# virtual methods
.method public generate()V
    .locals 0

    return-void
.end method

.method public getColumn()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/GrammarElement;->column:I

    .line 2
    .line 3
    return v0
.end method

.method public getLine()I
    .locals 1

    .line 1
    iget v0, p0, Lantlr/GrammarElement;->line:I

    .line 2
    .line 3
    return v0
.end method

.method public look(I)Lantlr/Lookahead;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public abstract toString()Ljava/lang/String;
.end method
