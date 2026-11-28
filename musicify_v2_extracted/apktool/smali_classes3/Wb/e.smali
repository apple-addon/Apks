.class public final synthetic LWb/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LWb/C;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lm1/y0;


# direct methods
.method public synthetic constructor <init>(LWb/C;IILm1/y0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWb/e;->a:LWb/C;

    .line 5
    .line 6
    iput p2, p0, LWb/e;->b:I

    .line 7
    .line 8
    iput p3, p0, LWb/e;->c:I

    .line 9
    .line 10
    iput-object p4, p0, LWb/e;->d:Lm1/y0;

    .line 11
    .line 12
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
    sget-object v0, LWb/C;->Start:LWb/C;

    .line 9
    .line 10
    iget-object v1, p0, LWb/e;->a:LWb/C;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-ne v1, v0, :cond_0

    .line 14
    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget v0, p0, LWb/e;->b:I

    .line 18
    .line 19
    iget v1, p0, LWb/e;->c:I

    .line 20
    .line 21
    sub-int/2addr v0, v1

    .line 22
    :goto_0
    iget-object p0, p0, LWb/e;->d:Lm1/y0;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {p1, p0, v0, v2, v1}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
