.class public final Lׅ/sz0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/nk0;
.implements Lׅ/ij;


# instance fields
.field public final A:Lׅ/v70;

.field public final B:Lׅ/kk0;

.field public X:Lׅ/tz0;

.field public final synthetic x:Lׅ/vz0;


# direct methods
.method public constructor <init>(Lׅ/vz0;Lׅ/kk0;Lׅ/v70;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "lifecycle"

    .line 5
    .line 6
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "onBackPressedCallback"

    .line 10
    .line 11
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lׅ/sz0;->x:Lׅ/vz0;

    .line 15
    .line 16
    iput-object p2, p0, Lׅ/sz0;->B:Lׅ/kk0;

    .line 17
    .line 18
    iput-object p3, p0, Lׅ/sz0;->A:Lׅ/v70;

    .line 19
    .line 20
    invoke-virtual {p2, p0}, Lׅ/kk0;->В(Lׅ/pk0;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/sz0;->B:Lׅ/kk0;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lׅ/kk0;->B(Lׅ/pk0;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/sz0;->A:Lׅ/v70;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/v70;->B:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lׅ/sz0;->X:Lׅ/tz0;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/tz0;->cancel()V

    .line 18
    .line 19
    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lׅ/sz0;->X:Lׅ/tz0;

    .line 22
    .line 23
    return-void
.end method

.method public final В(Lׅ/qk0;Lׅ/ik0;)V
    .locals 7

    .line 1
    sget-object p1, Lׅ/ik0;->ON_START:Lׅ/ik0;

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    const-string p1, "onBackPressedCallback"

    .line 6
    .line 7
    iget-object p2, p0, Lׅ/sz0;->A:Lׅ/v70;

    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object v4, p0, Lׅ/sz0;->x:Lׅ/vz0;

    .line 13
    .line 14
    iget-object p1, v4, Lׅ/vz0;->B:Lkotlin/collections/ArrayDeque;

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Lׅ/tz0;

    .line 20
    .line 21
    invoke-direct {p1, v4, p2}, Lׅ/tz0;-><init>(Lׅ/vz0;Lׅ/v70;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p2, Lׅ/v70;->B:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4}, Lׅ/vz0;->А()V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lׅ/uz0;

    .line 33
    .line 34
    const-string v6, "updateEnabledCallbacks()V"

    .line 35
    .line 36
    const/4 v2, 0x1

    .line 37
    const/4 v1, 0x0

    .line 38
    const-class v3, Lׅ/vz0;

    .line 39
    .line 40
    const-string v5, "updateEnabledCallbacks"

    .line 41
    .line 42
    invoke-direct/range {v0 .. v6}, Lׅ/uz0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p2, Lׅ/v70;->А:Lkotlin/jvm/internal/FunctionReferenceImpl;

    .line 46
    .line 47
    iput-object p1, p0, Lׅ/sz0;->X:Lׅ/tz0;

    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    sget-object p1, Lׅ/ik0;->ON_STOP:Lׅ/ik0;

    .line 51
    .line 52
    if-ne p2, p1, :cond_1

    .line 53
    .line 54
    iget-object p1, p0, Lׅ/sz0;->X:Lׅ/tz0;

    .line 55
    .line 56
    if-eqz p1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Lׅ/tz0;->cancel()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    sget-object p1, Lׅ/ik0;->ON_DESTROY:Lׅ/ik0;

    .line 63
    .line 64
    if-ne p2, p1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p0}, Lׅ/sz0;->cancel()V

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void
.end method
