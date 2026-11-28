.class public final synthetic Lׅ/sb;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic A:Lׅ/tb;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/tb;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/sb;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/sb;->A:Lׅ/tb;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Lׅ/sb;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Lׅ/sb;->A:Lׅ/tb;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    :try_start_0
    sget-object v0, Lׅ/wb;->В:Lkotlin/Lazy;

    .line 10
    .line 11
    iget-object v0, v2, Lׅ/tb;->A:Ljava/lang/Object;

    .line 12
    .line 13
    sget-object v3, Lׅ/wb;->A:Ljava/lang/reflect/Method;

    .line 14
    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v3, "getCodecsSelectableCapabilities"

    .line 22
    .line 23
    invoke-virtual {v0, v3, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    sput-object v3, Lׅ/wb;->A:Ljava/lang/reflect/Method;

    .line 28
    .line 29
    :cond_0
    iget-object v0, v2, Lׅ/tb;->A:Ljava/lang/Object;

    .line 30
    .line 31
    invoke-virtual {v3, v0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    :catchall_0
    return-object v1

    .line 36
    :pswitch_0
    :try_start_1
    iget-object v0, v2, Lׅ/tb;->A:Ljava/lang/Object;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v2, "isCodecConfigSelectable"

    .line 43
    .line 44
    sget-object v3, Lׅ/wb;->В:Lkotlin/Lazy;

    .line 45
    .line 46
    sget-object v3, Lׅ/wb;->В:Lkotlin/Lazy;

    .line 47
    .line 48
    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ljava/lang/Class;

    .line 53
    .line 54
    const/4 v4, 0x1

    .line 55
    new-array v4, v4, [Ljava/lang/Class;

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    aput-object v3, v4, v5

    .line 59
    .line 60
    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 61
    .line 62
    .line 63
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 64
    :catchall_1
    return-object v1

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
