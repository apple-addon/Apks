.class public Lcom/apple/android/music/figarometrics/events/PageEvent;
.super Lcom/apple/android/music/figarometrics/events/Event;
.source "MusicApp"


# static fields
.field private static pageHistory:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/figarometrics/events/PageEvent;->pageHistory:Ljava/util/LinkedList;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LN8/q;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/figarometrics/events/Event$EventType;->page:Lcom/apple/android/music/figarometrics/events/Event$EventType;

    .line 2
    .line 3
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Lcom/apple/android/music/figarometrics/events/Event$EventType;LN8/q;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/figarometrics/events/Event;->eventData:Ljava/util/HashMap;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/figarometrics/events/PageEvent;->pageHistory:Ljava/util/LinkedList;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/LinkedList;->toArray()[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "pageHistory"

    .line 15
    .line 16
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/figarometrics/events/Event;->getPage()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/figarometrics/events/PageEvent;->addPageHistory(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public addPageHistory(Ljava/lang/String;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/figarometrics/events/PageEvent;->pageHistory:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/LinkedList;->addLast(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/figarometrics/events/PageEvent;->pageHistory:Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/util/LinkedList;->size()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    const/4 p1, 0x5

    .line 13
    if-le p0, p1, :cond_0

    .line 14
    .line 15
    sget-object p0, Lcom/apple/android/music/figarometrics/events/PageEvent;->pageHistory:Ljava/util/LinkedList;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/util/LinkedList;->removeFirst()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
