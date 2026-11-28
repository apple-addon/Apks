.class public abstract LO3/y;
.super LG3/b;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final a:LO3/y;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LO3/y$a;

    .line 2
    .line 3
    invoke-direct {v0}, LO3/y$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO3/y;->a:LO3/y;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LG3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    invoke-static {}, Lcom/fasterxml/jackson/core/B;->k()Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
