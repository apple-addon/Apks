.class public interface abstract Lcom/auraudio/music/qr/QrManager$OnDecodeCallback;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/qr/QrManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OnDecodeCallback"
.end annotation


# virtual methods
.method public abstract onDecodeFailed(Ljava/lang/String;Ljava/lang/Exception;)V
.end method

.method public abstract onDecoded(Ljava/lang/String;Ljava/lang/String;)V
.end method
