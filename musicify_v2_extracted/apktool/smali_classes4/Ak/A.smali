.class public final LAk/A;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LAk/B;

.field public static final b:LAk/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "java.vm.name"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v1, "RoboVM"

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    const-string v1, "Dalvik"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    new-instance v0, LAk/B$b;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    sput-object v0, LAk/A;->a:LAk/B;

    .line 32
    .line 33
    new-instance v0, LAk/c$a;

    .line 34
    .line 35
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, LAk/A;->b:LAk/c;

    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    new-instance v0, LAk/a;

    .line 42
    .line 43
    invoke-direct {v0}, LAk/a;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v0, LAk/B$a;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    sput-object v0, LAk/A;->a:LAk/B;

    .line 52
    .line 53
    new-instance v0, LAk/c$a;

    .line 54
    .line 55
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    sput-object v0, LAk/A;->b:LAk/c;

    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    new-instance v0, LAk/B;

    .line 62
    .line 63
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 64
    .line 65
    .line 66
    sput-object v0, LAk/A;->a:LAk/B;

    .line 67
    .line 68
    new-instance v0, LAk/c;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    sput-object v0, LAk/A;->b:LAk/c;

    .line 74
    .line 75
    return-void
.end method
