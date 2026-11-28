.class public Lcom/hiby/uatlib/UATlibService$LocalBinder;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/uatlib/UATlibService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LocalBinder"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/uatlib/UATlibService;


# direct methods
.method public constructor <init>(Lcom/hiby/uatlib/UATlibService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/uatlib/UATlibService$LocalBinder;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getService()Lcom/hiby/uatlib/UATlibService;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/uatlib/UATlibService$LocalBinder;->this$0:Lcom/hiby/uatlib/UATlibService;

    .line 2
    .line 3
    return-object v0
.end method
