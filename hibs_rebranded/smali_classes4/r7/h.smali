.class public final synthetic Lr7/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/b;


# instance fields
.field public final synthetic a:Lu7/M;

.field public final synthetic b:Ls7/b;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:I

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Lu7/M;Ls7/b;Ljava/lang/String;IZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr7/h;->a:Lu7/M;

    .line 5
    .line 6
    iput-object p2, p0, Lr7/h;->b:Ls7/b;

    .line 7
    .line 8
    iput-object p3, p0, Lr7/h;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput p4, p0, Lr7/h;->d:I

    .line 11
    .line 12
    iput-boolean p5, p0, Lr7/h;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Exception;Lr7/A;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lr7/h;->a:Lu7/M;

    .line 2
    .line 3
    iget-object v1, p0, Lr7/h;->b:Ls7/b;

    .line 4
    .line 5
    iget-object v2, p0, Lr7/h;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget v3, p0, Lr7/h;->d:I

    .line 8
    .line 9
    iget-boolean v4, p0, Lr7/h;->e:Z

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    move-object v6, p2

    .line 13
    invoke-static/range {v0 .. v6}, Lr7/m;->f(Lu7/M;Ls7/b;Ljava/lang/String;IZLjava/lang/Exception;Lr7/A;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
