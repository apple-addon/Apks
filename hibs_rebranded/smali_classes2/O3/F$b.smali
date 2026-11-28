.class public LO3/F$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO3/F;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO3/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LO3/F<",
        "LO3/F$b;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final f:LO3/F$b;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lv3/h$c;

.field public final b:Lv3/h$c;

.field public final c:Lv3/h$c;

.field public final d:Lv3/h$c;

.field public final e:Lv3/h$c;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v6, LO3/F$b;

    .line 2
    .line 3
    sget-object v5, Lv3/h$c;->d:Lv3/h$c;

    .line 4
    .line 5
    sget-object v4, Lv3/h$c;->a:Lv3/h$c;

    .line 6
    .line 7
    move-object v0, v6

    .line 8
    move-object v1, v5

    .line 9
    move-object v2, v5

    .line 10
    move-object v3, v4

    .line 11
    invoke-direct/range {v0 .. v5}, LO3/F$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 12
    .line 13
    .line 14
    sput-object v6, LO3/F$b;->f:LO3/F$b;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Lv3/h$c;)V
    .locals 1

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    if-ne p1, v0, :cond_0

    .line 15
    sget-object p1, LO3/F$b;->f:LO3/F$b;

    iget-object v0, p1, LO3/F$b;->a:Lv3/h$c;

    iput-object v0, p0, LO3/F$b;->a:Lv3/h$c;

    .line 16
    iget-object v0, p1, LO3/F$b;->b:Lv3/h$c;

    iput-object v0, p0, LO3/F$b;->b:Lv3/h$c;

    .line 17
    iget-object v0, p1, LO3/F$b;->c:Lv3/h$c;

    iput-object v0, p0, LO3/F$b;->c:Lv3/h$c;

    .line 18
    iget-object v0, p1, LO3/F$b;->d:Lv3/h$c;

    iput-object v0, p0, LO3/F$b;->d:Lv3/h$c;

    .line 19
    iget-object p1, p1, LO3/F$b;->e:Lv3/h$c;

    iput-object p1, p0, LO3/F$b;->e:Lv3/h$c;

    goto :goto_0

    .line 20
    :cond_0
    iput-object p1, p0, LO3/F$b;->a:Lv3/h$c;

    .line 21
    iput-object p1, p0, LO3/F$b;->b:Lv3/h$c;

    .line 22
    iput-object p1, p0, LO3/F$b;->c:Lv3/h$c;

    .line 23
    iput-object p1, p0, LO3/F$b;->d:Lv3/h$c;

    .line 24
    iput-object p1, p0, LO3/F$b;->e:Lv3/h$c;

    :goto_0
    return-void
.end method

.method public constructor <init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LO3/F$b;->a:Lv3/h$c;

    .line 9
    iput-object p2, p0, LO3/F$b;->b:Lv3/h$c;

    .line 10
    iput-object p3, p0, LO3/F$b;->c:Lv3/h$c;

    .line 11
    iput-object p4, p0, LO3/F$b;->d:Lv3/h$c;

    .line 12
    iput-object p5, p0, LO3/F$b;->e:Lv3/h$c;

    return-void
.end method

