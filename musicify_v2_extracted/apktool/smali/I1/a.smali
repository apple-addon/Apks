.class public final synthetic LI1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Landroid/text/Spannable;

.field public final synthetic b:LH1/c;


# direct methods
.method public synthetic constructor <init>(Landroid/text/Spannable;LH1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI1/a;->a:Landroid/text/Spannable;

    .line 5
    .line 6
    iput-object p2, p0, LI1/a;->b:LH1/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lz1/L;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    check-cast p3, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    new-instance v0, LC1/m;

    .line 16
    .line 17
    iget-object v1, p1, Lz1/L;->f:LD1/f;

    .line 18
    .line 19
    iget-object v2, p1, Lz1/L;->c:LD1/p;

    .line 20
    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    sget-object v2, LD1/p;->d:LD1/p;

    .line 24
    .line 25
    :cond_0
    iget-object v3, p1, Lz1/L;->d:LD1/n;

    .line 26
    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    iget v3, v3, LD1/n;->a:I

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 v3, 0x0

    .line 33
    :goto_0
    iget-object p1, p1, Lz1/L;->e:LD1/o;

    .line 34
    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget p1, p1, LD1/o;->a:I

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    const p1, 0xffff

    .line 41
    .line 42
    .line 43
    :goto_1
    iget-object v4, p0, LI1/a;->b:LH1/c;

    .line 44
    .line 45
    iget-object v4, v4, LH1/c;->a:LH1/d;

    .line 46
    .line 47
    iget-object v5, v4, LH1/d;->e:LD1/f$a;

    .line 48
    .line 49
    invoke-interface {v5, v1, v2, v3, p1}, LD1/f$a;->a(LD1/f;LD1/p;II)LD1/A;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    instance-of v1, p1, LD1/A$a;

    .line 54
    .line 55
    const-string v2, "null cannot be cast to non-null type android.graphics.Typeface"

    .line 56
    .line 57
    if-nez v1, :cond_3

    .line 58
    .line 59
    new-instance v1, LH1/o;

    .line 60
    .line 61
    iget-object v3, v4, LH1/d;->j:LH1/o;

    .line 62
    .line 63
    invoke-direct {v1, p1, v3}, LH1/o;-><init>(Lz0/D1;LH1/o;)V

    .line 64
    .line 65
    .line 66
    iput-object v1, v4, LH1/d;->j:LH1/o;

    .line 67
    .line 68
    iget-object p1, v1, LH1/o;->c:Ljava/lang/Object;

    .line 69
    .line 70
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    check-cast p1, Landroid/graphics/Typeface;

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    check-cast p1, LD1/A$a;

    .line 77
    .line 78
    iget-object p1, p1, LD1/A$a;->a:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast p1, Landroid/graphics/Typeface;

    .line 84
    .line 85
    :goto_2
    invoke-direct {v0, p1}, LC1/m;-><init>(Landroid/graphics/Typeface;)V

    .line 86
    .line 87
    .line 88
    const/16 p1, 0x21

    .line 89
    .line 90
    iget-object p0, p0, LI1/a;->a:Landroid/text/Spannable;

    .line 91
    .line 92
    invoke-interface {p0, v0, p2, p3, p1}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    .line 93
    .line 94
    .line 95
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method
