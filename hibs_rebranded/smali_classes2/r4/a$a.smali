.class public Lr4/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb9/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr4/a;->d(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lq4/l$b;Lq4/k$b;)Lb9/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lq4/l$b;

.field public final synthetic b:Lr4/a;


# direct methods
.method public constructor <init>(Lr4/a;Lq4/l$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lr4/a$a;->b:Lr4/a;

    .line 2
    .line 3
    iput-object p2, p0, Lr4/a$a;->a:Lq4/l$b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lb9/t$a;)Lb9/A;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "###originResponse:"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2}, Lb9/B;->u()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Lb9/A;->y()Lb9/A$b;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Lq4/l;

    .line 44
    .line 45
    invoke-virtual {p1}, Lb9/A;->k()Lb9/B;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v2, p0, Lr4/a$a;->a:Lq4/l$b;

    .line 50
    .line 51
    invoke-direct {v1, p1, v2}, Lq4/l;-><init>(Lb9/B;Lq4/l$b;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v1}, Lb9/A$b;->l(Lb9/B;)Lb9/A$b;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Lb9/A$b;->m()Lb9/A;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    return-object p1
.end method
