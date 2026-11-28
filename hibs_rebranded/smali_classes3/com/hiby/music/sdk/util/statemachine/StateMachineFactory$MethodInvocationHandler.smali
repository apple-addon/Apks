.class Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MethodInvocationHandler"
.end annotation


# instance fields
.field handler:Ljava/lang/Object;

.field machine:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->machine:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->handler:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p1, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->machine:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;

    .line 3
    .line 4
    iget-object p1, p1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->mTransitionMap:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    const-string p1, ""

    .line 20
    .line 21
    new-instance p3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v1, "Method("

    .line 27
    .line 28
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p2, ") cann\'t get transitions."

    .line 39
    .line 40
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .line 49
    .line 50
    monitor-exit p0

    .line 51
    return-object v0

    .line 52
    :catchall_0
    move-exception p1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    iget-boolean v1, p1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->noChange:Z

    .line 55
    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    iget-object v1, p1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->map:Ljava/util/HashMap;

    .line 59
    .line 60
    iget-object v2, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->machine:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;

    .line 61
    .line 62
    iget-object v2, v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->currentState:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 63
    .line 64
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;

    .line 69
    .line 70
    if-nez v1, :cond_1

    .line 71
    .line 72
    const-string p1, ""

    .line 73
    .line 74
    new-instance p3, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v1, "Method("

    .line 80
    .line 81
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string p2, ") do not have transition begin of state:"

    .line 92
    .line 93
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    iget-object p2, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->machine:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;

    .line 97
    .line 98
    iget-object p2, p2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->currentState:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 99
    .line 100
    iget-object p2, p2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;->name:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    invoke-static {p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    monitor-exit p0

    .line 113
    return-object v0

    .line 114
    :cond_1
    move-object v0, v1

    .line 115
    :cond_2
    iget-object p2, p1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->method:Ljava/lang/reflect/Method;

    .line 116
    .line 117
    iget-object v1, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->handler:Ljava/lang/Object;

    .line 118
    .line 119
    invoke-virtual {p2, v1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    iget-boolean p1, p1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->noChange:Z

    .line 124
    .line 125
    if-nez p1, :cond_3

    .line 126
    .line 127
    const-string p1, ""

    .line 128
    .line 129
    new-instance p3, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-object v1, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->machine:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;

    .line 135
    .line 136
    iget-object v1, v1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->currentState:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 137
    .line 138
    iget-object v1, v1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;->name:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, " to "

    .line 144
    .line 145
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v1, v0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;->to:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 149
    .line 150
    iget-object v1, v1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;->name:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    invoke-static {p1, p3}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;->machine:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;

    .line 163
    .line 164
    iget-object p3, v0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;->to:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 165
    .line 166
    iput-object p3, p1, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->currentState:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 167
    .line 168
    :cond_3
    monitor-exit p0

    .line 169
    return-object p2

    .line 170
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 171
    throw p1
.end method
