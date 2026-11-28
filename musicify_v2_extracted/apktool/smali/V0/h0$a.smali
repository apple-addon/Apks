.class public final LV0/h0$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV0/h0;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;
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

.field public final synthetic b:LV0/h0;


# direct methods
.method public constructor <init>(Lm1/y0;LV0/h0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV0/h0$a;->a:Lm1/y0;

    .line 2
    .line 3
    iput-object p2, p0, LV0/h0$a;->b:LV0/h0;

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
    .locals 6

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lm1/y0$a;

    .line 3
    .line 4
    iget-object p1, p0, LV0/h0$a;->b:LV0/h0;

    .line 5
    .line 6
    iget-object v4, p1, LV0/h0;->d0:LV0/g0;

    .line 7
    .line 8
    iget-object v1, p0, LV0/h0$a;->a:Lm1/y0;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v3, 0x0

    .line 13
    invoke-static/range {v0 .. v5}, Lm1/y0$a;->p(Lm1/y0$a;Lm1/y0;IILoi/l;I)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method
