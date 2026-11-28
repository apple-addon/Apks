.class public final LZc/L$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZc/L;->a(Lyc/l;Ljava/lang/Object;Ljc/g;)Lyc/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "Ljava/lang/Throwable;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "TE;",
            "Lac/T0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field public final synthetic c:Ljc/g;


# direct methods
.method public constructor <init>(Lyc/l;Ljava/lang/Object;Ljc/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/l<",
            "-TE;",
            "Lac/T0;",
            ">;TE;",
            "Ljc/g;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LZc/L$a;->a:Lyc/l;

    .line 2
    .line 3
    iput-object p2, p0, LZc/L$a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LZc/L$a;->c:Ljc/g;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, LZc/L$a;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Lac/T0;->a:Lac/T0;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 2
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 2
    iget-object p1, p0, LZc/L$a;->a:Lyc/l;

    iget-object v0, p0, LZc/L$a;->b:Ljava/lang/Object;

    iget-object v1, p0, LZc/L$a;->c:Ljc/g;

    invoke-static {p1, v0, v1}, LZc/L;->b(Lyc/l;Ljava/lang/Object;Ljc/g;)V

    return-void
.end method
