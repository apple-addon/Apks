.class final Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;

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

.method public static synthetic a(Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;->invoke$lambda$7$lambda$6$lambda$5(Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;->invoke$lambda$7$lambda$4$lambda$3(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$1(Lz0/t0;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/String;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final invoke$lambda$2(Lz0/t0;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final invoke$lambda$7$lambda$4$lambda$3(Lz0/t0;Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "cleanedNumber"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;->invoke$lambda$2(Lz0/t0;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    .line 11
    return-object p0
.end method

.method private static final invoke$lambda$7$lambda$6$lambda$5(Ljava/lang/String;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/n;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;->invoke(Lz0/n;I)V

    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    return-object p0
.end method

.method public final invoke(Lz0/n;I)V
    .locals 12

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-interface {p1}, Lz0/n;->j()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    return-void

    :cond_1
    :goto_0
    const v10, 0x6e3c21fe

    .line 3
    invoke-interface {p1, v10}, Lz0/n;->P(I)V

    .line 4
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    .line 5
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    if-ne v0, v11, :cond_2

    .line 6
    const-string v0, "12323454"

    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v0

    .line 7
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 8
    :cond_2
    check-cast v0, Lz0/t0;

    invoke-interface {p1}, Lz0/n;->J()V

    .line 9
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    const/16 v2, 0x10

    int-to-float v2, v2

    invoke-static {v1, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    move-result-object v1

    .line 10
    sget-object v2, LS/e;->c:LS/e$l;

    .line 11
    sget-object v3, LO0/c$a;->m:LO0/e$a;

    const/4 v4, 0x0

    .line 12
    invoke-static {v2, v3, p1, v4}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    move-result-object v2

    .line 13
    invoke-interface {p1}, Lz0/n;->m()J

    move-result-wide v3

    .line 14
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    .line 15
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    move-result-object v4

    .line 16
    invoke-static {v1, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    move-result-object v1

    .line 17
    sget-object v5, Lo1/g;->I:Lo1/g$a;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    sget-object v5, Lo1/g$a;->b:Lo1/E$a;

    .line 19
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    move-result-object v6

    if-eqz v6, :cond_6

    .line 20
    invoke-interface {p1}, Lz0/n;->G()V

    .line 21
    invoke-interface {p1}, Lz0/n;->g()Z

    move-result v6

    if-eqz v6, :cond_3

    .line 22
    invoke-interface {p1, v5}, Lz0/n;->H(Loi/a;)V

    goto :goto_1

    .line 23
    :cond_3
    invoke-interface {p1}, Lz0/n;->r()V

    .line 24
    :goto_1
    sget-object v5, Lo1/g$a;->f:Lo1/g$a$c;

    .line 25
    invoke-static {v2, v5, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 26
    sget-object v2, Lo1/g$a;->e:Lo1/g$a$e;

    .line 27
    invoke-static {v4, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 28
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    .line 29
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 30
    invoke-static {p1, v2, v3}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 31
    sget-object v2, Lo1/g$a;->h:Lo1/g$a$a;

    .line 32
    invoke-static {p1, v2}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 33
    sget-object v2, Lo1/g$a;->d:Lo1/g$a$d;

    .line 34
    invoke-static {v1, v2, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 35
    invoke-static {v0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/ComposableSingletons$PhoneNumberFieldKt$lambda$-1016958544$1;->invoke$lambda$1(Lz0/t0;)Ljava/lang/String;

    move-result-object v1

    const v2, 0x4c5de2

    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 36
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v11, :cond_4

    .line 37
    new-instance v2, Lcom/apple/mediaservices/amsuikit/pageview/controls/a;

    invoke-direct {v2, v0}, Lcom/apple/mediaservices/amsuikit/pageview/controls/a;-><init>(Lz0/t0;)V

    .line 38
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 39
    :cond_4
    move-object v6, v2

    check-cast v6, Loi/l;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, v1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/high16 v8, 0x180000

    const/16 v9, 0x3e

    move-object v7, p1

    .line 40
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberField(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V

    .line 41
    invoke-interface {p1, v10}, Lz0/n;->P(I)V

    .line 42
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_5

    .line 43
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/controls/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 44
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 45
    :cond_5
    move-object v6, v0

    check-cast v6, Loi/l;

    invoke-interface {p1}, Lz0/n;->J()V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-string v0, ""

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-string v3, "phone number"

    const v8, 0x180c06

    const/16 v9, 0x36

    move-object v7, p1

    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->PhoneNumberField(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;Lz0/n;II)V

    .line 46
    invoke-interface {p1}, Lz0/n;->u()V

    return-void

    .line 47
    :cond_6
    invoke-static {}, LNj/K;->g()V

    const/4 v0, 0x0

    throw v0
.end method
