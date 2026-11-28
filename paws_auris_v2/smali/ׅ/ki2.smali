.class public final synthetic Lׅ/ki2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/zy0;
.implements Lׅ/sy0;


# instance fields
.field public final synthetic В:Lׅ/b02;


# direct methods
.method public synthetic constructor <init>(Lׅ/b02;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ki2;->В:Lׅ/b02;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSuccess(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lׅ/sl2;

    .line 2
    .line 3
    sget-object v0, Lׅ/oi2;->A:Lׅ/zm0;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/sl2;->В:Lׅ/gm2;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/gm2;->A:Lcom/google/android/gms/internal/cast/zzfk;

    .line 11
    .line 12
    invoke-static {p1}, Lׅ/vp0;->К(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget p1, p1, Lcom/google/android/gms/internal/cast/zzfk;->B:I

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    if-ne p1, v1, :cond_0

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    :cond_0
    iget-object p1, p0, Lׅ/ki2;->В:Lׅ/b02;

    .line 22
    .line 23
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Lׅ/b02;->A(Ljava/lang/Boolean;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public В(Ljava/lang/Exception;)V
    .locals 3

    .line 1
    sget-object v0, Lׅ/oi2;->A:Lׅ/zm0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v1, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const-string v2, "get checkbox consent failed"

    .line 7
    .line 8
    invoke-virtual {v0, p1, v2, v1}, Lׅ/zm0;->В(Ljava/lang/Exception;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/ki2;->В:Lׅ/b02;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lׅ/b02;->A(Ljava/lang/Boolean;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
