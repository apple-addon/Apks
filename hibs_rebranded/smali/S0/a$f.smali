.class public final LS0/a$f;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/a;->d([Ljava/lang/String;[[Ljava/lang/String;)[[I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "Ljava/util/List<",
        "+",
        "LS0/a$a;",
        ">;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lzc/l0$h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzc/l0$h<",
            "LS0/a$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lzc/l0$h;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzc/l0$h<",
            "LS0/a$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS0/a$f;->a:Lzc/l0$h;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final c(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LS0/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LS0/a$c;->d:LS0/a$c$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LS0/a$c$a;->a(Ljava/util/List;)LS0/a$c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, LS0/a$f;->a:Lzc/l0$h;

    .line 13
    .line 14
    iget-object v0, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, LS0/a$c;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LS0/a$c;->b(LS0/a$c;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-gez v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, LS0/a$f;->a:Lzc/l0$h;

    .line 25
    .line 26
    iput-object p1, v0, Lzc/l0$h;->a:Ljava/lang/Object;

    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS0/a$f;->c(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 7
    .line 8
    return-object p1
.end method
