.class public final synthetic LH1/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# instance fields
.field public final synthetic a:LH1/d;


# direct methods
.method public synthetic constructor <init>(LH1/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH1/c;->a:LH1/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LD1/f;

    .line 2
    .line 3
    check-cast p2, LD1/p;

    .line 4
    .line 5
    check-cast p3, LD1/n;

    .line 6
    .line 7
    check-cast p4, LD1/o;

    .line 8
    .line 9
    iget-object p0, p0, LH1/c;->a:LH1/d;

    .line 10
    .line 11
    iget-object v0, p0, LH1/d;->e:LD1/f$a;

    .line 12
    .line 13
    iget p3, p3, LD1/n;->a:I

    .line 14
    .line 15
    iget p4, p4, LD1/o;->a:I

    .line 16
    .line 17
    invoke-interface {v0, p1, p2, p3, p4}, LD1/f$a;->a(LD1/f;LD1/p;II)LD1/A;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    instance-of p2, p1, LD1/A$a;

    .line 22
    .line 23
    const-string p3, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 24
    .line 25
    if-nez p2, :cond_0

    .line 26
    .line 27
    new-instance p2, LH1/o;

    .line 28
    .line 29
    iget-object p4, p0, LH1/d;->j:LH1/o;

    .line 30
    .line 31
    invoke-direct {p2, p1, p4}, LH1/o;-><init>(Lz0/D1;LH1/o;)V

    .line 32
    .line 33
    .line 34
    iput-object p2, p0, LH1/d;->j:LH1/o;

    .line 35
    .line 36
    iget-object p0, p2, LH1/o;->c:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    check-cast p0, Landroid/graphics/Typeface;

    .line 42
    .line 43
    return-object p0

    .line 44
    :cond_0
    check-cast p1, LD1/A$a;

    .line 45
    .line 46
    iget-object p0, p1, LD1/A$a;->a:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    check-cast p0, Landroid/graphics/Typeface;

    .line 52
    .line 53
    return-object p0
.end method
