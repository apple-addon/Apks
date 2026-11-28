.class final Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(ZLO0/i;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Loi/a;Loi/p;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $content:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$4;->$content:Loi/p;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LS/b1;

    check-cast p2, Lz0/n;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$4;->invoke(LS/b1;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LS/b1;Lz0/n;I)V
    .locals 4

    const-string v0, "$this$Button"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 p1, p3, 0x11

    const/16 p3, 0x10

    if-ne p1, p3, :cond_1

    invoke-interface {p2}, Lz0/n;->j()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p2}, Lz0/n;->I()V

    return-void

    .line 3
    :cond_1
    :goto_0
    sget-object p1, LO0/c$a;->n:LO0/e$a;

    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt$LargeButton$4;->$content:Loi/p;

    .line 4
    sget-object p3, LO0/i$a;->a:LO0/i$a;

    .line 5
    sget-object v0, LS/e;->c:LS/e$l;

    const/16 v1, 0x30

    .line 6
    invoke-static {v0, p1, p2, v1}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object p1

    .line 7
    invoke-interface {p2}, Lz0/n;->m()J

    move-result-wide v0

    .line 8
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    .line 9
    invoke-interface {p2}, Lz0/n;->q()Lz0/J0;

    move-result-object v1

    .line 10
    invoke-static {p3, p2}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object p3

    .line 11
    sget-object v2, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    sget-object v2, Lo1/g$a;->b:Lo1/E$a;

    .line 13
    invoke-interface {p2}, Lz0/n;->k()Lz0/c;

    move-result-object v3

    if-eqz v3, :cond_3

    .line 14
    invoke-interface {p2}, Lz0/n;->G()V

    .line 15
    invoke-interface {p2}, Lz0/n;->g()Z

    move-result v3

    if-eqz v3, :cond_2

    .line 16
    invoke-interface {p2, v2}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 17
    :cond_2
    invoke-interface {p2}, Lz0/n;->r()V

    .line 18
    :goto_1
    sget-object v2, Lo1/g$a;->f:Lo1/g$a$c;

    .line 19
    invoke-static {p1, v2, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 20
    sget-object p1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 21
    invoke-static {v1, p1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    .line 23
    sget-object v0, Lo1/g$a;->g:Lo1/g$a$b;

    .line 24
    invoke-static {p2, p1, v0}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 25
    sget-object p1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 26
    invoke-static {p2, p1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 27
    sget-object p1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 28
    invoke-static {p3, p1, p2}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const/4 p1, 0x0

    .line 29
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {p0, p2, p1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    invoke-interface {p2}, Lz0/n;->u()V

    return-void

    .line 31
    :cond_3
    invoke-static {}, LNj/K;->g()V

    const/4 p0, 0x0

    throw p0
.end method
