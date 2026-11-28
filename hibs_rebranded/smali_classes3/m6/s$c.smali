.class public Lm6/s$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s;->I2(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/e$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm6/s;


# direct methods
.method public constructor <init>(Lm6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$c;->a:Lm6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/e$a;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lm6/s$c;->a:Lm6/s;

    .line 2
    .line 3
    invoke-static {p1}, Lm6/s;->m2(Lm6/s;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lm6/s$c;->a:Lm6/s;

    .line 14
    .line 15
    invoke-static {p1}, Lm6/s;->n2(Lm6/s;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lm6/s$c;->a:Lm6/s;

    .line 22
    .line 23
    invoke-static {p1}, Lm6/s;->C1(Lm6/s;)V

    .line 24
    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_0
    iget-object p1, p0, Lm6/s$c;->a:Lm6/s;

    .line 28
    .line 29
    invoke-static {p1}, Lm6/s;->E1(Lm6/s;)Landroid/widget/ProgressBar;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/16 v0, 0x8

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    const/4 v1, 0x0

    .line 40
    :goto_0
    iget-object v2, p0, Lm6/s$c;->a:Lm6/s;

    .line 41
    .line 42
    invoke-static {v2}, Lm6/s;->m2(Lm6/s;)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-ge v1, v2, :cond_3

    .line 51
    .line 52
    iget-object v2, p0, Lm6/s$c;->a:Lm6/s;

    .line 53
    .line 54
    invoke-static {v2}, Lm6/s;->m2(Lm6/s;)Ljava/util/List;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Ln6/a;

    .line 63
    .line 64
    invoke-virtual {v2}, Ln6/a;->i()I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    iget-object v3, p0, Lm6/s$c;->a:Lm6/s;

    .line 72
    .line 73
    invoke-static {v3}, Lm6/s;->E1(Lm6/s;)Landroid/widget/ProgressBar;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-ne v3, v0, :cond_2

    .line 82
    .line 83
    iget-object v3, p0, Lm6/s$c;->a:Lm6/s;

    .line 84
    .line 85
    invoke-static {v3}, Lm6/s;->E1(Lm6/s;)Landroid/widget/ProgressBar;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3, p1}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    :cond_2
    iget-object v3, p0, Lm6/s$c;->a:Lm6/s;

    .line 93
    .line 94
    invoke-static {v3}, Lm6/s;->F1(Lm6/s;)Ln6/a$a;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v2, v3}, Ln6/a;->request(Ln6/a$a;)V

    .line 99
    .line 100
    .line 101
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    :goto_2
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/s$c;->a:Lm6/s;

    .line 2
    .line 3
    invoke-static {p1}, Lm6/s;->G1(Lm6/s;)Landroid/widget/LinearLayout;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/e$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/s$c;->a(Lc6/e$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
