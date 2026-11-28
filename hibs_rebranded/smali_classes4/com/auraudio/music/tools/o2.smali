.class public final synthetic Lcom/auraudio/music/tools/o2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/SmartPlayerApplication;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/SmartPlayerApplication;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/o2;->a:Lcom/auraudio/music/tools/SmartPlayerApplication;

    return-void
.end method


# virtual methods
.method public final uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/o2;->a:Lcom/auraudio/music/tools/SmartPlayerApplication;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->a(Lcom/auraudio/music/tools/SmartPlayerApplication;Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method
