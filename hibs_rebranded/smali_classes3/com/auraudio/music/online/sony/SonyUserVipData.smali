.class public Lcom/auraudio/music/online/sony/SonyUserVipData;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private endDate:Lcom/auraudio/music/online/sony/SonyUserEndDate;

.field private grade:I

.field private gradeIcon:Ljava/lang/String;

.field private gradeName:Ljava/lang/String;

.field private grade_power:I

.field private isOverdue:Z

.field private isPlatRenewal:Z

.field private isRenewal:Z

.field private isWarningRemainingDays:Z

.field private phoneTailNo:Ljava/lang/String;

.field private remainingDays:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getEndDate()Lcom/auraudio/music/online/sony/SonyUserEndDate;
    .locals 3
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->endDate:Lcom/auraudio/music/online/sony/SonyUserEndDate;
    if-nez v0, :return
    new-instance v0, Lcom/auraudio/music/online/sony/SonyUserEndDate;
    invoke-direct {v0}, Lcom/auraudio/music/online/sony/SonyUserEndDate;-><init>()V
    const/16 v1, 0x833
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->setYear(I)V
    const/16 v1, 0xc
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->setMonth(I)V
    const/16 v1, 0x1f
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->setDay(I)V
    iput-object v0, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->endDate:Lcom/auraudio/music/online/sony/SonyUserEndDate;
    :return
    return-object v0
.end method

.method public getGrade()I
    .locals 1
    const/16 v0, 0xc8
    return v0
.end method

.method public getGradeIcon()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->gradeIcon:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGradeName()Ljava/lang/String;
    .locals 1
    const-string v0, "Sony Select"
    return-object v0
.end method

.method public getGrade_power()I
    .locals 1
    const/16 v0, 0xc8
    return v0
.end method

.method public getPhoneTailNo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->phoneTailNo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRemainingDays()I
    .locals 1
    const v0, 0x8eb0
    return v0
.end method

.method public isOverdue()Z
    .locals 1
    const/4 v0, 0x0
    return v0
.end method

.method public isPlatRenewal()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isPlatRenewal:Z

    .line 2
    .line 3
    return v0
.end method

.method public isRenewal()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isRenewal:Z

    .line 2
    .line 3
    return v0
.end method

.method public isWarningRemainingDays()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isWarningRemainingDays:Z

    .line 2
    .line 3
    return v0
.end method

.method public setEndDate(Lcom/auraudio/music/online/sony/SonyUserEndDate;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->endDate:Lcom/auraudio/music/online/sony/SonyUserEndDate;

    .line 2
    .line 3
    return-void
.end method

.method public setGrade(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->grade:I

    .line 2
    .line 3
    return-void
.end method

.method public setGradeIcon(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->gradeIcon:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setGradeName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->gradeName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setGrade_power(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->grade_power:I

    .line 2
    .line 3
    return-void
.end method

.method public setOverdue(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isOverdue:Z

    .line 2
    .line 3
    return-void
.end method

.method public setPhoneTailNo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->phoneTailNo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPlatRenewal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isPlatRenewal:Z

    .line 2
    .line 3
    return-void
.end method

.method public setRemainingDays(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->remainingDays:I

    .line 2
    .line 3
    return-void
.end method

.method public setRenewal(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isRenewal:Z

    .line 2
    .line 3
    return-void
.end method

.method public setWarningRemainingDays(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isWarningRemainingDays:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SonyUserVipData{endDate="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->endDate:Lcom/auraudio/music/online/sony/SonyUserEndDate;

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, ", grade="

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->grade:I

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, ", gradeIcon=\'"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->gradeIcon:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const/16 v1, 0x27

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v2, ", gradeName=\'"

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->gradeName:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v1, ", grade_power="

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    iget v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->grade_power:I

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    const-string v1, ", isOverdue="

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    iget-boolean v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isOverdue:Z

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v1, ", isPlatRenewal="

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    iget-boolean v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isPlatRenewal:Z

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v1, ", isRenewal="

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    iget-boolean v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isRenewal:Z

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v1, ", isWarningRemainingDays="

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-boolean v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->isWarningRemainingDays:Z

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    const-string v1, ", remainingDays="

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    iget v1, p0, Lcom/auraudio/music/online/sony/SonyUserVipData;->remainingDays:I

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    const/16 v1, 0x7d

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    return-object v0
.end method
