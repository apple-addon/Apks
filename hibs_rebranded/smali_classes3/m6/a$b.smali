.class public Lm6/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp6/b;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public final synthetic c:Lm6/a;


# direct methods
.method public constructor <init>(Lm6/a;Ljava/util/List;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp6/b;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lm6/a$b;->a:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, Lm6/a$b;->b:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0620

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    packed-switch p1, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :pswitch_0
    iget-object p1, p0, Lm6/a$b;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/4 v0, 0x2

    .line 22
    if-le p1, v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 25
    .line 26
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 33
    .line 34
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v1, p0, Lm6/a$b;->a:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lp6/b;

    .line 45
    .line 46
    invoke-interface {p1, v0}, Lm6/a$a;->b(Lp6/b;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :pswitch_1
    iget-object p1, p0, Lm6/a$b;->a:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const/4 v0, 0x1

    .line 57
    if-le p1, v0, :cond_1

    .line 58
    .line 59
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 60
    .line 61
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_1

    .line 66
    .line 67
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 68
    .line 69
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object v1, p0, Lm6/a$b;->a:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lp6/b;

    .line 80
    .line 81
    invoke-interface {p1, v0}, Lm6/a$a;->b(Lp6/b;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :pswitch_2
    iget-object p1, p0, Lm6/a$b;->a:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    if-lez p1, :cond_1

    .line 92
    .line 93
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 94
    .line 95
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    if-eqz p1, :cond_1

    .line 100
    .line 101
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 102
    .line 103
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object v0, p0, Lm6/a$b;->a:Ljava/util/List;

    .line 108
    .line 109
    const/4 v1, 0x0

    .line 110
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Lp6/b;

    .line 115
    .line 116
    invoke-interface {p1, v0}, Lm6/a$a;->b(Lp6/b;)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_0
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 121
    .line 122
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-eqz p1, :cond_1

    .line 127
    .line 128
    iget-object p1, p0, Lm6/a$b;->c:Lm6/a;

    .line 129
    .line 130
    invoke-static {p1}, Lm6/a;->a(Lm6/a;)Lm6/a$a;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    iget-object v0, p0, Lm6/a$b;->c:Lm6/a;

    .line 135
    .line 136
    invoke-static {v0}, Lm6/a;->b(Lm6/a;)Ljava/util/List;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iget v1, p0, Lm6/a$b;->b:I

    .line 141
    .line 142
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    check-cast v0, Lp6/a;

    .line 147
    .line 148
    invoke-interface {p1, v0}, Lm6/a$a;->a(Lp6/a;)V

    .line 149
    .line 150
    .line 151
    :cond_1
    :goto_0
    return-void

    .line 152
    nop

    .line 153
    :pswitch_data_0
    .packed-switch 0x7f0a0608
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
