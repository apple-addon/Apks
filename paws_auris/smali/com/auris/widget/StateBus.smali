.class public interface abstract Lcom/auris/widget/StateBus;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final А:Lׅ/xx0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/xx0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract getBooleanState(I)Z
.end method

.method public abstract getFloatState(I)F
.end method

.method public abstract getIntState(I)I
.end method

.method public abstract getLongState(I)J
.end method

.method public abstract getObjectState(I)Ljava/lang/Object;
.end method

.method public abstract getStateBusId()I
.end method

.method public abstract getStateMsgBus()Lcom/auris/widget/MsgBus;
.end method

.method public abstract getStringState(I)Ljava/lang/String;
.end method
