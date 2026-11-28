.class public Lorg/teleal/common/jdoc/EasyDoclet$LogWriter;
.super Ljava/io/Writer;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/teleal/common/jdoc/EasyDoclet;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LogWriter"
.end annotation


# instance fields
.field level:Ljava/util/logging/Level;

.field final synthetic this$0:Lorg/teleal/common/jdoc/EasyDoclet;


# direct methods
.method public constructor <init>(Lorg/teleal/common/jdoc/EasyDoclet;Ljava/util/logging/Level;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/teleal/common/jdoc/EasyDoclet$LogWriter;->this$0:Lorg/teleal/common/jdoc/EasyDoclet;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/io/Writer;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lorg/teleal/common/jdoc/EasyDoclet$LogWriter;->level:Ljava/util/logging/Level;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    return-void
.end method

.method public flush()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    return-void
.end method

.method public write([CII)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p2, Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {p1, p3}, Ljava/util/Arrays;->copyOf([CI)[C

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, Ljava/lang/String;-><init>([C)V

    .line 8
    .line 9
    .line 10
    const-string p1, "\n"

    .line 11
    .line 12
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    const-string p1, "\r"

    .line 19
    .line 20
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    const-string p1, " "

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lorg/teleal/common/jdoc/EasyDoclet$LogWriter;->this$0:Lorg/teleal/common/jdoc/EasyDoclet;

    .line 35
    .line 36
    invoke-static {p1}, Lorg/teleal/common/jdoc/EasyDoclet;->access$000(Lorg/teleal/common/jdoc/EasyDoclet;)Ljava/util/logging/Logger;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object p3, p0, Lorg/teleal/common/jdoc/EasyDoclet$LogWriter;->level:Ljava/util/logging/Level;

    .line 41
    .line 42
    invoke-virtual {p1, p3, p2}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method
