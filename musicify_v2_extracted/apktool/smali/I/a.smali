.class public final synthetic LI/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LI/c;

.field public final synthetic b:LI/n;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Lkotlin/jvm/internal/B;


# direct methods
.method public synthetic constructor <init>(LI/c;LI/n;Loi/l;Lkotlin/jvm/internal/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/a;->a:LI/c;

    .line 5
    .line 6
    iput-object p2, p0, LI/a;->b:LI/n;

    .line 7
    .line 8
    iput-object p3, p0, LI/a;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, LI/a;->d:Lkotlin/jvm/internal/B;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LI/k;

    .line 2
    .line 3
    iget-object v0, p0, LI/a;->a:LI/c;

    .line 4
    .line 5
    iget-object v1, v0, LI/c;->c:LI/n;

    .line 6
    .line 7
    invoke-static {p1, v1}, LI/v0;->i(LI/k;LI/n;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p1, LI/k;->e:Lz0/C0;

    .line 11
    .line 12
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-static {v0, v2}, LI/c;->a(LI/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget-object v3, p0, LI/a;->c:Loi/l;

    .line 29
    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    iget-object v1, v0, LI/c;->c:LI/n;

    .line 33
    .line 34
    iget-object v1, v1, LI/n;->b:Lz0/C0;

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, LI/a;->b:LI/n;

    .line 40
    .line 41
    iget-object v1, v1, LI/n;->b:Lz0/C0;

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    if-eqz v3, :cond_0

    .line 47
    .line 48
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-virtual {p1}, LI/k;->a()V

    .line 52
    .line 53
    .line 54
    iget-object p0, p0, LI/a;->d:Lkotlin/jvm/internal/B;

    .line 55
    .line 56
    const/4 p1, 0x1

    .line 57
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    if-eqz v3, :cond_2

    .line 61
    .line 62
    invoke-interface {v3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0
.end method
