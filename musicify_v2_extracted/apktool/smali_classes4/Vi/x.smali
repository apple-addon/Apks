.class public final LVi/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVi/x;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    iget-object p0, p0, LVi/x;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p1, p0, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 17
    .line 18
    .line 19
    filled-new-array {v0}, [LVi/h;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {p1, p0, v1}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 24
    .line 25
    .line 26
    filled-new-array {v0}, [LVi/h;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p1, p0, v0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Llj/c;->BOOLEAN:Llj/c;

    .line 34
    .line 35
    invoke-virtual {p1, p0}, LVi/Z$a$a;->c(Llj/c;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
