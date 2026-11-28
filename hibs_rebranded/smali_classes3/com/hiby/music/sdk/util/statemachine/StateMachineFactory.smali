.class public Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;,
        Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;,
        Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;,
        Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;,
        Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;
    }
.end annotation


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

.method public static createProxy(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;

    .line 4
    .line 5
    invoke-direct {v2}, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    const-class v4, Lcom/hiby/music/sdk/util/statemachine/MachineState;

    .line 13
    .line 14
    invoke-static {v3, v4}, Lcom/hiby/music/sdk/util/statemachine/Reflections;->getFields(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    check-cast v5, Ljava/lang/reflect/Field;

    .line 33
    .line 34
    invoke-virtual {v5, v4}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    check-cast v6, Lcom/hiby/music/sdk/util/statemachine/MachineState;

    .line 39
    .line 40
    new-instance v7, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 41
    .line 42
    invoke-interface {v6}, Lcom/hiby/music/sdk/util/statemachine/MachineState;->name()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    invoke-direct {v7, v8}, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v8, v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->mStateMap:Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-interface {v6}, Lcom/hiby/music/sdk/util/statemachine/MachineState;->name()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-virtual {v8, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    const-class v6, Lcom/hiby/music/sdk/util/statemachine/InitState;

    .line 59
    .line 60
    invoke-virtual {v5, v6}, Ljava/lang/reflect/Field;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, Lcom/hiby/music/sdk/util/statemachine/InitState;

    .line 65
    .line 66
    if-eqz v5, :cond_0

    .line 67
    .line 68
    iget-object v5, v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->currentState:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 69
    .line 70
    if-nez v5, :cond_0

    .line 71
    .line 72
    iput-object v7, v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->currentState:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    const-class v4, Lcom/hiby/music/sdk/util/statemachine/Transitions;

    .line 80
    .line 81
    invoke-static {v3, v4}, Lcom/hiby/music/sdk/util/statemachine/Reflections;->getMethods(Ljava/lang/Class;Ljava/lang/Class;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_4

    .line 94
    .line 95
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    check-cast v5, Ljava/lang/reflect/Method;

    .line 100
    .line 101
    new-instance v6, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;

    .line 102
    .line 103
    invoke-direct {v6}, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;-><init>()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v5, v4}, Ljava/lang/reflect/Method;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 107
    .line 108
    .line 109
    move-result-object v7

    .line 110
    check-cast v7, Lcom/hiby/music/sdk/util/statemachine/Transitions;

    .line 111
    .line 112
    invoke-interface {v7}, Lcom/hiby/music/sdk/util/statemachine/Transitions;->NotChange()Z

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    iput-boolean v8, v6, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->noChange:Z

    .line 117
    .line 118
    iput-object v5, v6, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->method:Ljava/lang/reflect/Method;

    .line 119
    .line 120
    invoke-interface {v7}, Lcom/hiby/music/sdk/util/statemachine/Transitions;->value()[Lcom/hiby/music/sdk/util/statemachine/Transition;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    array-length v8, v7

    .line 125
    const/4 v9, 0x0

    .line 126
    :goto_2
    if-ge v9, v8, :cond_3

    .line 127
    .line 128
    aget-object v10, v7, v9

    .line 129
    .line 130
    new-instance v11, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;

    .line 131
    .line 132
    invoke-direct {v11}, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;-><init>()V

    .line 133
    .line 134
    .line 135
    iget-object v12, v6, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->map:Ljava/util/HashMap;

    .line 136
    .line 137
    invoke-interface {v10}, Lcom/hiby/music/sdk/util/statemachine/Transition;->from()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v13

    .line 141
    invoke-virtual {v12, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v12

    .line 145
    if-eqz v12, :cond_2

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_2
    iget-object v12, v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->mStateMap:Ljava/util/HashMap;

    .line 149
    .line 150
    invoke-interface {v10}, Lcom/hiby/music/sdk/util/statemachine/Transition;->from()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    invoke-virtual {v12, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    check-cast v12, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 159
    .line 160
    iput-object v12, v11, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;->from:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 161
    .line 162
    iget-object v12, v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->mStateMap:Ljava/util/HashMap;

    .line 163
    .line 164
    invoke-interface {v10}, Lcom/hiby/music/sdk/util/statemachine/Transition;->to()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {v12, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v10

    .line 172
    check-cast v10, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 173
    .line 174
    iput-object v10, v11, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;->to:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 175
    .line 176
    iget-object v10, v6, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;->map:Ljava/util/HashMap;

    .line 177
    .line 178
    iget-object v12, v11, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionOfSM;->from:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

    .line 179
    .line 180
    invoke-virtual {v10, v12, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    :goto_3
    add-int/2addr v9, v0

    .line 184
    goto :goto_2

    .line 185
    :cond_3
    iget-object v7, v2, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->mTransitionMap:Ljava/util/HashMap;

    .line 186
    .line 187
    invoke-virtual {v5}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-virtual {v7, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {v3}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    new-array v0, v0, [Ljava/lang/Class;

    .line 204
    .line 205
    aput-object p0, v0, v1

    .line 206
    .line 207
    new-instance p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;

    .line 208
    .line 209
    invoke-direct {p0, p1, v2}, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$MethodInvocationHandler;-><init>(Ljava/lang/Object;Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;)V

    .line 210
    .line 211
    .line 212
    invoke-static {v3, v0, p0}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    return-object p0
.end method
