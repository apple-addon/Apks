.class public final LYj/d$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYj/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Object;",
            "LYj/f<",
            "*>;",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LUj/y;

.field public final e:Lai/f;

.field public final f:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "LYj/f<",
            "*>;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "Loi/q<",
            "Ljava/lang/Throwable;",
            "Ljava/lang/Object;",
            "Lei/e;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public g:Ljava/lang/Object;

.field public h:I

.field public final synthetic i:LYj/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LYj/d<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LYj/d;Ljava/lang/Object;Loi/q;Loi/q;LUj/y;Lai/f;Loi/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LYj/d$a;->i:LYj/d;

    .line 5
    .line 6
    iput-object p2, p0, LYj/d$a;->a:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LYj/d$a;->b:Loi/q;

    .line 9
    .line 10
    iput-object p4, p0, LYj/d$a;->c:Loi/q;

    .line 11
    .line 12
    iput-object p5, p0, LYj/d$a;->d:LUj/y;

    .line 13
    .line 14
    iput-object p6, p0, LYj/d$a;->e:Lai/f;

    .line 15
    .line 16
    iput-object p7, p0, LYj/d$a;->f:Loi/q;

    .line 17
    .line 18
    const/4 p1, -0x1

    .line 19
    iput p1, p0, LYj/d$a;->h:I

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LYj/d$a;->g:Ljava/lang/Object;

    .line 2
    .line 3
    instance-of v1, v0, LUj/v;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LUj/v;

    .line 8
    .line 9
    iget v1, p0, LYj/d$a;->h:I

    .line 10
    .line 11
    iget-object p0, p0, LYj/d$a;->i:LYj/d;

    .line 12
    .line 13
    iget-object p0, p0, LYj/d;->a:Lei/e;

    .line 14
    .line 15
    invoke-virtual {v0, v1, p0}, LUj/v;->h(ILei/e;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    instance-of p0, v0, LNj/a0;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    check-cast v0, LNj/a0;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-interface {v0}, LNj/a0;->dispose()V

    .line 30
    .line 31
    .line 32
    :cond_2
    return-void
.end method
