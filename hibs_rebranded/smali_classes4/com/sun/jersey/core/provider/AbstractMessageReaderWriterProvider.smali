.class public abstract Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/ext/MessageBodyReader;
.implements Ljavax/ws/rs/ext/MessageBodyWriter;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljavax/ws/rs/ext/MessageBodyReader<",
        "TT;>;",
        "Ljavax/ws/rs/ext/MessageBodyWriter<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final UTF8:Ljava/nio/charset/Charset;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/util/ReaderWriter;->UTF8:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    sput-object v0, Lcom/sun/jersey/core/provider/AbstractMessageReaderWriterProvider;->UTF8:Ljava/nio/charset/Charset;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final getCharset(Ljavax/ws/rs/core/MediaType;)Ljava/nio/charset/Charset;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/sun/jersey/core/util/ReaderWriter;->getCharset(Ljavax/ws/rs/core/MediaType;)Ljava/nio/charset/Charset;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final readFromAsString(Ljava/io/InputStream;Ljavax/ws/rs/core/MediaType;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/sun/jersey/core/util/ReaderWriter;->readFromAsString(Ljava/io/InputStream;Ljavax/ws/rs/core/MediaType;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final writeTo(Ljava/io/InputStream;Ljava/io/OutputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/sun/jersey/core/util/ReaderWriter;->writeTo(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    return-void
.end method

.method public static final writeTo(Ljava/io/Reader;Ljava/io/Writer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    invoke-static {p0, p1}, Lcom/sun/jersey/core/util/ReaderWriter;->writeTo(Ljava/io/Reader;Ljava/io/Writer;)V

    return-void
.end method

.method public static final writeToAsString(Ljava/lang/String;Ljava/io/OutputStream;Ljavax/ws/rs/core/MediaType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2}, Lcom/sun/jersey/core/util/ReaderWriter;->writeToAsString(Ljava/lang/String;Ljava/io/OutputStream;Ljavax/ws/rs/core/MediaType;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getSize(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljavax/ws/rs/core/MediaType;)J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljavax/ws/rs/core/MediaType;",
            ")J"
        }
    .end annotation

    const-wide/16 p1, -0x1

    return-wide p1
.end method
