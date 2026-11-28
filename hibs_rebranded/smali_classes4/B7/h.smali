.class public final synthetic LB7/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/a0;


# instance fields
.field public final synthetic a:LB7/i;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LB7/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LB7/h;->a:LB7/i;

    .line 5
    .line 6
    iput-object p2, p0, LB7/h;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final then(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB7/h;->a:LB7/i;

    .line 2
    .line 3
    iget-object v1, p0, LB7/h;->b:Ljava/lang/String;

    .line 4
    .line 5
    check-cast p1, Lr7/G;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, LB7/i;->d(LB7/i;Ljava/lang/String;Lr7/G;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
