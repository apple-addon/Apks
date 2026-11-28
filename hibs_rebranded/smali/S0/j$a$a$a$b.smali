.class public final LS0/j$a$a$a$b;
.super LS0/L$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/j$a$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic b:LTc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/l<",
            "Lac/T0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>([Ljava/lang/String;LTc/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "LTc/l<",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p2, p0, LS0/j$a$a$a$b;->b:LTc/l;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LS0/L$c;-><init>([Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/util/Set;)V
    .locals 1
    .param p1    # Ljava/util/Set;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "tables"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LS0/j$a$a$a$b;->b:LTc/l;

    .line 7
    .line 8
    sget-object v0, Lac/T0;->a:Lac/T0;

    .line 9
    .line 10
    invoke-interface {p1, v0}, LTc/G;->q(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    return-void
.end method
