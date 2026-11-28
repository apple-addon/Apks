.class public Ly5/c0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/b$G;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/c0;->U1(Ljava/util/List;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/b$G<",
        "Ly4/r;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Ly5/c0;


# direct methods
.method public constructor <init>(Ly5/c0;IILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly5/c0$c;->d:Ly5/c0;

    .line 2
    .line 3
    iput p2, p0, Ly5/c0$c;->a:I

    .line 4
    .line 5
    iput p3, p0, Ly5/c0$c;->b:I

    .line 6
    .line 7
    iput-object p4, p0, Ly5/c0$c;->c:Ljava/util/List;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(Ly4/r;)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iget-object v0, p0, Ly5/c0$c;->d:Ly5/c0;

    .line 12
    .line 13
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Ly5/c0;->F1(Ly5/c0;Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Ly5/c0$c;->d:Ly5/c0;

    .line 21
    .line 22
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {v0, p1}, Ly5/c0;->G1(Ly5/c0;Ljava/util/List;)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iget v0, p0, Ly5/c0$c;->a:I

    .line 31
    .line 32
    add-int/2addr v0, p1

    .line 33
    iget p1, p0, Ly5/c0$c;->b:I

    .line 34
    .line 35
    iget-object v1, p0, Ly5/c0$c;->c:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    add-int/lit8 v1, v1, -0x1

    .line 42
    .line 43
    if-lt p1, v1, :cond_3

    .line 44
    .line 45
    if-lez v0, :cond_2

    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v2, v3}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const v3, 0x7f130053

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_2
    return-void

    .line 89
    :cond_3
    iget-object p1, p0, Ly5/c0$c;->d:Ly5/c0;

    .line 90
    .line 91
    iget-object v1, p0, Ly5/c0$c;->c:Ljava/util/List;

    .line 92
    .line 93
    iget v2, p0, Ly5/c0$c;->b:I

    .line 94
    .line 95
    add-int/lit8 v2, v2, 0x1

    .line 96
    .line 97
    invoke-static {p1, v1, v2, v0}, Ly5/c0;->E1(Ly5/c0;Ljava/util/List;II)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public bridge synthetic onResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/c0$c;->a(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
