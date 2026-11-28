.class public final LRe/o2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LRe/I1;Ljava/lang/Boolean;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LRe/o2;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRe/o2;->b:Ljava/lang/Object;

    iput-object p1, p0, LRe/o2;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lbe/P;Lge/c;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LRe/o2;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRe/o2;->b:Ljava/lang/Object;

    iput-object p2, p0, LRe/o2;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LRe/o2;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LRe/o2;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lbe/P;

    .line 9
    .line 10
    iget-object v0, v0, Lbe/P;->f:Lbe/Q;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, LRe/o2;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast p0, Lge/c;

    .line 18
    .line 19
    iget-object p0, p0, Lge/c;->a:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v1, v0, Lbe/Q;->v:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {p0, v1}, Lge/a;->d(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    iput-object p0, v0, Lbe/Q;->v:Ljava/lang/String;

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move p0, v2

    .line 35
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-boolean v3, v0, Lbe/Q;->o:Z

    .line 40
    .line 41
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    filled-new-array {v1, v3}, [Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-string v3, "hasChanged=%b, mFirstApplicationStatusUpdate=%b"

    .line 50
    .line 51
    sget-object v4, Lbe/Q;->H:Lge/b;

    .line 52
    .line 53
    invoke-virtual {v4, v3, v1}, Lge/b;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object v1, v0, Lbe/Q;->E:Lce/W;

    .line 57
    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    if-nez p0, :cond_1

    .line 61
    .line 62
    iget-boolean p0, v0, Lbe/Q;->o:Z

    .line 63
    .line 64
    if-eqz p0, :cond_2

    .line 65
    .line 66
    :cond_1
    invoke-virtual {v1}, Lce/W;->onApplicationStatusChanged()V

    .line 67
    .line 68
    .line 69
    :cond_2
    iput-boolean v2, v0, Lbe/Q;->o:Z

    .line 70
    .line 71
    return-void

    .line 72
    :pswitch_0
    const/4 v0, 0x1

    .line 73
    iget-object v1, p0, LRe/o2;->c:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v1, LRe/I1;

    .line 76
    .line 77
    iget-object p0, p0, LRe/o2;->b:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v1, p0, v0}, LRe/I1;->x(Ljava/lang/Boolean;Z)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
