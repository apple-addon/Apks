.class public final synthetic Lq0/S0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:I

.field public final synthetic c:Lm1/y0;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lm1/y0;ILm1/y0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/S0;->a:Lm1/y0;

    .line 5
    .line 6
    iput p2, p0, Lq0/S0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lq0/S0;->c:Lm1/y0;

    .line 9
    .line 10
    iput p4, p0, Lq0/S0;->d:I

    .line 11
    .line 12
    iput p5, p0, Lq0/S0;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget-object v0, p0, Lq0/S0;->a:Lm1/y0;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iget v2, p0, Lq0/S0;->b:I

    .line 7
    .line 8
    invoke-static {p1, v0, v1, v2}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lq0/S0;->c:Lm1/y0;

    .line 12
    .line 13
    iget v1, p0, Lq0/S0;->d:I

    .line 14
    .line 15
    iget p0, p0, Lq0/S0;->e:I

    .line 16
    .line 17
    invoke-static {p1, v0, v1, p0}, Lm1/y0$a;->k(Lm1/y0$a;Lm1/y0;II)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
