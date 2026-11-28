.class public final LUf/S$a$a;
.super LUf/y0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUf/S$a;->listIterator(I)Ljava/util/ListIterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/y0<",
        "TF;TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic b:LUf/S$a;


# direct methods
.method public constructor <init>(LUf/S$a;Ljava/util/ListIterator;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/S$a$a;->b:LUf/S$a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LUf/x0;-><init>(Ljava/util/Iterator;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TF;)TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/S$a$a;->b:LUf/S$a;

    .line 2
    .line 3
    iget-object p0, p0, LUf/S$a;->b:LTf/e;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LTf/e;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
