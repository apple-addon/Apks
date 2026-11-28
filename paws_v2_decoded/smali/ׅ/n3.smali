.class public final synthetic Lׅ/n3;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/n3;->B:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final В()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/n3;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    packed-switch v0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    return-void

    .line 8
    :pswitch_0
    sget-object v0, Lׅ/y31;->k:Lׅ/y31;

    .line 9
    .line 10
    sget v2, Lׅ/y31;->n:I

    .line 11
    .line 12
    if-lez v2, :cond_2

    .line 13
    .line 14
    iget v2, v0, Lׅ/kd;->h:I

    .line 15
    .line 16
    const/4 v3, 0x4

    .line 17
    if-ne v2, v3, :cond_3

    .line 18
    .line 19
    iget-boolean v4, v0, Lׅ/kd;->c:Z

    .line 20
    .line 21
    if-nez v4, :cond_3

    .line 22
    .line 23
    sget-boolean v4, Lׅ/y31;->s:Z

    .line 24
    .line 25
    if-nez v4, :cond_3

    .line 26
    .line 27
    sget-wide v4, Lׅ/y31;->r:J

    .line 28
    .line 29
    const-wide/16 v6, 0x0

    .line 30
    .line 31
    cmp-long v8, v4, v6

    .line 32
    .line 33
    if-nez v8, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    sput-wide v6, Lׅ/y31;->r:J

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    sput-boolean v4, Lׅ/y31;->s:Z

    .line 40
    .line 41
    if-eq v2, v3, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iput-boolean v1, v0, Lׅ/kd;->e:Z

    .line 45
    .line 46
    iput v4, v0, Lׅ/kd;->h:I

    .line 47
    .line 48
    invoke-virtual {v0}, Lׅ/kd;->В()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    :cond_3
    :goto_0
    return-void

    .line 56
    :pswitch_1
    invoke-static {v1}, Ljava/lang/System;->exit(I)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Ljava/lang/RuntimeException;

    .line 60
    .line 61
    const-string v1, "System.exit returned normally, while it was supposed to halt JVM."

    .line 62
    .line 63
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :pswitch_2
    sget-object v0, Lׅ/z10;->Р:Lj$/util/concurrent/ConcurrentHashMap;

    .line 68
    .line 69
    invoke-virtual {v0}, Lj$/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    if-eqz v2, :cond_4

    .line 82
    .line 83
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Ljava/util/Map$Entry;

    .line 88
    .line 89
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    check-cast v2, Lׅ/x10;

    .line 94
    .line 95
    invoke-virtual {v2, v1, v1}, Lׅ/m30;->С(ZZ)Z

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    sget-object v0, Lׅ/z10;->Н:Lׅ/z10;

    .line 100
    .line 101
    invoke-virtual {v0, v1, v1}, Lׅ/m30;->С(ZZ)Z

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :pswitch_3
    sget v0, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/AlarmManagerSchedulerBroadcastReceiver;->В:I

    .line 106
    .line 107
    return-void

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
