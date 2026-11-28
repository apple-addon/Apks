.class Lcom/activeandroid/ModelInfo$1;
.super Ljava/util/HashMap;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/activeandroid/ModelInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/HashMap<",
        "Ljava/lang/Class<",
        "*>;",
        "Lcom/activeandroid/serializer/TypeSerializer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/activeandroid/ModelInfo;


# direct methods
.method public constructor <init>(Lcom/activeandroid/ModelInfo;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/activeandroid/ModelInfo$1;->this$0:Lcom/activeandroid/ModelInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/activeandroid/serializer/CalendarSerializer;

    .line 7
    .line 8
    invoke-direct {p1}, Lcom/activeandroid/serializer/CalendarSerializer;-><init>()V

    .line 9
    .line 10
    .line 11
    const-class v0, Ljava/util/Calendar;

    .line 12
    .line 13
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/activeandroid/serializer/SqlDateSerializer;

    .line 17
    .line 18
    invoke-direct {p1}, Lcom/activeandroid/serializer/SqlDateSerializer;-><init>()V

    .line 19
    .line 20
    .line 21
    const-class v0, Ljava/sql/Date;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/activeandroid/serializer/UtilDateSerializer;

    .line 27
    .line 28
    invoke-direct {p1}, Lcom/activeandroid/serializer/UtilDateSerializer;-><init>()V

    .line 29
    .line 30
    .line 31
    const-class v0, Ljava/util/Date;

    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    new-instance p1, Lcom/activeandroid/serializer/FileSerializer;

    .line 37
    .line 38
    invoke-direct {p1}, Lcom/activeandroid/serializer/FileSerializer;-><init>()V

    .line 39
    .line 40
    .line 41
    const-class v0, Ljava/io/File;

    .line 42
    .line 43
    invoke-virtual {p0, v0, p1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    return-void
.end method
