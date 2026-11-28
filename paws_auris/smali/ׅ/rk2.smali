.class public final synthetic Lׅ/rk2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/f01;


# instance fields
.field public final synthetic A:Landroid/content/SharedPreferences;

.field public final synthetic B:Ljava/lang/String;

.field public final synthetic А:I

.field public final synthetic В:Lׅ/qn2;


# direct methods
.method public synthetic constructor <init>(Lׅ/qn2;Ljava/lang/String;ILandroid/content/SharedPreferences;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/rk2;->В:Lׅ/qn2;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/rk2;->B:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lׅ/rk2;->А:I

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/rk2;->A:Landroid/content/SharedPreferences;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onSuccess(Ljava/lang/Object;)V
    .locals 13

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Landroid/os/Bundle;

    .line 3
    .line 4
    iget-object v2, p0, Lׅ/rk2;->В:Lׅ/qn2;

    .line 5
    .line 6
    iget-object p1, v2, Lׅ/qn2;->В:Lׅ/np1;

    .line 7
    .line 8
    invoke-static {p1}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v6, v2, Lׅ/qn2;->B:Lׅ/mi2;

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v8, 0x1

    .line 16
    const-string v9, "register callback = %s"

    .line 17
    .line 18
    iget-object v5, p0, Lׅ/rk2;->B:Ljava/lang/String;

    .line 19
    .line 20
    iget v1, p0, Lׅ/rk2;->А:I

    .line 21
    .line 22
    const-class v10, Lׅ/wj;

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    if-eq v1, v0, :cond_0

    .line 26
    .line 27
    if-ne v1, v3, :cond_1

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    :cond_0
    iget-object v0, v2, Lׅ/qn2;->А:Lׅ/we2;

    .line 31
    .line 32
    new-instance v11, Lׅ/dn;

    .line 33
    .line 34
    invoke-direct {v11, v2, v0, v5}, Lׅ/dn;-><init>(Lׅ/qn2;Lׅ/we2;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lׅ/gt2;

    .line 38
    .line 39
    invoke-direct {v0, v11}, Lׅ/gt2;-><init>(Lׅ/dn;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0, v10}, Lׅ/np1;->В(Lׅ/op1;Ljava/lang/Class;)V

    .line 43
    .line 44
    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    new-instance v0, Lׅ/vp2;

    .line 48
    .line 49
    invoke-direct {v0, v8, v11}, Lׅ/vp2;-><init>(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    sget-object v11, Lׅ/mi2;->X:Lׅ/sn0;

    .line 53
    .line 54
    new-array v12, v8, [Ljava/lang/Object;

    .line 55
    .line 56
    aput-object v0, v12, v7

    .line 57
    .line 58
    invoke-virtual {v11, v9, v12}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    invoke-static {}, Lׅ/uh;->у()V

    .line 62
    .line 63
    .line 64
    iget-object v11, v6, Lׅ/mi2;->B:Ljava/util/Set;

    .line 65
    .line 66
    invoke-interface {v11, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    :cond_1
    if-eq v1, v8, :cond_2

    .line 70
    .line 71
    if-ne v1, v3, :cond_3

    .line 72
    .line 73
    :cond_2
    iget-object v3, v2, Lׅ/qn2;->А:Lׅ/we2;

    .line 74
    .line 75
    new-instance v0, Lׅ/zp2;

    .line 76
    .line 77
    iget-object v1, p0, Lׅ/rk2;->A:Landroid/content/SharedPreferences;

    .line 78
    .line 79
    invoke-direct/range {v0 .. v5}, Lׅ/zp2;-><init>(Landroid/content/SharedPreferences;Lׅ/qn2;Lׅ/we2;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    new-instance v1, Lׅ/ip1;

    .line 83
    .line 84
    const/16 v2, 0x18

    .line 85
    .line 86
    invoke-direct {v1, v2, v0}, Lׅ/ip1;-><init>(ILjava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v1, v10}, Lׅ/np1;->В(Lׅ/op1;Ljava/lang/Class;)V

    .line 90
    .line 91
    .line 92
    if-eqz v6, :cond_3

    .line 93
    .line 94
    new-instance p1, Lׅ/vp2;

    .line 95
    .line 96
    invoke-direct {p1, v7, v0}, Lׅ/vp2;-><init>(ILjava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    sget-object v0, Lׅ/mi2;->X:Lׅ/sn0;

    .line 100
    .line 101
    new-array v1, v8, [Ljava/lang/Object;

    .line 102
    .line 103
    aput-object p1, v1, v7

    .line 104
    .line 105
    invoke-virtual {v0, v9, v1}, Lׅ/sn0;->B(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lׅ/uh;->у()V

    .line 109
    .line 110
    .line 111
    iget-object v0, v6, Lׅ/mi2;->B:Ljava/util/Set;

    .line 112
    .line 113
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    :cond_3
    return-void
.end method
