.class public final LUf/E$a;
.super LUf/C$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LUf/C$a<",
        "TE;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, LUf/C$a;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)LUf/C$b;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public final g()LUf/l0;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LUf/C$a;->c:Z

    .line 3
    .line 4
    iget-object v0, p0, LUf/C$a;->a:[Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, LUf/C$a;->b:I

    .line 7
    .line 8
    invoke-static {p0, v0}, LUf/E;->s(I[Ljava/lang/Object;)LUf/l0;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
