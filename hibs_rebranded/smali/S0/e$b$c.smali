.class public final LS0/e$b$c;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/e$b;->g(Lyc/l;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "LY0/e;",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS0/e$b;

.field public final synthetic b:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "LY0/j;",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS0/e$b;Lyc/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS0/e$b;",
            "Lyc/l<",
            "-",
            "LY0/j;",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS0/e$b$c;->a:LS0/e$b;

    .line 2
    .line 3
    iput-object p2, p0, LS0/e$b$c;->b:Lyc/l;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c(LY0/e;)Ljava/lang/Object;
    .locals 1
    .param p1    # LY0/e;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY0/e;",
            ")TT;"
        }
    .end annotation

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e$b$c;->a:LS0/e$b;

    .line 7
    .line 8
    invoke-static {v0}, LS0/e$b;->e(LS0/e$b;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {p1, v0}, LY0/e;->F1(Ljava/lang/String;)LY0/j;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, LS0/e$b$c;->a:LS0/e$b;

    .line 17
    .line 18
    invoke-static {v0, p1}, LS0/e$b;->c(LS0/e$b;LY0/j;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LS0/e$b$c;->b:Lyc/l;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LY0/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS0/e$b$c;->c(LY0/e;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
