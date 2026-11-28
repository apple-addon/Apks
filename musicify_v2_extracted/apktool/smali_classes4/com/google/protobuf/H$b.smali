.class public abstract Lcom/google/protobuf/H$b;
.super Lcom/google/protobuf/H;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lcom/google/protobuf/H$b<",
        "TMessageType;TBuilderType;>;BuilderType:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/google/protobuf/H<",
        "TMessageType;TBuilderType;>;",
        "Lcom/google/protobuf/h0;"
    }
.end annotation


# instance fields
.field public d:Lcom/google/protobuf/D;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/H$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/H;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/protobuf/H$b;->d:Lcom/google/protobuf/D;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getDefaultInstanceForType()Lcom/google/protobuf/g0;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/H;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/H;

    .line 6
    .line 7
    return-object p0
.end method

.method public final newBuilderForType()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/H;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/H$a;

    .line 6
    .line 7
    return-object p0
.end method

.method public final toBuilder()Lcom/google/protobuf/g0$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/H;->a()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/google/protobuf/H$a;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    throw p0
.end method
