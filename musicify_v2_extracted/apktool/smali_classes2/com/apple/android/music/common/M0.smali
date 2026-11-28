.class public final Lcom/apple/android/music/common/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/g<",
        "Lcom/apple/android/music/model/notifications/InappPayload;",
        "Lcom/apple/android/music/common/O0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/O0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/O0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/M0;->a:Lcom/apple/android/music/common/O0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/M0;->a:Lcom/apple/android/music/common/O0;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/common/O0;->f:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/notifications/InappPayload;->getCommandPayload()Lcom/apple/android/music/model/notifications/CommandPayload;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/CommandPayload;->getParameters()Lcom/apple/android/music/model/notifications/TemplateParameters;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iput-object p1, p0, Lcom/apple/android/music/common/O0;->g:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 29
    .line 30
    const/16 p1, 0x459

    .line 31
    .line 32
    iput p1, p0, Lcom/apple/android/music/common/O0;->e:I

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    iput-boolean p1, p0, Lcom/apple/android/music/common/w0;->b:Z

    .line 37
    .line 38
    return-object p0
.end method
