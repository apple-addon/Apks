.class public final LVi/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVi/B;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LVi/B;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LVi/Z$a$a;

    .line 2
    .line 3
    const-string v0, "$this$function"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, LVi/Q;->b:LVi/h;

    .line 9
    .line 10
    filled-new-array {v0}, [LVi/h;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, LVi/B;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, v2, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 17
    .line 18
    .line 19
    sget-object v1, LVi/Q;->c:LVi/h;

    .line 20
    .line 21
    sget-object v3, LVi/Q;->a:LVi/h;

    .line 22
    .line 23
    filled-new-array {v0, v0, v1, v3}, [LVi/h;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object p0, p0, LVi/B;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 30
    .line 31
    .line 32
    filled-new-array {v3}, [LVi/h;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p1, v2, p0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 37
    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
