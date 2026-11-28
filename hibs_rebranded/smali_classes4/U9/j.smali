.class public interface abstract annotation LU9/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation LU9/j;
        debugLogs = false
        debugLogsDetailed = false
        reparationLimitCandidates = false
        vectorCacheSimdPaddingOff = false
    .end subannotation
.end annotation


# virtual methods
.method public abstract debugLogs()Z
.end method

.method public abstract debugLogsDetailed()Z
.end method

.method public abstract reparationLimitCandidates()Z
.end method

.method public abstract vectorCacheSimdPaddingOff()Z
.end method
