.class public final Lw0/W4$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw0/N4;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw0/W4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lw0/k5;

.field public final b:LNj/l;


# direct methods
.method public constructor <init>(Lw0/k5;LNj/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/W4$a;->a:Lw0/k5;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/W4$a;->b:LNj/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Lw0/k5;
    .locals 0

    .line 1
    iget-object p0, p0, Lw0/W4$a;->a:Lw0/k5;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, Lw0/W4$a;->b:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LNj/l;->isActive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw0/j5;->ActionPerformed:Lw0/j5;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final dismiss()V
    .locals 1

    .line 1
    iget-object p0, p0, Lw0/W4$a;->b:LNj/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LNj/l;->isActive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lw0/j5;->Dismissed:Lw0/j5;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    if-eqz p1, :cond_4

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-class v1, Lw0/W4$a;

    .line 11
    .line 12
    if-eq v1, v0, :cond_1

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    check-cast p1, Lw0/W4$a;

    .line 16
    .line 17
    iget-object v0, p0, Lw0/W4$a;->a:Lw0/k5;

    .line 18
    .line 19
    iget-object v1, p1, Lw0/W4$a;->a:Lw0/k5;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_2
    iget-object p0, p0, Lw0/W4$a;->b:LNj/l;

    .line 29
    .line 30
    iget-object p1, p1, Lw0/W4$a;->b:LNj/l;

    .line 31
    .line 32
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_3

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lw0/W4$a;->a:Lw0/k5;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Lw0/W4$a;->b:LNj/l;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method
