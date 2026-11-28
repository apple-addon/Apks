.class public interface abstract Lcom/sun/jersey/api/client/config/ClientConfig;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/util/FeaturesAndProperties;


# static fields
.field public static final PROPERTY_BUFFER_RESPONSE_ENTITY_ON_EXCEPTION:Ljava/lang/String; = "com.sun.jersey.client.property.bufferResponseEntityOnException"

.field public static final PROPERTY_CHUNKED_ENCODING_SIZE:Ljava/lang/String; = "com.sun.jersey.client.property.chunkedEncodingSize"

.field public static final PROPERTY_CONNECT_TIMEOUT:Ljava/lang/String; = "com.sun.jersey.client.property.connectTimeout"

.field public static final PROPERTY_FOLLOW_REDIRECTS:Ljava/lang/String; = "com.sun.jersey.client.property.followRedirects"

.field public static final PROPERTY_READ_TIMEOUT:Ljava/lang/String; = "com.sun.jersey.client.property.readTimeout"

.field public static final PROPERTY_THREADPOOL_SIZE:Ljava/lang/String; = "com.sun.jersey.client.property.threadpoolSize"


# virtual methods
.method public abstract getClasses()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end method

.method public abstract getPropertyAsFeature(Ljava/lang/String;)Z
.end method

.method public abstract getSingletons()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method
