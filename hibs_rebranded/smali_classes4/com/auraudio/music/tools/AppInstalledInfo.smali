.class public Lcom/auraudio/music/tools/AppInstalledInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private app_label:Ljava/lang/String;

.field private app_uid:I

.field private icon:Landroid/graphics/drawable/Drawable;

.field private isAddAppButton:Z

.field private isSystemApp:Z

.field private package_name:Ljava/lang/String;

.field private version:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isAddAppButton:Z

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;ZI)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isAddAppButton:Z

    .line 5
    iput p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_uid:I

    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_label:Ljava/lang/String;

    .line 7
    iput-object p3, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->package_name:Ljava/lang/String;

    .line 8
    iput-object p4, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->icon:Landroid/graphics/drawable/Drawable;

    .line 9
    iput-boolean p5, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isSystemApp:Z

    .line 10
    iput p6, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->version:I

    return-void
.end method


# virtual methods
.method public getApp_label()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_label:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getApp_uid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_uid:I

    .line 2
    .line 3
    return v0
.end method

.method public getIcon()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->icon:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPackage_name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->package_name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersion()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->version:I

    .line 2
    .line 3
    return v0
.end method

.method public isAddAppButton()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isAddAppButton:Z

    .line 2
    .line 3
    return v0
.end method

.method public isSystemApp()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isSystemApp:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAddAppButton(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isAddAppButton:Z

    .line 2
    .line 3
    return-void
.end method

.method public setApp_label(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setApp_uid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_uid:I

    .line 2
    .line 3
    return-void
.end method

.method public setIcon(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->icon:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-void
.end method

.method public setPackage_name(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->package_name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSystemApp(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isSystemApp:Z

    .line 2
    .line 3
    return-void
.end method

.method public setVersion(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->version:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "AppInstalledInfo{app_uid="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_uid:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", app_label=\'"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->app_label:Ljava/lang/String;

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
    const-string v2, ", package_name=\'"

    .line 32
    .line 33
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->package_name:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ", version=\'"

    .line 45
    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget v2, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->version:I

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v1, ", icon="

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->icon:Landroid/graphics/drawable/Drawable;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v1, ", isSystemApp="

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-boolean v1, p0, Lcom/auraudio/music/tools/AppInstalledInfo;->isSystemApp:Z

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const/16 v1, 0x7d

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    return-object v0
.end method