.method public constructor <init>(Lv3/h;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-interface {p1}, Lv3/h;->getterVisibility()Lv3/h$c;

    move-result-object v0

    iput-object v0, p0, LO3/F$b;->a:Lv3/h$c;

    .line 3
    invoke-interface {p1}, Lv3/h;->isGetterVisibility()Lv3/h$c;

    move-result-object v0

    iput-object v0, p0, LO3/F$b;->b:Lv3/h$c;

    .line 4
    invoke-interface {p1}, Lv3/h;->setterVisibility()Lv3/h$c;

    move-result-object v0

    iput-object v0, p0, LO3/F$b;->c:Lv3/h$c;

    .line 5
    invoke-interface {p1}, Lv3/h;->creatorVisibility()Lv3/h$c;

    move-result-object v0

    iput-object v0, p0, LO3/F$b;->d:Lv3/h$c;

    .line 6
    invoke-interface {p1}, Lv3/h;->fieldVisibility()Lv3/h$c;

    move-result-object p1

    iput-object p1, p0, LO3/F$b;->e:Lv3/h$c;

    return-void
.end method

.method public static v(Lv3/h$b;)LO3/F$b;
    .locals 1

    .line 1
    sget-object v0, LO3/F$b;->f:LO3/F$b;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, LO3/F$b;->D(Lv3/h$b;)LO3/F$b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static w()LO3/F$b;
    .locals 1

    .line 1
    sget-object v0, LO3/F$b;->f:LO3/F$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public A(Lv3/h$c;)LO3/F$b;
    .locals 6

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LO3/F$b;->f:LO3/F$b;

    .line 6
    .line 7
    iget-object p1, p1, LO3/F$b;->e:Lv3/h$c;

    .line 8
    .line 9
    :cond_0
    move-object v5, p1

    .line 10
    iget-object p1, p0, LO3/F$b;->e:Lv3/h$c;

    .line 11
    .line 12
    if-ne p1, v5, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    new-instance p1, LO3/F$b;

    .line 16
    .line 17
    iget-object v1, p0, LO3/F$b;->a:Lv3/h$c;

    .line 18
    .line 19
    iget-object v2, p0, LO3/F$b;->b:Lv3/h$c;

    .line 20
    .line 21
    iget-object v3, p0, LO3/F$b;->c:Lv3/h$c;

    .line 22
    .line 23
    iget-object v4, p0, LO3/F$b;->d:Lv3/h$c;

    .line 24
    .line 25
    move-object v0, p1

    .line 26
    invoke-direct/range {v0 .. v5}, LO3/F$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method public B(Lv3/h$c;)LO3/F$b;
    .locals 6

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LO3/F$b;->f:LO3/F$b;

    .line 6
    .line 7
    iget-object p1, p1, LO3/F$b;->a:Lv3/h$c;

    .line 8
    .line 9
    :cond_0
    move-object v1, p1

    .line 10
    iget-object p1, p0, LO3/F$b;->a:Lv3/h$c;

    .line 11
    .line 12
    if-ne p1, v1, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    new-instance p1, LO3/F$b;

    .line 16
    .line 17
    iget-object v2, p0, LO3/F$b;->b:Lv3/h$c;

    .line 18
    .line 19
    iget-object v3, p0, LO3/F$b;->c:Lv3/h$c;

    .line 20
    .line 21
    iget-object v4, p0, LO3/F$b;->d:Lv3/h$c;

    .line 22
    .line 23
    iget-object v5, p0, LO3/F$b;->e:Lv3/h$c;

    .line 24
    .line 25
    move-object v0, p1

    .line 26
    invoke-direct/range {v0 .. v5}, LO3/F$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method public C(Lv3/h$c;)LO3/F$b;
    .locals 6

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LO3/F$b;->f:LO3/F$b;

    .line 6
    .line 7
    iget-object p1, p1, LO3/F$b;->b:Lv3/h$c;

    .line 8
    .line 9
    :cond_0
    move-object v2, p1

    .line 10
    iget-object p1, p0, LO3/F$b;->b:Lv3/h$c;

    .line 11
    .line 12
    if-ne p1, v2, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    new-instance p1, LO3/F$b;

    .line 16
    .line 17
    iget-object v1, p0, LO3/F$b;->a:Lv3/h$c;

    .line 18
    .line 19
    iget-object v3, p0, LO3/F$b;->c:Lv3/h$c;

    .line 20
    .line 21
    iget-object v4, p0, LO3/F$b;->d:Lv3/h$c;

    .line 22
    .line 23
    iget-object v5, p0, LO3/F$b;->e:Lv3/h$c;

    .line 24
    .line 25
    move-object v0, p1

    .line 26
    invoke-direct/range {v0 .. v5}, LO3/F$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method public D(Lv3/h$b;)LO3/F$b;
    .locals 8

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LO3/F$b;->a:Lv3/h$c;

    .line 4
    .line 5
    invoke-virtual {p1}, Lv3/h$b;->j()Lv3/h$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v0, p0, LO3/F$b;->b:Lv3/h$c;

    .line 14
    .line 15
    invoke-virtual {p1}, Lv3/h$b;->k()Lv3/h$c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget-object v0, p0, LO3/F$b;->c:Lv3/h$c;

    .line 24
    .line 25
    invoke-virtual {p1}, Lv3/h$b;->l()Lv3/h$c;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v0, p0, LO3/F$b;->d:Lv3/h$c;

    .line 34
    .line 35
    invoke-virtual {p1}, Lv3/h$b;->h()Lv3/h$c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    iget-object v0, p0, LO3/F$b;->e:Lv3/h$c;

    .line 44
    .line 45
    invoke-virtual {p1}, Lv3/h$b;->i()Lv3/h$c;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, v0, p1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    move-object v2, p0

    .line 54
    invoke-virtual/range {v2 .. v7}, LO3/F$b;->u(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)LO3/F$b;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_0
    return-object p0
.end method

.method public E(Lv3/h$c;)LO3/F$b;
    .locals 6

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LO3/F$b;->f:LO3/F$b;

    .line 6
    .line 7
    iget-object p1, p1, LO3/F$b;->c:Lv3/h$c;

    .line 8
    .line 9
    :cond_0
    move-object v3, p1

    .line 10
    iget-object p1, p0, LO3/F$b;->c:Lv3/h$c;

    .line 11
    .line 12
    if-ne p1, v3, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    new-instance p1, LO3/F$b;

    .line 16
    .line 17
    iget-object v1, p0, LO3/F$b;->a:Lv3/h$c;

    .line 18
    .line 19
    iget-object v2, p0, LO3/F$b;->b:Lv3/h$c;

    .line 20
    .line 21
    iget-object v4, p0, LO3/F$b;->d:Lv3/h$c;

    .line 22
    .line 23
    iget-object v5, p0, LO3/F$b;->e:Lv3/h$c;

    .line 24
    .line 25
    move-object v0, p1

    .line 26
    invoke-direct/range {v0 .. v5}, LO3/F$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method

.method public F(Lv3/P;Lv3/h$c;)LO3/F$b;
    .locals 1

    .line 1
    sget-object v0, LO3/F$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    packed-switch p1, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :pswitch_0
    invoke-virtual {p0, p2}, LO3/F$b;->x(Lv3/h$c;)LO3/F$b;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :pswitch_1
    invoke-virtual {p0, p2}, LO3/F$b;->C(Lv3/h$c;)LO3/F$b;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :pswitch_2
    invoke-virtual {p0, p2}, LO3/F$b;->A(Lv3/h$c;)LO3/F$b;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :pswitch_3
    invoke-virtual {p0, p2}, LO3/F$b;->z(Lv3/h$c;)LO3/F$b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :pswitch_4
    invoke-virtual {p0, p2}, LO3/F$b;->E(Lv3/h$c;)LO3/F$b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    return-object p1

    .line 38
    :pswitch_5
    invoke-virtual {p0, p2}, LO3/F$b;->B(Lv3/h$c;)LO3/F$b;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1

    .line 43
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public a(LO3/i;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LO3/i;->K()Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LO3/F$b;->g(Ljava/lang/reflect/Method;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public b(Ljava/lang/reflect/Member;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/F$b;->d:Lv3/h$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv3/h$c;->a(Ljava/lang/reflect/Member;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic c(Lv3/h$c;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->z(Lv3/h$c;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic d(Lv3/h$c;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->C(Lv3/h$c;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic e(Lv3/h$c;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->x(Lv3/h$c;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(Ljava/lang/reflect/Method;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/F$b;->a:Lv3/h$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv3/h$c;->a(Ljava/lang/reflect/Member;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public g(Ljava/lang/reflect/Method;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/F$b;->c:Lv3/h$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv3/h$c;->a(Ljava/lang/reflect/Member;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic h(Lv3/h$c;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->E(Lv3/h$c;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public i(LO3/f;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LO3/f;->v()Ljava/lang/reflect/Field;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LO3/F$b;->j(Ljava/lang/reflect/Field;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public j(Ljava/lang/reflect/Field;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/F$b;->e:Lv3/h$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv3/h$c;->a(Ljava/lang/reflect/Member;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic k(Lv3/h$c;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->A(Lv3/h$c;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic l(Lv3/P;Lv3/h$c;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO3/F$b;->F(Lv3/P;Lv3/h$c;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public m(LO3/i;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LO3/i;->K()Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LO3/F$b;->q(Ljava/lang/reflect/Method;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic n(Lv3/h$c;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->B(Lv3/h$c;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o(Lv3/h$b;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->D(Lv3/h$b;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p(LO3/i;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LO3/i;->K()Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LO3/F$b;->f(Ljava/lang/reflect/Method;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public q(Ljava/lang/reflect/Method;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/F$b;->b:Lv3/h$c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv3/h$c;->a(Ljava/lang/reflect/Member;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic r(Lv3/h;)LO3/F;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/F$b;->y(Lv3/h;)LO3/F$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public s(LO3/h;)Z
    .locals 0

    .line 1
    invoke-virtual {p1}, LO3/h;->q()Ljava/lang/reflect/Member;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LO3/F$b;->b(Ljava/lang/reflect/Member;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public final t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;
    .locals 1

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    return-object p2
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, LO3/F$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, LO3/F$b;->b:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, LO3/F$b;->c:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, LO3/F$b;->d:Lv3/h$c;

    .line 8
    .line 9
    iget-object v4, p0, LO3/F$b;->e:Lv3/h$c;

    .line 10
    .line 11
    const/4 v5, 0x5

    .line 12
    new-array v5, v5, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    aput-object v0, v5, v6

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    aput-object v1, v5, v0

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    aput-object v2, v5, v0

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    aput-object v3, v5, v0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    aput-object v4, v5, v0

    .line 28
    .line 29
    const-string v0, "[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]"

    .line 30
    .line 31
    invoke-static {v0, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public u(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)LO3/F$b;
    .locals 7

    .line 1
    iget-object v0, p0, LO3/F$b;->a:Lv3/h$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LO3/F$b;->b:Lv3/h$c;

    .line 6
    .line 7
    if-ne p2, v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/F$b;->c:Lv3/h$c;

    .line 10
    .line 11
    if-ne p3, v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LO3/F$b;->d:Lv3/h$c;

    .line 14
    .line 15
    if-ne p4, v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LO3/F$b;->e:Lv3/h$c;

    .line 18
    .line 19
    if-ne p5, v0, :cond_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance v0, LO3/F$b;

    .line 23
    .line 24
    move-object v1, v0

    .line 25
    move-object v2, p1

    .line 26
    move-object v3, p2

    .line 27
    move-object v4, p3

    .line 28
    move-object v5, p4

    .line 29
    move-object v6, p5

    .line 30
    invoke-direct/range {v1 .. v6}, LO3/F$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public x(Lv3/h$c;)LO3/F$b;
    .locals 1

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LO3/F$b;->f:LO3/F$b;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v0, LO3/F$b;

    .line 9
    .line 10
    invoke-direct {v0, p1}, LO3/F$b;-><init>(Lv3/h$c;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public y(Lv3/h;)LO3/F$b;
    .locals 8

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LO3/F$b;->a:Lv3/h$c;

    .line 4
    .line 5
    invoke-interface {p1}, Lv3/h;->getterVisibility()Lv3/h$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget-object v0, p0, LO3/F$b;->b:Lv3/h$c;

    .line 14
    .line 15
    invoke-interface {p1}, Lv3/h;->isGetterVisibility()Lv3/h$c;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    iget-object v0, p0, LO3/F$b;->c:Lv3/h$c;

    .line 24
    .line 25
    invoke-interface {p1}, Lv3/h;->setterVisibility()Lv3/h$c;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    iget-object v0, p0, LO3/F$b;->d:Lv3/h$c;

    .line 34
    .line 35
    invoke-interface {p1}, Lv3/h;->creatorVisibility()Lv3/h$c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p0, v0, v1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    iget-object v0, p0, LO3/F$b;->e:Lv3/h$c;

    .line 44
    .line 45
    invoke-interface {p1}, Lv3/h;->fieldVisibility()Lv3/h$c;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p0, v0, p1}, LO3/F$b;->t(Lv3/h$c;Lv3/h$c;)Lv3/h$c;

    .line 50
    .line 51
    .line 52
    move-result-object v7

    .line 53
    move-object v2, p0

    .line 54
    invoke-virtual/range {v2 .. v7}, LO3/F$b;->u(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)LO3/F$b;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    return-object p1

    .line 59
    :cond_0
    return-object p0
.end method

.method public z(Lv3/h$c;)LO3/F$b;
    .locals 6

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LO3/F$b;->f:LO3/F$b;

    .line 6
    .line 7
    iget-object p1, p1, LO3/F$b;->d:Lv3/h$c;

    .line 8
    .line 9
    :cond_0
    move-object v4, p1

    .line 10
    iget-object p1, p0, LO3/F$b;->d:Lv3/h$c;

    .line 11
    .line 12
    if-ne p1, v4, :cond_1

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    new-instance p1, LO3/F$b;

    .line 16
    .line 17
    iget-object v1, p0, LO3/F$b;->a:Lv3/h$c;

    .line 18
    .line 19
    iget-object v2, p0, LO3/F$b;->b:Lv3/h$c;

    .line 20
    .line 21
    iget-object v3, p0, LO3/F$b;->c:Lv3/h$c;

    .line 22
    .line 23
    iget-object v5, p0, LO3/F$b;->e:Lv3/h$c;

    .line 24
    .line 25
    move-object v0, p1

    .line 26
    invoke-direct/range {v0 .. v5}, LO3/F$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 27
    .line 28
    .line 29
    return-object p1
.end method
