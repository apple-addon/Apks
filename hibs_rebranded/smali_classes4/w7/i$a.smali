.class public Lw7/i$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/T$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/i;->S()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/B;

.field public final synthetic b:Lw7/i;


# direct methods
.method public constructor <init>(Lw7/i;Lv7/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/i$a;->b:Lw7/i;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/i$a;->a:Lv7/B;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "\r"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lw7/i$a;->a:Lv7/B;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lv7/B;->f(Ljava/lang/String;)Lv7/B;

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p1, p0, Lw7/i$a;->b:Lw7/i;

    .line 16
    .line 17
    invoke-virtual {p1}, Lw7/i;->b0()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lw7/i$a;->b:Lw7/i;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-object v0, p1, Lw7/i;->j:Lr7/T;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lr7/J;->m(Ls7/d;)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Lw7/j;

    .line 29
    .line 30
    iget-object v0, p0, Lw7/i$a;->a:Lv7/B;

    .line 31
    .line 32
    invoke-direct {p1, v0}, Lw7/j;-><init>(Lv7/B;)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lw7/i$a;->b:Lw7/i;

    .line 36
    .line 37
    iget-object v0, v0, Lw7/i;->o:Lw7/i$g;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-interface {v0, p1}, Lw7/i$g;->a(Lw7/j;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v0, p0, Lw7/i$a;->b:Lw7/i;

    .line 45
    .line 46
    invoke-virtual {v0}, Lr7/J;->K()Ls7/d;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    iget-object v0, p0, Lw7/i$a;->b:Lw7/i;

    .line 53
    .line 54
    iput-object p1, v0, Lw7/i;->m:Lw7/j;

    .line 55
    .line 56
    new-instance p1, Lr7/G;

    .line 57
    .line 58
    invoke-direct {p1}, Lr7/G;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object p1, v0, Lw7/i;->l:Lr7/G;

    .line 62
    .line 63
    iget-object p1, p0, Lw7/i$a;->b:Lw7/i;

    .line 64
    .line 65
    new-instance v0, Lw7/i$a$a;

    .line 66
    .line 67
    invoke-direct {v0, p0}, Lw7/i$a$a;-><init>(Lw7/i$a;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Lr7/J;->m(Ls7/d;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_0
    return-void
.end method
