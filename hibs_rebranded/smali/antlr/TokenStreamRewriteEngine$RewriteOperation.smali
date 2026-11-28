.class Lantlr/TokenStreamRewriteEngine$RewriteOperation;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lantlr/TokenStreamRewriteEngine;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RewriteOperation"
.end annotation


# instance fields
.field protected index:I

.field protected text:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lantlr/TokenStreamRewriteEngine$RewriteOperation;->index:I

    .line 5
    .line 6
    iput-object p2, p0, Lantlr/TokenStreamRewriteEngine$RewriteOperation;->text:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public execute(Ljava/lang/StringBuffer;)I
    .locals 0

    .line 1
    iget p1, p0, Lantlr/TokenStreamRewriteEngine$RewriteOperation;->index:I

    .line 2
    .line 3
    return p1
.end method
