.class public abstract Lantlr/FileLineFormatter;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static formatter:Lantlr/FileLineFormatter;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lantlr/DefaultFileLineFormatter;

    .line 2
    .line 3
    invoke-direct {v0}, Lantlr/DefaultFileLineFormatter;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lantlr/FileLineFormatter;->formatter:Lantlr/FileLineFormatter;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getFormatter()Lantlr/FileLineFormatter;
    .locals 1

    .line 1
    sget-object v0, Lantlr/FileLineFormatter;->formatter:Lantlr/FileLineFormatter;

    .line 2
    .line 3
    return-object v0
.end method

.method public static setFormatter(Lantlr/FileLineFormatter;)V
    .locals 0

    .line 1
    sput-object p0, Lantlr/FileLineFormatter;->formatter:Lantlr/FileLineFormatter;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public abstract getFormatString(Ljava/lang/String;II)Ljava/lang/String;
.end method
