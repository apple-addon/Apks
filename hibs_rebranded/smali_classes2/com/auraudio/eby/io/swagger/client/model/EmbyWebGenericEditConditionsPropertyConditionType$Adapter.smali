.class public Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType$Adapter;
.super Lcom/google/gson/TypeAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Adapter"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/gson/TypeAdapter<",
        "Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/gson/TypeAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/google/gson/stream/JsonReader;)Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/google/gson/stream/JsonReader;->nextString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;->b(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public b(Lcom/google/gson/stream/JsonWriter;Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p1, p2}, Lcom/google/gson/stream/JsonWriter;->value(Ljava/lang/String;)Lcom/google/gson/stream/JsonWriter;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic read(Lcom/google/gson/stream/JsonReader;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType$Adapter;->a(Lcom/google/gson/stream/JsonReader;)Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic write(Lcom/google/gson/stream/JsonWriter;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p2, Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType$Adapter;->b(Lcom/google/gson/stream/JsonWriter;Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
