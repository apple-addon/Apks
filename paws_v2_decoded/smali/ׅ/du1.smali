.class public final synthetic Lׅ/du1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/jn0;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/jn0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/du1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/du1;->A:Lׅ/jn0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/du1;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lׅ/du1;->A:Lׅ/jn0;

    .line 9
    .line 10
    iget-boolean v1, v0, Lׅ/jn0;->Х:Z

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Lׅ/jn0;->x(Z)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void

    .line 18
    :pswitch_0
    iget-object v0, p0, Lׅ/du1;->A:Lׅ/jn0;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lׅ/jn0;->Х(Z)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_1
    iget-object v0, p0, Lׅ/du1;->A:Lׅ/jn0;

    .line 25
    .line 26
    invoke-static {}, Lׅ/cu1;->X()Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    new-instance v4, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v5, "bindTimeout running="

    .line 33
    .line 34
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    const-string v5, "ShizukuGrant"

    .line 45
    .line 46
    invoke-static {v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    if-eqz v3, :cond_1

    .line 50
    .line 51
    const v3, 0x7f080971

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const v3, 0x7f08096c

    .line 56
    .line 57
    .line 58
    :goto_0
    iget v4, v0, Lׅ/jn0;->у:I

    .line 59
    .line 60
    iget-object v5, v0, Lׅ/jn0;->В:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 61
    .line 62
    invoke-virtual {v5, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    iget v5, v0, Lׅ/jn0;->у:I

    .line 67
    .line 68
    if-ne v4, v5, :cond_3

    .line 69
    .line 70
    iget-boolean v4, v0, Lׅ/jn0;->К:Z

    .line 71
    .line 72
    if-nez v4, :cond_2

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    iput-boolean v1, v0, Lׅ/jn0;->К:Z

    .line 76
    .line 77
    invoke-virtual {v0}, Lׅ/jn0;->A()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Lׅ/jn0;->х()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v2}, Lׅ/jn0;->Х(Z)V

    .line 84
    .line 85
    .line 86
    iget-object v0, v0, Lׅ/jn0;->х:Lׅ/bs1;

    .line 87
    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    invoke-virtual {v0, v3}, Lׅ/bs1;->В(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    :goto_1
    return-void

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
