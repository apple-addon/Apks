.class public Lv7/d$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/d;->t(Lv7/m;ILv7/d$l;Ly7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lv7/m;

.field public final synthetic c:Lv7/d$l;

.field public final synthetic d:Ly7/a;

.field public final synthetic e:Lv7/g$g;

.field public final synthetic f:I

.field public final synthetic g:Lv7/d;


# direct methods
.method public constructor <init>(Lv7/d;Lv7/m;Lv7/d$l;Ly7/a;Lv7/g$g;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$c;->g:Lv7/d;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/d$c;->b:Lv7/m;

    .line 4
    .line 5
    iput-object p3, p0, Lv7/d$c;->c:Lv7/d$l;

    .line 6
    .line 7
    iput-object p4, p0, Lv7/d$c;->d:Ly7/a;

    .line 8
    .line 9
    iput-object p5, p0, Lv7/d$c;->e:Lv7/g$g;

    .line 10
    .line 11
    iput p6, p0, Lv7/d$c;->f:I

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Lr7/A;)V
    .locals 13

    .line 1
    iget-boolean v0, p0, Lv7/d$c;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ls7/d$a;

    .line 9
    .line 10
    invoke-direct {p1}, Ls7/d$a;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p1}, Lr7/I;->m(Ls7/d;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Ls7/a$a;

    .line 17
    .line 18
    invoke-direct {p1}, Ls7/a$a;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p2, p1}, Lr7/I;->L(Ls7/a;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p2}, Lr7/I;->close()V

    .line 25
    .line 26
    .line 27
    new-instance p1, Ljava/lang/AssertionError;

    .line 28
    .line 29
    const-string p2, "double connect callback"

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    throw p1

    .line 35
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Lv7/d$c;->a:Z

    .line 37
    .line 38
    iget-object v0, p0, Lv7/d$c;->b:Lv7/m;

    .line 39
    .line 40
    const-string v1, "socket connected"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Lv7/m;->A(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, Lv7/d$c;->c:Lv7/d$l;

    .line 46
    .line 47
    invoke-virtual {v0}, Lu7/M;->isCancelled()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    invoke-interface {p2}, Lr7/I;->close()V

    .line 56
    .line 57
    .line 58
    :cond_2
    return-void

    .line 59
    :cond_3
    iget-object v0, p0, Lv7/d$c;->c:Lv7/d$l;

    .line 60
    .line 61
    iget-object v1, v0, Lv7/d$l;->m:Ljava/lang/Runnable;

    .line 62
    .line 63
    if-eqz v1, :cond_4

    .line 64
    .line 65
    iget-object v0, v0, Lv7/d$l;->l:Lu7/a;

    .line 66
    .line 67
    invoke-interface {v0}, Lu7/a;->cancel()Z

    .line 68
    .line 69
    .line 70
    :cond_4
    if-eqz p1, :cond_5

    .line 71
    .line 72
    iget-object v1, p0, Lv7/d$c;->g:Lv7/d;

    .line 73
    .line 74
    iget-object v2, p0, Lv7/d$c;->c:Lv7/d$l;

    .line 75
    .line 76
    iget-object v5, p0, Lv7/d$c;->b:Lv7/m;

    .line 77
    .line 78
    iget-object v6, p0, Lv7/d$c;->d:Ly7/a;

    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    move-object v3, p1

    .line 82
    invoke-static/range {v1 .. v6}, Lv7/d;->g(Lv7/d;Lv7/d$l;Ljava/lang/Exception;Lv7/o;Lv7/m;Ly7/a;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_5
    iget-object v12, p0, Lv7/d$c;->e:Lv7/g$g;

    .line 87
    .line 88
    iput-object p2, v12, Lv7/g$c;->f:Lr7/A;

    .line 89
    .line 90
    iget-object v10, p0, Lv7/d$c;->c:Lv7/d$l;

    .line 91
    .line 92
    iput-object p2, v10, Lv7/d$l;->k:Lr7/A;

    .line 93
    .line 94
    iget-object v7, p0, Lv7/d$c;->g:Lv7/d;

    .line 95
    .line 96
    iget-object v8, p0, Lv7/d$c;->b:Lv7/m;

    .line 97
    .line 98
    iget v9, p0, Lv7/d$c;->f:I

    .line 99
    .line 100
    iget-object v11, p0, Lv7/d$c;->d:Ly7/a;

    .line 101
    .line 102
    invoke-static/range {v7 .. v12}, Lv7/d;->h(Lv7/d;Lv7/m;ILv7/d$l;Ly7/a;Lv7/g$g;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method
