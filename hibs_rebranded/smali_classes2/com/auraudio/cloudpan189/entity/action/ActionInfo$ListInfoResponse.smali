.class public Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/cloudpan189/entity/action/ActionInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ListInfoResponse"
.end annotation


# instance fields
.field public list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
            ">;"
        }
    .end annotation
.end field

.field public status:Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->status:Lcom/auraudio/cloudpan189/entity/response/SimpleResponse;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Lcom/auraudio/cloudpan189/entity/action/ActionInfo$ListInfoResponse;->list:Ljava/util/List;

    .line 13
    .line 14
    return-void
.end method
