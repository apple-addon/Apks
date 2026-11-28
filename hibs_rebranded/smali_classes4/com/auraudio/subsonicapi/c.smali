.class public final synthetic Lcom/auraudio/subsonicapi/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;


# instance fields
.field public final synthetic a:Lcom/auraudio/subsonicapi/SubsonicApiClient;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/subsonicapi/SubsonicApiClient;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/subsonicapi/c;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    return-void
.end method


# virtual methods
.method public final notify(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/c;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    invoke-static {v0, p1}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->c(Lcom/auraudio/subsonicapi/SubsonicApiClient;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    return-void
.end method
