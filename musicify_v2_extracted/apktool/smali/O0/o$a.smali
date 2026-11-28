.class public final LO0/o$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO0/o;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lm1/y0$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:LO0/o;


# direct methods
.method public constructor <init>(Lm1/y0;LO0/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/o$a;->a:Lm1/y0;

    .line 2
    .line 3
    iput-object p2, p0, LO0/o$a;->b:LO0/o;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, LO0/o$a;->b:LO0/o;

    .line 4
    .line 5
    iget v0, v0, LO0/o;->L:F

    .line 6
    .line 7
    iget-object p0, p0, LO0/o$a;->a:Lm1/y0;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1, p0, v1, v1, v0}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method
