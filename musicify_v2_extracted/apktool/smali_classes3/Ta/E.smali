.class public final synthetic LTa/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTa/E;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LTa/E;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput p3, p0, LTa/E;->c:I

    .line 9
    .line 10
    iput p4, p0, LTa/E;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LTa/E;->e:Ljava/lang/Object;

    .line 13
    .line 14
    iput p6, p0, LTa/E;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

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
    const/16 v0, 0xbea

    .line 9
    .line 10
    iput v0, p1, LI/Y;->a:I

    .line 11
    .line 12
    iget-object v0, p0, LTa/E;->a:Ljava/lang/Object;

    .line 13
    .line 14
    const/16 v1, 0x226

    .line 15
    .line 16
    invoke-virtual {p1, v1, v0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LI/D;->d:LI/C;

    .line 21
    .line 22
    iput-object v1, v0, LAj/C;->b:Ljava/lang/Object;

    .line 23
    .line 24
    iget v0, p0, LTa/E;->c:I

    .line 25
    .line 26
    iget-object v2, p0, LTa/E;->b:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {p1, v0, v2}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v1, v0, LAj/C;->b:Ljava/lang/Object;

    .line 33
    .line 34
    iget v0, p0, LTa/E;->d:I

    .line 35
    .line 36
    invoke-virtual {p1, v0, v2}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iput-object v1, v0, LAj/C;->b:Ljava/lang/Object;

    .line 41
    .line 42
    iget v0, p0, LTa/E;->f:I

    .line 43
    .line 44
    iget-object p0, p0, LTa/E;->e:Ljava/lang/Object;

    .line 45
    .line 46
    invoke-virtual {p1, v0, p0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v1, v0, LAj/C;->b:Ljava/lang/Object;

    .line 51
    .line 52
    iget v0, p1, LI/Y;->a:I

    .line 53
    .line 54
    invoke-virtual {p1, v0, p0}, LI/Y;->a(ILjava/lang/Object;)LAj/C;

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method
