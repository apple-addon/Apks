.class public Lio/objectbox/query/a$g;
.super Lio/objectbox/query/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/objectbox/query/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/objectbox/query/a$g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/objectbox/query/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final c:Lio/objectbox/query/a$g$a;

.field public final d:J


# direct methods
.method public constructor <init>(LS9/m;Lio/objectbox/query/a$g$a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$g$a;",
            "J)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1}, Lio/objectbox/query/a;-><init>(LS9/m;)V

    .line 4
    iput-object p2, p0, Lio/objectbox/query/a$g;->c:Lio/objectbox/query/a$g$a;

    .line 5
    iput-wide p3, p0, Lio/objectbox/query/a$g;->d:J

    return-void
.end method

.method public constructor <init>(LS9/m;Lio/objectbox/query/a$g$a;Ljava/util/Date;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$g$a;",
            "Ljava/util/Date;",
            ")V"
        }
    .end annotation

    .line 6
    invoke-virtual {p3}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    invoke-direct {p0, p1, p2, v0, v1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    return-void
.end method

.method public constructor <init>(LS9/m;Lio/objectbox/query/a$g$a;Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS9/m<",
            "TT;>;",
            "Lio/objectbox/query/a$g$a;",
            "Z)V"
        }
    .end annotation

    .line 1
    if-eqz p3, :cond_0

    const-wide/16 v0, 0x1

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    .line 2
    :goto_0
    invoke-direct {p0, p1, p2, v0, v1}, Lio/objectbox/query/a$g;-><init>(LS9/m;Lio/objectbox/query/a$g$a;J)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lio/objectbox/query/a;->a(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic b(Lba/P;)Lba/P;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lio/objectbox/query/a;->b(Lba/P;)Lba/P;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(Lio/objectbox/query/QueryBuilder;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/query/QueryBuilder<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lio/objectbox/query/a$a;->c:[I

    .line 2
    .line 3
    iget-object v1, p0, Lio/objectbox/query/a$g;->c:Lio/objectbox/query/a$g$a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    packed-switch v0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    new-instance v0, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lio/objectbox/query/a$g;->c:Lio/objectbox/query/a$g$a;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, " is not supported for String"

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :pswitch_0
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 40
    .line 41
    iget-wide v1, p0, Lio/objectbox/query/a$g;->d:J

    .line 42
    .line 43
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->h0(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :pswitch_1
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 48
    .line 49
    iget-wide v1, p0, Lio/objectbox/query/a$g;->d:J

    .line 50
    .line 51
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->Z(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :pswitch_2
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 56
    .line 57
    iget-wide v1, p0, Lio/objectbox/query/a$g;->d:J

    .line 58
    .line 59
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->K(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :pswitch_3
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 64
    .line 65
    iget-wide v1, p0, Lio/objectbox/query/a$g;->d:J

    .line 66
    .line 67
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->C(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :pswitch_4
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 72
    .line 73
    iget-wide v1, p0, Lio/objectbox/query/a$g;->d:J

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->r0(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :pswitch_5
    iget-object v0, p0, Lio/objectbox/query/a;->a:LS9/m;

    .line 80
    .line 81
    iget-wide v1, p0, Lio/objectbox/query/a$g;->d:J

    .line 82
    .line 83
    invoke-virtual {p1, v0, v1, v2}, Lio/objectbox/query/QueryBuilder;->s(LS9/m;J)Lio/objectbox/query/QueryBuilder;

    .line 84
    .line 85
    .line 86
    :goto_0
    return-void

    .line 87
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
