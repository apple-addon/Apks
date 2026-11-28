.class public final Lyi/Y$a;
.super Lyi/a0$b;
.source "MusicApp"

# interfaces
.implements Lvi/n$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyi/Y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lyi/a0$b<",
        "TV;>;",
        "Lvi/n$a<",
        "TT;TV;>;"
    }
.end annotation


# instance fields
.field public final k:Lyi/Y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyi/Y<",
            "TT;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyi/Y;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyi/Y<",
            "TT;+TV;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "property"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lyi/a0$b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lyi/Y$a;->k:Lyi/Y;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final g()Lvi/l;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/Y$a;->k:Lyi/Y;

    .line 2
    .line 3
    return-object p0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyi/Y$a;->k:Lyi/Y;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lyi/Y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final w()Lyi/a0;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/Y$a;->k:Lyi/Y;

    .line 2
    .line 3
    return-object p0
.end method
