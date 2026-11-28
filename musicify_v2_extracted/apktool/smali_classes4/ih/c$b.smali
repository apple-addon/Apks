.class public final Lih/c$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lih/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:I

.field public final b:[Lih/c$a;


# direct methods
.method public varargs constructor <init>(I[Lih/c$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lih/c$b;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lih/c$b;->b:[Lih/c$a;

    .line 7
    .line 8
    return-void
.end method
