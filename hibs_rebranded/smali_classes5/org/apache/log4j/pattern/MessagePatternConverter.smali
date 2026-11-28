.class public final Lorg/apache/log4j/pattern/MessagePatternConverter;
.super Lorg/apache/log4j/pattern/LoggingEventPatternConverter;
.source "SourceFile"


# static fields
.field private static final INSTANCE:Lorg/apache/log4j/pattern/MessagePatternConverter;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lorg/apache/log4j/pattern/MessagePatternConverter;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/apache/log4j/pattern/MessagePatternConverter;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lorg/apache/log4j/pattern/MessagePatternConverter;->INSTANCE:Lorg/apache/log4j/pattern/MessagePatternConverter;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "Message"

    .line 2
    .line 3
    const-string v1, "message"

    .line 4
    .line 5
    invoke-direct {p0, v0, v1}, Lorg/apache/log4j/pattern/LoggingEventPatternConverter;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static newInstance([Ljava/lang/String;)Lorg/apache/log4j/pattern/MessagePatternConverter;
    .locals 0

    .line 1
    sget-object p0, Lorg/apache/log4j/pattern/MessagePatternConverter;->INSTANCE:Lorg/apache/log4j/pattern/MessagePatternConverter;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public format(Lorg/apache/log4j/spi/LoggingEvent;Ljava/lang/StringBuffer;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lorg/apache/log4j/spi/LoggingEvent;->getRenderedMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2, p1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 6
    .line 7
    .line 8
    return-void
.end method
