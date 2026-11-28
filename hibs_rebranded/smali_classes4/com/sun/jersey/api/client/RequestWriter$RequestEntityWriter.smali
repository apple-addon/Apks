.class public interface abstract Lcom/sun/jersey/api/client/RequestWriter$RequestEntityWriter;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/RequestWriter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "RequestEntityWriter"
.end annotation


# virtual methods
.method public abstract getMediaType()Ljavax/ws/rs/core/MediaType;
.end method

.method public abstract getSize()J
.end method

.method public abstract writeRequestEntity(Ljava/io/OutputStream;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
