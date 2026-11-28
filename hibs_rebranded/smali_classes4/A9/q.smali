.class public LA9/q;
.super Ljava/nio/charset/Charset;
.source "SourceFile"


# static fields
.field public static a:Ljava/nio/charset/Charset;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "void"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Ljava/nio/charset/Charset;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static a()Ljava/nio/charset/Charset;
    .locals 1

    .line 1
    sget-object v0, LA9/q;->a:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LA9/q;

    .line 6
    .line 7
    invoke-direct {v0}, LA9/q;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LA9/q;->a:Ljava/nio/charset/Charset;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LA9/q;->a:Ljava/nio/charset/Charset;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public contains(Ljava/nio/charset/Charset;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public newDecoder()Ljava/nio/charset/CharsetDecoder;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "This is no real Charset but a flag you should test for!"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method

.method public newEncoder()Ljava/nio/charset/CharsetEncoder;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v1, "This is no real Charset but a flag you should test for!"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw v0
.end method
