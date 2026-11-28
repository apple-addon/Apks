.class public Lio/objectbox/query/a$l;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "l"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/objectbox/query/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final c:Lio/objectbox/query/a$l$a;

.field public final d:Ljava/lang/String;

.field public final e:Lio/objectbox/query/QueryBuilder$b;


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$l$a;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 5
    sget-object v0, Lio/objectbox/query/QueryBuilder$b;->b:Lio/objectbox/query/QueryBuilder$b;

    invoke-direct {p0, p1, p2, p3, v0}, Lio/objectbox/query/a$l;-><init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V

    return-void
.end method

.method public constructor <init>(LS9/m;Lio/objectbox/query/a$l$a;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$l$a;",
            "Ljava/lang/String;",
            "Lio/objectbox/query/QueryBuilder$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 2
    iput-object p2, p0, Lio/objectbox/query/a$l;->c:Lio/objectbox/query/a$l$a;

    .line 3
    iput-object p3, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 4
    iput-object p4, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lio/objectbox/query/a;->a(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lio/objectbox/query/a;->b(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Lio/objectbox/query/QueryBuilder;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lio/objectbox/query/a$a;->f:[I

    .line 2
    .line 3
    iget-object v1, p0, Lio/objectbox/query/a$l;->c:Lio/objectbox/query/a$l$a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lio/objectbox/query/a$l;->c:Lio/objectbox/query/a$l$a;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, " is not supported for String"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :pswitch_0
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 40
    .line 41
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->q(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :pswitch_1
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 50
    .line 51
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->F0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :pswitch_2
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 60
    .line 61
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 62
    .line 63
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 64
    .line 65
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->m(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :pswitch_3
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 70
    .line 71
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 72
    .line 73
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->l(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_4
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 80
    .line 81
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 82
    .line 83
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 84
    .line 85
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->i0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :pswitch_5
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 90
    .line 91
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 94
    .line 95
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->a0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :pswitch_6
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 100
    .line 101
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 102
    .line 103
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 104
    .line 105
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->L(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :pswitch_7
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 110
    .line 111
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 112
    .line 113
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 114
    .line 115
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->D(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :pswitch_8
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 120
    .line 121
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 122
    .line 123
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 124
    .line 125
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->s0(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :pswitch_9
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 130
    .line 131
    iget-object v1, p0, Lio/objectbox/query/a$l;->d:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v2, p0, Lio/objectbox/query/a$l;->e:Lio/objectbox/query/QueryBuilder$b;

    .line 134
    .line 135
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->t(LS9/m;Ljava/lang/String;Lio/objectbox/query/QueryBuilder$b;)Lio/objectbox/query/QueryBuilder;

    .line 136
    .line 137
    .line 138
    :goto_0
    return-void

    .line 139
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
