.class public final Lׅ/v22;
.super Lkotlin/jvm/internal/Lambda;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lׅ/w22;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/w22;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/v22;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/v22;->A:Lׅ/w22;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lׅ/v22;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/v22;->A:Lׅ/w22;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/w22;->В:Ljava/lang/String;

    .line 9
    .line 10
    :try_start_0
    invoke-static {v0}, Lׅ/k02;->K(Ljava/lang/String;)Lׅ/x22;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    const-string v1, "Tracer"

    .line 16
    .line 17
    const-string v2, "Could not find manifest for library "

    .line 18
    .line 19
    invoke-static {v2, v0, v1}, Lׅ/su0;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    return-object v0

    .line 24
    :pswitch_0
    new-instance v0, Lׅ/t22;

    .line 25
    .line 26
    iget-object v1, p0, Lׅ/v22;->A:Lׅ/w22;

    .line 27
    .line 28
    iget-object v2, v1, Lׅ/w22;->В:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v1}, Lׅ/w22;->В()Lׅ/x22;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    const-string v3, "11.1.0"

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const-string v3, "NA"

    .line 40
    .line 41
    :goto_1
    invoke-virtual {v1}, Lׅ/w22;->В()Lׅ/x22;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    const/4 v5, 0x0

    .line 46
    if-eqz v4, :cond_1

    .line 47
    .line 48
    const-string v4, "cc3d11d0-979d-11f1-b830-1b76dafce849"

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    move-object v4, v5

    .line 52
    :goto_2
    invoke-virtual {v1}, Lׅ/w22;->В()Lׅ/x22;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    const-string v5, "release"

    .line 59
    .line 60
    :cond_2
    invoke-direct {v0, v2, v3, v4, v5}, Lׅ/t22;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-object v0

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
