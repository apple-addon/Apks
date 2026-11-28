.class public final LK7/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Z

.field public h:Ljava/lang/String;

.field public i:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, LK7/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LK7/a;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LK7/a;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, LK7/a;->e:Ljava/lang/String;

    .line 8
    .line 9
    iget-boolean v4, p0, LK7/a;->g:Z

    .line 10
    .line 11
    iget-object p0, p0, LK7/a;->h:Ljava/lang/String;

    .line 12
    .line 13
    const-string v5, "DisplayInfo(title="

    .line 14
    .line 15
    const-string v6, ", subDescription="

    .line 16
    .line 17
    const-string v7, ", subDescription2="

    .line 18
    .line 19
    invoke-static {v5, v0, v6, v1, v7}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, ", subText="

    .line 24
    .line 25
    const-string v5, ", isSelected="

    .line 26
    .line 27
    invoke-static {v0, v2, v1, v3, v5}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", id="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p0, ")"

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method
