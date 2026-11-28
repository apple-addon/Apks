.class public LY3/y$e;
.super LY3/y$b;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY3/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/y$b<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final f:LY3/y$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY3/y$e;

    .line 2
    .line 3
    invoke-direct {v0}, LY3/y$e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY3/y$e;->f:LY3/y$e;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/l$b;->a:Lcom/fasterxml/jackson/core/l$b;

    .line 2
    .line 3
    const-string v1, "integer"

    .line 4
    .line 5
    const-class v2, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-direct {p0, v2, v0, v1}, LY3/y$b;-><init>(Ljava/lang/Class;Lcom/fasterxml/jackson/core/l$b;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/i;->r3(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
