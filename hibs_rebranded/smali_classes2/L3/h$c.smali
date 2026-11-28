.class public LL3/h$c;
.super LL3/h$b;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LL3/h$b<",
        "Ljava/util/Date;",
        ">;"
    }
.end annotation


# static fields
.field public static final g:LL3/h$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LL3/h$c;

    .line 2
    .line 3
    invoke-direct {v0}, LL3/h$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LL3/h$c;->g:LL3/h$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, Ljava/util/Date;

    invoke-direct {p0, v0}, LL3/h$b;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(LL3/h$c;Ljava/text/DateFormat;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, LL3/h$b;-><init>(LL3/h$b;Ljava/text/DateFormat;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(LG3/g;LG3/d;)LG3/k;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, LL3/h$b;->a(LG3/g;LG3/d;)LG3/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/h$c;->n0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/util/Date;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic m0(Ljava/text/DateFormat;Ljava/lang/String;)LL3/h$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/h$c;->o0(Ljava/text/DateFormat;Ljava/lang/String;)LL3/h$c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public n0(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/util/Date;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, LL3/h$b;->A(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/util/Date;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public o0(Ljava/text/DateFormat;Ljava/lang/String;)LL3/h$c;
    .locals 1

    .line 1
    new-instance v0, LL3/h$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LL3/h$c;-><init>(LL3/h$c;Ljava/text/DateFormat;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
