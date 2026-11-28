.class public final synthetic LI/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/lang/Number;

.field public final synthetic b:LI/O$a;

.field public final synthetic c:Ljava/lang/Number;

.field public final synthetic d:LI/M;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Number;LI/O$a;Ljava/lang/Number;LI/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/S;->a:Ljava/lang/Number;

    .line 5
    .line 6
    iput-object p2, p0, LI/S;->b:LI/O$a;

    .line 7
    .line 8
    iput-object p3, p0, LI/S;->c:Ljava/lang/Number;

    .line 9
    .line 10
    iput-object p4, p0, LI/S;->d:LI/M;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LI/S;->b:LI/O$a;

    .line 2
    .line 3
    iget-object v1, v0, LI/O$a;->a:Ljava/lang/Number;

    .line 4
    .line 5
    iget-object v5, p0, LI/S;->a:Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    iget-object v6, p0, LI/S;->c:Ljava/lang/Number;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, v0, LI/O$a;->b:Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {v6, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    :cond_0
    iput-object v5, v0, LI/O$a;->a:Ljava/lang/Number;

    .line 24
    .line 25
    iput-object v6, v0, LI/O$a;->b:Ljava/lang/Number;

    .line 26
    .line 27
    iget-object v3, p0, LI/S;->d:LI/M;

    .line 28
    .line 29
    iput-object v3, v0, LI/O$a;->e:LI/l;

    .line 30
    .line 31
    new-instance v2, LI/w0;

    .line 32
    .line 33
    iget-object v4, v0, LI/O$a;->c:LI/T0;

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    invoke-direct/range {v2 .. v7}, LI/w0;-><init>(LI/l;LI/S0;Ljava/lang/Object;Ljava/lang/Object;LI/s;)V

    .line 37
    .line 38
    .line 39
    iput-object v2, v0, LI/O$a;->f:LI/w0;

    .line 40
    .line 41
    iget-object p0, v0, LI/O$a;->k:LI/O;

    .line 42
    .line 43
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 44
    .line 45
    iget-object p0, p0, LI/O;->b:Lz0/C0;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    iput-boolean p0, v0, LI/O$a;->g:Z

    .line 52
    .line 53
    const/4 p0, 0x1

    .line 54
    iput-boolean p0, v0, LI/O$a;->h:Z

    .line 55
    .line 56
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method
