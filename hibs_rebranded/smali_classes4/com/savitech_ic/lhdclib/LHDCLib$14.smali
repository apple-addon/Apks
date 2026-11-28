.class Lcom/savitech_ic/lhdclib/LHDCLib$14;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/savitech_ic/lhdclib/LHDCLib;->setTargetBitRate(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

.field final synthetic val$bitRate:I


# direct methods
.method public constructor <init>(Lcom/savitech_ic/lhdclib/LHDCLib;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/savitech_ic/lhdclib/LHDCLib$14;->this$0:Lcom/savitech_ic/lhdclib/LHDCLib;

    .line 2
    .line 3
    iput p2, p0, Lcom/savitech_ic/lhdclib/LHDCLib$14;->val$bitRate:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/savitech_ic/lhdclib/LHDCLib$14;->val$bitRate:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/savitech_ic/lhdclib/LHDCJNILib;->setBitRate(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
