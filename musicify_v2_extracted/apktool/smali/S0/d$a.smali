.class public final LS0/d$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/d;-><init>(LS0/f;Loi/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "LV0/I;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS0/d;


# direct methods
.method public constructor <init>(LS0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS0/d$a;->a:LS0/d;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LS0/d$a;->a:LS0/d;

    .line 2
    .line 3
    iget-object v0, p0, LS0/d;->Q:LS0/t;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LS0/t;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, LS0/d;->Q:LS0/t;

    .line 13
    .line 14
    :cond_0
    iget-object v1, v0, LS0/t;->b:LV0/I;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Lo1/q0;->getGraphicsContext()LV0/I;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0}, LS0/t;->d()V

    .line 27
    .line 28
    .line 29
    iput-object p0, v0, LS0/t;->b:LV0/I;

    .line 30
    .line 31
    :cond_1
    return-object v0
.end method
