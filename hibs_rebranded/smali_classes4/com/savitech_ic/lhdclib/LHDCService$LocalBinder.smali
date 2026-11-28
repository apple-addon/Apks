.class public Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;
.super Landroid/os/Binder;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/savitech_ic/lhdclib/LHDCService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "LocalBinder"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCService;


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/os/Binder;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getService()Lcom/savitech_ic/lhdclib/LHDCService;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/savitech_ic/lhdclib/LHDCService$LocalBinder;->this$0:Lcom/savitech_ic/lhdclib/LHDCService;

    .line 2
    .line 3
    return-object v0
.end method
