.class public final Ln1/f$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln1/f$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LWc/j;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ln1/d;

.field public final synthetic b:Lr1/w;


# direct methods
.method public constructor <init>(Ln1/d;Lr1/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ln1/f$a$a;->a:Ln1/d;

    .line 2
    .line 3
    iput-object p2, p0, Ln1/f$a$a;->b:Lr1/w;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ln1/b;Ljc/d;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ln1/b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln1/b;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object p2, p0, Ln1/f$a$a;->a:Ln1/d;

    .line 2
    .line 3
    iget-object v0, p0, Ln1/f$a$a;->b:Lr1/w;

    .line 4
    .line 5
    invoke-interface {p2, v0, p1}, Ln1/d;->b(Lr1/w;Ln1/b;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 9
    .line 10
    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljc/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ln1/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Ln1/f$a$a;->a(Ln1/b;Ljc/d;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
