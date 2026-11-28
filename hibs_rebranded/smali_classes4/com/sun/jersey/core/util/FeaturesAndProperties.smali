.class public interface abstract Lcom/sun/jersey/core/util/FeaturesAndProperties;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final FEATURE_DISABLE_XML_SECURITY:Ljava/lang/String; = "com.sun.jersey.config.feature.DisableXmlSecurity"

.field public static final FEATURE_FORMATTED:Ljava/lang/String; = "com.sun.jersey.config.feature.Formatted"

.field public static final FEATURE_PRE_1_4_PROVIDER_PRECEDENCE:Ljava/lang/String; = "com.sun.jersey.config.feature.Pre14ProviderPrecedence"

.field public static final FEATURE_XMLROOTELEMENT_PROCESSING:Ljava/lang/String; = "com.sun.jersey.config.feature.XmlRootElementProcessing"


# virtual methods
.method public abstract getFeature(Ljava/lang/String;)Z
.end method

.method public abstract getFeatures()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getProperties()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end method

.method public abstract getProperty(Ljava/lang/String;)Ljava/lang/Object;
.end method
