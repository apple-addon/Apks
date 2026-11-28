.class final Lorg/apache/log4j/chainsaw/MyTableModel$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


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


# virtual methods
.method public compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 5

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 v0, -0x1

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    return v0

    .line 11
    :cond_1
    const/4 v1, 0x1

    .line 12
    if-nez p2, :cond_2

    .line 13
    .line 14
    return v1

    .line 15
    :cond_2
    check-cast p1, Lorg/apache/log4j/chainsaw/EventDetails;

    .line 16
    .line 17
    check-cast p2, Lorg/apache/log4j/chainsaw/EventDetails;

    .line 18
    .line 19
    invoke-virtual {p1}, Lorg/apache/log4j/chainsaw/EventDetails;->getTimeStamp()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-virtual {p2}, Lorg/apache/log4j/chainsaw/EventDetails;->getTimeStamp()J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    cmp-long v4, v2, p1

    .line 28
    .line 29
    if-gez v4, :cond_3

    .line 30
    .line 31
    return v1

    .line 32
    :cond_3
    return v0
.end method
