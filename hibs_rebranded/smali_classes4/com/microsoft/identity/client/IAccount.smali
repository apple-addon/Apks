.class public interface abstract Lcom/microsoft/identity/client/IAccount;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;
.implements Lcom/microsoft/identity/client/IClaimable;


# virtual methods
.method public abstract getAuthority()Ljava/lang/String;
    .annotation build Lf/O;
    .end annotation
.end method

.method public abstract getId()Ljava/lang/String;
    .annotation build Lf/O;
    .end annotation
.end method
