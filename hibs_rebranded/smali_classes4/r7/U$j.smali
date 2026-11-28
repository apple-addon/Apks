.class public Lr7/U$j;
.super Lr7/U$q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "j"
.end annotation


# instance fields
.field public b:Lr7/U$n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr7/U$n<",
            "Lr7/G;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILr7/U$n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lr7/U$n<",
            "Lr7/G;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lr7/U$q;-><init>(I)V

    .line 2
    .line 3
    .line 4
    if-lez p1, :cond_0

    .line 5
    .line 6
    iput-object p2, p0, Lr7/U$j;->b:Lr7/U$n;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 10
    .line 11
    const-string p2, "length should be > 0"

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p1
.end method


# virtual methods
.method public a(Lr7/I;Lr7/G;)Lr7/U$q;
    .locals 1

    .line 1
    iget-object p1, p0, Lr7/U$j;->b:Lr7/U$n;

    .line 2
    .line 3
    iget v0, p0, Lr7/U$q;->a:I

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Lr7/G;->i(I)Lr7/G;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-interface {p1, p2}, Lr7/U$n;->a(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method
