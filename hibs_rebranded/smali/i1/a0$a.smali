.class public final Li1/a0$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Li1/a0;->d(Li1/T;Ljava/lang/String;Lh1/L;)Lh1/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/a<",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lh1/L;

.field public final synthetic b:Li1/T;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Li1/q;


# direct methods
.method public constructor <init>(Lh1/L;Li1/T;Ljava/lang/String;Li1/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li1/a0$a;->a:Lh1/L;

    .line 2
    .line 3
    iput-object p2, p0, Li1/a0$a;->b:Li1/T;

    .line 4
    .line 5
    iput-object p3, p0, Li1/a0$a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Li1/a0$a;->d:Li1/q;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Li1/a0$a;->invoke()V

    sget-object v0, Lac/T0;->a:Lac/T0;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Li1/a0$a;->a:Lh1/L;

    invoke-static {v0}, Lcc/u;->k(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 3
    new-instance v1, Li1/C;

    iget-object v2, p0, Li1/a0$a;->b:Li1/T;

    iget-object v3, p0, Li1/a0$a;->c:Ljava/lang/String;

    sget-object v4, Lh1/k;->b:Lh1/k;

    invoke-direct {v1, v2, v3, v4, v0}, Li1/C;-><init>(Li1/T;Ljava/lang/String;Lh1/k;Ljava/util/List;)V

    .line 4
    new-instance v0, Ls1/d;

    iget-object v2, p0, Li1/a0$a;->d:Li1/q;

    invoke-direct {v0, v1, v2}, Ls1/d;-><init>(Li1/C;Li1/q;)V

    invoke-virtual {v0}, Ls1/d;->run()V

    return-void
.end method
