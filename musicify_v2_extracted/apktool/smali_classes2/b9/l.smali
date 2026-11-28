.class public final synthetic Lb9/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lb9/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/l;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lb9/l;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lb9/l;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lb9/l;->d:Ljava/lang/Object;

    .line 3
    .line 4
    iget-object v2, p0, Lb9/l;->c:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v3, p0, Lb9/l;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, Lb9/l;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v3, Lkotlin/jvm/internal/E;

    .line 14
    .line 15
    check-cast v2, Lkotlin/jvm/internal/E;

    .line 16
    .line 17
    check-cast v1, Lm0/q;

    .line 18
    .line 19
    invoke-static {v3, v2, v1}, Lm0/q;->g(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lm0/q;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_0
    check-cast v3, Loi/p;

    .line 26
    .line 27
    check-cast v2, Ljava/lang/String;

    .line 28
    .line 29
    check-cast v1, Ljava/lang/String;

    .line 30
    .line 31
    invoke-interface {v3, v2, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_1
    sget p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;->e:I

    .line 38
    .line 39
    check-cast v2, Lz0/t0;

    .line 40
    .line 41
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, Ljava/lang/String;

    .line 46
    .line 47
    check-cast v1, Lz0/t0;

    .line 48
    .line 49
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Ljava/lang/String;

    .line 54
    .line 55
    check-cast v3, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationNameFragment;

    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_0

    .line 65
    .line 66
    const p0, 0x7f1404ba

    .line 67
    .line 68
    .line 69
    invoke-virtual {v3, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    const v1, 0x7f1404b9

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v2, LBa/k0;

    .line 81
    .line 82
    invoke-direct {v2, v0}, LBa/k0;-><init>(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, p0, v1, v2}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-nez v2, :cond_1

    .line 94
    .line 95
    const p0, 0x7f1404c2

    .line 96
    .line 97
    .line 98
    invoke-virtual {v3, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    const v1, 0x7f1404c1

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    new-instance v2, LBa/k0;

    .line 110
    .line 111
    invoke-direct {v2, v0}, LBa/k0;-><init>(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v3, p0, v1, v2}, Lb9/Z;->w1(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 115
    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_1
    invoke-virtual {v3}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    if-eqz v0, :cond_2

    .line 123
    .line 124
    iput-object p0, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    .line 125
    .line 126
    iput-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    .line 127
    .line 128
    :cond_2
    invoke-static {v3}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    const/4 v6, 0x0

    .line 133
    const/16 v9, 0xe

    .line 134
    .line 135
    const v5, 0x7f0a03c3

    .line 136
    .line 137
    .line 138
    const/4 v7, 0x0

    .line 139
    const/4 v8, 0x0

    .line 140
    invoke-static/range {v4 .. v9}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 141
    .line 142
    .line 143
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    .line 145
    return-object p0

    .line 146
    nop

    .line 147
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
