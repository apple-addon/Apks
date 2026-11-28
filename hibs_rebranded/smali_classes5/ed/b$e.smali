.class public final Led/b$e;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Led/b;-><init>(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/q<",
        "Lcd/m<",
        "*>;",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        "Lyc/l<",
        "-",
        "Ljava/lang/Throwable;",
        "+",
        "Lac/T0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Led/b;


# direct methods
.method public constructor <init>(Led/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Led/b$e;->a:Led/b;

    .line 2
    .line 3
    const/4 p1, 0x3

    .line 4
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcd/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Led/b$e;->c(Lcd/m;Ljava/lang/Object;Ljava/lang/Object;)Lyc/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final c(Lcd/m;Ljava/lang/Object;Ljava/lang/Object;)Lyc/l;
    .locals 0
    .param p1    # Lcd/m;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcd/m<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")",
            "Lyc/l<",
            "Ljava/lang/Throwable;",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance p1, Led/b$e$a;

    .line 2
    .line 3
    iget-object p3, p0, Led/b$e;->a:Led/b;

    .line 4
    .line 5
    invoke-direct {p1, p3, p2}, Led/b$e$a;-><init>(Led/b;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
