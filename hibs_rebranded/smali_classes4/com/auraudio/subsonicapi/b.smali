.class public final synthetic Lcom/auraudio/subsonicapi/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lokhttp3/Interceptor;


# instance fields
.field public final synthetic a:Lcom/auraudio/subsonicapi/SubsonicApiClient;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/subsonicapi/SubsonicApiClient;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/subsonicapi/b;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    return-void
.end method


# virtual methods
.method public final intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/b;->a:Lcom/auraudio/subsonicapi/SubsonicApiClient;

    invoke-static {v0, p1}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->b(Lcom/auraudio/subsonicapi/SubsonicApiClient;Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;

    move-result-object p1

    return-object p1
.end method
