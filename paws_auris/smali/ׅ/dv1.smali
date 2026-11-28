.class public final Lׅ/dv1;
.super Lׅ/fy1;
.source "_"

# interfaces
.implements Lׅ/cv1;
.implements Lׅ/g3;


# instance fields
.field public final A:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p4, p2, p3}, Lׅ/fy1;-><init>(Ljava/lang/String;Lׅ/k30;Lׅ/x40;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/dv1;->A:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final synthetic B()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/dv1;->A:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "SharedStringPref "

    .line 4
    .line 5
    const-string v2, "="

    .line 6
    .line 7
    iget-object v3, p0, Lׅ/dv1;->A:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v1, v3, v2, v0}, Lׅ/fw1;->К(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
