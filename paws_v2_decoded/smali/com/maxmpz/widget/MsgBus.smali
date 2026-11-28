.class public interface abstract Lcom/maxmpz/widget/MsgBus;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:Lׅ/qw0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/qw0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public abstract B(Ljava/lang/Object;IIILjava/lang/Object;)V
.end method

.method public abstract getId()I
.end method

.method public abstract post(IIILjava/lang/Object;)V
.end method

.method public abstract subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;
.end method

.method public abstract unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;
.end method

.method public abstract А(I)V
.end method

.method public abstract В(Ljava/lang/Object;IIILjava/lang/Object;)V
.end method
