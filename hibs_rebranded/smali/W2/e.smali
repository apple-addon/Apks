.class public LW2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LM2/g<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final a:LM2/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/g<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LW2/e;

    .line 2
    .line 3
    invoke-direct {v0}, LW2/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LW2/e;->a:LM2/g;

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

.method public static a()LW2/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "LW2/e<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, LW2/e;->a:LM2/g;

    .line 2
    .line 3
    check-cast v0, LW2/e;

    .line 4
    .line 5
    return-object v0
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public transform(LO2/l;II)LO2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "TT;>;II)",
            "LO2/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    return-object p1
.end method
