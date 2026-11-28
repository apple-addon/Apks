.class public final synthetic LI/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:F

.field public final synthetic c:LI/h;

.field public final synthetic d:LI/n;

.field public final synthetic e:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;FLI/h;LI/n;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/r0;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput p2, p0, LI/r0;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LI/r0;->c:LI/h;

    .line 9
    .line 10
    iput-object p4, p0, LI/r0;->d:LI/n;

    .line 11
    .line 12
    iput-object p5, p0, LI/r0;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iget-object p1, p0, LI/r0;->a:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    iget-object p1, p1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    move-object v0, p1

    .line 15
    check-cast v0, LI/k;

    .line 16
    .line 17
    iget v3, p0, LI/r0;->b:F

    .line 18
    .line 19
    iget-object v4, p0, LI/r0;->c:LI/h;

    .line 20
    .line 21
    iget-object v5, p0, LI/r0;->d:LI/n;

    .line 22
    .line 23
    iget-object v6, p0, LI/r0;->e:Loi/l;

    .line 24
    .line 25
    invoke-static/range {v0 .. v6}, LI/v0;->g(LI/k;JFLI/h;LI/n;Loi/l;)V

    .line 26
    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0
.end method
