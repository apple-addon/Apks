.class Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/spi/service/ServiceFinder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AbstractLazyIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field configs:Ljava/util/Enumeration;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Enumeration<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation
.end field

.field final ignoreOnClassNotFound:Z

.field final loader:Ljava/lang/ClassLoader;

.field nextName:Ljava/lang/String;

.field pending:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field returned:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final service:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field final serviceName:Ljava/lang/String;


# direct methods
.method private constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            "Z)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->configs:Ljava/util/Enumeration;

    .line 4
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->pending:Ljava/util/Iterator;

    .line 5
    new-instance v1, Ljava/util/TreeSet;

    invoke-direct {v1}, Ljava/util/TreeSet;-><init>()V

    iput-object v1, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->returned:Ljava/util/Set;

    .line 6
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 7
    iput-object p1, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 8
    iput-object p2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 9
    iput-object p3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->loader:Ljava/lang/ClassLoader;

    .line 10
    iput-boolean p4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->ignoreOnClassNotFound:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;ZLcom/sun/jersey/spi/service/ServiceFinder$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/ClassLoader;Z)V

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sun/jersey/spi/service/ServiceConfigurationError;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->setConfigs()V

    .line 8
    .line 9
    .line 10
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 11
    .line 12
    if-nez v0, :cond_8

    .line 13
    .line 14
    :goto_1
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->pending:Ljava/util/Iterator;

    .line 15
    .line 16
    if-eqz v0, :cond_6

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    goto/16 :goto_5

    .line 25
    .line 26
    :cond_2
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->pending:Ljava/util/Iterator;

    .line 27
    .line 28
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 35
    .line 36
    iget-boolean v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->ignoreOnClassNotFound:Z

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    const/4 v2, 0x0

    .line 41
    :try_start_0
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->loader:Ljava/lang/ClassLoader;

    .line 42
    .line 43
    invoke-static {v0, v3}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->classForNameWithException(Ljava/lang/String;Ljava/lang/ClassLoader;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassFormatError; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catch_0
    move-exception v0

    .line 48
    goto :goto_2

    .line 49
    :catch_1
    move-exception v0

    .line 50
    goto :goto_3

    .line 51
    :catch_2
    nop

    .line 52
    goto :goto_4

    .line 53
    :goto_2
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    sget-object v4, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    .line 58
    .line 59
    invoke-virtual {v3, v4}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_3

    .line 64
    .line 65
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v6, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 76
    .line 77
    invoke-static {v0, v5, v6}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_FORMAT_ERROR(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v3, v4, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    iput-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :goto_3
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget-object v4, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_4

    .line 98
    .line 99
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 108
    .line 109
    iget-object v6, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 110
    .line 111
    invoke-static {v0, v5, v6}, Lcom/sun/jersey/impl/SpiMessages;->DEPENDENT_CLASS_OF_PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v3, v4, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    iput-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :goto_4
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    sget-object v3, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    .line 126
    .line 127
    invoke-virtual {v0, v3}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_5

    .line 132
    .line 133
    invoke-static {}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$600()Ljava/util/logging/Logger;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    iget-object v4, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 138
    .line 139
    iget-object v5, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->service:Ljava/lang/Class;

    .line 140
    .line 141
    invoke-static {v4, v5}, Lcom/sun/jersey/impl/SpiMessages;->PROVIDER_NOT_FOUND(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    invoke-virtual {v0, v3, v4}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :cond_5
    iput-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->nextName:Ljava/lang/String;

    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_6
    :goto_5
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->configs:Ljava/util/Enumeration;

    .line 153
    .line 154
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    if-nez v0, :cond_7

    .line 159
    .line 160
    const/4 v0, 0x0

    .line 161
    return v0

    .line 162
    :cond_7
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 163
    .line 164
    iget-object v2, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->configs:Ljava/util/Enumeration;

    .line 165
    .line 166
    invoke-interface {v2}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v2

    .line 170
    check-cast v2, Ljava/net/URL;

    .line 171
    .line 172
    iget-object v3, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->returned:Ljava/util/Set;

    .line 173
    .line 174
    invoke-static {v0, v2, v3}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$500(Ljava/lang/String;Ljava/net/URL;Ljava/util/Set;)Ljava/util/Iterator;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->pending:Ljava/util/Iterator;

    .line 179
    .line 180
    goto/16 :goto_1

    .line 181
    .line 182
    :cond_8
    return v1
.end method

.method public remove()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw v0
.end method

.method public final setConfigs()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->configs:Ljava/util/Enumeration;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v1, "META-INF/services/"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->loader:Ljava/lang/ClassLoader;

    .line 25
    .line 26
    invoke-static {v1, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$200(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/util/Enumeration;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v0, v1}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$300(Ljava/lang/String;Ljava/util/Enumeration;)Ljava/util/Enumeration;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->configs:Ljava/util/Enumeration;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_0
    move-exception v0

    .line 38
    iget-object v1, p0, Lcom/sun/jersey/spi/service/ServiceFinder$AbstractLazyIterator;->serviceName:Ljava/lang/String;

    .line 39
    .line 40
    new-instance v2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    const-string v3, ": "

    .line 46
    .line 47
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v1, v0}, Lcom/sun/jersey/spi/service/ServiceFinder;->access$400(Ljava/lang/String;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    :goto_0
    return-void
.end method
