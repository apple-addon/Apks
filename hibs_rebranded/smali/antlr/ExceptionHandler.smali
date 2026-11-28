.class Lantlr/ExceptionHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field protected action:Lantlr/Token;

.field protected exceptionTypeAndName:Lantlr/Token;


# direct methods
.method public constructor <init>(Lantlr/Token;Lantlr/Token;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lantlr/ExceptionHandler;->exceptionTypeAndName:Lantlr/Token;

    .line 5
    .line 6
    iput-object p2, p0, Lantlr/ExceptionHandler;->action:Lantlr/Token;

    .line 7
    .line 8
    return-void
.end method
