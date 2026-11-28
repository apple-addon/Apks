.class Lantlr/PythonBlockFinishingInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field generatedAnIf:Z

.field generatedSwitch:Z

.field needAnErrorClause:Z

.field postscript:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lantlr/PythonBlockFinishingInfo;->postscript:Ljava/lang/String;

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lantlr/PythonBlockFinishingInfo;->generatedSwitch:Z

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lantlr/PythonBlockFinishingInfo;->needAnErrorClause:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZZZ)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lantlr/PythonBlockFinishingInfo;->postscript:Ljava/lang/String;

    .line 7
    iput-boolean p2, p0, Lantlr/PythonBlockFinishingInfo;->generatedSwitch:Z

    .line 8
    iput-boolean p3, p0, Lantlr/PythonBlockFinishingInfo;->generatedAnIf:Z

    .line 9
    iput-boolean p4, p0, Lantlr/PythonBlockFinishingInfo;->needAnErrorClause:Z

    return-void
.end method
