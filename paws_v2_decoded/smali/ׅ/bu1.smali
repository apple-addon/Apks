.class public final Lׅ/bu1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/Object;

.field public B:I

.field public А:Ljava/lang/Object;

.field public В:Z


# direct methods
.method public static А()Lׅ/bu1;
    .locals 2

    .line 1
    new-instance v0, Lׅ/bu1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    iput-boolean v1, v0, Lׅ/bu1;->В:Z

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, v0, Lׅ/bu1;->B:I

    .line 11
    .line 12
    return-object v0
.end method

.method public static В(Lׅ/bu1;)Landroid/os/Bundle;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v1, Landroid/content/ComponentName;

    .line 9
    .line 10
    const-string v2, "shizuku:user-service-arg-component"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 13
    .line 14
    .line 15
    const-string v1, "shizuku:user-service-arg-debuggable"

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lׅ/bu1;->B:I

    .line 22
    .line 23
    const-string v3, "shizuku:user-service-arg-version-code"

    .line 24
    .line 25
    invoke-virtual {v0, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    iget-boolean v1, p0, Lׅ/bu1;->В:Z

    .line 29
    .line 30
    const-string v3, "shizuku:user-service-arg-daemon"

    .line 31
    .line 32
    invoke-virtual {v0, v3, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 33
    .line 34
    .line 35
    const-string v1, "shizuku:user-service-arg-use-32-bit-app-process"

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Lׅ/bu1;->A:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Ljava/lang/String;

    .line 43
    .line 44
    const-string v1, "shizuku:user-service-arg-process-name"

    .line 45
    .line 46
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method


# virtual methods
.method public B()Lׅ/bu1;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/sb1;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    const-string v1, "execute parameter required"

    .line 11
    .line 12
    invoke-static {v1, v0}, Lׅ/vp0;->Х(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lׅ/bu1;

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/bu1;->A:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, [Lcom/google/android/gms/common/Feature;

    .line 20
    .line 21
    iget-boolean v2, p0, Lׅ/bu1;->В:Z

    .line 22
    .line 23
    iget v3, p0, Lׅ/bu1;->B:I

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p0, v0, Lׅ/bu1;->A:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object v1, v0, Lׅ/bu1;->А:Ljava/lang/Object;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    const/4 v4, 0x1

    .line 38
    :cond_1
    iput-boolean v4, v0, Lׅ/bu1;->В:Z

    .line 39
    .line 40
    iput v3, v0, Lׅ/bu1;->B:I

    .line 41
    .line 42
    return-object v0
.end method
