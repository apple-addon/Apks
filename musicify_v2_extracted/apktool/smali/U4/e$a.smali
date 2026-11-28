.class public final LU4/e$a;
.super Landroidx/paging/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU4/e;-><init>(LQj/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/Y<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic m:LU4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LU4/e<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LU4/e;Lei/e;Landroidx/paging/W;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LU4/e<",
            "TT;>;",
            "Lei/e;",
            "Landroidx/paging/W<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LU4/e$a;->m:LU4/e;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Landroidx/paging/Y;-><init>(Lei/e;Landroidx/paging/W;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()Lkotlin/Unit;
    .locals 1

    .line 1
    iget-object p0, p0, LU4/e$a;->m:LU4/e;

    .line 2
    .line 3
    iget-object v0, p0, LU4/e;->c:LU4/e$a;

    .line 4
    .line 5
    invoke-virtual {v0}, Landroidx/paging/Y;->c()LT4/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, LU4/e;->d:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
