.class public final LTc/h$b;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTc/h;->b(LTc/F;ILRc/V;)LTc/d;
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
.field public final synthetic a:LTc/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTc/F<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LTc/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/F<",
            "+TE;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LTc/h$b;->a:LTc/F;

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
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, LTc/h$b;->invoke(Ljava/lang/Throwable;)V

    sget-object p1, Lac/T0;->a:Lac/T0;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .line 2
    iget-object v0, p0, LTc/h$b;->a:LTc/F;

    invoke-static {v0, p1}, LTc/r;->b(LTc/F;Ljava/lang/Throwable;)V

    return-void
.end method
