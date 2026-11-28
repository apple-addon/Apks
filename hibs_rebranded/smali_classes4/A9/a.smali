.class public final LA9/a;
.super LA9/b;
.source "SourceFile"


# static fields
.field public static a:LA9/k;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LA9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()LA9/k;
    .locals 1

    .line 1
    sget-object v0, LA9/a;->a:LA9/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LA9/a;

    .line 6
    .line 7
    invoke-direct {v0}, LA9/a;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LA9/a;->a:LA9/k;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LA9/a;->a:LA9/k;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public x2(Ljava/io/InputStream;I)Ljava/nio/charset/Charset;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, LA9/q;->a()Ljava/nio/charset/Charset;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    instance-of v0, p1, Ljava/io/BufferedInputStream;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/io/BufferedInputStream;

    .line 10
    .line 11
    const/16 v1, 0x1000

    .line 12
    .line 13
    invoke-direct {v0, p1, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    .line 14
    .line 15
    .line 16
    move-object p1, v0

    .line 17
    :cond_0
    invoke-static {p1}, LF9/c;->c(Ljava/io/InputStream;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    const-string p1, "US-ASCII"

    .line 24
    .line 25
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    :cond_1
    return-object p2
.end method
