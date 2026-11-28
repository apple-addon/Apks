.class public final LT3/k;
.super LS3/c$a;
.source "SourceFile"


# static fields
.field public static final a:LT3/k;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LT3/k;

    .line 2
    .line 3
    invoke-direct {v0}, LT3/k;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LT3/k;->a:LT3/k;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LS3/c$a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(LI3/i;LG3/j;)LS3/c$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .line 1
    sget-object p1, LS3/c$b;->c:LS3/c$b;

    .line 2
    .line 3
    return-object p1
.end method

.method public b(LI3/i;LG3/j;Ljava/lang/String;)LS3/c$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "Ljava/lang/String;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .line 1
    sget-object p1, LS3/c$b;->a:LS3/c$b;

    .line 2
    .line 3
    return-object p1
.end method

.method public c(LI3/i;LG3/j;LG3/j;)LS3/c$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LG3/j;",
            "LG3/j;",
            ")",
            "LS3/c$b;"
        }
    .end annotation

    .line 1
    sget-object p1, LS3/c$b;->a:LS3/c$b;

    .line 2
    .line 3
    return-object p1
.end method
