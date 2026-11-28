.class public Ll5/k0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/fragment/R1$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/k0;->L()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ll5/k0;


# direct methods
.method public constructor <init>(Ll5/k0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/k0;->B(Ll5/k0;)Lk5/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 11
    .line 12
    invoke-static {v0}, Ll5/k0;->B(Ll5/k0;)Lk5/x;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, v1}, Lk5/x;->m(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 20
    .line 21
    invoke-static {v0}, Ll5/k0;->C(Ll5/k0;)Lk5/C;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 28
    .line 29
    invoke-static {v0}, Ll5/k0;->C(Ll5/k0;)Lk5/C;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v1}, Lk5/C;->m(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 37
    .line 38
    invoke-static {v0}, Ll5/k0;->D(Ll5/k0;)Lk5/H;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 45
    .line 46
    invoke-static {v0}, Ll5/k0;->D(Ll5/k0;)Lk5/H;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, v1}, Lk5/H;->m(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public onUPAudioStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/k0;->B(Ll5/k0;)Lk5/x;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 11
    .line 12
    invoke-static {v0}, Ll5/k0;->B(Ll5/k0;)Lk5/x;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0, v1}, Lk5/x;->m(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 20
    .line 21
    invoke-static {v0}, Ll5/k0;->C(Ll5/k0;)Lk5/C;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 28
    .line 29
    invoke-static {v0}, Ll5/k0;->C(Ll5/k0;)Lk5/C;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v1}, Lk5/C;->m(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 37
    .line 38
    invoke-static {v0}, Ll5/k0;->D(Ll5/k0;)Lk5/H;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    iget-object v0, p0, Ll5/k0$a;->a:Ll5/k0;

    .line 45
    .line 46
    invoke-static {v0}, Ll5/k0;->D(Ll5/k0;)Lk5/H;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0, v1}, Lk5/H;->m(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method
