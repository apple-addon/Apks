.class public final LF4/f$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF4/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "LF4/f$c;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:LF4/c;


# direct methods
.method public constructor <init>(ILF4/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LF4/f$c;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LF4/f$c;->b:LF4/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LF4/f$c;

    .line 2
    .line 3
    iget p0, p0, LF4/f$c;->a:I

    .line 4
    .line 5
    iget p1, p1, LF4/f$c;->a:I

    .line 6
    .line 7
    invoke-static {p0, p1}, Ljava/lang/Integer;->compare(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
