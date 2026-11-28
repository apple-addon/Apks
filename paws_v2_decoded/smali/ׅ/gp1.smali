.class public final synthetic Lׅ/gp1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:J

.field public final synthetic B:Lׅ/zp1;

.field public final synthetic X:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lׅ/zp1;JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/gp1;->B:Lׅ/zp1;

    .line 5
    .line 6
    iput-wide p2, p0, Lׅ/gp1;->A:J

    .line 7
    .line 8
    iput-object p4, p0, Lׅ/gp1;->X:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/gp1;->B:Lׅ/zp1;

    .line 2
    .line 3
    iget-wide v1, v0, Lׅ/zp1;->S:J

    .line 4
    .line 5
    iget-wide v3, p0, Lׅ/gp1;->A:J

    .line 6
    .line 7
    iget-object v5, p0, Lׅ/gp1;->X:Ljava/lang/String;

    .line 8
    .line 9
    cmp-long v6, v1, v3

    .line 10
    .line 11
    if-nez v6, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, Lׅ/zp1;->T:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    :cond_0
    iput-wide v3, v0, Lׅ/zp1;->S:J

    .line 22
    .line 23
    iput-object v5, v0, Lׅ/zp1;->T:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v1, v0, Lׅ/zp1;->U:Lcom/maxmpz/audioplayer/preference/ButtonPref;

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0, v5}, Lׅ/zp1;->f0(Ljava/lang/String;)Lׅ/dw1;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/RawTextPreference;->setSummaryDirect(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    iget-wide v2, v0, Lׅ/zp1;->S:J

    .line 40
    .line 41
    const-wide/16 v4, 0x0

    .line 42
    .line 43
    cmp-long v6, v2, v4

    .line 44
    .line 45
    if-eqz v6, :cond_1

    .line 46
    .line 47
    const/4 v2, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v2, 0x0

    .line 50
    :goto_0
    invoke-virtual {v1, v2}, Lcom/maxmpz/audioplayer/preference/ButtonPref;->setButtonIsVisibleDirect(Z)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_3

    .line 55
    .line 56
    :cond_2
    const/4 v1, 0x7

    .line 57
    invoke-static {v0, v1}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
.end method
