.class public final LKc/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKc/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LKc/m<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LKc/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/m<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Z

.field public final c:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "TT;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKc/m;ZLyc/l;)V
    .locals 1
    .param p1    # LKc/m;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/m<",
            "+TT;>;Z",
            "Lyc/l<",
            "-TT;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "sequence"

    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "predicate"

    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LKc/h;->a:LKc/m;

    .line 4
    iput-boolean p2, p0, LKc/h;->b:Z

    .line 5
    iput-object p3, p0, LKc/h;->c:Lyc/l;

    return-void
.end method

.method public synthetic constructor <init>(LKc/m;ZLyc/l;ILzc/w;)V
    .locals 0

    .line 6
    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p2, 0x1

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3}, LKc/h;-><init>(LKc/m;ZLyc/l;)V

    return-void
.end method

.method public static final synthetic c(LKc/h;)Lyc/l;
    .locals 0

    .line 1
    iget-object p0, p0, LKc/h;->c:Lyc/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LKc/h;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LKc/h;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic e(LKc/h;)LKc/m;
    .locals 0

    .line 1
    iget-object p0, p0, LKc/h;->a:LKc/m;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LKc/h$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKc/h$a;-><init>(LKc/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
