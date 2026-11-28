.class Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "StateMachine"
.end annotation


# instance fields
.field currentState:Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;

.field mStateMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateOfSM;",
            ">;"
        }
    .end annotation
.end field

.field mTransitionMap:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$TransitionList;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->mStateMap:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/hiby/music/sdk/util/statemachine/StateMachineFactory$StateMachine;->mTransitionMap:Ljava/util/HashMap;

    .line 17
    .line 18
    return-void
.end method
