.class public Ll3/d$D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "D"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll3/d$D$a;,
        Ll3/d$D$b;,
        Ll3/d$D$c;,
        Ll3/d$D$d;,
        Ll3/d$D$e;,
        Ll3/d$D$f;,
        Ll3/d$D$g;,
        Ll3/d$D$h;
    }
.end annotation


# static fields
.field public static final Y:I = 0x190

.field public static final Z:I = 0x2bc

.field public static final b1:I = 0x1

.field public static final k0:I = -0x1


# instance fields
.field public C:Ljava/lang/Boolean;

.field public D:Ljava/lang/Boolean;

.field public E:Ll3/d$N;

.field public H:Ljava/lang/Float;

.field public I:Ljava/lang/String;

.field public K:Ll3/d$D$a;

.field public L:Ljava/lang/String;

.field public M:Ll3/d$N;

.field public O:Ljava/lang/Float;

.field public Q:Ll3/d$N;

.field public T:Ljava/lang/Float;

.field public X:Ll3/d$D$h;

.field public a:J

.field public b:Ll3/d$N;

.field public c:Ll3/d$D$a;

.field public d:Ljava/lang/Float;

.field public e:Ll3/d$N;

.field public f:Ljava/lang/Float;

.field public g:Ll3/d$o;

.field public h:Ll3/d$D$c;

.field public i:Ll3/d$D$d;

.field public j:Ljava/lang/Float;

