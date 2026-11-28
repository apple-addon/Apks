.class public Lcom/apple/android/music/model/notifications/TemplateParameters;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;
    }
.end annotation


# instance fields
.field private actionType:Ljava/lang/String;

.field private actionUrl:Ljava/lang/String;

.field private artworkUrl:Ljava/lang/String;

.field private bodyCopy:Ljava/lang/String;

.field private buttonCopy:Ljava/lang/String;

.field private compactText:Ljava/lang/String;

.field private legalNoticeCopy:Ljava/lang/String;

.field private style:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

.field private text:Ljava/lang/String;

.field private titleCopy:Ljava/lang/String;

.field private type:Ljava/lang/String;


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
.method public getActionType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->actionType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getActionUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->actionUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCompactText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->compactText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDisplayStyle()Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->style:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 2
    .line 3
    return-object p0
.end method

.method public getText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->text:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setActionType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->actionType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setActionUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->actionUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCompactText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->compactText:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayStyle(Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->style:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 2
    .line 3
    return-void
.end method

.method public setText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->text:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "TemplateParameters{, style="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->style:Lcom/apple/android/music/model/notifications/TemplateParameters$DisplayStyle;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", type=\'"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->type:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, "\', text=\'"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->text:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "\', compactText=\'"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/apple/android/music/model/notifications/TemplateParameters;->compactText:Ljava/lang/String;

    .line 39
    .line 40
    const-string v1, "\'}"

    .line 41
    .line 42
    invoke-static {v0, p0, v1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method
