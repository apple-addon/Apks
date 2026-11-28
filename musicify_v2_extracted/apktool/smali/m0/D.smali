.class public final synthetic Lm0/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lb9/i;

.field public final synthetic b:Lm0/q;

.field public final synthetic c:LF7/j;


# direct methods
.method public synthetic constructor <init>(Lb9/i;Lm0/q;LF7/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm0/D;->a:Lb9/i;

    .line 5
    .line 6
    iput-object p2, p0, Lm0/D;->b:Lm0/q;

    .line 7
    .line 8
    iput-object p3, p0, Lm0/D;->c:LF7/j;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LU0/c;

    .line 2
    .line 3
    iget-object v0, p0, Lm0/D;->a:Lb9/i;

    .line 4
    .line 5
    invoke-virtual {v0}, Lb9/i;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lm0/D;->b:Lm0/q;

    .line 9
    .line 10
    iget-boolean v1, v0, Lm0/q;->j:Z

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-boolean v1, v0, Lm0/q;->d:Z

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object p0, p0, Lm0/D;->c:LF7/j;

    .line 19
    .line 20
    invoke-virtual {p0}, LF7/j;->invoke()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    iget-object p0, v0, Lm0/q;->a:Ll0/m1;

    .line 24
    .line 25
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iget-object p0, p0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-lez p0, :cond_0

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    invoke-virtual {v0, p0}, Lm0/q;->v(Z)V

    .line 39
    .line 40
    .line 41
    :cond_0
    sget-object p0, Lm0/L;->None:Lm0/L;

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Lm0/q;->w(Lm0/L;)V

    .line 44
    .line 45
    .line 46
    iget-wide p0, p1, LU0/c;->a:J

    .line 47
    .line 48
    iget-object v1, v0, Lm0/q;->b:Ll0/l1;

    .line 49
    .line 50
    invoke-virtual {v1, p0, p1}, Ll0/l1;->a(J)J

    .line 51
    .line 52
    .line 53
    move-result-wide p0

    .line 54
    invoke-static {v1, p0, p1}, Lcom/apple/android/music/library3/N0;->f(Ll0/l1;J)J

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    invoke-virtual {v0, p0, p1}, Lm0/q;->u(J)Z

    .line 59
    .line 60
    .line 61
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
