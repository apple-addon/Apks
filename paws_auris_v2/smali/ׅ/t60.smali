.class public Lׅ/t60;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/v72;


# static fields
.field public static B:Lׅ/t60;


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/t60;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public create(Ljava/lang/Class;)Lׅ/s72;
    .locals 1

    iget v0, p0, Lׅ/t60;->В:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Lׅ/tt0;->у(Ljava/lang/Class;)Lׅ/s72;

    move-result-object p1

    return-object p1

    .line 2
    :pswitch_0
    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 4
    const-string v0, "`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error."

    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :pswitch_1
    new-instance p1, Lׅ/em0;

    invoke-direct {p1}, Lׅ/em0;-><init>()V

    return-object p1

    .line 7
    :pswitch_2
    new-instance p1, Lׅ/u60;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lׅ/u60;-><init>(Z)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public create(Ljava/lang/Class;Lׅ/op;)Lׅ/s72;
    .locals 1

    iget v0, p0, Lׅ/t60;->В:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "extras"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0, p1}, Lׅ/t60;->create(Ljava/lang/Class;)Lׅ/s72;

    move-result-object p1

    return-object p1

    .line 9
    :pswitch_0
    invoke-static {p0, p1, p2}, Lׅ/cz0;->В(Lׅ/v72;Ljava/lang/Class;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1

    :pswitch_1
    invoke-static {p0, p1, p2}, Lׅ/cz0;->В(Lׅ/v72;Ljava/lang/Class;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1

    :pswitch_2
    invoke-static {p0, p1, p2}, Lׅ/cz0;->В(Lׅ/v72;Ljava/lang/Class;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final create(Lkotlin/reflect/KClass;Lׅ/op;)Lׅ/s72;
    .locals 1

    iget v0, p0, Lׅ/t60;->В:I

    packed-switch v0, :pswitch_data_0

    .line 10
    invoke-static {p1}, Lkotlin/text/CharsKt;->getJavaClass(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lׅ/t60;->create(Ljava/lang/Class;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1

    .line 11
    :pswitch_0
    new-instance p1, Lׅ/al1;

    invoke-direct {p1}, Lׅ/al1;-><init>()V

    return-object p1

    .line 12
    :pswitch_1
    invoke-static {p0, p1, p2}, Lׅ/cz0;->B(Lׅ/v72;Lkotlin/reflect/KClass;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1

    :pswitch_2
    invoke-static {p0, p1, p2}, Lׅ/cz0;->B(Lׅ/v72;Lkotlin/reflect/KClass;Lׅ/op;)Lׅ/s72;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
