.class public Lda/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation build LV9/c;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<SOURCE:",
        "Ljava/lang/Object;",
        "TARGET:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/io/Serializable;"
    }
.end annotation

.annotation build Ljavax/annotation/concurrent/Immutable;
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x66e021d265a22e18L


# instance fields
.field public final a:LS9/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/h<",
            "TSOURCE;>;"
        }
    .end annotation
.end field

.field public final b:LS9/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/h<",
            "TTARGET;>;"
        }
    .end annotation
.end field

.field public final c:LS9/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS9/m<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:LZ9/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZ9/i<",
            "TSOURCE;TTARGET;>;"
        }
    .end annotation
.end field

.field public final f:LZ9/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZ9/h<",
            "TSOURCE;TTARGET;>;"
        }
    .end annotation
.end field

.field public final g:LZ9/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZ9/i<",
            "TTARGET;TSOURCE;>;"
        }
    .end annotation
.end field

.field public final h:LZ9/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZ9/h<",
            "TTARGET;TSOURCE;>;"
        }
    .end annotation
.end field

.field public final i:I


# direct methods
.method public constructor <init>(LS9/h;LS9/h;LS9/m;LZ9/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TSOURCE;>;",
            "LS9/h<",
            "TTARGET;>;",
            "LS9/m<",
            "TSOURCE;>;",
            "LZ9/i<",
            "TSOURCE;TTARGET;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lda/a;->a:LS9/h;

    .line 3
    iput-object p2, p0, Lda/a;->b:LS9/h;

    .line 4
    iput-object p3, p0, Lda/a;->c:LS9/m;

    .line 5
    iput-object p4, p0, Lda/a;->e:LZ9/i;

    const/4 p1, 0x0

    .line 6
    iput p1, p0, Lda/a;->d:I

    const/4 p2, 0x0

    .line 7
    iput-object p2, p0, Lda/a;->g:LZ9/i;

    .line 8
    iput-object p2, p0, Lda/a;->h:LZ9/h;

    .line 9
    iput-object p2, p0, Lda/a;->f:LZ9/h;

    .line 10
    iput p1, p0, Lda/a;->i:I

    return-void
.end method

.method public constructor <init>(LS9/h;LS9/h;LZ9/h;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TSOURCE;>;",
            "LS9/h<",
            "TTARGET;>;",
            "LZ9/h<",
            "TSOURCE;TTARGET;>;I)V"
        }
    .end annotation

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 32
    iput-object p1, p0, Lda/a;->a:LS9/h;

    .line 33
    iput-object p2, p0, Lda/a;->b:LS9/h;

    .line 34
    iput-object p3, p0, Lda/a;->f:LZ9/h;

    .line 35
    iput p4, p0, Lda/a;->i:I

    const/4 p1, 0x0

    .line 36
    iput p1, p0, Lda/a;->d:I

    const/4 p1, 0x0

    .line 37
    iput-object p1, p0, Lda/a;->c:LS9/m;

    .line 38
    iput-object p1, p0, Lda/a;->e:LZ9/i;

    .line 39
    iput-object p1, p0, Lda/a;->g:LZ9/i;

    .line 40
    iput-object p1, p0, Lda/a;->h:LZ9/h;

    return-void
.end method

.method public constructor <init>(LS9/h;LS9/h;LZ9/h;LS9/m;LZ9/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TSOURCE;>;",
            "LS9/h<",
            "TTARGET;>;",
            "LZ9/h<",
            "TSOURCE;TTARGET;>;",
            "LS9/m<",
            "TTARGET;>;",
            "LZ9/i<",
            "TTARGET;TSOURCE;>;)V"
        }
    .end annotation

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, Lda/a;->a:LS9/h;

    .line 13
    iput-object p2, p0, Lda/a;->b:LS9/h;

    .line 14
    iput-object p4, p0, Lda/a;->c:LS9/m;

    .line 15
    iput-object p3, p0, Lda/a;->f:LZ9/h;

    .line 16
    iput-object p5, p0, Lda/a;->g:LZ9/i;

    const/4 p1, 0x0

    .line 17
    iput p1, p0, Lda/a;->d:I

    const/4 p2, 0x0

    .line 18
    iput-object p2, p0, Lda/a;->e:LZ9/i;

    .line 19
    iput-object p2, p0, Lda/a;->h:LZ9/h;

    .line 20
    iput p1, p0, Lda/a;->i:I

    return-void
.end method

.method public constructor <init>(LS9/h;LS9/h;LZ9/h;LZ9/h;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/h<",
            "TSOURCE;>;",
            "LS9/h<",
            "TTARGET;>;",
            "LZ9/h<",
            "TSOURCE;TTARGET;>;",
            "LZ9/h<",
            "TTARGET;TSOURCE;>;I)V"
        }
    .end annotation

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    iput-object p1, p0, Lda/a;->a:LS9/h;

    .line 23
    iput-object p2, p0, Lda/a;->b:LS9/h;

    .line 24
    iput-object p3, p0, Lda/a;->f:LZ9/h;

    .line 25
    iput p5, p0, Lda/a;->d:I

    .line 26
    iput-object p4, p0, Lda/a;->h:LZ9/h;

    const/4 p1, 0x0

    .line 27
    iput-object p1, p0, Lda/a;->c:LS9/m;

    .line 28
    iput-object p1, p0, Lda/a;->e:LZ9/i;

    .line 29
    iput-object p1, p0, Lda/a;->g:LZ9/i;

    const/4 p1, 0x0

    .line 30
    iput p1, p0, Lda/a;->i:I

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lda/a;->h:LZ9/h;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lda/a;->g:LZ9/i;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    goto :goto_1

    .line 12
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 13
    :goto_1
    return v0
.end method

.method public b(I)Lba/P;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lba/P<",
            "TSOURCE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lda/a;->c:LS9/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lba/X;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lba/X;-><init>(Lda/a;I)V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 12
    .line 13
    const-string v0, "The relation count condition is only supported for 1:N (ToMany using @Backlink) relations."

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "RelationInfo from "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lda/a;->a:LS9/h;

    .line 12
    .line 13
    invoke-interface {v1}, LS9/h;->t0()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v1, " to "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lda/a;->b:LS9/h;

    .line 26
    .line 27
    invoke-interface {v1}, LS9/h;->t0()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method
