.class Lcom/microsoft/identity/common/internal/logging/Logger$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/microsoft/identity/common/internal/logging/Logger;->log(Ljava/lang/String;Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/microsoft/identity/common/internal/logging/Logger;

.field final synthetic val$containsPII:Z

.field final synthetic val$correlationID:Ljava/lang/String;

.field final synthetic val$logLevel:Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;

.field final synthetic val$message:Ljava/lang/String;

.field final synthetic val$tag:Ljava/lang/String;

.field final synthetic val$throwable:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lcom/microsoft/identity/common/internal/logging/Logger;Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->this$0:Lcom/microsoft/identity/common/internal/logging/Logger;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$logLevel:Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$containsPII:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$correlationID:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$message:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$throwable:Ljava/lang/Throwable;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$tag:Ljava/lang/String;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$logLevel:Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->this$0:Lcom/microsoft/identity/common/internal/logging/Logger;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$000(Lcom/microsoft/identity/common/internal/logging/Logger;)Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$100()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-boolean v0, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$containsPII:Z

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->this$0:Lcom/microsoft/identity/common/internal/logging/Logger;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$correlationID:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$message:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$throwable:Ljava/lang/Throwable;

    .line 34
    .line 35
    invoke-static {v0, v1, v2, v3}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$200(Lcom/microsoft/identity/common/internal/logging/Logger;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$300()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->this$0:Lcom/microsoft/identity/common/internal/logging/Logger;

    .line 46
    .line 47
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$tag:Ljava/lang/String;

    .line 48
    .line 49
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$logLevel:Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;

    .line 50
    .line 51
    invoke-static {v1, v2, v3, v0}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$400(Lcom/microsoft/identity/common/internal/logging/Logger;Ljava/lang/String;Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->this$0:Lcom/microsoft/identity/common/internal/logging/Logger;

    .line 55
    .line 56
    invoke-static {v1}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$500(Lcom/microsoft/identity/common/internal/logging/Logger;)Lcom/microsoft/identity/common/internal/logging/ILoggerCallback;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_4

    .line 61
    .line 62
    :try_start_0
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->this$0:Lcom/microsoft/identity/common/internal/logging/Logger;

    .line 63
    .line 64
    invoke-static {v1}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$500(Lcom/microsoft/identity/common/internal/logging/Logger;)Lcom/microsoft/identity/common/internal/logging/ILoggerCallback;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iget-object v2, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$tag:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v3, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$logLevel:Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;

    .line 71
    .line 72
    iget-boolean v4, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$containsPII:Z

    .line 73
    .line 74
    invoke-interface {v1, v2, v3, v0, v4}, Lcom/microsoft/identity/common/internal/logging/ILoggerCallback;->log(Ljava/lang/String;Lcom/microsoft/identity/common/internal/logging/Logger$LogLevel;Ljava/lang/String;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :catch_0
    nop

    .line 79
    iget-boolean v1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$containsPII:Z

    .line 80
    .line 81
    if-eqz v1, :cond_3

    .line 82
    .line 83
    invoke-static {}, Lcom/microsoft/identity/common/internal/logging/Logger;->access$100()Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-eqz v1, :cond_4

    .line 88
    .line 89
    :cond_3
    iget-object v1, p0, Lcom/microsoft/identity/common/internal/logging/Logger$1;->val$tag:Ljava/lang/String;

    .line 90
    .line 91
    const-string v2, "Custom log failed to log message:%s"

    .line 92
    .line 93
    const/4 v3, 0x1

    .line 94
    new-array v3, v3, [Ljava/lang/Object;

    .line 95
    .line 96
    const/4 v4, 0x0

    .line 97
    aput-object v0, v3, v4

    .line 98
    .line 99
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    :cond_4
    :goto_0
    return-void
.end method
