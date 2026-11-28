.class public final Lod/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lod/q$a;
    }
.end annotation


# static fields
.field public static final h:Lod/q;

.field public static final j:Lod/q;

.field public static final k:Lod/q;

.field private static final serialVersionUID:J = -0x1L


# instance fields
.field public final a:Ljava/lang/Boolean;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/Integer;

.field public final d:Ljava/lang/String;

.field public final transient e:Lod/q$a;

.field public final f:Lhd/F;

.field public final g:Lhd/F;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lod/q;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    invoke-direct/range {v0 .. v7}, Lod/q;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lod/q$a;Lhd/F;Lhd/F;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lod/q;->h:Lod/q;

    .line 15
    .line 16
    new-instance v1, Lod/q;

    .line 17
    .line 18
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 19
    .line 20
    const/4 v8, 0x0

    .line 21
    invoke-direct/range {v1 .. v8}, Lod/q;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lod/q$a;Lhd/F;Lhd/F;)V

    .line 22
    .line 23
    .line 24
    sput-object v1, Lod/q;->j:Lod/q;

    .line 25
    .line 26
    new-instance v2, Lod/q;

    .line 27
    .line 28
    const/4 v9, 0x0

    .line 29
    invoke-direct/range {v2 .. v9}, Lod/q;-><init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lod/q$a;Lhd/F;Lhd/F;)V

    .line 30
    .line 31
    .line 32
    sput-object v2, Lod/q;->k:Lod/q;

    .line 33
    .line 34
    return-void
.end method

.method public constructor <init>(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lod/q$a;Lhd/F;Lhd/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lod/q;->a:Ljava/lang/Boolean;

    .line 5
    .line 6
    iput-object p2, p0, Lod/q;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lod/q;->c:Ljava/lang/Integer;

    .line 9
    .line 10
    if-eqz p4, :cond_0

    .line 11
    .line 12
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    :cond_0
    const/4 p4, 0x0

    .line 19
    :cond_1
    iput-object p4, p0, Lod/q;->d:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p5, p0, Lod/q;->e:Lod/q$a;

    .line 22
    .line 23
    iput-object p6, p0, Lod/q;->f:Lhd/F;

    .line 24
    .line 25
    iput-object p7, p0, Lod/q;->g:Lhd/F;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public readResolve()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lod/q;->b:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lod/q;->c:Ljava/lang/Integer;

    .line 6
    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lod/q;->d:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lod/q;->e:Lod/q$a;

    .line 14
    .line 15
    if-nez v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lod/q;->f:Lhd/F;

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    iget-object v0, p0, Lod/q;->g:Lhd/F;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iget-object p0, p0, Lod/q;->a:Ljava/lang/Boolean;

    .line 26
    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    sget-object p0, Lod/q;->k:Lod/q;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_1

    .line 37
    .line 38
    sget-object p0, Lod/q;->h:Lod/q;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_1
    sget-object p0, Lod/q;->j:Lod/q;

    .line 42
    .line 43
    :cond_2
    return-object p0
.end method
