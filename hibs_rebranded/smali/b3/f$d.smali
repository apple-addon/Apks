.class public Lb3/f$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb3/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# static fields
.field public static final b:I = 0x1

.field public static final c:I = 0x2


# instance fields
.field public final synthetic a:Lb3/f;


# direct methods
.method public constructor <init>(Lb3/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb3/f$d;->a:Lb3/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lb3/f;Lb3/f$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lb3/f$d;-><init>(Lb3/f;)V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    .line 1
    iget v0, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lb3/f$b;

    .line 9
    .line 10
    iget-object v0, p0, Lb3/f$d;->a:Lb3/f;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lb3/f;->e(Lb3/f$b;)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/4 v1, 0x2

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p1, Lb3/f$b;

    .line 22
    .line 23
    invoke-static {p1}, LI2/l;->k(Lcom/bumptech/glide/request/target/m;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    return p1
.end method
