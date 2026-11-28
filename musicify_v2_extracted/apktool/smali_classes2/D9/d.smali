.class public final LD9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/results/SVMediaError;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LD9/e;


# direct methods
.method public constructor <init>(LD9/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD9/d;->a:LD9/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 8
    .line 9
    iget-object p0, p0, LD9/d;->a:LD9/e;

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, LD9/e;->c()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, LD9/e;->a()V

    .line 18
    .line 19
    .line 20
    return-void
.end method
