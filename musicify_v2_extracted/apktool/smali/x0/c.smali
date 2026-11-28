.class public final synthetic Lx0/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ILm1/y0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lx0/c;->a:Lm1/y0;

    .line 5
    .line 6
    iput p1, p0, Lx0/c;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    iget v0, p0, Lx0/c;->b:I

    .line 4
    .line 5
    neg-int v0, v0

    .line 6
    iget-object p0, p0, Lx0/c;->a:Lm1/y0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {p1, p0, v1, v0}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
