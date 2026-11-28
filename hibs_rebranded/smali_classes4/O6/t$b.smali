.class public LO6/t$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters3/q$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/t;->m()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LO6/t;


# direct methods
.method public constructor <init>(LO6/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO6/t$b;->a:LO6/t;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSelseted(I)V
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onSelseted: position: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v1, "RadioButtonListView"

    .line 19
    .line 20
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LO6/t$b;->a:LO6/t;

    .line 24
    .line 25
    iget-object v0, v0, LO6/t;->b:LE4/a;

    .line 26
    .line 27
    invoke-virtual {v0}, LE4/a;->g()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, LO6/t$b;->a:LO6/t;

    .line 38
    .line 39
    iget-object v1, v1, LO6/t;->b:LE4/a;

    .line 40
    .line 41
    invoke-virtual {v1}, LE4/a;->b()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-object v2, p0, LO6/t$b;->a:LO6/t;

    .line 46
    .line 47
    iget-object v2, v2, LO6/t;->b:LE4/a;

    .line 48
    .line 49
    invoke-virtual {v2}, LE4/a;->c()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    new-instance v3, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string p1, ""

    .line 62
    .line 63
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {v0, v1, v2, p1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->setValue(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    iget-object v1, p0, LO6/t$b;->a:LO6/t;

    .line 79
    .line 80
    iget v2, v1, LO6/t;->c:I

    .line 81
    .line 82
    iget-object v1, v1, LO6/t;->b:LE4/a;

    .line 83
    .line 84
    invoke-virtual {v1}, LE4/a;->c()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    invoke-virtual {v0, v2, v1, p1}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    :goto_0
    return-void
.end method
