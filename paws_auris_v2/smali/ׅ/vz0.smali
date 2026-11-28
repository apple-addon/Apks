.class public final Lׅ/vz0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic В:Lׅ/yx;


# direct methods
.method public synthetic constructor <init>(Lׅ/yx;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/vz0;->В:Lׅ/yx;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public В(IZ)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lׅ/vz0;->В:Lׅ/yx;

    .line 5
    .line 6
    iget-object p1, p1, Lׅ/yx;->А:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lׅ/wz0;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lׅ/wz0;->A(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Lׅ/wz0;->B()V

    .line 14
    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    iget-object p1, p0, Lׅ/vz0;->В:Lׅ/yx;

    .line 18
    .line 19
    iget-boolean v1, p1, Lׅ/yx;->В:Z

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    sget-object v1, Lׅ/p20;->Р:Lׅ/mt1;

    .line 24
    .line 25
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    sget-object v1, Lׅ/p20;->H:Lׅ/mt1;

    .line 30
    .line 31
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x0

    .line 38
    :goto_0
    iget-object p1, p1, Lׅ/yx;->А:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lׅ/wz0;

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Lׅ/wz0;->A(Z)V

    .line 43
    .line 44
    .line 45
    :goto_1
    if-eqz p2, :cond_2

    .line 46
    .line 47
    iget-object p1, p0, Lׅ/vz0;->В:Lׅ/yx;

    .line 48
    .line 49
    iget-object p2, p1, Lׅ/yx;->B:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p2, Lׅ/s01;

    .line 52
    .line 53
    iget-object p1, p1, Lׅ/yx;->А:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lׅ/wz0;

    .line 56
    .line 57
    iget p1, p1, Lׅ/wz0;->А:I

    .line 58
    .line 59
    invoke-virtual {p2, p1, v0}, Lׅ/s01;->К(IZ)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
.end method
