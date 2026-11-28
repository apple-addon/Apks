.class public abstract LU3/n$g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU3/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU3/n$g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "LU3/n$g<",
        "TT;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Lz3/N;

.field public final c:I

.field public final d:Lz3/r;


# direct methods
.method public constructor <init>(ILz3/N;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LU3/n$g;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LU3/n$g;->b:Lz3/N;

    .line 7
    .line 8
    iput p3, p0, LU3/n$g;->c:I

    .line 9
    .line 10
    iget-object p1, p2, Lz3/N;->d:[Lz3/r;

    .line 11
    .line 12
    aget-object p1, p1, p3

    .line 13
    .line 14
    iput-object p1, p0, LU3/n$g;->d:Lz3/r;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract e(LU3/n$g;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation
.end method
