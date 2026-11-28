.class public Lcom/android/billingclient/api/o$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/billingclient/api/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/android/billingclient/api/o$a;->b:I

    const-string v0, ""

    iput-object v0, p0, Lcom/android/billingclient/api/o$a;->c:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/android/billingclient/api/W0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    iput p1, p0, Lcom/android/billingclient/api/o$a;->b:I

    const-string p1, ""

    iput-object p1, p0, Lcom/android/billingclient/api/o$a;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Lcom/android/billingclient/api/o;
    .locals 2
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Lcom/android/billingclient/api/o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/android/billingclient/api/o;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/android/billingclient/api/o$a;->a:I

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/android/billingclient/api/o;->g(Lcom/android/billingclient/api/o;I)V

    .line 9
    .line 10
    .line 11
    iget v1, p0, Lcom/android/billingclient/api/o$a;->b:I

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/android/billingclient/api/o;->f(Lcom/android/billingclient/api/o;I)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/android/billingclient/api/o$a;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/android/billingclient/api/o;->e(Lcom/android/billingclient/api/o;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public b(Ljava/lang/String;)Lcom/android/billingclient/api/o$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/android/billingclient/api/o$a;->c:Ljava/lang/String;

    return-object p0
.end method

.method public c(I)Lcom/android/billingclient/api/o$a;
    .locals 0
    .annotation build Lcom/android/billingclient/api/y1;
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/o$a;->b:I

    return-object p0
.end method

.method public d(I)Lcom/android/billingclient/api/o$a;
    .locals 0
    .annotation build Lf/O;
    .end annotation

    .line 1
    iput p1, p0, Lcom/android/billingclient/api/o$a;->a:I

    return-object p0
.end method
