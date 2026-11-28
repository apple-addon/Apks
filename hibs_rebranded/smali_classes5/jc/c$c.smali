.class public final Ljc/c$c;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ljc/c;->writeReplace()Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/p<",
        "Lac/T0;",
        "Ljc/g$b;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:[Ljc/g;

.field public final synthetic b:Lzc/l0$f;


# direct methods
.method public constructor <init>([Ljc/g;Lzc/l0$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ljc/c$c;->a:[Ljc/g;

    .line 2
    .line 3
    iput-object p2, p0, Ljc/c$c;->b:Lzc/l0$f;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c(Lac/T0;Ljc/g$b;)V
    .locals 3
    .param p1    # Lac/T0;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/g$b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "<anonymous parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "element"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Ljc/c$c;->a:[Ljc/g;

    .line 12
    .line 13
    iget-object v0, p0, Ljc/c$c;->b:Lzc/l0$f;

    .line 14
    .line 15
    iget v1, v0, Lzc/l0$f;->a:I

    .line 16
    .line 17
    add-int/lit8 v2, v1, 0x1

    .line 18
    .line 19
    iput v2, v0, Lzc/l0$f;->a:I

    .line 20
    .line 21
    aput-object p2, p1, v1

    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lac/T0;

    .line 2
    .line 3
    check-cast p2, Ljc/g$b;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ljc/c$c;->c(Lac/T0;Ljc/g$b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 9
    .line 10
    return-object p1
.end method
