.class public final Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->s1(LSa/x;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LSa/w;


# direct methods
.method public constructor <init>(LSa/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$b;->a:LSa/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lz0/n;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    and-int/lit8 v1, v1, 0x3

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne v1, v2, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, Lz0/n;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    :cond_0
    move-object/from16 v1, p0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-interface {v0}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :goto_0
    iget-object v1, v1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$b;->a:LSa/w;

    .line 32
    .line 33
    invoke-virtual {v1}, LSa/w;->e()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {v0, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 42
    .line 43
    invoke-interface {v0, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lbc/a;

    .line 48
    .line 49
    iget-wide v2, v2, Lbc/a;->J:J

    .line 50
    .line 51
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 52
    .line 53
    invoke-interface {v0, v4}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    check-cast v4, Lbc/g;

    .line 58
    .line 59
    iget-object v4, v4, Lbc/g;->n:Lg8/a;

    .line 60
    .line 61
    invoke-virtual {v4, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 62
    .line 63
    .line 64
    move-result-object v20

    .line 65
    const/16 v23, 0x0

    .line 66
    .line 67
    const v24, 0x1fffa

    .line 68
    .line 69
    .line 70
    move-object/from16 v21, v0

    .line 71
    .line 72
    move-object v0, v1

    .line 73
    const/4 v1, 0x0

    .line 74
    const-wide/16 v4, 0x0

    .line 75
    .line 76
    const/4 v6, 0x0

    .line 77
    const/4 v7, 0x0

    .line 78
    const/4 v8, 0x0

    .line 79
    const-wide/16 v9, 0x0

    .line 80
    .line 81
    const/4 v11, 0x0

    .line 82
    const/4 v12, 0x0

    .line 83
    const-wide/16 v13, 0x0

    .line 84
    .line 85
    const/4 v15, 0x0

    .line 86
    const/16 v16, 0x0

    .line 87
    .line 88
    const/16 v17, 0x0

    .line 89
    .line 90
    const/16 v18, 0x0

    .line 91
    .line 92
    const/16 v19, 0x0

    .line 93
    .line 94
    const/16 v22, 0x0

    .line 95
    .line 96
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 97
    .line 98
    .line 99
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object v0
.end method