.field public k:[Ll3/d$o;

.field public l:Ll3/d$o;

.field public m:Ljava/lang/Float;

.field public n:Ll3/d$e;

.field public o:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public p:Ll3/d$o;

.field public q:Ljava/lang/Integer;

.field public r:Ll3/d$D$b;

.field public s:Ll3/d$D$f;

.field public t:Ll3/d$D$g;

.field public u:Ll3/d$D$e;

.field public v:Ljava/lang/Boolean;

.field public w:Ll3/d$b;

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Ll3/d$D;->a:J

    .line 7
    .line 8
    return-void
.end method

.method public static a()Ll3/d$D;
    .locals 8

    .line 1
    new-instance v0, Ll3/d$D;

    .line 2
    .line 3
    invoke-direct {v0}, Ll3/d$D;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v1, -0x1

    .line 7
    .line 8
    iput-wide v1, v0, Ll3/d$D;->a:J

    .line 9
    .line 10
    sget-object v1, Ll3/d$e;->b:Ll3/d$e;

    .line 11
    .line 12
    iput-object v1, v0, Ll3/d$D;->b:Ll3/d$N;

    .line 13
    .line 14
    sget-object v2, Ll3/d$D$a;->a:Ll3/d$D$a;

    .line 15
    .line 16
    iput-object v2, v0, Ll3/d$D;->c:Ll3/d$D$a;

    .line 17
    .line 18
    const/high16 v3, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    iput-object v4, v0, Ll3/d$D;->d:Ljava/lang/Float;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    iput-object v5, v0, Ll3/d$D;->e:Ll3/d$N;

    .line 28
    .line 29
    iput-object v4, v0, Ll3/d$D;->f:Ljava/lang/Float;

    .line 30
    .line 31
    new-instance v6, Ll3/d$o;

    .line 32
    .line 33
    invoke-direct {v6, v3}, Ll3/d$o;-><init>(F)V

    .line 34
    .line 35
    .line 36
    iput-object v6, v0, Ll3/d$D;->g:Ll3/d$o;

    .line 37
    .line 38
    sget-object v3, Ll3/d$D$c;->a:Ll3/d$D$c;

    .line 39
    .line 40
    iput-object v3, v0, Ll3/d$D;->h:Ll3/d$D$c;

    .line 41
    .line 42
    sget-object v3, Ll3/d$D$d;->a:Ll3/d$D$d;

    .line 43
    .line 44
    iput-object v3, v0, Ll3/d$D;->i:Ll3/d$D$d;

    .line 45
    .line 46
    const/high16 v3, 0x40800000    # 4.0f

    .line 47
    .line 48
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    iput-object v3, v0, Ll3/d$D;->j:Ljava/lang/Float;

    .line 53
    .line 54
    iput-object v5, v0, Ll3/d$D;->k:[Ll3/d$o;

    .line 55
    .line 56
    new-instance v3, Ll3/d$o;

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-direct {v3, v6}, Ll3/d$o;-><init>(F)V

    .line 60
    .line 61
    .line 62
    iput-object v3, v0, Ll3/d$D;->l:Ll3/d$o;

    .line 63
    .line 64
    iput-object v4, v0, Ll3/d$D;->m:Ljava/lang/Float;

    .line 65
    .line 66
    iput-object v1, v0, Ll3/d$D;->n:Ll3/d$e;

    .line 67
    .line 68
    iput-object v5, v0, Ll3/d$D;->o:Ljava/util/List;

    .line 69
    .line 70
    new-instance v3, Ll3/d$o;

    .line 71
    .line 72
    const/high16 v6, 0x41400000    # 12.0f

    .line 73
    .line 74
    sget-object v7, Ll3/d$c0;->g:Ll3/d$c0;

    .line 75
    .line 76
    invoke-direct {v3, v6, v7}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 77
    .line 78
    .line 79
    iput-object v3, v0, Ll3/d$D;->p:Ll3/d$o;

    .line 80
    .line 81
    const/16 v3, 0x190

    .line 82
    .line 83
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    iput-object v3, v0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 88
    .line 89
    sget-object v3, Ll3/d$D$b;->a:Ll3/d$D$b;

    .line 90
    .line 91
    iput-object v3, v0, Ll3/d$D;->r:Ll3/d$D$b;

    .line 92
    .line 93
    sget-object v3, Ll3/d$D$f;->a:Ll3/d$D$f;

    .line 94
    .line 95
    iput-object v3, v0, Ll3/d$D;->s:Ll3/d$D$f;

    .line 96
    .line 97
    sget-object v3, Ll3/d$D$g;->a:Ll3/d$D$g;

    .line 98
    .line 99
    iput-object v3, v0, Ll3/d$D;->t:Ll3/d$D$g;

    .line 100
    .line 101
    sget-object v3, Ll3/d$D$e;->a:Ll3/d$D$e;

    .line 102
    .line 103
    iput-object v3, v0, Ll3/d$D;->u:Ll3/d$D$e;

    .line 104
    .line 105
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 106
    .line 107
    iput-object v3, v0, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 108
    .line 109
    iput-object v5, v0, Ll3/d$D;->w:Ll3/d$b;

    .line 110
    .line 111
    iput-object v5, v0, Ll3/d$D;->x:Ljava/lang/String;

    .line 112
    .line 113
    iput-object v5, v0, Ll3/d$D;->y:Ljava/lang/String;

    .line 114
    .line 115
    iput-object v5, v0, Ll3/d$D;->z:Ljava/lang/String;

    .line 116
    .line 117
    iput-object v3, v0, Ll3/d$D;->C:Ljava/lang/Boolean;

    .line 118
    .line 119
    iput-object v3, v0, Ll3/d$D;->D:Ljava/lang/Boolean;

    .line 120
    .line 121
    iput-object v1, v0, Ll3/d$D;->E:Ll3/d$N;

    .line 122
    .line 123
    iput-object v4, v0, Ll3/d$D;->H:Ljava/lang/Float;

    .line 124
    .line 125
    iput-object v5, v0, Ll3/d$D;->I:Ljava/lang/String;

    .line 126
    .line 127
    iput-object v2, v0, Ll3/d$D;->K:Ll3/d$D$a;

    .line 128
    .line 129
    iput-object v5, v0, Ll3/d$D;->L:Ljava/lang/String;

    .line 130
    .line 131
    iput-object v5, v0, Ll3/d$D;->M:Ll3/d$N;

    .line 132
    .line 133
    iput-object v4, v0, Ll3/d$D;->O:Ljava/lang/Float;

    .line 134
    .line 135
    iput-object v5, v0, Ll3/d$D;->Q:Ll3/d$N;

    .line 136
    .line 137
    iput-object v4, v0, Ll3/d$D;->T:Ljava/lang/Float;

    .line 138
    .line 139
    sget-object v1, Ll3/d$D$h;->a:Ll3/d$D$h;

    .line 140
    .line 141
    iput-object v1, v0, Ll3/d$D;->X:Ll3/d$D$h;

    .line 142
    .line 143
    return-object v0
.end method


# virtual methods
.method public b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ll3/d$D;->c(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public c(Z)V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    iput-object v0, p0, Ll3/d$D;->C:Ljava/lang/Boolean;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    :goto_0
    iput-object v0, p0, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Ll3/d$D;->w:Ll3/d$b;

    .line 14
    .line 15
    iput-object p1, p0, Ll3/d$D;->I:Ljava/lang/String;

    .line 16
    .line 17
    const/high16 v0, 0x3f800000    # 1.0f

    .line 18
    .line 19
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Ll3/d$D;->m:Ljava/lang/Float;

    .line 24
    .line 25
    sget-object v1, Ll3/d$e;->b:Ll3/d$e;

    .line 26
    .line 27
    iput-object v1, p0, Ll3/d$D;->E:Ll3/d$N;

    .line 28
    .line 29
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Ll3/d$D;->H:Ljava/lang/Float;

    .line 34
    .line 35
    iput-object p1, p0, Ll3/d$D;->L:Ljava/lang/String;

    .line 36
    .line 37
    iput-object p1, p0, Ll3/d$D;->M:Ll3/d$N;

    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Ll3/d$D;->O:Ljava/lang/Float;

    .line 44
    .line 45
    iput-object p1, p0, Ll3/d$D;->Q:Ll3/d$N;

    .line 46
    .line 47
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Ll3/d$D;->T:Ljava/lang/Float;

    .line 52
    .line 53
    sget-object p1, Ll3/d$D$h;->a:Ll3/d$D$h;

    .line 54
    .line 55
    iput-object p1, p0, Ll3/d$D;->X:Ll3/d$D$h;

    .line 56
    .line 57
    return-void
.end method

.method public clone()Ljava/lang/Object;
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ll3/d$D;

    .line 6
    .line 7
    iget-object v1, p0, Ll3/d$D;->k:[Ll3/d$o;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, [Ll3/d$o;->clone()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, [Ll3/d$o;

    .line 16
    .line 17
    iput-object v1, v0, Ll3/d$D;->k:[Ll3/d$o;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    return-object v0

    .line 23
    :goto_1
    new-instance v1, Ljava/lang/InternalError;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-direct {v1, v0}, Ljava/lang/InternalError;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v1
.end method
