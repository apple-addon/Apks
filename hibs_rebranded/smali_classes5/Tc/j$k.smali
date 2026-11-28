.class public final LTc/j$k;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTc/j;-><init>(ILyc/l;)V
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
.field public final synthetic a:LTc/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/j<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LTc/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/j<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LTc/j$k;->a:LTc/j;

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
    invoke-virtual {p0, p1, p2, p3}, LTc/j$k;->c(Lcd/m;Ljava/lang/Object;Ljava/lang/Object;)Lyc/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final c(Lcd/m;Ljava/lang/Object;Ljava/lang/Object;)Lyc/l;
    .locals 1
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
    new-instance p2, LTc/j$k$a;

    .line 2
    .line 3
    iget-object v0, p0, LTc/j$k;->a:LTc/j;

    .line 4
    .line 5
    invoke-direct {p2, p3, v0, p1}, LTc/j$k$a;-><init>(Ljava/lang/Object;LTc/j;Lcd/m;)V

    .line 6
    .line 7
    .line 8
    return-object p2
.end method
