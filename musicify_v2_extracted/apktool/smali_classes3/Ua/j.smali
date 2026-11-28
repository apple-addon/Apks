.class public final synthetic LUa/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/n;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(LV0/n;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/j;->a:LV0/n;

    .line 5
    .line 6
    iput p2, p0, LUa/j;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LV0/M;

    .line 2
    .line 3
    const-string v0, "$this$graphicsLayer"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LUa/j;->a:LV0/n;

    .line 9
    .line 10
    invoke-interface {p1, v0}, LV0/M;->L(LV0/b0;)V

    .line 11
    .line 12
    .line 13
    const v0, 0x3f99999a    # 1.2f

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, LV0/M;->r0(F)V

    .line 17
    .line 18
    .line 19
    iget p0, p0, LUa/j;->b:F

    .line 20
    .line 21
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
