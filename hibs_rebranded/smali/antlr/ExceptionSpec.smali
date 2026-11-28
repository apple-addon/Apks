.class Lantlr/ExceptionSpec;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected handlers:Lantlr/collections/impl/Vector;

.field protected label:Lantlr/Token;


# direct methods
.method public constructor <init>(Lantlr/Token;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/ExceptionSpec;->label:Lantlr/Token;

    .line 5
    .line 6
    new-instance p1, Lantlr/collections/impl/Vector;

    .line 7
    .line 8
    invoke-direct {p1}, Lantlr/collections/impl/Vector;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lantlr/ExceptionSpec;->handlers:Lantlr/collections/impl/Vector;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public addHandler(Lantlr/ExceptionHandler;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lantlr/ExceptionSpec;->handlers:Lantlr/collections/impl/Vector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lantlr/collections/impl/Vector;->appendElement(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
