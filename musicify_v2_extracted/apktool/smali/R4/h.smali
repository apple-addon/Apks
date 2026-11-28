.class public final synthetic LR4/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/B;

.field public final synthetic b:Lkotlin/jvm/internal/B;

.field public final synthetic c:LR4/m;

.field public final synthetic d:Z

.field public final synthetic e:Lbi/l;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/B;Lkotlin/jvm/internal/B;LR4/m;ZLbi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR4/h;->a:Lkotlin/jvm/internal/B;

    .line 5
    .line 6
    iput-object p2, p0, LR4/h;->b:Lkotlin/jvm/internal/B;

    .line 7
    .line 8
    iput-object p3, p0, LR4/h;->c:LR4/m;

    .line 9
    .line 10
    iput-boolean p4, p0, LR4/h;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, LR4/h;->e:Lbi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LO4/s;

    .line 2
    .line 3
    const-string v0, "entry"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LR4/h;->a:Lkotlin/jvm/internal/B;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    iput-boolean v1, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 12
    .line 13
    iget-object v0, p0, LR4/h;->b:Lkotlin/jvm/internal/B;

    .line 14
    .line 15
    iput-boolean v1, v0, Lkotlin/jvm/internal/B;->a:Z

    .line 16
    .line 17
    iget-object v0, p0, LR4/h;->c:LR4/m;

    .line 18
    .line 19
    iget-boolean v1, p0, LR4/h;->d:Z

    .line 20
    .line 21
    iget-object p0, p0, LR4/h;->e:Lbi/l;

    .line 22
    .line 23
    invoke-virtual {v0, p1, v1, p0}, LR4/m;->n(LO4/s;ZLbi/l;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
