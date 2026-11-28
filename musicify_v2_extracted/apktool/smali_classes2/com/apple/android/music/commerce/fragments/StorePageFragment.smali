.class public Lcom/apple/android/music/commerce/fragments/StorePageFragment;
.super Lcom/apple/android/music/commerce/fragments/F;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/fragments/StorePageFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000c\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000c\u001a\u00020\u00082\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u000c\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/fragments/StorePageFragment;",
        "Lcom/apple/android/music/commerce/fragments/F;",
        "",
        "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;",
        "event",
        "",
        "onEvent",
        "(Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;)V",
        "Lcom/apple/android/music/commerce/events/CreateAccountEvent;",
        "onEventMainThread",
        "(Lcom/apple/android/music/commerce/events/CreateAccountEvent;)V",
        "Lcom/apple/android/music/commerce/events/LogoutEvent;",
        "(Lcom/apple/android/music/commerce/events/LogoutEvent;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic L:I


# instance fields
.field public H:Lh/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh/c<",
            "Lh/j;",
            ">;"
        }
    .end annotation
.end field

.field public b:Landroid/widget/FrameLayout;

.field public c:LG7/e;

.field public d:Landroid/content/Intent;

.field public e:Lcom/apple/android/music/common/views/Loader;

.field public f:Lcom/apple/android/music/commerce/fragments/D;

.field public g:Z

.field public h:Landroidx/appcompat/widget/Toolbar;

.field public j:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k:Landroidx/lifecycle/d0;

.field public l:Ljava/lang/String;

.field public final x:Landroidx/lifecycle/d0;

