.class public interface abstract LA7/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr7/L;
.implements Ls7/a;


# virtual methods
.method public abstract code()I
.end method

.method public abstract code(I)LA7/e;
.end method

.method public abstract end()V
.end method

.method public abstract getHeaders()Lv7/B;
.end method

.method public abstract getHttpVersion()Ljava/lang/String;
.end method

.method public abstract getRequest()LA7/c;
.end method

.method public abstract getSocket()Lr7/A;
.end method

.method public abstract onCompleted(Ljava/lang/Exception;)V
.end method

.method public abstract proxy(Lv7/n;)V
.end method

.method public abstract redirect(Ljava/lang/String;)V
.end method

.method public abstract send(Ljava/lang/String;)V
.end method

.method public abstract send(Ljava/lang/String;Ljava/lang/String;)V
.end method

.method public abstract send(Ljava/lang/String;Ljava/nio/ByteBuffer;)V
.end method

.method public abstract send(Ljava/lang/String;Lr7/G;)V
.end method

.method public abstract send(Ljava/lang/String;[B)V
.end method

.method public abstract send(Lorg/json/JSONArray;)V
.end method

.method public abstract send(Lorg/json/JSONObject;)V
.end method

.method public abstract sendBody(LB7/a;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LB7/a<",
            "TT;>;TT;)V"
        }
    .end annotation
.end method

.method public abstract sendFile(Ljava/io/File;)V
.end method

.method public abstract sendStream(Ljava/io/InputStream;J)V
.end method

.method public abstract setContentType(Ljava/lang/String;)V
.end method

.method public abstract setHttpVersion(Ljava/lang/String;)V
.end method

.method public abstract setSocket(Lr7/A;)V
.end method

.method public abstract writeHead()V
.end method
