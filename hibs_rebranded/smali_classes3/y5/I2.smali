.class public final synthetic Ly5/I2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ly5/F2$c;

.field public final synthetic b:Ly4/r;

.field public final synthetic c:Lu4/a;


# direct methods
.method public synthetic constructor <init>(Ly5/F2$c;Ly4/r;Lu4/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/I2;->a:Ly5/F2$c;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/I2;->b:Ly4/r;

    .line 7
    .line 8
    iput-object p3, p0, Ly5/I2;->c:Lu4/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly5/I2;->a:Ly5/F2$c;

    .line 2
    .line 3
    iget-object v1, p0, Ly5/I2;->b:Ly4/r;

    .line 4
    .line 5
    iget-object v2, p0, Ly5/I2;->c:Lu4/a;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Ly5/F2$c;->d(Ly5/F2$c;Ly4/r;Lu4/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
