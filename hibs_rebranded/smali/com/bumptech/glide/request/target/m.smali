.class public interface abstract Lcom/bumptech/glide/request/target/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le3/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Le3/h;"
    }
.end annotation


# static fields
.field public static final J6:I = -0x80000000


# virtual methods
.method public abstract getRequest()Lh3/c;
.end method

.method public abstract getSize(Lcom/bumptech/glide/request/target/k;)V
.end method

.method public abstract onLoadCleared(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract onLoadFailed(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract onLoadStarted(Landroid/graphics/drawable/Drawable;)V
.end method

.method public abstract onResourceReady(Ljava/lang/Object;Li3/c;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;",
            "Li3/c<",
            "-TR;>;)V"
        }
    .end annotation
.end method

.method public abstract setRequest(Lh3/c;)V
.end method
