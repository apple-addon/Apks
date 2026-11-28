.class public Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "FileNotifyInfo"
.end annotation


# instance fields
.field action:Lcom/hierynomus/msfscc/FileNotifyAction;

.field fileName:Ljava/lang/String;

.field final synthetic this$0:Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;


# direct methods
.method public constructor <init>(Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;Lcom/hierynomus/msfscc/FileNotifyAction;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;->this$0:Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;->action:Lcom/hierynomus/msfscc/FileNotifyAction;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;->fileName:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public getAction()Lcom/hierynomus/msfscc/FileNotifyAction;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;->action:Lcom/hierynomus/msfscc/FileNotifyAction;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;->fileName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "FileNotifyInfo{action="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;->action:Lcom/hierynomus/msfscc/FileNotifyAction;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", fileName=\'"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/hierynomus/mssmb2/messages/SMB2ChangeNotifyResponse$FileNotifyInfo;->fileName:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x27

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const/16 v1, 0x7d

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
