.class public Lcom/fasterxml/jackson/core/r;
.super LA3/b;
.source "SourceFile"


# static fields
.field public static final d:[I

.field public static final e:LA3/m;

.field public static final f:LA3/m;

.field public static final g:Lcom/fasterxml/jackson/core/r;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    invoke-static {}, LA3/b;->c()[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/fasterxml/jackson/core/r;->d:[I

    .line 6
    .line 7
    new-instance v0, LA3/m;

    .line 8
    .line 9
    const-string v1, "\\u2028"

    .line 10
    .line 11
    invoke-direct {v0, v1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/fasterxml/jackson/core/r;->e:LA3/m;

    .line 15
    .line 16
    new-instance v0, LA3/m;

    .line 17
    .line 18
    const-string v1, "\\u2029"

    .line 19
    .line 20
    invoke-direct {v0, v1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/fasterxml/jackson/core/r;->f:LA3/m;

    .line 24
    .line 25
    new-instance v0, Lcom/fasterxml/jackson/core/r;

    .line 26
    .line 27
    invoke-direct {v0}, Lcom/fasterxml/jackson/core/r;-><init>()V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lcom/fasterxml/jackson/core/r;->g:Lcom/fasterxml/jackson/core/r;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LA3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static d()Lcom/fasterxml/jackson/core/r;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/r;->g:Lcom/fasterxml/jackson/core/r;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a()[I
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/r;->d:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public b(I)Lcom/fasterxml/jackson/core/u;
    .locals 1

    .line 1
    const/16 v0, 0x2028

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x2029

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return-object p1

    .line 11
    :cond_0
    sget-object p1, Lcom/fasterxml/jackson/core/r;->f:LA3/m;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_1
    sget-object p1, Lcom/fasterxml/jackson/core/r;->e:LA3/m;

    .line 15
    .line 16
    return-object p1
.end method
