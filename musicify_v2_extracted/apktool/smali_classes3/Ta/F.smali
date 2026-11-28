.class public final synthetic LTa/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IIIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LTa/F;->a:I

    .line 5
    .line 6
    iput-object p5, p0, LTa/F;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput p2, p0, LTa/F;->c:I

    .line 9
    .line 10
    iput-object p6, p0, LTa/F;->d:Ljava/lang/Object;

    .line 11
    .line 12
    iput p3, p0, LTa/F;->e:I

    .line 13
    .line 14
    iput-object p7, p0, LTa/F;->f:Ljava/lang/Object;

    .line 15
    .line 16
    iput p4, p0, LTa/F;->g:I

    .line 17
    .line 18
    iput-object p8, p0, LTa/F;->h:Ljava/lang/Object;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LI/Z$a;

    .line 2
    .line 3
    const-string v0, "$this$keyframesWithSpline"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v0, p0, LTa/F;->a:I

    .line 9
    .line 10
    iput v0, p1, LI/Y;->a:I

    .line 11
    .line 12
    iget-object v0, p0, LTa/F;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget v1, p0, LTa/F;->c:I

    .line 15
    .line 16
    invoke-virtual {p1, v1, v0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LTa/n;->i:LI/w;

    .line 21
    .line 22
    iput-object v1, v0, LAj/C;->b:Ljava/lang/Object;

    .line 23
    .line 24
    iget-object v0, p0, LTa/F;->d:Ljava/lang/Object;

    .line 25
    .line 26
    iget v1, p0, LTa/F;->e:I

    .line 27
    .line 28
    invoke-virtual {p1, v1, v0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, LI/D;->d:LI/C;

    .line 33
    .line 34
    iput-object v1, v0, LAj/C;->b:Ljava/lang/Object;

    .line 35
    .line 36
    iget-object v0, p0, LTa/F;->f:Ljava/lang/Object;

    .line 37
    .line 38
    iget v1, p0, LTa/F;->g:I

    .line 39
    .line 40
    invoke-virtual {p1, v1, v0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sget-object v1, LI/D;->b:LI/w;

    .line 45
    .line 46
    iput-object v1, v0, LAj/C;->b:Ljava/lang/Object;

    .line 47
    .line 48
    iget v0, p1, LI/Y;->a:I

    .line 49
    .line 50
    iget-object p0, p0, LTa/F;->h:Ljava/lang/Object;

    .line 51
    .line 52
    invoke-virtual {p1, v0, p0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