.field public final y:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/commerce/fragments/F;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/commerce/fragments/StorePageFragment$k;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$k;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment$l;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$l;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment$k;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/commerce/WebViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    new-instance v3, Lcom/apple/android/music/commerce/fragments/StorePageFragment$m;

    .line 29
    .line 30
    invoke-direct {v3, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$m;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v4, Lcom/apple/android/music/commerce/fragments/StorePageFragment$n;

    .line 34
    .line 35
    invoke-direct {v4, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$n;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v5, Lcom/apple/android/music/commerce/fragments/StorePageFragment$o;

    .line 39
    .line 40
    invoke-direct {v5, p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$o;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v2, v3, v4, v5}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->k:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    const-class v0, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment$e;

    .line 56
    .line 57
    invoke-direct {v2, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$e;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 58
    .line 59
    .line 60
    new-instance v3, Lcom/apple/android/music/commerce/fragments/StorePageFragment$f;

    .line 61
    .line 62
    invoke-direct {v3, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$f;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 63
    .line 64
    .line 65
    new-instance v4, Lcom/apple/android/music/commerce/fragments/StorePageFragment$g;

    .line 66
    .line 67
    invoke-direct {v4, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$g;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->x:Landroidx/lifecycle/d0;

    .line 75
    .line 76
    const-class v0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment$h;

    .line 83
    .line 84
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$h;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 85
    .line 86
    .line 87
    new-instance v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment$i;

    .line 88
    .line 89
    invoke-direct {v2, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$i;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 90
    .line 91
    .line 92
    new-instance v3, Lcom/apple/android/music/commerce/fragments/StorePageFragment$j;

    .line 93
    .line 94
    invoke-direct {v3, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$j;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->y:Landroidx/lifecycle/d0;

    .line 102
    .line 103
    return-void
.end method

.method public static final l1(Lcom/apple/android/music/commerce/fragments/StorePageFragment;LQb/g;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    sget-object v0, LQb/a;->a:LQb/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/commerce/fragments/StorePageFragment$a;->a:[I

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    aget p1, v0, p1

    .line 19
    .line 20
    const-string v0, "\');"

    .line 21
    .line 22
    const-string v1, "javascript:"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eq p1, v3, :cond_4

    .line 27
    .line 28
    const/4 v3, 0x2

    .line 29
    if-eq p1, v3, :cond_3

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    if-ne p1, v3, :cond_2

    .line 33
    .line 34
    sget-wide v3, LQb/a;->g:J

    .line 35
    .line 36
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-wide/16 v5, 0x0

    .line 41
    .line 42
    cmp-long v3, v3, v5

    .line 43
    .line 44
    if-eqz v3, :cond_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 p1, 0x0

    .line 48
    :goto_0
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v3

    .line 54
    long-to-int p1, v3

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    sget p1, LQb/a;->f:I

    .line 57
    .line 58
    :goto_1
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyCallback()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyCallback()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-virtual {v4}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyParams()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    const-string v5, "(\'error\', \'"

    .line 85
    .line 86
    const-string v6, "\',\'"

    .line 87
    .line 88
    invoke-static {v1, v3, v5, v4, v6}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/WebViewModel;->setPurchaseWasInProcess(Z)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_2
    new-instance p0, Lai/n;

    .line 114
    .line 115
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 116
    .line 117
    .line 118
    throw p0

    .line 119
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->K1()V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    sget-object v4, LQb/a;->h:Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 128
    .line 129
    invoke-virtual {p1, v4}, Lcom/apple/android/music/commerce/WebViewModel;->setSubscriptionStatus(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyCallback()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v2, v3}, Lcom/apple/android/music/commerce/WebViewModel;->setSubscriptionWasSuccess(Z)V

    .line 148
    .line 149
    .line 150
    if-eqz p1, :cond_5

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyParams()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    const-string v3, "(\'success\', \'"

    .line 161
    .line 162
    invoke-static {v1, p1, v3, v2, v0}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-eqz p1, :cond_6

    .line 178
    .line 179
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->P1(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V

    .line 180
    .line 181
    .line 182
    :cond_6
    return-void
.end method


# virtual methods
.method public A1()Lcom/apple/android/music/commerce/WebViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->k:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/commerce/WebViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final B1(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "<key>kind</key><string>authorization</string>"

    .line 14
    .line 15
    const-string v1, "<key>kind</key><string>default</string>"

    .line 16
    .line 17
    invoke-static {p1, v0, v1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 26
    .line 27
    new-instance v2, Lcom/apple/android/music/commerce/fragments/J;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/commerce/fragments/J;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1, p1, v2}, Lxb/c;->b(Llb/b;Ljava/util/Map;Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/J;)LNj/r0;

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
.end method

.method public C1(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    instance-of v0, p1, Landroid/accounts/NetworkErrorException;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, v1, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public D1(Lcom/apple/android/music/storeapi/modelprivate/Response;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getRequestUrl()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1, v0}, Lcom/apple/android/music/commerce/WebViewModel;->setUrl(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->H1(Lcom/apple/android/music/storeapi/modelprivate/Response;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final E1(Landroid/app/Dialog;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Dialog;->getCurrentFocus()Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-string v0, "input_method"

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    .line 20
    .line 21
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p0, Landroid/view/inputmethod/InputMethodManager;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/app/Dialog;->getCurrentFocus()Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    :goto_0
    const/4 v0, 0x0

    .line 39
    invoke-virtual {p0, p1, v0}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 40
    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public final F1(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setBuyParams(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, p2}, Lcom/apple/android/music/commerce/WebViewModel;->setBuyCallback(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    const/4 v0, 0x1

    .line 36
    if-eqz p2, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->L1()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p2, v0}, Lcom/apple/android/music/commerce/WebViewModel;->setPurchaseWasInProcess(Z)V

    .line 47
    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    new-instance v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment$b;

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$b;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    const/4 p1, 0x3

    .line 62
    invoke-static {p2, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 63
    .line 64
    .line 65
    :cond_2
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public G1()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final H1(Lcom/apple/android/music/storeapi/modelprivate/Response;)V
    .locals 13

    .line 1
    const-string v0, "response"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_12

    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->getReason()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_12

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_12

    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 43
    .line 44
    if-eqz v1, :cond_12

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->clearCache(Z)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1, v0, p0}, Lcom/apple/android/music/commerce/WebViewModel;->initITunes(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->getEntries()Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    new-instance v4, Ljava/util/HashMap;

    .line 70
    .line 71
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v5, :cond_10

    .line 83
    .line 84
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    check-cast v5, Lkotlin/Pair;

    .line 89
    .line 90
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    instance-of v6, v6, Ljava/lang/String;

    .line 95
    .line 96
    if-eqz v6, :cond_0

    .line 97
    .line 98
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    const-string v7, "null cannot be cast to non-null type kotlin.String"

    .line 103
    .line 104
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    check-cast v6, Ljava/lang/String;

    .line 108
    .line 109
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    check-cast v7, Ljava/lang/String;

    .line 114
    .line 115
    const-string v8, "set-cookie"

    .line 116
    .line 117
    const/4 v9, 0x1

    .line 118
    invoke-static {v7, v8, v9}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 119
    .line 120
    .line 121
    move-result v7

    .line 122
    if-eqz v7, :cond_2

    .line 123
    .line 124
    const-string v5, "wosid-lite=;"

    .line 125
    .line 126
    invoke-static {v6, v5, v2}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_1

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_1
    invoke-virtual {v3, v0, v6}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_2
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    check-cast v7, Ljava/lang/String;

    .line 142
    .line 143
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    const-string v10, "getDefault(...)"

    .line 148
    .line 149
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v7, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    const-string v8, "toLowerCase(...)"

    .line 157
    .line 158
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const-string v11, "x-apple"

    .line 162
    .line 163
    invoke-static {v7, v11, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-nez v7, :cond_3

    .line 168
    .line 169
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    check-cast v7, Ljava/lang/String;

    .line 174
    .line 175
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 176
    .line 177
    .line 178
    move-result-object v11

    .line 179
    invoke-static {v11, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7, v11}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v7

    .line 186
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-string v8, "expires"

    .line 190
    .line 191
    invoke-static {v7, v8, v2}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 192
    .line 193
    .line 194
    move-result v7

    .line 195
    if-eqz v7, :cond_0

    .line 196
    .line 197
    :cond_3
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    check-cast v5, Ljava/lang/String;

    .line 202
    .line 203
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 204
    .line 205
    .line 206
    move-result v7

    .line 207
    sub-int/2addr v7, v9

    .line 208
    move v8, v2

    .line 209
    move v10, v8

    .line 210
    :goto_1
    const/16 v11, 0x20

    .line 211
    .line 212
    if-gt v8, v7, :cond_9

    .line 213
    .line 214
    if-nez v10, :cond_4

    .line 215
    .line 216
    move v12, v8

    .line 217
    goto :goto_2

    .line 218
    :cond_4
    move v12, v7

    .line 219
    :goto_2
    invoke-virtual {v5, v12}, Ljava/lang/String;->charAt(I)C

    .line 220
    .line 221
    .line 222
    move-result v12

    .line 223
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->h(II)I

    .line 224
    .line 225
    .line 226
    move-result v12

    .line 227
    if-gtz v12, :cond_5

    .line 228
    .line 229
    move v12, v9

    .line 230
    goto :goto_3

    .line 231
    :cond_5
    move v12, v2

    .line 232
    :goto_3
    if-nez v10, :cond_7

    .line 233
    .line 234
    if-nez v12, :cond_6

    .line 235
    .line 236
    move v10, v9

    .line 237
    goto :goto_1

    .line 238
    :cond_6
    add-int/lit8 v8, v8, 0x1

    .line 239
    .line 240
    goto :goto_1

    .line 241
    :cond_7
    if-nez v12, :cond_8

    .line 242
    .line 243
    goto :goto_4

    .line 244
    :cond_8
    add-int/lit8 v7, v7, -0x1

    .line 245
    .line 246
    goto :goto_1

    .line 247
    :cond_9
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 248
    .line 249
    invoke-virtual {v5, v8, v7}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 250
    .line 251
    .line 252
    move-result-object v5

    .line 253
    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 258
    .line 259
    .line 260
    move-result v7

    .line 261
    sub-int/2addr v7, v9

    .line 262
    move v8, v2

    .line 263
    move v10, v8

    .line 264
    :goto_5
    if-gt v8, v7, :cond_f

    .line 265
    .line 266
    if-nez v10, :cond_a

    .line 267
    .line 268
    move v12, v8

    .line 269
    goto :goto_6

    .line 270
    :cond_a
    move v12, v7

    .line 271
    :goto_6
    invoke-virtual {v6, v12}, Ljava/lang/String;->charAt(I)C

    .line 272
    .line 273
    .line 274
    move-result v12

    .line 275
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->h(II)I

    .line 276
    .line 277
    .line 278
    move-result v12

    .line 279
    if-gtz v12, :cond_b

    .line 280
    .line 281
    move v12, v9

    .line 282
    goto :goto_7

    .line 283
    :cond_b
    move v12, v2

    .line 284
    :goto_7
    if-nez v10, :cond_d

    .line 285
    .line 286
    if-nez v12, :cond_c

    .line 287
    .line 288
    move v10, v9

    .line 289
    goto :goto_5

    .line 290
    :cond_c
    add-int/lit8 v8, v8, 0x1

    .line 291
    .line 292
    goto :goto_5

    .line 293
    :cond_d
    if-nez v12, :cond_e

    .line 294
    .line 295
    goto :goto_8

    .line 296
    :cond_e
    add-int/lit8 v7, v7, -0x1

    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_f
    :goto_8
    add-int/lit8 v7, v7, 0x1

    .line 300
    .line 301
    invoke-virtual {v6, v8, v7}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 302
    .line 303
    .line 304
    move-result-object v6

    .line 305
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v6

    .line 309
    new-instance v7, Ljava/lang/StringBuilder;

    .line 310
    .line 311
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 312
    .line 313
    .line 314
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    const-string v5, "="

    .line 318
    .line 319
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    invoke-virtual {v3, v0, v5}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    const-string v6, "Cookie"

    .line 333
    .line 334
    invoke-virtual {v4, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    goto/16 :goto_0

    .line 338
    .line 339
    :cond_10
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    invoke-virtual {v1, v4}, Lcom/apple/android/music/commerce/WebViewModel;->setCookies(Ljava/util/HashMap;)V

    .line 344
    .line 345
    .line 346
    const-string v1, ""

    .line 347
    .line 348
    invoke-static {v0, v0, v1}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v1

    .line 352
    iget-object v4, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 353
    .line 354
    if-eqz v4, :cond_11

    .line 355
    .line 356
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v5

    .line 360
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v6

    .line 364
    const-string v9, "about:blank"

    .line 365
    .line 366
    const-string v7, "text/html"

    .line 367
    .line 368
    const-string v8, "UTF-8"

    .line 369
    .line 370
    invoke-virtual/range {v4 .. v9}, Landroid/webkit/WebView;->loadDataWithBaseURL(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    :cond_11
    invoke-virtual {v3}, Landroid/webkit/CookieManager;->flush()V

    .line 374
    .line 375
    .line 376
    :cond_12
    return-void
.end method

.method public final I1(Ljava/lang/String;Ljava/util/Map;Ljava/util/HashMap;)V
    .locals 9

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    if-eqz p2, :cond_c

    .line 14
    .line 15
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_d

    .line 28
    .line 29
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Ljava/util/Map$Entry;

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/lang/String;

    .line 40
    .line 41
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    sub-int/2addr v3, v0

    .line 52
    const/4 v4, 0x0

    .line 53
    move v5, v4

    .line 54
    move v6, v5

    .line 55
    :goto_1
    const/16 v7, 0x20

    .line 56
    .line 57
    if-gt v5, v3, :cond_5

    .line 58
    .line 59
    if-nez v6, :cond_0

    .line 60
    .line 61
    move v8, v5

    .line 62
    goto :goto_2

    .line 63
    :cond_0
    move v8, v3

    .line 64
    :goto_2
    invoke-virtual {v2, v8}, Ljava/lang/String;->charAt(I)C

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->h(II)I

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    if-gtz v8, :cond_1

    .line 73
    .line 74
    move v8, v0

    .line 75
    goto :goto_3

    .line 76
    :cond_1
    move v8, v4

    .line 77
    :goto_3
    if-nez v6, :cond_3

    .line 78
    .line 79
    if-nez v8, :cond_2

    .line 80
    .line 81
    move v6, v0

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    if-nez v8, :cond_4

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    add-int/lit8 v3, v3, -0x1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 93
    .line 94
    invoke-virtual {v2, v5, v3}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    sub-int/2addr v3, v0

    .line 107
    move v5, v4

    .line 108
    move v6, v5

    .line 109
    :goto_5
    if-gt v5, v3, :cond_b

    .line 110
    .line 111
    if-nez v6, :cond_6

    .line 112
    .line 113
    move v8, v5

    .line 114
    goto :goto_6

    .line 115
    :cond_6
    move v8, v3

    .line 116
    :goto_6
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    invoke-static {v8, v7}, Lkotlin/jvm/internal/l;->h(II)I

    .line 121
    .line 122
    .line 123
    move-result v8

    .line 124
    if-gtz v8, :cond_7

    .line 125
    .line 126
    move v8, v0

    .line 127
    goto :goto_7

    .line 128
    :cond_7
    move v8, v4

    .line 129
    :goto_7
    if-nez v6, :cond_9

    .line 130
    .line 131
    if-nez v8, :cond_8

    .line 132
    .line 133
    move v6, v0

    .line 134
    goto :goto_5

    .line 135
    :cond_8
    add-int/lit8 v5, v5, 0x1

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_9
    if-nez v8, :cond_a

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_a
    add-int/lit8 v3, v3, -0x1

    .line 142
    .line 143
    goto :goto_5

    .line 144
    :cond_b
    :goto_8
    add-int/lit8 v3, v3, 0x1

    .line 145
    .line 146
    invoke-virtual {v1, v5, v3}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    const-string v3, "="

    .line 155
    .line 156
    invoke-static {v2, v3, v1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v2, p1, v1}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    goto/16 :goto_0

    .line 168
    .line 169
    :cond_c
    if-eqz p3, :cond_d

    .line 170
    .line 171
    const-string p2, "Cookie"

    .line 172
    .line 173
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-ne v1, v0, :cond_d

    .line 178
    .line 179
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p2

    .line 190
    check-cast p2, Ljava/lang/String;

    .line 191
    .line 192
    if-eqz p2, :cond_d

    .line 193
    .line 194
    const-string v0, ";"

    .line 195
    .line 196
    filled-new-array {v0}, [Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    const/4 v1, 0x6

    .line 201
    invoke-static {p2, v0, v1}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    check-cast p2, Ljava/lang/Iterable;

    .line 206
    .line 207
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 208
    .line 209
    .line 210
    move-result-object p2

    .line 211
    :goto_9
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_d

    .line 216
    .line 217
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    check-cast v0, Ljava/lang/String;

    .line 222
    .line 223
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    .line 224
    .line 225
    .line 226
    move-result-object v1

    .line 227
    invoke-virtual {v1, p1, v0}, Landroid/webkit/CookieManager;->setCookie(Ljava/lang/String;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    goto :goto_9

    .line 231
    :cond_d
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 232
    .line 233
    if-eqz p0, :cond_f

    .line 234
    .line 235
    if-nez p3, :cond_e

    .line 236
    .line 237
    invoke-virtual {p0, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    return-void

    .line 241
    :cond_e
    invoke-virtual {p0, p1, p3}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;Ljava/util/Map;)V

    .line 242
    .line 243
    .line 244
    :cond_f
    return-void
.end method

.method public final J1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->getActionOnClick()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "javascript:iTunes.clickFunction(\'"

    .line 6
    .line 7
    const-string v1, "\');"

    .line 8
    .line 9
    invoke-static {v0, p1, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getITunes()Lcom/apple/android/music/commerce/jsinterface/ITunes;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getProtocolString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    :cond_0
    const-string v0, ""

    .line 30
    .line 31
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-virtual {v1, v2, v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCookies(ZLjava/lang/String;)Ljava/util/Map;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v1, "url"

    .line 41
    .line 42
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->I1(Ljava/lang/String;Ljava/util/Map;Ljava/util/HashMap;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final K1()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyCallback()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyParams()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const-string v3, "javascript:"

    .line 24
    .line 25
    const-string v4, "(\'canceled\', \'"

    .line 26
    .line 27
    const-string v5, "\');"

    .line 28
    .line 29
    invoke-static {v3, v1, v4, v2, v5}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {p0, v1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/WebViewModel;->setPurchaseWasInProcess(Z)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final L1()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyCallback()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/WebViewModel;->getBuyParams()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "javascript:"

    .line 34
    .line 35
    const-string v3, "(\'reinitiated\', \'"

    .line 36
    .line 37
    const-string v4, "\');"

    .line 38
    .line 39
    invoke-static {v2, v0, v3, v1, v4}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return-void
.end method

.method public final M1(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "js"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    new-instance v1, Lcom/apple/android/music/commerce/fragments/G;

    .line 30
    .line 31
    invoke-direct {v1, p1, p0}, Lcom/apple/android/music/commerce/fragments/G;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 39
    .line 40
    if-eqz p0, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-virtual {p0, p1, v0}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final N1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->z1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/os/BaseBundle;->size()I

    .line 20
    .line 21
    .line 22
    :cond_0
    move v3, p3

    .line 23
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->z1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    const/4 p2, 0x0

    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    if-eqz p3, :cond_2

    .line 39
    .line 40
    invoke-virtual {p3}, Landroid/os/BaseBundle;->size()I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    if-lez p3, :cond_1

    .line 45
    .line 46
    const-string p1, "page_context"

    .line 47
    .line 48
    invoke-virtual {p0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    const/4 p1, -0x1

    .line 52
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {v0, p2, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {v0, p2, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->onPageClosed()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final O1(ILandroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getTargetFragment()Landroidx/fragment/app/o;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->getRequestCode()I

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    new-instance v0, Landroid/os/Handler;

    .line 30
    .line 31
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcom/apple/android/music/commerce/fragments/K;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/K;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;ILandroid/content/Intent;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final P1(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getSubscriptionResponseWrapped(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "javascript:Android.subscriptionStatusChange( \'"

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string p1, "\');"

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public f1()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/apple/android/music/commerce/fragments/F;->f1()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public g1(Lcom/apple/android/music/storeapi/model/Error;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getHttpRequestResumeBundle()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    sget-object v0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 23
    .line 24
    sget-object v0, Lcom/apple/android/music/utils/StoreListener$a;->DISMISS_SIGNIN_DIALOG:Lcom/apple/android/music/utils/StoreListener$a;

    .line 25
    .line 26
    const-string v2, "value"

    .line 27
    .line 28
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    sget-object v2, Lcom/apple/android/music/utils/StoreListener;->f:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-virtual {v2, v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->getHttpRequestResumeBundle()Landroid/os/Bundle;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-nez v2, :cond_1

    .line 54
    .line 55
    new-instance v2, Landroid/os/Bundle;

    .line 56
    .line 57
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {v0, v2}, Lcom/apple/android/music/commerce/WebViewModel;->makeHttpRequest(Landroid/os/Bundle;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->setHttpRequestResumeBundle(Landroid/os/Bundle;)V

    .line 68
    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    invoke-static {}, Lja/a1;->i()Lcom/apple/android/music/model/subscription/MusicStatus;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getAuthenticationCallback()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const/4 v2, 0x3

    .line 98
    const/4 v3, 0x0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {p0, v3}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 102
    .line 103
    .line 104
    new-instance v4, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v5, "javascript:"

    .line 107
    .line 108
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    const-string v0, "(\'success\');"

    .line 115
    .line 116
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_3
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v4, Lcom/apple/android/music/commerce/fragments/V;

    .line 132
    .line 133
    const/4 v5, 0x2

    .line 134
    invoke-direct {v4, v5, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 135
    .line 136
    .line 137
    invoke-static {v0, v1, v1, v4, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 138
    .line 139
    .line 140
    const-string v0, "javascript:Android.accountChanged()"

    .line 141
    .line 142
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :goto_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0}, Llb/b;->k()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-eqz v0, :cond_4

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->L1()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, v3}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 180
    .line 181
    .line 182
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    new-instance v3, Lcom/apple/android/music/commerce/fragments/O;

    .line 187
    .line 188
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/commerce/fragments/O;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lkotlin/coroutines/Continuation;)V

    .line 189
    .line 190
    .line 191
    invoke-static {v0, v1, v1, v3, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 192
    .line 193
    .line 194
    :cond_4
    :goto_1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->g1(Lcom/apple/android/music/storeapi/model/Error;)V

    .line 195
    .line 196
    .line 197
    return-void
.end method

.method public final getAppContext()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "requireActivity(...)"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method

.method public final getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->y1(Landroid/view/View;)Lcom/apple/android/music/common/views/Loader;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public handleMessage(ILandroid/os/Bundle;)V
    .locals 12

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    new-instance p2, Landroid/os/Bundle;

    .line 4
    .line 5
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCurrentlyLoadedUrl()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    const/4 v1, 0x3

    .line 31
    const/4 v2, 0x0

    .line 32
    const-string v3, "key_button_position"

    .line 33
    .line 34
    const-string v4, ""

    .line 35
    .line 36
    const/4 v5, 0x1

    .line 37
    const-string v6, "key_string_callback"

    .line 38
    .line 39
    packed-switch p1, :pswitch_data_0

    .line 40
    .line 41
    .line 42
    :pswitch_0
    goto/16 :goto_1

    .line 43
    .line 44
    :pswitch_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1, v5}, Lcom/apple/android/music/commerce/WebViewModel;->setIsNativeBuyFlow(Z)V

    .line 49
    .line 50
    .line 51
    :try_start_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    const/16 v11, 0xe

    .line 56
    .line 57
    const v7, 0x7f0a0861

    .line 58
    .line 59
    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v9, 0x0

    .line 62
    const/4 v10, 0x0

    .line 63
    invoke-static/range {v6 .. v11}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 64
    .line 65
    .line 66
    :catch_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->onPageClosed()V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 74
    .line 75
    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :pswitch_2
    const-string p0, "key_json_string_metric_event"

    .line 79
    .line 80
    invoke-virtual {p2, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance p1, Lcom/apple/android/music/figarometrics/events/Event;

    .line 85
    .line 86
    invoke-direct {p1, p0}, Lcom/apple/android/music/figarometrics/events/Event;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/figarometrics/events/Event;->getEventData()Ljava/util/HashMap;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    if-eqz p0, :cond_a

    .line 94
    .line 95
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    if-eqz p0, :cond_2

    .line 100
    .line 101
    goto/16 :goto_1

    .line 102
    .line 103
    :cond_2
    sget-object p0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 104
    .line 105
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-virtual {p0, p1}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->startListeningForSMS()V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_4
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    const-string p1, "key_page_icon"

    .line 125
    .line 126
    invoke-virtual {p2, p1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    const-string p1, "content_description"

    .line 130
    .line 131
    const v0, 0x7f140231

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, p1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 135
    .line 136
    .line 137
    const-string p1, "toolbar_visible"

    .line 138
    .line 139
    invoke-virtual {p2, p1, v5}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->setToolbarBundle(Landroid/os/Bundle;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->q1(Landroid/os/Bundle;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :pswitch_5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    new-instance p1, LRb/i;

    .line 158
    .line 159
    const/4 p2, 0x5

    .line 160
    invoke-direct {p1, p2}, LRb/i;-><init>(I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->signOut(Loi/a;)V

    .line 164
    .line 165
    .line 166
    return-void

    .line 167
    :pswitch_6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    const-string p1, "key_id"

    .line 172
    .line 173
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    if-nez p1, :cond_3

    .line 178
    .line 179
    move-object p1, v4

    .line 180
    :cond_3
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object p2

    .line 184
    if-nez p2, :cond_4

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_4
    move-object v4, p2

    .line 188
    :goto_0
    invoke-virtual {p0, p1, v4}, Lcom/apple/android/music/commerce/WebViewModel;->getStorePlatformData(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    return-void

    .line 192
    :pswitch_7
    const-string p1, "key_stringJs"

    .line 193
    .line 194
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    if-eqz p1, :cond_a

    .line 199
    .line 200
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :pswitch_8
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/WebViewModel;->makeHttpRequest(Landroid/os/Bundle;)V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :pswitch_9
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->t1(Landroid/os/Bundle;)V

    .line 213
    .line 214
    .line 215
    return-void

    .line 216
    :pswitch_a
    const-string p1, "key_carrierbundlestatus"

    .line 217
    .line 218
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    if-eqz p1, :cond_a

    .line 223
    .line 224
    invoke-static {p1}, Lcom/apple/android/music/utils/y$c;->valueOf(Ljava/lang/String;)Lcom/apple/android/music/utils/y$c;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 229
    .line 230
    .line 231
    move-result-object p2

    .line 232
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    sget-object v0, Lcom/apple/android/music/utils/y$c;->STATUS_UNLINKED:Lcom/apple/android/music/utils/y$c;

    .line 237
    .line 238
    if-eq p2, v0, :cond_5

    .line 239
    .line 240
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    if-nez p2, :cond_6

    .line 249
    .line 250
    :cond_5
    sget-object p2, Lcom/apple/android/music/utils/y$c;->STATUS_ELIGIBLE:Lcom/apple/android/music/utils/y$c;

    .line 251
    .line 252
    if-ne p1, p2, :cond_6

    .line 253
    .line 254
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 255
    .line 256
    .line 257
    move-result-object p2

    .line 258
    invoke-virtual {p2, v5}, Lcom/apple/android/music/commerce/WebViewModel;->setCarrierLinked(Z)V

    .line 259
    .line 260
    .line 261
    sget-object p2, Lja/a1;->a:Lja/a1;

    .line 262
    .line 263
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 264
    .line 265
    .line 266
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    sget-object v0, Lja/a1;->g:LO2/e$a;

    .line 271
    .line 272
    invoke-virtual {p2, v0, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    new-instance p2, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;

    .line 276
    .line 277
    sget-object v0, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;->CARRIER_LINK:Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;

    .line 278
    .line 279
    invoke-direct {p2, v0, v2}, Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;-><init>(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent$Type;Ljava/util/Map;)V

    .line 280
    .line 281
    .line 282
    invoke-static {p2}, Lcom/apple/android/music/metrics/b;->s(Lcom/apple/android/music/figarometrics/events/BuyConfirmedEvent;)V

    .line 283
    .line 284
    .line 285
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked()Z

    .line 298
    .line 299
    .line 300
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 307
    .line 308
    .line 309
    move-result-object p2

    .line 310
    invoke-virtual {p2, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setCarrierStatus(Lcom/apple/android/music/utils/y$c;)V

    .line 311
    .line 312
    .line 313
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    new-instance p2, Lcom/apple/android/music/commerce/fragments/N;

    .line 318
    .line 319
    invoke-direct {p2, v5, v2, p0, v2}, Lcom/apple/android/music/commerce/fragments/N;-><init>(ZLjava/lang/String;Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lkotlin/coroutines/Continuation;)V

    .line 320
    .line 321
    .line 322
    invoke-static {p1, v2, v2, p2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 323
    .line 324
    .line 325
    return-void

    .line 326
    :pswitch_b
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    invoke-virtual {p2, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setAuthenticationCallback(Ljava/lang/String;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 342
    .line 343
    .line 344
    move-result-object p1

    .line 345
    if-eqz p1, :cond_7

    .line 346
    .line 347
    new-instance v2, Landroid/os/Bundle;

    .line 348
    .line 349
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 360
    .line 361
    .line 362
    move-result-object p1

    .line 363
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    const-string p2, "intent_key_auth_context"

    .line 368
    .line 369
    invoke-virtual {v2, p2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 373
    .line 374
    .line 375
    move-result-object p0

    .line 376
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    const-string p1, "url"

    .line 381
    .line 382
    invoke-virtual {v2, p1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 383
    .line 384
    .line 385
    :cond_7
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 386
    .line 387
    invoke-direct {p0, v2}, Lcom/apple/android/music/utils/StoreListener$c;-><init>(Landroid/os/Bundle;)V

    .line 388
    .line 389
    .line 390
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 391
    .line 392
    .line 393
    return-void

    .line 394
    :pswitch_c
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    const-string v0, "key_isdeeplink"

    .line 399
    .line 400
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    const-string v1, "key_isinternallink"

    .line 405
    .line 406
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 407
    .line 408
    .line 409
    move-result p2

    .line 410
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-virtual {v1, p0, p1, v0, p2}, Lcom/apple/android/music/commerce/WebViewModel;->checkCarrierStatus(Landroidx/fragment/app/o;Ljava/lang/String;ZZ)V

    .line 415
    .line 416
    .line 417
    return-void

    .line 418
    :pswitch_d
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object p1

    .line 425
    const-string v0, "key_forcecheck_subscriptionstatus"

    .line 426
    .line 427
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 428
    .line 429
    .line 430
    move-result p2

    .line 431
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    new-instance v3, Lcom/apple/android/music/commerce/fragments/N;

    .line 436
    .line 437
    invoke-direct {v3, p2, p1, p0, v2}, Lcom/apple/android/music/commerce/fragments/N;-><init>(ZLjava/lang/String;Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lkotlin/coroutines/Continuation;)V

    .line 438
    .line 439
    .line 440
    invoke-static {v0, v2, v2, v3, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 441
    .line 442
    .line 443
    return-void

    .line 444
    :pswitch_e
    const-string p1, "key_externalurl"

    .line 445
    .line 446
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object p1

    .line 450
    if-eqz p1, :cond_a

    .line 451
    .line 452
    new-instance p2, Landroid/content/Intent;

    .line 453
    .line 454
    const-string v0, "android.intent.action.VIEW"

    .line 455
    .line 456
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 457
    .line 458
    .line 459
    move-result-object p1

    .line 460
    invoke-direct {p2, v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 464
    .line 465
    .line 466
    move-result-object p1

    .line 467
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 468
    .line 469
    .line 470
    move-result-object p1

    .line 471
    invoke-virtual {p2, p1}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    if-eqz p1, :cond_a

    .line 476
    .line 477
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/F;->startActivity(Landroid/content/Intent;)V

    .line 478
    .line 479
    .line 480
    return-void

    .line 481
    :pswitch_f
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 482
    .line 483
    .line 484
    move-result-object p1

    .line 485
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 486
    .line 487
    .line 488
    move-result-object p1

    .line 489
    const-class p2, Lcom/apple/android/music/commerce/fragments/D;

    .line 490
    .line 491
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-virtual {p1, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 496
    .line 497
    .line 498
    move-result-object p1

    .line 499
    check-cast p1, Lcom/apple/android/music/commerce/fragments/D;

    .line 500
    .line 501
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->f:Lcom/apple/android/music/commerce/fragments/D;

    .line 502
    .line 503
    if-nez p1, :cond_8

    .line 504
    .line 505
    new-instance p1, Landroid/os/Bundle;

    .line 506
    .line 507
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 508
    .line 509
    .line 510
    new-instance v0, Lcom/apple/android/music/commerce/fragments/D;

    .line 511
    .line 512
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/D;-><init>()V

    .line 513
    .line 514
    .line 515
    invoke-virtual {v0, p1}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 516
    .line 517
    .line 518
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->f:Lcom/apple/android/music/commerce/fragments/D;

    .line 519
    .line 520
    :cond_8
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->f:Lcom/apple/android/music/commerce/fragments/D;

    .line 521
    .line 522
    if-eqz p1, :cond_9

    .line 523
    .line 524
    new-instance v0, LDi/s;

    .line 525
    .line 526
    const/4 v1, 0x4

    .line 527
    invoke-direct {v0, p0, v1}, LDi/s;-><init>(Ljava/lang/Object;I)V

    .line 528
    .line 529
    .line 530
    iput-object v0, p1, Lcom/apple/android/music/commerce/fragments/D;->a:LDi/s;

    .line 531
    .line 532
    :cond_9
    if-eqz p1, :cond_a

    .line 533
    .line 534
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 535
    .line 536
    .line 537
    move-result-object p0

    .line 538
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 539
    .line 540
    .line 541
    move-result-object p0

    .line 542
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object p2

    .line 546
    invoke-virtual {p1, p0, p2}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 547
    .line 548
    .line 549
    return-void

    .line 550
    :pswitch_10
    const-string p1, "key_protocolstring"

    .line 551
    .line 552
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 553
    .line 554
    .line 555
    move-result-object p1

    .line 556
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->B1(Ljava/lang/String;)V

    .line 557
    .line 558
    .line 559
    return-void

    .line 560
    :pswitch_11
    const-string p1, "key_message"

    .line 561
    .line 562
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 563
    .line 564
    .line 565
    move-result-object p1

    .line 566
    const-string v3, "key_title"

    .line 567
    .line 568
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    new-instance v4, Ljava/util/ArrayList;

    .line 573
    .line 574
    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 575
    .line 576
    .line 577
    const-string v1, "key_negativebuttontitle"

    .line 578
    .line 579
    const-string v5, "key_negativebuttoncallback"

    .line 580
    .line 581
    invoke-virtual {p0, v4, p2, v1, v5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->m1(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    const-string v1, "key_neutralbuttontitle"

    .line 585
    .line 586
    const-string v5, "key_neutralbuttoncallback"

    .line 587
    .line 588
    invoke-virtual {p0, v4, p2, v1, v5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->m1(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 589
    .line 590
    .line 591
    const-string v1, "key_positivebuttontitle"

    .line 592
    .line 593
    const-string v5, "key_positivebuttoncallback"

    .line 594
    .line 595
    invoke-virtual {p0, v4, p2, v1, v5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->m1(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 599
    .line 600
    .line 601
    move-result-object p2

    .line 602
    if-nez p2, :cond_b

    .line 603
    .line 604
    :cond_a
    :goto_1
    return-void

    .line 605
    :cond_b
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 606
    .line 607
    .line 608
    move-result p2

    .line 609
    if-eqz p2, :cond_c

    .line 610
    .line 611
    new-instance p2, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 612
    .line 613
    const v1, 0x7f1407a7

    .line 614
    .line 615
    .line 616
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v1

    .line 620
    invoke-direct {p2, v1, v2}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 621
    .line 622
    .line 623
    iput-boolean v0, p2, Lcom/apple/android/music/commerce/fragments/b$d;->d:Z

    .line 624
    .line 625
    filled-new-array {p2}, [Lcom/apple/android/music/commerce/fragments/b$d;

    .line 626
    .line 627
    .line 628
    move-result-object p2

    .line 629
    invoke-static {p2}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 630
    .line 631
    .line 632
    move-result-object v4

    .line 633
    :cond_c
    invoke-virtual {p0, v3, p1, v4, v0}, Lcom/apple/android/music/commerce/fragments/F;->k1(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 634
    .line 635
    .line 636
    return-void

    .line 637
    :pswitch_12
    const-string p1, "key_buy_params"

    .line 638
    .line 639
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 640
    .line 641
    .line 642
    move-result-object p1

    .line 643
    invoke-virtual {p2, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object p2

    .line 647
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->F1(Ljava/lang/String;Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    return-void

    .line 651
    :pswitch_13
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 652
    .line 653
    .line 654
    move-result-object p1

    .line 655
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 656
    .line 657
    .line 658
    move-result-object v0

    .line 659
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCurrentlyLoadedUrl()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    invoke-virtual {p1, v0, p2}, Lcom/apple/android/music/commerce/WebViewModel;->mapOriginalUrlToRemoveBtn(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 664
    .line 665
    .line 666
    sget-object p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;->REMOVE:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;

    .line 667
    .line 668
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 669
    .line 670
    .line 671
    const-string p2, "back"

    .line 672
    .line 673
    invoke-virtual {p0, p1, p2, v4}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->v1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;Ljava/lang/String;Ljava/lang/String;)V

    .line 674
    .line 675
    .line 676
    return-void

    .line 677
    :pswitch_14
    const-string p1, "key_button_label"

    .line 678
    .line 679
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 680
    .line 681
    .line 682
    move-result-object p1

    .line 683
    const-string v0, "key_button_actiononclick"

    .line 684
    .line 685
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 686
    .line 687
    .line 688
    move-result-object v0

    .line 689
    invoke-virtual {p2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 690
    .line 691
    .line 692
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 693
    .line 694
    .line 695
    move-result-object v1

    .line 696
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->getCurrentlyLoadedUrl()Ljava/lang/String;

    .line 701
    .line 702
    .line 703
    move-result-object v2

    .line 704
    invoke-virtual {v1, v2, p2}, Lcom/apple/android/music/commerce/WebViewModel;->mapOriginalUrlToCreateBtn(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 705
    .line 706
    .line 707
    sget-object p2, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;->CREATE:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;

    .line 708
    .line 709
    invoke-virtual {p0, p2, p1, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->v1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;Ljava/lang/String;Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    return-void

    .line 713
    :pswitch_15
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 714
    .line 715
    .line 716
    move-result-object p1

    .line 717
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 718
    .line 719
    .line 720
    move-result-object p1

    .line 721
    if-eqz p1, :cond_d

    .line 722
    .line 723
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 724
    .line 725
    .line 726
    move-result-object p1

    .line 727
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 728
    .line 729
    .line 730
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 731
    .line 732
    .line 733
    move-result-object p1

    .line 734
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->setWaitForLatestSubStatusToCloseBundle(Landroid/os/Bundle;)V

    .line 735
    .line 736
    .line 737
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 738
    .line 739
    .line 740
    move-result-object p0

    .line 741
    invoke-virtual {p0, v5, v2}, Lcom/apple/android/music/commerce/WebViewModel;->checkSubscriptionStatus(ZLjava/lang/String;)V

    .line 742
    .line 743
    .line 744
    return-void

    .line 745
    :cond_d
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->r1(Landroid/os/Bundle;)V

    .line 746
    .line 747
    .line 748
    return-void

    .line 749
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_0
        :pswitch_a
        :pswitch_9
        :pswitch_0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public final handleMessageInMainThread(ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCurrentlyLoadedUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/commerce/fragments/M;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/commerce/fragments/M;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;ILandroid/os/Bundle;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final m1(Ljava/util/ArrayList;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/commerce/fragments/b$d;",
            ">;",
            "Landroid/os/Bundle;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p2, p4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    new-instance p4, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/commerce/fragments/I;

    .line 15
    .line 16
    invoke-direct {v0, p2, p0}, Lcom/apple/android/music/commerce/fragments/I;-><init>(Ljava/lang/String;Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p4, p3, v0}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    iput-boolean p0, p4, Lcom/apple/android/music/commerce/fragments/b$d;->d:Z

    .line 24
    .line 25
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public n1(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v2, 0x1

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v4, p2

    .line 6
    move v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->o1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final o1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V
    .locals 10

    .line 1
    iput-object p4, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->l:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x1

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v3, v0, LG7/e;->d:Ljava/util/Stack;

    .line 30
    .line 31
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    iget-object v3, v0, LG7/e;->d:Ljava/util/Stack;

    .line 35
    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_0

    .line 43
    .line 44
    iget-object v3, v0, LG7/e;->d:Ljava/util/Stack;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    .line 47
    .line 48
    .line 49
    iget-object v3, v0, LG7/e;->d:Ljava/util/Stack;

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    sub-int/2addr v4, v2

    .line 56
    invoke-virtual {v3, v4}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Landroid/util/Pair;

    .line 61
    .line 62
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v3, Ljava/lang/String;

    .line 65
    .line 66
    iget-object v0, v0, LG7/e;->d:Ljava/util/Stack;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    sub-int/2addr v3, v2

    .line 73
    invoke-virtual {v0, v3}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/util/Pair;

    .line 78
    .line 79
    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v0, Ljava/lang/String;

    .line 82
    .line 83
    const-string v3, "http"

    .line 84
    .line 85
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_0

    .line 90
    .line 91
    move v0, v2

    .line 92
    goto :goto_0

    .line 93
    :cond_0
    move v0, v1

    .line 94
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/WebViewModel;->isSubscriptionWasSuccess()Z

    .line 99
    .line 100
    .line 101
    if-eqz v0, :cond_9

    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isSubscriptionWasSuccess()Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_9

    .line 112
    .line 113
    iget-object p3, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 114
    .line 115
    if-eqz p3, :cond_7

    .line 116
    .line 117
    monitor-enter p3

    .line 118
    :try_start_0
    invoke-virtual {p3}, Landroid/webkit/WebView;->copyBackForwardList()Landroid/webkit/WebBackForwardList;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0}, Landroid/webkit/WebBackForwardList;->getCurrentItem()Landroid/webkit/WebHistoryItem;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    iget-object v4, p3, LG7/e;->d:Ljava/util/Stack;

    .line 127
    .line 128
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->size()I

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    sub-int/2addr v5, v2

    .line 133
    invoke-virtual {v4, v5}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    check-cast v4, Landroid/util/Pair;

    .line 138
    .line 139
    iget-object v5, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v5, Ljava/lang/String;

    .line 142
    .line 143
    iget-object v4, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v4, Ljava/lang/Integer;

    .line 146
    .line 147
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-nez v3, :cond_1

    .line 152
    .line 153
    invoke-virtual {p3}, Landroid/webkit/WebView;->goBack()V

    .line 154
    .line 155
    .line 156
    goto :goto_5

    .line 157
    :catchall_0
    move-exception v0

    .line 158
    move-object p0, v0

    .line 159
    goto :goto_6

    .line 160
    :cond_1
    invoke-virtual {v0}, Landroid/webkit/WebBackForwardList;->getCurrentIndex()I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    move v6, v2

    .line 165
    :goto_1
    if-ltz v3, :cond_5

    .line 166
    .line 167
    iget-object v7, p3, LG7/e;->d:Ljava/util/Stack;

    .line 168
    .line 169
    invoke-virtual {v7}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    if-nez v7, :cond_2

    .line 174
    .line 175
    iget-object v7, p3, LG7/e;->d:Ljava/util/Stack;

    .line 176
    .line 177
    invoke-virtual {v7}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    check-cast v7, Landroid/util/Pair;

    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_2
    const/4 v7, 0x0

    .line 185
    :goto_2
    iget-object v8, p3, LG7/e;->d:Ljava/util/Stack;

    .line 186
    .line 187
    invoke-virtual {v8}, Ljava/util/AbstractCollection;->size()I

    .line 188
    .line 189
    .line 190
    invoke-virtual {v0, v3}, Landroid/webkit/WebBackForwardList;->getItemAtIndex(I)Landroid/webkit/WebHistoryItem;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    invoke-virtual {v8}, Landroid/webkit/WebHistoryItem;->getOriginalUrl()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v8}, Landroid/webkit/WebHistoryItem;->getUrl()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v8}, Landroid/webkit/WebHistoryItem;->getOriginalUrl()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v9

    .line 208
    if-nez v9, :cond_3

    .line 209
    .line 210
    add-int/lit8 v6, v6, 0x1

    .line 211
    .line 212
    if-eqz v7, :cond_4

    .line 213
    .line 214
    iget-object v8, p3, LG7/e;->d:Ljava/util/Stack;

    .line 215
    .line 216
    invoke-virtual {v8, v7}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    goto :goto_3

    .line 220
    :cond_3
    invoke-virtual {v8}, Landroid/webkit/WebHistoryItem;->getOriginalUrl()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    invoke-virtual {v8}, Landroid/webkit/WebHistoryItem;->getUrl()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v8

    .line 232
    if-nez v8, :cond_4

    .line 233
    .line 234
    add-int/2addr v6, v4

    .line 235
    if-eqz v7, :cond_5

    .line 236
    .line 237
    iget-object v0, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 238
    .line 239
    check-cast v0, Ljava/lang/String;

    .line 240
    .line 241
    goto :goto_4

    .line 242
    :cond_4
    :goto_3
    add-int/lit8 v3, v3, -0x1

    .line 243
    .line 244
    goto :goto_1

    .line 245
    :cond_5
    :goto_4
    if-ge v1, v6, :cond_6

    .line 246
    .line 247
    invoke-virtual {p3}, Landroid/webkit/WebView;->goBack()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 248
    .line 249
    .line 250
    add-int/lit8 v1, v1, 0x1

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_6
    :goto_5
    monitor-exit p3

    .line 254
    goto :goto_7

    .line 255
    :goto_6
    :try_start_1
    monitor-exit p3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 256
    throw p0

    .line 257
    :cond_7
    :goto_7
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 258
    .line 259
    .line 260
    move-result-object p3

    .line 261
    invoke-virtual {p3, v2}, Lcom/apple/android/music/commerce/WebViewModel;->updateButtonsOnPageFinished(Z)V

    .line 262
    .line 263
    .line 264
    const-string p3, "javascript:Android.didDisappear()"

    .line 265
    .line 266
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    const-string p3, "javascript:Android.didDisappear()"

    .line 270
    .line 271
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 275
    .line 276
    .line 277
    move-result-object p3

    .line 278
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/WebViewModel;->isAccountCreated()Z

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 282
    .line 283
    .line 284
    move-result-object p3

    .line 285
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 286
    .line 287
    .line 288
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 292
    .line 293
    .line 294
    move-result-object p3

    .line 295
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/WebViewModel;->isAccountCreated()Z

    .line 296
    .line 297
    .line 298
    move-result p3

    .line 299
    if-eqz p3, :cond_8

    .line 300
    .line 301
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 302
    .line 303
    .line 304
    move-result-object p3

    .line 305
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/WebViewModel;->isPurchaseWasInProcess()Z

    .line 306
    .line 307
    .line 308
    move-result p3

    .line 309
    if-nez p3, :cond_8

    .line 310
    .line 311
    const/4 v3, 0x0

    .line 312
    move-object v0, p0

    .line 313
    move-object v1, p1

    .line 314
    move v2, p2

    .line 315
    move-object v4, p4

    .line 316
    move-object v5, p5

    .line 317
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->N1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    :cond_8
    return-void

    .line 321
    :cond_9
    invoke-virtual/range {p0 .. p5}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->N1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    const/16 v0, 0x3eb

    .line 12
    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/16 v0, 0x3ef

    .line 16
    .line 17
    if-eq p1, v0, :cond_0

    .line 18
    .line 19
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/fragments/F;->onActivityResult(IILandroid/content/Intent;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    sget-object p1, LQb/a;->a:LQb/a;

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {}, LQb/a;->h()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_a

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->onPageClosed()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    const/4 p1, -0x1

    .line 46
    if-ne p2, p1, :cond_b

    .line 47
    .line 48
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    if-eqz p3, :cond_a

    .line 52
    .line 53
    const/4 p2, 0x1

    .line 54
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 55
    .line 56
    .line 57
    new-instance v0, Landroid/content/Intent;

    .line 58
    .line 59
    invoke-direct {v0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    invoke-virtual {p3}, Lcom/apple/android/music/commerce/WebViewModel;->getUrl()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    iget-object p3, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    iget-object p3, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 80
    .line 81
    if-eqz p3, :cond_a

    .line 82
    .line 83
    const-string v0, "key_protocol_string"

    .line 84
    .line 85
    invoke-virtual {p3, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p3

    .line 89
    if-eqz p3, :cond_3

    .line 90
    .line 91
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-nez v0, :cond_2

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_2
    invoke-virtual {p0, p3}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->B1(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_3
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    iget-object p3, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 110
    .line 111
    const/4 v0, 0x0

    .line 112
    if-eqz p3, :cond_9

    .line 113
    .line 114
    const-string v1, "key_carrier_linked"

    .line 115
    .line 116
    invoke-virtual {p3, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result p3

    .line 120
    if-ne p3, p2, :cond_9

    .line 121
    .line 122
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    iget-object v2, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 127
    .line 128
    if-eqz v2, :cond_4

    .line 129
    .line 130
    invoke-virtual {v2, v1, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    goto :goto_1

    .line 135
    :cond_4
    move v1, v0

    .line 136
    :goto_1
    invoke-virtual {p3, v1}, Lcom/apple/android/music/commerce/WebViewModel;->setCarrierLinked(Z)V

    .line 137
    .line 138
    .line 139
    iget-object p3, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 140
    .line 141
    if-eqz p3, :cond_8

    .line 142
    .line 143
    const-string v1, "key_carrier_status"

    .line 144
    .line 145
    invoke-virtual {p3, v1}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 146
    .line 147
    .line 148
    move-result p3

    .line 149
    if-ne p3, p2, :cond_8

    .line 150
    .line 151
    iget-object p3, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 152
    .line 153
    if-eqz p3, :cond_5

    .line 154
    .line 155
    invoke-virtual {p3, p1}, Lcom/apple/android/music/common/views/Loader;->setBackgroundColor(I)V

    .line 156
    .line 157
    .line 158
    :cond_5
    invoke-virtual {p0, p2}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 159
    .line 160
    .line 161
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 162
    .line 163
    if-eqz p1, :cond_6

    .line 164
    .line 165
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->d:Landroid/content/Intent;

    .line 169
    .line 170
    if-eqz p1, :cond_7

    .line 171
    .line 172
    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    goto :goto_2

    .line 177
    :cond_7
    const/4 p1, 0x0

    .line 178
    :goto_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    const-string p3, "javascript:Android.carrierStatusChange( \'"

    .line 181
    .line 182
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    const-string p1, "\');"

    .line 189
    .line 190
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :cond_8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 206
    .line 207
    .line 208
    :cond_a
    return-void

    .line 209
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->K1()V

    .line 210
    .line 211
    .line 212
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Lcom/apple/android/music/commerce/fragments/StorePageFragment$c;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$c;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->p1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v0, "display_as_sheet"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireArguments()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const v0, 0x7f050015

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    :goto_0
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->g:Z

    .line 43
    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    new-instance p1, Le/m;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "requireContext(...)"

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const v1, 0x7f1502d8

    .line 58
    .line 59
    .line 60
    invoke-direct {p1, v0, v1}, Le/m;-><init>(Landroid/content/Context;I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sget v1, Lcom/apple/android/music/utils/f1;->a:I

    .line 68
    .line 69
    if-nez v0, :cond_1

    .line 70
    .line 71
    const/4 v0, 0x0

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const-string v1, "org.chromium.arc.device_management"

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    :goto_1
    if-nez v0, :cond_2

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->w1()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-lez v0, :cond_2

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-eqz v1, :cond_2

    .line 96
    .line 97
    invoke-virtual {v1, v0}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 98
    .line 99
    .line 100
    :cond_2
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz v0, :cond_4

    .line 105
    .line 106
    const v1, 0x10800b3

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v1}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 110
    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_3
    new-instance p1, Le/m;

    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    const-string v1, "requireActivity(...)"

    .line 120
    .line 121
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    const v1, 0x7f1502d7

    .line 125
    .line 126
    .line 127
    invoke-direct {p1, v0, v1}, Le/m;-><init>(Landroid/content/Context;I)V

    .line 128
    .line 129
    .line 130
    :cond_4
    :goto_2
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    if-eqz v0, :cond_5

    .line 135
    .line 136
    const/16 v1, 0x10

    .line 137
    .line 138
    invoke-virtual {v0, v1}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 139
    .line 140
    .line 141
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    if-eqz v1, :cond_6

    .line 146
    .line 147
    const-string v2, "fragment_cancelable"

    .line 148
    .line 149
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    if-eqz v3, :cond_6

    .line 154
    .line 155
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    invoke-virtual {p0, v1}, Landroidx/fragment/app/DialogFragment;->setCancelable(Z)V

    .line 160
    .line 161
    .line 162
    :cond_6
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->isCancelable()Z

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    invoke-virtual {p1, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 167
    .line 168
    .line 169
    new-instance v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment$d;

    .line 170
    .line 171
    invoke-direct {v1, p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$d;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 172
    .line 173
    .line 174
    iget-object v2, p1, Le/m;->c:Le/y;

    .line 175
    .line 176
    invoke-virtual {v2, p0, v1}, Le/y;->a(Landroidx/lifecycle/C;Le/t;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->E1(Landroid/app/Dialog;)V

    .line 180
    .line 181
    .line 182
    if-eqz v0, :cond_7

    .line 183
    .line 184
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    const v2, 0x7f060032

    .line 189
    .line 190
    .line 191
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 196
    .line 197
    .line 198
    :cond_7
    new-instance v0, Li/g;

    .line 199
    .line 200
    invoke-direct {v0}, Li/a;-><init>()V

    .line 201
    .line 202
    .line 203
    new-instance v1, LG8/e;

    .line 204
    .line 205
    const/4 v2, 0x1

    .line 206
    invoke-direct {v1, p0, v2}, LG8/e;-><init>(Ljava/lang/Object;I)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/o;->registerForActivityResult(Li/a;Lh/b;)Lh/c;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->H:Lh/c;

    .line 214
    .line 215
    return-object p1
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/commerce/fragments/F;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->x1()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const p2, 0x7f0a0af3

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Landroidx/appcompat/widget/Toolbar;

    .line 26
    .line 27
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 28
    .line 29
    if-eqz p2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    iget-object p2, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 38
    .line 39
    const/4 p3, 0x0

    .line 40
    if-eqz p2, :cond_1

    .line 41
    .line 42
    const v0, 0x7f0a0ad7

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    move-object p2, p3

    .line 53
    :goto_0
    iput-object p2, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 54
    .line 55
    sget-object p2, Lcom/apple/android/music/utils/StoreListener;->b:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 56
    .line 57
    if-eqz p2, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v1, LCk/l0;

    .line 64
    .line 65
    const/4 v2, 0x4

    .line 66
    invoke-direct {v1, p0, v2}, LCk/l0;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    new-instance v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;

    .line 70
    .line 71
    invoke-direct {v2, v1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, v0, v2}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    sget-object p2, Lcom/apple/android/music/utils/StoreListener;->f:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 78
    .line 79
    if-eqz p2, :cond_3

    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v1, LK/P;

    .line 86
    .line 87
    const/4 v2, 0x6

    .line 88
    invoke-direct {v1, p0, v2}, LK/P;-><init>(Ljava/lang/Object;I)V

    .line 89
    .line 90
    .line 91
    new-instance v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;

    .line 92
    .line 93
    invoke-direct {v2, v1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v0, v2}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 97
    .line 98
    .line 99
    :cond_3
    sget-object p2, Lcom/apple/android/music/utils/StoreListener;->d:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 100
    .line 101
    if-eqz p2, :cond_4

    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    new-instance v1, Lb9/a;

    .line 108
    .line 109
    const/4 v2, 0x3

    .line 110
    invoke-direct {v1, p0, v2}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 111
    .line 112
    .line 113
    new-instance v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;

    .line 114
    .line 115
    invoke-direct {v2, v1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2, v0, v2}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 119
    .line 120
    .line 121
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-string v1, "requireContext(...)"

    .line 130
    .line 131
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, v0}, Lcom/apple/android/music/commerce/WebViewModel;->createWebView(Landroid/content/Context;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->s1(Landroid/view/View;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 141
    .line 142
    .line 143
    move-result-object p2

    .line 144
    const-string v0, "getViewLifecycleOwner(...)"

    .line 145
    .line 146
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-static {p2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    new-instance v0, Lcom/apple/android/music/commerce/fragments/T;

    .line 154
    .line 155
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/commerce/fragments/T;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lkotlin/coroutines/Continuation;)V

    .line 156
    .line 157
    .line 158
    const/4 v1, 0x3

    .line 159
    invoke-static {p2, p3, p3, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 163
    .line 164
    .line 165
    move-result-object p2

    .line 166
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getPostJsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    new-instance v0, LU5/e;

    .line 175
    .line 176
    const/4 v1, 0x4

    .line 177
    invoke-direct {v0, p0, v1}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 178
    .line 179
    .line 180
    new-instance v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;

    .line 181
    .line 182
    invoke-direct {v1, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2, p3, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getUrlRequestLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 197
    .line 198
    .line 199
    move-result-object p3

    .line 200
    new-instance v0, LVb/B;

    .line 201
    .line 202
    const/4 v1, 0x5

    .line 203
    invoke-direct {v0, p0, v1}, LVb/B;-><init>(Ljava/lang/Object;I)V

    .line 204
    .line 205
    .line 206
    new-instance v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;

    .line 207
    .line 208
    invoke-direct {v1, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2, p3, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getLoaderLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 223
    .line 224
    .line 225
    move-result-object p3

    .line 226
    new-instance v0, LFj/n;

    .line 227
    .line 228
    const/4 v1, 0x4

    .line 229
    invoke-direct {v0, p0, v1}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 230
    .line 231
    .line 232
    new-instance v1, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;

    .line 233
    .line 234
    invoke-direct {v1, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {p2, p3, v1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-virtual {p2}, Lcom/apple/android/music/commerce/WebViewModel;->getCipEligibleLiveResult()Landroidx/lifecycle/H;

    .line 245
    .line 246
    .line 247
    move-result-object p2

    .line 248
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 249
    .line 250
    .line 251
    move-result-object p3

    .line 252
    new-instance v0, LD0/b;

    .line 253
    .line 254
    const/4 v1, 0x4

    .line 255
    invoke-direct {v0, p0, v1}, LD0/b;-><init>(Ljava/lang/Object;I)V

    .line 256
    .line 257
    .line 258
    new-instance p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;

    .line 259
    .line 260
    invoke-direct {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {p2, p3, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 264
    .line 265
    .line 266
    return-object p1
.end method

.method public final onDestroyView()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/commerce/fragments/F;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LG7/e;->setCustomWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LG7/e;->setCustomWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    const-string v2, "iTunes"

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->removeJavascriptInterface(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->b:Landroid/widget/FrameLayout;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 33
    .line 34
    .line 35
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v1}, Lcom/apple/android/music/commerce/WebViewModel;->updateITunesListener(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->clear()V

    .line 47
    .line 48
    .line 49
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 50
    .line 51
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 52
    .line 53
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 54
    .line 55
    iput-object v1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->b:Landroid/widget/FrameLayout;

    .line 56
    .line 57
    return-void
.end method

.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/utils/W;->a:LPj/c;

    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/utils/Q;->a:Lcom/apple/android/music/utils/Q;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/apple/android/music/utils/W;->a(Lcom/apple/android/music/utils/V;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "javascript:Android.didDisappear()"

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onDismiss(Landroid/content/DialogInterface;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final onEvent(Lcom/apple/android/music/commerce/events/InitiateSubscriptionPurchaseEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->F1(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/commerce/events/CreateAccountEvent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->t1(Landroid/os/Bundle;)V

    return-void
.end method

.method public final onEventMainThread(Lcom/apple/android/music/commerce/events/LogoutEvent;)V
    .locals 1

    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 4
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    const/16 v0, 0x12

    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->handleMessage(ILandroid/os/Bundle;)V

    return-void
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/commerce/fragments/F;->onPause()V

    .line 2
    .line 3
    .line 4
    const-string v0, "javascript:Android.didDisappear()"

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onSignInCancelled()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getAuthenticationCallback()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v2, "javascript:"

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, "(\'cancel\');"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->M1(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final onStop()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/commerce/fragments/F;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->E1(Landroid/app/Dialog;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const-string v1, "dismiss_fragment_onstop"

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x1

    .line 25
    if-ne v0, v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public p1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const-string v0, "korAgeVerificationUrl"

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "key_page_title"

    .line 19
    .line 20
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "key_page_icon"

    .line 24
    .line 25
    const v2, 0x7f0804f7

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 29
    .line 30
    .line 31
    const-string v1, "content_description"

    .line 32
    .line 33
    const v2, 0x7f140231

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->q1(Landroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method

.method public final q1(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const-string v1, "key_page_title"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "key_page_icon"

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const-string v3, "content_description"

    .line 17
    .line 18
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    const-string v4, "toolbar_visible"

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    invoke-virtual {p1, v4, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    move v2, v0

    .line 32
    move v3, v2

    .line 33
    move v4, v3

    .line 34
    :goto_0
    if-eqz v4, :cond_4

    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 37
    .line 38
    if-eqz v4, :cond_4

    .line 39
    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const/16 v5, 0x8

    .line 47
    .line 48
    if-ne v4, v5, :cond_1

    .line 49
    .line 50
    iget-object v4, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 51
    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    :cond_1
    if-lez v2, :cond_3

    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(I)V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    invoke-virtual {v0, v3}, Landroidx/appcompat/widget/Toolbar;->setNavigationContentDescription(I)V

    .line 71
    .line 72
    .line 73
    :cond_3
    if-eqz v1, :cond_4

    .line 74
    .line 75
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->j:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setToolbarBundle(Landroid/os/Bundle;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public final r1(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    const-string v0, "isInternal"

    .line 2
    .line 3
    const-string v1, "key_close_action_details"

    .line 4
    .line 5
    const-string v2, "key_contextstring"

    .line 6
    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    const-string v3, "key_close_action_type"

    .line 10
    .line 11
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/4 v5, 0x1

    .line 16
    if-ne v4, v5, :cond_2

    .line 17
    .line 18
    :try_start_0
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    if-eqz v4, :cond_2

    .line 27
    .line 28
    new-instance v6, Lorg/json/JSONObject;

    .line 29
    .line 30
    invoke-direct {v6, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    const-string v7, "getDefault(...)"

    .line 40
    .line 41
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    const-string v7, "toLowerCase(...)"

    .line 49
    .line 50
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string v7, "openurl"

    .line 54
    .line 55
    invoke-virtual {v4, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    const-string v1, "url"

    .line 62
    .line 63
    invoke-virtual {v6, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_0

    .line 72
    .line 73
    invoke-virtual {v6, v0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    :cond_0
    move v9, v5

    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception v0

    .line 80
    move-object v7, p0

    .line 81
    goto :goto_1

    .line 82
    :goto_0
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    .line 88
    .line 89
    const/4 v10, 0x0

    .line 90
    const/4 v11, 0x0

    .line 91
    move-object v7, p0

    .line 92
    :try_start_1
    invoke-virtual/range {v7 .. v12}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->o1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_1
    move-object v7, p0

    .line 97
    if-eqz v3, :cond_3

    .line 98
    .line 99
    const-string p0, "PIPLTerms"

    .line 100
    .line 101
    invoke-virtual {v3, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-eqz p0, :cond_3

    .line 106
    .line 107
    const-string p0, "action"

    .line 108
    .line 109
    invoke-virtual {v6, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_3

    .line 116
    :try_start_2
    new-instance v0, Landroid/content/Intent;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    .line 117
    .line 118
    :try_start_3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v1, "key_terms_result"

    .line 122
    .line 123
    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 124
    .line 125
    .line 126
    const-string v1, "key_terms_result_details"

    .line 127
    .line 128
    invoke-virtual {v0, v1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 129
    .line 130
    .line 131
    const/4 p0, -0x1

    .line 132
    invoke-virtual {v7, p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->O1(ILandroid/content/Intent;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v7}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->onPageClosed()V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v7}, Landroidx/fragment/app/DialogFragment;->dismissAllowingStateLoss()V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_1

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :catch_1
    move-exception v0

    .line 147
    move-object p0, v0

    .line 148
    move-object v0, p0

    .line 149
    goto :goto_1

    .line 150
    :catch_2
    move-exception v0

    .line 151
    move-object p0, v0

    .line 152
    goto :goto_1

    .line 153
    :catch_3
    move-exception v0

    .line 154
    goto :goto_1

    .line 155
    :cond_2
    move-object v7, p0

    .line 156
    goto :goto_2

    .line 157
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 158
    .line 159
    .line 160
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 161
    if-eqz p1, :cond_4

    .line 162
    .line 163
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    goto :goto_3

    .line 168
    :cond_4
    move-object v0, p0

    .line 169
    :goto_3
    if-eqz p1, :cond_5

    .line 170
    .line 171
    const-string p0, "key_protocolstring"

    .line 172
    .line 173
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    :cond_5
    const/4 p1, 0x0

    .line 178
    invoke-virtual {v7, v0, p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->n1(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 179
    .line 180
    .line 181
    return-void
.end method

.method public s1(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a004d

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/FrameLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->b:Landroid/widget/FrameLayout;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->y1(Landroid/view/View;)Lcom/apple/android/music/common/views/Loader;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->populateParamsFromBundle(Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getTargetFragment()Landroidx/fragment/app/o;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/WebViewModel;->setTargetFragment(Landroidx/fragment/app/o;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getWebView()LG7/e;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 51
    .line 52
    if-eqz p1, :cond_1

    .line 53
    .line 54
    new-instance v0, Lcom/apple/android/music/commerce/fragments/P;

    .line 55
    .line 56
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/fragments/P;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, LG7/e;->setCustomWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->b:Landroid/widget/FrameLayout;

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 67
    .line 68
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 69
    .line 70
    const/4 v2, -0x1

    .line 71
    invoke-direct {v1, v2, v2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 75
    .line 76
    .line 77
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 78
    .line 79
    if-eqz p1, :cond_3

    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/Loader;->setBackgroundColor(I)V

    .line 83
    .line 84
    .line 85
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    invoke-virtual {p1}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->c:LG7/e;

    .line 93
    .line 94
    if-eqz p1, :cond_5

    .line 95
    .line 96
    invoke-virtual {p1}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    goto :goto_0

    .line 101
    :cond_5
    const/4 p1, 0x0

    .line 102
    :goto_0
    if-nez p1, :cond_6

    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->doRequestAfterInitData()V

    .line 109
    .line 110
    .line 111
    const/4 p1, 0x1

    .line 112
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/F;->showLoader(Z)V

    .line 113
    .line 114
    .line 115
    goto :goto_1

    .line 116
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getToolbarBundle()Landroid/os/Bundle;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->q1(Landroid/os/Bundle;)V

    .line 125
    .line 126
    .line 127
    new-instance p1, Landroid/os/Handler;

    .line 128
    .line 129
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 134
    .line 135
    .line 136
    new-instance v0, Lcom/apple/android/music/commerce/fragments/L;

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/commerce/fragments/L;-><init>(Ljava/lang/Object;I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 143
    .line 144
    .line 145
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1, p0}, Lcom/apple/android/music/commerce/WebViewModel;->updateITunesListener(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V

    .line 150
    .line 151
    .line 152
    return-void
.end method

.method public final t1(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;

    .line 10
    .line 11
    invoke-direct {v1}, Lcom/apple/android/music/commerce/fragments/AccountCreationFragment;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    new-instance v2, Landroid/os/Bundle;

    .line 21
    .line 22
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 23
    .line 24
    .line 25
    :cond_0
    const-string v3, "key_create_account_type"

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {v2, v3, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    const/4 p1, 0x1

    .line 37
    const-string v4, "carrier"

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-nez v5, :cond_2

    .line 46
    .line 47
    const-string v5, "carrierAccountLinking"

    .line 48
    .line 49
    invoke-virtual {v0, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_3

    .line 54
    .line 55
    :cond_2
    const-string v0, "intent_key_allow_signup_no_cc"

    .line 56
    .line 57
    invoke-virtual {v2, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCipAccountType()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const-string v5, "cip_account_type"

    .line 86
    .line 87
    invoke-virtual {v2, v5, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_4
    const-string v0, "fragment_requestcode"

    .line 91
    .line 92
    const/16 v5, 0x3eb

    .line 93
    .line 94
    invoke-virtual {v2, v0, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, p0, v5}, Landroidx/fragment/app/o;->setTargetFragment(Landroidx/fragment/app/o;I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    new-instance v5, Landroidx/fragment/app/a;

    .line 115
    .line 116
    invoke-direct {v5, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 117
    .line 118
    .line 119
    const-string v0, "AccountCreationFragment"

    .line 120
    .line 121
    invoke-virtual {v1, v5, v0}, Lcom/apple/android/music/commerce/fragments/F;->show(Landroidx/fragment/app/S;Ljava/lang/String;)I

    .line 122
    .line 123
    .line 124
    invoke-virtual {v1}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    if-eqz v0, :cond_6

    .line 132
    .line 133
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 140
    .line 141
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    const/4 v0, 0x0

    .line 145
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->y1(Landroid/view/View;)Lcom/apple/android/music/common/views/Loader;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    if-eqz v1, :cond_5

    .line 150
    .line 151
    const/4 v2, -0x1

    .line 152
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/views/Loader;->setBackgroundColor(I)V

    .line 153
    .line 154
    .line 155
    :cond_5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->y1(Landroid/view/View;)Lcom/apple/android/music/common/views/Loader;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    if-eqz p0, :cond_6

    .line 160
    .line 161
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 162
    .line 163
    .line 164
    :cond_6
    return-void
.end method

.method public final u1(ILandroid/os/Bundle;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "key_button_position"

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget-object p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;->REMOVE:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;

    .line 11
    .line 12
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    const-string p2, "back"

    .line 16
    .line 17
    const-string v0, ""

    .line 18
    .line 19
    invoke-virtual {p0, p1, p2, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->v1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    const-string p1, "key_button_label"

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "key_button_actiononclick"

    .line 30
    .line 31
    invoke-virtual {p2, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/WebViewModel;->getCurrentlyLoadedUrl()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2, p2}, Lcom/apple/android/music/commerce/WebViewModel;->mapOriginalUrlToCreateBtn(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    sget-object p2, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;->CREATE:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;

    .line 54
    .line 55
    invoke-virtual {p0, p2, p1, v0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->v1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;Ljava/lang/String;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public v1(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 15
    .line 16
    if-eqz v0, :cond_7

    .line 17
    .line 18
    invoke-static {p2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->getByLabel(Ljava/lang/String;)Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2, p3}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->setActionOnClick(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sget-object p3, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;->REMOVE:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtonsAction;

    .line 26
    .line 27
    if-ne p1, p3, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/4 p2, 0x0

    .line 34
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->setCurrentUpButton(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 38
    .line 39
    if-eqz p0, :cond_7

    .line 40
    .line 41
    const/16 p1, 0x8

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    const/4 p3, 0x0

    .line 52
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, p2}, Lcom/apple/android/music/commerce/WebViewModel;->setCurrentUpButton(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->SYSTEM_BUTTON_CANCEL:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 63
    .line 64
    if-ne p2, p1, :cond_4

    .line 65
    .line 66
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 67
    .line 68
    if-eqz p1, :cond_2

    .line 69
    .line 70
    const p2, 0x7f0804f7

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(I)V

    .line 74
    .line 75
    .line 76
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 77
    .line 78
    if-eqz p1, :cond_3

    .line 79
    .line 80
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/U;

    .line 81
    .line 82
    const/4 p3, 0x1

    .line 83
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/U;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 90
    .line 91
    if-eqz p1, :cond_7

    .line 92
    .line 93
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    const p2, 0x7f140295

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p1, p0}, Landroidx/appcompat/widget/Toolbar;->setNavigationContentDescription(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    sget-object p1, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->SYSTEM_BUTTON_UP:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 109
    .line 110
    if-ne p2, p1, :cond_7

    .line 111
    .line 112
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 113
    .line 114
    if-eqz p1, :cond_5

    .line 115
    .line 116
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    const v0, 0x7f0802cc

    .line 121
    .line 122
    .line 123
    invoke-virtual {p3, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    invoke-virtual {p1, p3}, Landroidx/appcompat/widget/Toolbar;->setNavigationIcon(Landroid/graphics/drawable/Drawable;)V

    .line 128
    .line 129
    .line 130
    :cond_5
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 131
    .line 132
    if-eqz p1, :cond_6

    .line 133
    .line 134
    new-instance p3, Lcom/apple/android/music/commerce/fragments/H;

    .line 135
    .line 136
    invoke-direct {p3, p0, p2}, Lcom/apple/android/music/commerce/fragments/H;-><init>(Lcom/apple/android/music/commerce/fragments/StorePageFragment;Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, p3}, Landroidx/appcompat/widget/Toolbar;->setNavigationOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->h:Landroidx/appcompat/widget/Toolbar;

    .line 143
    .line 144
    if-eqz p1, :cond_7

    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    const p2, 0x7f140261

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    invoke-virtual {p1, p0}, Landroidx/appcompat/widget/Toolbar;->setNavigationContentDescription(Ljava/lang/CharSequence;)V

    .line 158
    .line 159
    .line 160
    :cond_7
    return-void
.end method

.method public w1()I
    .locals 0

    .line 1
    const p0, 0x7f15047d

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public x1()I
    .locals 0

    .line 1
    const p0, 0x7f0d075e

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final y1(Landroid/view/View;)Lcom/apple/android/music/common/views/Loader;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :cond_1
    if-eqz p1, :cond_2

    .line 13
    .line 14
    const v0, 0x7f0a0a5a

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/apple/android/music/common/views/Loader;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    const/4 p1, 0x0

    .line 25
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 26
    .line 27
    if-eqz p1, :cond_3

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/Loader;->setEnableFadeOutAnimation(Z)V

    .line 31
    .line 32
    .line 33
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->e:Lcom/apple/android/music/common/views/Loader;

    .line 34
    .line 35
    return-object p0
.end method

.method public final z1(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)Landroid/content/Intent;
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getPageType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/WebViewModel;->isSubscriptionWasSuccess()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const-string v3, "carrier"

    .line 21
    .line 22
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_0

    .line 27
    .line 28
    const-string v4, "carrierAccountLinking"

    .line 29
    .line 30
    invoke-virtual {v0, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1, v2}, Lcom/apple/android/music/commerce/WebViewModel;->setPageType(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    move-object p1, v3

    .line 44
    :cond_1
    if-eqz p1, :cond_d

    .line 45
    .line 46
    const-string v0, "welcome"

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_d

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubled()Z

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubledExternal()Z

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked()Z

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    const-string p1, "key_carrier_status"

    .line 87
    .line 88
    if-nez v1, :cond_6

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_6

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubled()Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-nez v0, :cond_6

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubledExternal()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_2

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    new-instance v0, Landroid/content/Intent;

    .line 133
    .line 134
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    if-eqz v1, :cond_4

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    if-eqz p0, :cond_3

    .line 156
    .line 157
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    :cond_3
    invoke-virtual {v0, p1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    :cond_4
    if-eqz p4, :cond_5

    .line 165
    .line 166
    const-string p0, "key_protocol_string"

    .line 167
    .line 168
    invoke-virtual {v0, p0, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 169
    .line 170
    .line 171
    :cond_5
    move-object v2, v0

    .line 172
    goto/16 :goto_2

    .line 173
    .line 174
    :cond_6
    :goto_0
    new-instance p4, Landroid/content/Intent;

    .line 175
    .line 176
    invoke-direct {p4}, Landroid/content/Intent;-><init>()V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getSubscriptionStatus()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    invoke-static {v0}, Lcom/apple/android/music/commerce/jsinterface/ITunes;->getSubscriptionResponseWrapped(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const-string v1, "PURCHASE_SUCCESS_SUBSCRIPTION_STATUS"

    .line 192
    .line 193
    invoke-virtual {p4, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    sget-object v0, LQb/a;->a:LQb/a;

    .line 204
    .line 205
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    invoke-static {}, Lja/a1;->h()Lcom/apple/android/music/model/subscription/MusicReason;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    sget-object v1, Lcom/apple/android/music/model/subscription/MusicReason;->FAMILY:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 213
    .line 214
    const/4 v3, 0x1

    .line 215
    if-ne v0, v1, :cond_7

    .line 216
    .line 217
    const-string v0, "key_needs_family_setup"

    .line 218
    .line 219
    invoke-virtual {p4, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getUserName()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getPassword()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getUserName()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    const-string v1, "username"

    .line 252
    .line 253
    invoke-virtual {p4, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getPassword()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    const-string v1, "password"

    .line 265
    .line 266
    invoke-virtual {p4, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 267
    .line 268
    .line 269
    :cond_7
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubled()Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-nez v0, :cond_9

    .line 278
    .line 279
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubledExternal()Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-nez v0, :cond_9

    .line 288
    .line 289
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked()Z

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierLinked()Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-eqz v0, :cond_b

    .line 316
    .line 317
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    const-string v0, "key_carrier_linked"

    .line 321
    .line 322
    invoke-virtual {p4, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 323
    .line 324
    .line 325
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-virtual {v0}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    if-eqz v0, :cond_b

    .line 334
    .line 335
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 336
    .line 337
    .line 338
    move-result-object p0

    .line 339
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getCarrierStatus()Lcom/apple/android/music/utils/y$c;

    .line 340
    .line 341
    .line 342
    move-result-object p0

    .line 343
    if-eqz p0, :cond_8

    .line 344
    .line 345
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    :cond_8
    invoke-virtual {p4, p1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 350
    .line 351
    .line 352
    goto :goto_1

    .line 353
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 354
    .line 355
    .line 356
    move-result-object p1

    .line 357
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubled()Z

    .line 358
    .line 359
    .line 360
    move-result p1

    .line 361
    if-eqz p1, :cond_a

    .line 362
    .line 363
    const-string p0, "key_needs_subscription_management"

    .line 364
    .line 365
    invoke-virtual {p4, p0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 366
    .line 367
    .line 368
    goto :goto_1

    .line 369
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 370
    .line 371
    .line 372
    move-result-object p1

    .line 373
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->isCarrierDoubledExternal()Z

    .line 374
    .line 375
    .line 376
    move-result p1

    .line 377
    if-eqz p1, :cond_b

    .line 378
    .line 379
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 380
    .line 381
    .line 382
    move-result-object p1

    .line 383
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getExternalUrl()Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    if-eqz p1, :cond_b

    .line 388
    .line 389
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 390
    .line 391
    .line 392
    move-result-object p1

    .line 393
    invoke-virtual {p1}, Lcom/apple/android/music/commerce/WebViewModel;->getExternalUrl()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/WebViewModel;->getExternalUrl()Ljava/lang/String;

    .line 401
    .line 402
    .line 403
    move-result-object p0

    .line 404
    const-string p1, "key_cancel_url"

    .line 405
    .line 406
    invoke-virtual {p4, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 407
    .line 408
    .line 409
    :cond_b
    :goto_1
    move-object v2, p4

    .line 410
    :goto_2
    if-eqz p5, :cond_c

    .line 411
    .line 412
    const-string p0, "key_close_goto_url"

    .line 413
    .line 414
    invoke-virtual {v2, p0, p5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 415
    .line 416
    .line 417
    const-string p0, "key_close_goto_url_internal"

    .line 418
    .line 419
    invoke-virtual {v2, p0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 420
    .line 421
    .line 422
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    :cond_d
    if-nez v2, :cond_e

    .line 426
    .line 427
    if-eqz p3, :cond_e

    .line 428
    .line 429
    new-instance p0, Landroid/content/Intent;

    .line 430
    .line 431
    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    .line 432
    .line 433
    .line 434
    const-string p1, "navigate_to_home"

    .line 435
    .line 436
    invoke-virtual {p0, p1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 437
    .line 438
    .line 439
    return-object p0

    .line 440
    :cond_e
    return-object v2
.end method
