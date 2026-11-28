.class final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LH/m;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
        ">;",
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


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LH/m;

    check-cast p2, Ljava/util/List;

    check-cast p3, Lz0/n;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1;->invoke(LH/m;Ljava/util/List;Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(LH/m;Ljava/util/List;Lz0/n;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LH/m;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    const-string p0, "$this$AnimatedContent"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-nez p2, :cond_0

    return-void

    .line 2
    :cond_0
    sget-object p0, LO0/c$a;->k:LO0/e$b;

    .line 3
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 4
    sget-object p4, LS/e;->a:LS/e$k;

    const/16 v0, 0x30

    .line 5
    invoke-static {p4, p0, p3, v0}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    move-result-object p0

    .line 6
    invoke-interface {p3}, Lz0/n;->m()J

    move-result-wide v0

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result p4

    .line 8
    invoke-interface {p3}, Lz0/n;->q()Lz0/J0;

    move-result-object v0

    .line 9
    invoke-static {p1, p3}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object p1

    .line 10
    sget-object v1, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 12
    invoke-interface {p3}, Lz0/n;->k()Lz0/c;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 13
    invoke-interface {p3}, Lz0/n;->G()V

    .line 14
    invoke-interface {p3}, Lz0/n;->g()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 15
    invoke-interface {p3, v1}, Lz0/n;->H(Loi/a;)V

    goto :goto_0

    .line 16
    :cond_1
    invoke-interface {p3}, Lz0/n;->r()V

    .line 17
    :goto_0
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 18
    invoke-static {p0, v1, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 19
    sget-object p0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 20
    invoke-static {v0, p0, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 21
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    .line 22
    sget-object p4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 23
    invoke-static {p3, p0, p4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 24
    sget-object p0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 25
    invoke-static {p3, p0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 26
    sget-object p0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 27
    invoke-static {p1, p0, p3}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    const p0, 0x99eafbf

    .line 28
    invoke-interface {p3, p0}, Lz0/n;->P(I)V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;

    const/4 p2, 0x0

    .line 29
    invoke-virtual {p1, p3, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItem;->Render(Lz0/n;I)V

    goto :goto_1

    :cond_2
    invoke-interface {p3}, Lz0/n;->J()V

    .line 30
    invoke-interface {p3}, Lz0/n;->u()V

    return-void

    .line 31
    :cond_3
    invoke-static {}, LNj/K;->g()V

    const/4 p0, 0x0

    throw p0
.end method
