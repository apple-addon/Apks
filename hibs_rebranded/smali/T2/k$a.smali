.class public LT2/k$a;
.super Lk3/f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT2/k;-><init>(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk3/f<",
        "LT2/k$b<",
        "TA;>;TB;>;"
    }
.end annotation


# instance fields
.field public final synthetic e:LT2/k;


# direct methods
.method public constructor <init>(LT2/k;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LT2/k$a;->e:LT2/k;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lk3/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LT2/k$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LT2/k$a;->q(LT2/k$b;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public q(LT2/k$b;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT2/k$b<",
            "TA;>;TB;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LT2/k$b;->c()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
