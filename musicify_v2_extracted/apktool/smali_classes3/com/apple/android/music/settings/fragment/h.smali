.class public final Lcom/apple/android/music/settings/fragment/h;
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
.field public final synthetic a:Lcom/apple/android/music/settings/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/h;->a:Lcom/apple/android/music/settings/fragment/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/settings/fragment/e;->Q:I

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/h;->a:Lcom/apple/android/music/settings/fragment/e;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 15
    .line 16
    invoke-virtual {p1}, LKa/c;->release()V

    .line 17
    .line 18
    .line 19
    new-instance p1, LKa/c;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget v1, p0, Lcom/apple/android/music/settings/fragment/e;->a:I

    .line 26
    .line 27
    invoke-direct {p1, v0, v1}, LKa/c;-><init>(Landroid/content/Context;I)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e;->g:LKa/c;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/e;->v1()V

    .line 33
    .line 34
    .line 35
    return-void
.end method
