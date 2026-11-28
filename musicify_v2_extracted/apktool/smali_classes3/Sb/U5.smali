.class public final synthetic LSb/U5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:Lm1/y0;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lm1/y0;Lm1/y0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/U5;->a:Lm1/y0;

    .line 5
    .line 6
    iput-object p2, p0, LSb/U5;->b:Lm1/y0;

    .line 7
    .line 8
    iput p3, p0, LSb/U5;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lm1/y0$a;

    .line 2
    .line 3
    const-string v0, "$this$layout"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LSb/U5;->a:Lm1/y0;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p1, v0, v1, v1, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, LSb/U5;->b:Lm1/y0;

    .line 16
    .line 17
    iget p0, p0, LSb/U5;->c:I

    .line 18
    .line 19
    invoke-virtual {p1, v0, v1, p0, v2}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method
