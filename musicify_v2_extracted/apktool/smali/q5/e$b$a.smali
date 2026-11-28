.class public final Lq5/e$b$a;
.super Ljava/lang/RuntimeException;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq5/e$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lq5/e$b$b;

.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lq5/e$b$b;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "callbackName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lq5/e$b$a;->a:Lq5/e$b$b;

    .line 10
    .line 11
    iput-object p2, p0, Lq5/e$b$a;->b:Ljava/lang/Throwable;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 0

    .line 1
    iget-object p0, p0, Lq5/e$b$a;->b:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object p0
.end method
