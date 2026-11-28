.class public Lnd/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lnd/a;->c(Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lhd/f;

.field public final synthetic d:Lnd/a;


# direct methods
.method public constructor <init>(Lnd/a;Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnd/a$a;->d:Lnd/a;

    .line 2
    .line 3
    iput-object p2, p0, Lnd/a$a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lnd/a$a;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Lnd/a$a;->c:Lhd/f;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lnd/a$a;->d:Lnd/a;

    .line 2
    .line 3
    invoke-static {v0}, Lnd/a;->d(Lnd/a;)Lnd/f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lnd/a$a;->a:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v2, p0, Lnd/a$a;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object v3, p0, Lnd/a$a;->c:Lhd/f;

    .line 12
    .line 13
    invoke-interface {v0, v1, v2, v3}, Lnd/f;->c(Ljava/lang/Object;Ljava/lang/Object;Lhd/f;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
