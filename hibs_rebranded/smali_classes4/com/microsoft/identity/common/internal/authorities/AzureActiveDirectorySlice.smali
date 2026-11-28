.class public Lcom/microsoft/identity/common/internal/authorities/AzureActiveDirectorySlice;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private mDataCenter:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "dc"
    .end annotation
.end field

.field private mSlice:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "slice"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getDC()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/authorities/AzureActiveDirectorySlice;->mDataCenter:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSlice()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/identity/common/internal/authorities/AzureActiveDirectorySlice;->mSlice:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
