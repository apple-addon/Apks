.class public final Led/b$a$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Led/b$a;->a(Lac/T0;Lyc/l;)V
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
.field public final synthetic a:Led/b;

.field public final synthetic b:Led/b$a;


# direct methods
.method public constructor <init>(Led/b;Led/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Led/b$a$a;->a:Led/b;

    .line 2
    .line 3
    iput-object p2, p0, Led/b$a$a;->b:Led/b$a;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Led/b$a$a;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Lac/T0;->a:Lac/T0;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 2
    iget-object p1, p0, Led/b$a$a;->a:Led/b;

    iget-object v0, p0, Led/b$a$a;->b:Led/b$a;

    iget-object v0, v0, Led/b$a;->b:Ljava/lang/Object;

    invoke-virtual {p1, v0}, Led/b;->g(Ljava/lang/Object;)V

    return-void
.end method
