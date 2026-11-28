.class public final synthetic LM5/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT1/c$c;


# instance fields
.field public final synthetic a:LV5/a;

.field public final synthetic b:LM5/c;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Loi/a;

.field public final synthetic e:Landroidx/lifecycle/MutableLiveData;


# direct methods
.method public synthetic constructor <init>(LV5/a;LM5/c;Ljava/lang/String;Loi/a;Landroidx/lifecycle/MutableLiveData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM5/x;->a:LV5/a;

    .line 5
    .line 6
    iput-object p2, p0, LM5/x;->b:LM5/c;

    .line 7
    .line 8
    iput-object p3, p0, LM5/x;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, LM5/x;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, LM5/x;->e:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final g(LT1/c$a;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v0, LM5/y;

    .line 2
    .line 3
    iget-object v3, p0, LM5/x;->d:Loi/a;

    .line 4
    .line 5
    iget-object v4, p0, LM5/x;->e:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    iget-object v1, p0, LM5/x;->b:LM5/c;

    .line 8
    .line 9
    iget-object v2, p0, LM5/x;->c:Ljava/lang/String;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, LM5/y;-><init>(LM5/c;Ljava/lang/String;Loi/a;Landroidx/lifecycle/MutableLiveData;LT1/c$a;)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LM5/x;->a:LV5/a;

    .line 16
    .line 17
    check-cast p0, Landroidx/work/impl/utils/m;

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroidx/work/impl/utils/m;->execute(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0
.end method
