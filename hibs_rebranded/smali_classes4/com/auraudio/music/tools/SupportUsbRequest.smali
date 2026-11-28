.class public interface abstract Lcom/auraudio/music/tools/SupportUsbRequest;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final GETSUPPORTDEVICE:Ljava/lang/String; = "app/support/getSupportDevice"


# virtual methods
.method public abstract downLoadMusicLrcFile(Ljava/util/Map;)Lja/B;
    .param p1    # Ljava/util/Map;
        .annotation runtime Lretrofit2/http/FieldMap;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lja/B<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    .annotation runtime Lretrofit2/http/FormUrlEncoded;
    .end annotation

    .annotation runtime Lretrofit2/http/POST;
        value = "app/support/getSupportDevice"
    .end annotation
.end method
