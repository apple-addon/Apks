.class Lcom/auraudio/music/tools/SmartPlayerApplication$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb4/b$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/SmartPlayerApplication;->onCreate()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/SmartPlayerApplication$2;->this$0:Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAppNotResponding(Lb4/a;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/LogWriter;->getInstance()Lcom/hiby/music/sdk/util/LogWriter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/hiby/music/sdk/util/LogWriter;->recordErrorLog(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
