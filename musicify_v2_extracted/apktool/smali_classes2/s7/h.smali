.class public final synthetic Ls7/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/l;

.field public final synthetic c:Lp1/a1;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/l;Lp1/a1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls7/h;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Ls7/h;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Ls7/h;->c:Lp1/a1;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lb0/R0;

    .line 2
    .line 3
    const-string v0, "$this$KeyboardActions"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Ls7/h;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-lez v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Ls7/h;->b:Loi/l;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Ls7/h;->c:Lp1/a1;

    .line 22
    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 26
    .line 27
    .line 28
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
