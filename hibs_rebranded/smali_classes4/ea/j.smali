.class public final Lea/j;
.super Lea/h;
.source "SourceFile"


# annotations
.annotation build LV9/c;
.end annotation


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lea/h$a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lea/h;-><init>(Lea/h$a;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lea/j;->b:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, Lea/j;->c:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Lea/h;
    .locals 4

    .line 1
    new-instance v0, Lea/j;

    .line 2
    .line 3
    invoke-virtual {p0}, Lea/h;->b()Lea/h$a;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lea/j;->b:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lea/j;->c:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v0, v1, v2, v3}, Lea/j;-><init>(Lea/h$a;Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lea/j;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lea/j;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
