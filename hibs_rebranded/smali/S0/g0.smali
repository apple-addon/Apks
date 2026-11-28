.class public final synthetic LS0/g0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LS0/k0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LS0/k0;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS0/g0;->a:LS0/k0;

    .line 5
    .line 6
    iput-object p2, p0, LS0/g0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LS0/g0;->c:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LS0/g0;->a:LS0/k0;

    .line 2
    .line 3
    iget-object v1, p0, LS0/g0;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LS0/g0;->c:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LS0/k0;->c(LS0/k0;Ljava/lang/String;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
