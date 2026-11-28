.class public Lm6/s$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s;->v2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lorg/json/JSONObject;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lm6/s;


# direct methods
.method public constructor <init>(Lm6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$f;->a:Lm6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lorg/json/JSONObject;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lm6/s$f;->a:Lm6/s;

    .line 2
    .line 3
    invoke-static {v0}, Lm6/s;->P1(Lm6/s;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v1, "http://"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lm6/s$f;->a:Lm6/s;

    .line 17
    .line 18
    const-string v2, "verificationUriComplete"

    .line 19
    .line 20
    invoke-static {v1, p1, v2}, Lm6/s;->Q1(Lm6/s;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lm6/s$f;->a:Lm6/s;

    .line 32
    .line 33
    const-string v2, "deviceCode"

    .line 34
    .line 35
    invoke-static {v1, p1, v2}, Lm6/s;->Q1(Lm6/s;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {v1, p1}, Lm6/s;->U1(Lm6/s;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lm6/s$f;->a:Lm6/s;

    .line 43
    .line 44
    new-instance v1, LP6/R1;

    .line 45
    .line 46
    iget-object v2, p0, Lm6/s$f;->a:Lm6/s;

    .line 47
    .line 48
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    new-instance v3, Lm6/s$f$a;

    .line 53
    .line 54
    invoke-direct {v3, p0}, Lm6/s$f$a;-><init>(Lm6/s$f;)V

    .line 55
    .line 56
    .line 57
    const v4, 0x7f140154

    .line 58
    .line 59
    .line 60
    invoke-direct {v1, v2, v0, v3, v4}, LP6/R1;-><init>(Landroid/content/Context;Ljava/lang/String;LP6/R1$b;I)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1, v1}, Lm6/s;->W1(Lm6/s;LP6/R1;)LP6/R1;

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lm6/s$f;->a:Lm6/s;

    .line 67
    .line 68
    invoke-static {p1}, Lm6/s;->V1(Lm6/s;)LP6/R1;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lm6/s$f;->a:Lm6/s;

    .line 76
    .line 77
    invoke-static {p1}, Lm6/s;->E1(Lm6/s;)Landroid/widget/ProgressBar;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const/16 v0, 0x8

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lm6/s$f;->a:Lm6/s;

    .line 2
    .line 3
    invoke-static {p1}, Lm6/s;->a2(Lm6/s;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lm6/s$f;->a(Lorg/json/JSONObject;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
