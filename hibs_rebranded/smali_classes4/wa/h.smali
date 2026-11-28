.class public final Lwa/h;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/h$a;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J;

.field public final e:Z


# direct methods
.method public constructor <init>(Lja/i;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/h;->a:Lja/i;

    .line 5
    .line 6
    iput-wide p2, p0, Lwa/h;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lwa/h;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, Lwa/h;->d:Lja/J;

    .line 11
    .line 12
    iput-boolean p6, p0, Lwa/h;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lwa/h;->a:Lja/i;

    .line 2
    .line 3
    new-instance v8, Lwa/h$a;

    .line 4
    .line 5
    iget-wide v3, p0, Lwa/h;->b:J

    .line 6
    .line 7
    iget-object v5, p0, Lwa/h;->c:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    iget-object v6, p0, Lwa/h;->d:Lja/J;

    .line 10
    .line 11
    iget-boolean v7, p0, Lwa/h;->e:Z

    .line 12
    .line 13
    move-object v1, v8

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v1 .. v7}, Lwa/h$a;-><init>(Lja/f;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v8}, Lja/i;->a(Lja/f;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
