.class public final Landroidx/work/impl/a$b;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/a;->k([Li1/w;)Lyc/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/t<",
        "Landroid/content/Context;",
        "Landroidx/work/a;",
        "Lu1/c;",
        "Landroidx/work/impl/WorkDatabase;",
        "Lp1/n;",
        "Li1/u;",
        "Ljava/util/List<",
        "+",
        "Li1/w;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:[Li1/w;


# direct methods
.method public constructor <init>([Li1/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/work/impl/a$b;->a:[Li1/w;

    .line 2
    .line 3
    const/4 p1, 0x6

    .line 4
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final c(Landroid/content/Context;Landroidx/work/a;Lu1/c;Landroidx/work/impl/WorkDatabase;Lp1/n;Li1/u;)Ljava/util/List;
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroidx/work/a;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lu1/c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Landroidx/work/impl/WorkDatabase;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Lp1/n;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Li1/u;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/work/a;",
            "Lu1/c;",
            "Landroidx/work/impl/WorkDatabase;",
            "Lp1/n;",
            "Li1/u;",
            ")",
            "Ljava/util/List<",
            "Li1/w;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "<anonymous parameter 0>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "<anonymous parameter 1>"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 2>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "<anonymous parameter 3>"

    .line 17
    .line 18
    invoke-static {p4, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p1, "<anonymous parameter 4>"

    .line 22
    .line 23
    invoke-static {p5, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p1, "<anonymous parameter 5>"

    .line 27
    .line 28
    invoke-static {p6, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Landroidx/work/impl/a$b;->a:[Li1/w;

    .line 32
    .line 33
    invoke-static {p1}, Lcc/l;->kz([Ljava/lang/Object;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1
.end method

.method public bridge synthetic y(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/content/Context;

    .line 2
    .line 3
    check-cast p2, Landroidx/work/a;

    .line 4
    .line 5
    check-cast p3, Lu1/c;

    .line 6
    .line 7
    check-cast p4, Landroidx/work/impl/WorkDatabase;

    .line 8
    .line 9
    check-cast p5, Lp1/n;

    .line 10
    .line 11
    check-cast p6, Li1/u;

    .line 12
    .line 13
    invoke-virtual/range {p0 .. p6}, Landroidx/work/impl/a$b;->c(Landroid/content/Context;Landroidx/work/a;Lu1/c;Landroidx/work/impl/WorkDatabase;Lp1/n;Li1/u;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
