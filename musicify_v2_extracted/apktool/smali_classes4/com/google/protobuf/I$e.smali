.class public abstract Lcom/google/protobuf/I$e;
.super Lcom/google/protobuf/I;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/protobuf/I;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<MessageType:",
        "Lcom/google/protobuf/I$e;",
        ">",
        "Lcom/google/protobuf/I;",
        "Lcom/google/protobuf/j0;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lcom/google/protobuf/D;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/protobuf/D<",
            "Lcom/google/protobuf/q$g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/I;-><init>()V

    .line 2
    new-instance v0, Lcom/google/protobuf/D;

    invoke-direct {v0}, Lcom/google/protobuf/D;-><init>()V

    .line 3
    iput-object v0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    return-void
.end method

.method public constructor <init>(Lcom/google/protobuf/I$d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/protobuf/I$d<",
            "TMessageType;*>;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1}, Lcom/google/protobuf/I;-><init>(Lcom/google/protobuf/I$b;)V

    .line 5
    iget-object p1, p1, Lcom/google/protobuf/I$d;->a:Lcom/google/protobuf/D$b;

    if-nez p1, :cond_0

    .line 6
    sget-object p1, Lcom/google/protobuf/D;->d:Lcom/google/protobuf/D;

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, Lcom/google/protobuf/D$b;->b(Z)Lcom/google/protobuf/D;

    move-result-object p1

    .line 8
    :goto_0
    iput-object p1, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/protobuf/q$g;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/google/protobuf/q$g;->h:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/I;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-ne p1, p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string p1, "FieldDescriptor does not match message type."

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method

.method public final getAllFields()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/google/protobuf/I;->access$800(Lcom/google/protobuf/I;Z)Ljava/util/Map;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {v0, p0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final getAllFieldsRaw()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/google/protobuf/q$g;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lcom/google/protobuf/I;->access$800(Lcom/google/protobuf/I;Z)Ljava/util/Map;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/protobuf/D;->g()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-interface {v0, p0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$e;->a(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D;->h(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-nez p0, :cond_2

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    iget-object p0, p1, Lcom/google/protobuf/q$g;->g:Lcom/google/protobuf/q$g$c;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/google/protobuf/q$g$c;->e()Lcom/google/protobuf/q$g$b;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    sget-object v0, Lcom/google/protobuf/q$g$b;->MESSAGE:Lcom/google/protobuf/q$g$b;

    .line 36
    .line 37
    if-ne p0, v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->r()Lcom/google/protobuf/q$b;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Lcom/google/protobuf/s;->a(Lcom/google/protobuf/q$b;)Lcom/google/protobuf/s;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->p()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    :cond_2
    return-object p0

    .line 53
    :cond_3
    invoke-super {p0, p1}, Lcom/google/protobuf/I;->getField(Lcom/google/protobuf/q$g;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public final getRepeatedField(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$e;->a(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D;->h(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    check-cast p0, Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {p0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p0, Ljava/lang/IndexOutOfBoundsException;

    .line 37
    .line 38
    invoke-direct {p0}, Ljava/lang/IndexOutOfBoundsException;-><init>()V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string p1, "getRepeatedField() can only be called on repeated fields."

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-super {p0, p1, p2}, Lcom/google/protobuf/I;->getRepeatedField(Lcom/google/protobuf/q$g;I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method

.method public final getRepeatedFieldCount(Lcom/google/protobuf/q$g;)I
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$e;->a(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/google/protobuf/q$g;->i()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D;->h(Lcom/google/protobuf/D$c;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-nez p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_0
    check-cast p0, Ljava/util/List;

    .line 32
    .line 33
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    const-string p1, "getRepeatedField() can only be called on repeated fields."

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_2
    invoke-super {p0, p1}, Lcom/google/protobuf/I;->getRepeatedFieldCount(Lcom/google/protobuf/q$g;)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0
.end method

.method public final hasField(Lcom/google/protobuf/q$g;)Z
    .locals 1

    .line 1
    iget-object v0, p1, Lcom/google/protobuf/q$g;->b:Lcom/google/protobuf/p$g;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/protobuf/p$g;->g()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/google/protobuf/I$e;->a(Lcom/google/protobuf/q$g;)V

    .line 10
    .line 11
    .line 12
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/google/protobuf/D;->l(Lcom/google/protobuf/q$g;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-super {p0, p1}, Lcom/google/protobuf/I;->hasField(Lcom/google/protobuf/q$g;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public isInitialized()Z
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/google/protobuf/I;->isInitialized()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/protobuf/D;->m()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public final makeExtensionsImmutable()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/protobuf/D;->q()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/google/protobuf/I;->getDescriptorForType()Lcom/google/protobuf/q$b;

    .line 5
    .line 6
    .line 7
    move-result-object v3

    .line 8
    new-instance v4, Lcom/google/protobuf/k0$c;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/protobuf/I$e;->a:Lcom/google/protobuf/D;

    .line 11
    .line 12
    invoke-direct {v4, p0}, Lcom/google/protobuf/k0$c;-><init>(Lcom/google/protobuf/D;)V

    .line 13
    .line 14
    .line 15
    move-object v0, p1

    .line 16
    move-object v1, p2

    .line 17
    move-object v2, p3

    .line 18
    move v5, p4

    .line 19
    invoke-static/range {v0 .. v5}, Lcom/google/protobuf/k0;->d(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;Lcom/google/protobuf/q$b;Lcom/google/protobuf/k0$e;I)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public final parseUnknownFieldProto3(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/protobuf/I$e;->parseUnknownField(Lcom/google/protobuf/i;Lcom/google/protobuf/M0$a;Lcom/google/protobuf/x;I)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
