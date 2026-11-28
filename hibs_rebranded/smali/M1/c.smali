.class public LM1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK1/b;


# static fields
.field public static final d:I = 0x1


# instance fields
.field public a:Lr2/b;

.field public b:Z

.field public c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LM1/c;->b:Z

    .line 6
    .line 7
    iput-boolean v0, p0, LM1/c;->c:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;)Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    return-object v2

    .line 7
    :cond_0
    iget-boolean v3, p0, LM1/c;->b:Z

    .line 8
    .line 9
    if-nez v3, :cond_2

    .line 10
    .line 11
    new-instance v3, Lr2/b;

    .line 12
    .line 13
    invoke-direct {v3}, Lr2/b;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v3, p0, LM1/c;->a:Lr2/b;

    .line 17
    .line 18
    invoke-virtual {v3, p1, v2}, Lr2/b;->a(Landroid/content/Context;Lr2/b$b;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-ne p1, v1, :cond_1

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    :goto_0
    iput-boolean p1, p0, LM1/c;->c:Z

    .line 28
    .line 29
    iput-boolean v1, p0, LM1/c;->b:Z

    .line 30
    .line 31
    :cond_2
    iget-boolean p1, p0, LM1/c;->c:Z

    .line 32
    .line 33
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const/4 v3, 0x2

    .line 38
    new-array v3, v3, [Ljava/lang/Object;

    .line 39
    .line 40
    const-string v4, "isSupported"

    .line 41
    .line 42
    aput-object v4, v3, v0

    .line 43
    .line 44
    aput-object p1, v3, v1

    .line 45
    .line 46
    const-string p1, "getOAID"

    .line 47
    .line 48
    invoke-static {p1, v3}, LO1/a;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-boolean p1, p0, LM1/c;->c:Z

    .line 52
    .line 53
    if-eqz p1, :cond_3

    .line 54
    .line 55
    iget-object p1, p0, LM1/c;->a:Lr2/b;

    .line 56
    .line 57
    invoke-virtual {p1}, Lr2/b;->l()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    iget-object p1, p0, LM1/c;->a:Lr2/b;

    .line 64
    .line 65
    invoke-virtual {p1}, Lr2/b;->h()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    return-object p1

    .line 70
    :cond_3
    return-object v2
.end method
