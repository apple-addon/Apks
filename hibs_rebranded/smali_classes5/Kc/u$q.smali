.class public final LKc/u$q;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LKc/u;->j2(LKc/m;Lyc/l;)LKc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "TT;",
            "Lac/T0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyc/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/l<",
            "-TT;",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LKc/u$q;->a:Lyc/l;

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
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKc/u$q;->a:Lyc/l;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-object p1
.end method
