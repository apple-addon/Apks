.class public LY3/w;
.super LY3/M;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LY3/M<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final c:LY3/w;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY3/w;

    .line 2
    .line 3
    invoke-direct {v0}, LY3/w;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY3/w;->c:LY3/w;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0, v0}, LY3/M;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LG3/E;Ljava/lang/reflect/Type;)LG3/m;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const-string p1, "null"

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LY3/M;->g(Ljava/lang/String;)LV3/v;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public acceptJsonFormatVisitor(LQ3/g;LG3/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, LQ3/g;->d(LG3/j;)LQ3/j;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/i;LG3/E;LS3/h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/i;->n3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
