.class public final Lp1/J0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/r1;


# instance fields
.field public a:Landroidx/compose/ui/platform/a$j;

.field public b:Lz0/C0;

.field public final c:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    .line 6
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lp1/J0;->c:Lz0/C0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object v0, p0, Lp1/J0;->b:Lz0/C0;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lp1/J0;->a:Landroidx/compose/ui/platform/a$j;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Landroidx/compose/ui/platform/a$j;->a:Landroidx/compose/ui/platform/a;

    .line 10
    .line 11
    invoke-static {v0}, Lp1/Y;->a(Landroid/view/View;)Lp1/q0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v0, Lp1/q0;->c:Lp1/q0;

    .line 17
    .line 18
    :goto_0
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lp1/J0;->b:Lz0/C0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lp1/J0;->a:Landroidx/compose/ui/platform/a$j;

    .line 26
    .line 27
    :cond_1
    iget-object p0, p0, Lp1/J0;->b:Lz0/C0;

    .line 28
    .line 29
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lp1/q0;

    .line 37
    .line 38
    iget-wide v0, p0, Lp1/q0;->a:J

    .line 39
    .line 40
    return-wide v0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/J0;->c:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
