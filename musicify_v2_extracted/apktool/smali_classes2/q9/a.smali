.class public final synthetic Lq9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lq9/l;

.field public final synthetic b:LI9/d;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lq9/l;LI9/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq9/a;->a:Lq9/l;

    .line 5
    .line 6
    iput-object p2, p0, Lq9/a;->b:LI9/d;

    .line 7
    .line 8
    iput p3, p0, Lq9/a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lq9/a;->a:Lq9/l;

    .line 2
    .line 3
    iget-object v0, v0, Lq9/l;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v0, p0, Lq9/a;->b:LI9/d;

    .line 6
    .line 7
    iget-object v1, v0, LI9/d;->i:LK9/j;

    .line 8
    .line 9
    invoke-virtual {v1}, LK9/j;->b()LK9/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, LK9/i;->a()I

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, LI9/d;->i:LK9/j;

    .line 17
    .line 18
    invoke-virtual {v0}, LK9/j;->b()LK9/i;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, LK9/i;->a()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    iget p0, p0, Lq9/a;->c:I

    .line 27
    .line 28
    if-ne v0, p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0
.end method
