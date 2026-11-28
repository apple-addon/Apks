.class public final synthetic LS/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lm1/y0;

.field public final synthetic b:Lm1/Z;

.field public final synthetic c:Lm1/d0;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:LS/o;


# direct methods
.method public synthetic constructor <init>(Lm1/y0;Lm1/Z;Lm1/d0;IILS/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS/m;->a:Lm1/y0;

    .line 5
    .line 6
    iput-object p2, p0, LS/m;->b:Lm1/Z;

    .line 7
    .line 8
    iput-object p3, p0, LS/m;->c:Lm1/d0;

    .line 9
    .line 10
    iput p4, p0, LS/m;->d:I

    .line 11
    .line 12
    iput p5, p0, LS/m;->e:I

    .line 13
    .line 14
    iput-object p6, p0, LS/m;->f:LS/o;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lm1/y0$a;

    .line 3
    .line 4
    iget-object p1, p0, LS/m;->c:Lm1/d0;

    .line 5
    .line 6
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    iget-object p1, p0, LS/m;->f:LS/o;

    .line 11
    .line 12
    iget-object v6, p1, LS/o;->a:LO0/c;

    .line 13
    .line 14
    iget-object v1, p0, LS/m;->a:Lm1/y0;

    .line 15
    .line 16
    iget-object v2, p0, LS/m;->b:Lm1/Z;

    .line 17
    .line 18
    iget v4, p0, LS/m;->d:I

    .line 19
    .line 20
    iget v5, p0, LS/m;->e:I

    .line 21
    .line 22
    invoke-static/range {v0 .. v6}, LS/l;->b(Lm1/y0$a;Lm1/y0;Lm1/Z;LO1/n;IILO0/c;)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
