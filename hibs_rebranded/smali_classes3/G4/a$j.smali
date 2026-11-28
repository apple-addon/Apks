.class public LG4/a$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG4/a;->U(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LG4/a;


# direct methods
.method public constructor <init>(LG4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    if-ne p2, p1, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 5
    .line 6
    invoke-static {p1}, LG4/a;->p(LG4/a;)Ljava/lang/Thread;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 14
    .line 15
    invoke-static {p1}, LG4/a;->p(LG4/a;)Ljava/lang/Thread;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 26
    .line 27
    invoke-static {p1, p2}, LG4/a;->j(LG4/a;Z)Z

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 31
    .line 32
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 39
    .line 40
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, LG4/a$l;->updateDatas()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 49
    .line 50
    invoke-static {p1}, LG4/a;->r(LG4/a;)Ljava/lang/Thread;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-eqz p1, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 57
    .line 58
    invoke-static {p1}, LG4/a;->r(LG4/a;)Ljava/lang/Thread;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Ljava/lang/Thread;->isAlive()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 69
    .line 70
    invoke-static {p1, p2}, LG4/a;->j(LG4/a;Z)Z

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 74
    .line 75
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_1

    .line 80
    .line 81
    iget-object p1, p0, LG4/a$j;->a:LG4/a;

    .line 82
    .line 83
    invoke-static {p1}, LG4/a;->a(LG4/a;)LG4/a$l;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-interface {p1}, LG4/a$l;->updateDatas()V

    .line 88
    .line 89
    .line 90
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 91
    return p1
.end method
