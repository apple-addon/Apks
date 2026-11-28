.class public final synthetic Lׅ/bb0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/pw;


# instance fields
.field public final synthetic A:Lׅ/m12;

.field public final synthetic B:Lׅ/cb0;


# direct methods
.method public synthetic constructor <init>(Lׅ/cb0;Lׅ/m12;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/bb0;->B:Lׅ/cb0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/bb0;->A:Lׅ/m12;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/bb0;->A:Lׅ/m12;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/bb0;->B:Lׅ/cb0;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/cb0;->A:Landroid/os/Handler;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
