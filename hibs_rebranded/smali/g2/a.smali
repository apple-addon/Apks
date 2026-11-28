.class public final Lg2/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg2/a$b;
    }
.end annotation


# static fields
.field public static final A:Ljava/lang/String; = "DynCon"

.field public static final B:I = 0x2710

.field public static final C:Ljava/lang/String; = "https://h5.m.taobao.com/mlapp/olist.html"

.field public static final D:I = 0xa

.field public static final E:Z = true

.field public static final F:Z = false

.field public static final G:Z = true

.field public static final H:Z = true

.field public static final I:Z = false

.field public static final J:Z = false

.field public static final K:Z = false

.field public static final L:Z = false

.field public static final M:Z = true

.field public static final N:Ljava/lang/String; = ""

.field public static final O:Z = false

.field public static final P:Z = false

.field public static final Q:I = 0x3e8

.field public static final R:Z = true

.field public static final S:Ljava/lang/String; = ""

.field public static final T:Z = false

.field public static final U:Z = false

.field public static final V:I = 0x3e8

.field public static final W:I = 0x4e20

.field public static final X:Z = false

.field public static final Y:Ljava/lang/String; = "alipay_cashier_dynamic_config"

.field public static final Z:Ljava/lang/String; = "timeout"

.field public static final a0:Ljava/lang/String; = "h5_port_degrade"

.field public static final b0:Ljava/lang/String; = "st_sdk_config"

.field public static final c0:Ljava/lang/String; = "tbreturl"

.field public static final d0:Ljava/lang/String; = "launchAppSwitch"

.field public static final e0:Ljava/lang/String; = "configQueryInterval"

.field public static final f0:Ljava/lang/String; = "deg_log_mcgw"

.field public static final g0:Ljava/lang/String; = "deg_start_srv_first"

.field public static final h0:Ljava/lang/String; = "prev_jump_dual"

.field public static final i0:Ljava/lang/String; = "bind_use_imp"

.field public static final j0:Ljava/lang/String; = "retry_bnd_once"

.field public static final k0:Ljava/lang/String; = "skip_trans"

.field public static final l0:Ljava/lang/String; = "start_trans"

.field public static final m0:Ljava/lang/String; = "up_before_pay"

.field public static final n0:Ljava/lang/String; = "lck_k"

.field public static final o0:Ljava/lang/String; = "use_sc_lck_a"

.field public static final p0:Ljava/lang/String; = "utdid_factor"

.field public static final q0:Ljava/lang/String; = "cfg_max_time"

.field public static final r0:Ljava/lang/String; = "get_oa_id"

.field public static final s0:Ljava/lang/String; = "notifyFailApp"

.field public static final t0:Ljava/lang/String; = "startactivity_in_ui_thread"

.field public static final u0:Ljava/lang/String; = "intercept_batch"

.field public static final v0:Ljava/lang/String; = "bind_with_startActivity"

.field public static final w0:Ljava/lang/String; = "enableStartActivityFallback"

.field public static final x0:Ljava/lang/String; = "enableBindExFallback"

.field public static y0:Lg2/a;


# instance fields
.field public a:I

.field public b:Z

.field public c:Ljava/lang/String;

.field public d:I

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Z

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Ljava/lang/String;

.field public q:Ljava/lang/String;

.field public r:Z

.field public s:Z

.field public t:Z

.field public u:I

.field public v:Z

.field public w:Lorg/json/JSONObject;

.field public x:Z

.field public y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lg2/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public z:I


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x2710

    .line 5
    .line 6
    iput v0, p0, Lg2/a;->a:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lg2/a;->b:Z

    .line 10
    .line 11
    const-string v1, "https://h5.m.taobao.com/mlapp/olist.html"

    .line 12
    .line 13
    iput-object v1, p0, Lg2/a;->c:Ljava/lang/String;

    .line 14
    .line 15
    const/16 v1, 0xa

    .line 16
    .line 17
    iput v1, p0, Lg2/a;->d:I

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    iput-boolean v1, p0, Lg2/a;->e:Z

    .line 21
    .line 22
    iput-boolean v0, p0, Lg2/a;->f:Z

    .line 23
    .line 24
    iput-boolean v0, p0, Lg2/a;->g:Z

    .line 25
    .line 26
    iput-boolean v0, p0, Lg2/a;->h:Z

    .line 27
    .line 28
    iput-boolean v1, p0, Lg2/a;->i:Z

    .line 29
    .line 30
    iput-boolean v1, p0, Lg2/a;->j:Z

    .line 31
    .line 32
    iput-boolean v0, p0, Lg2/a;->k:Z

    .line 33
    .line 34
    iput-boolean v0, p0, Lg2/a;->l:Z

    .line 35
    .line 36
    iput-boolean v0, p0, Lg2/a;->m:Z

    .line 37
    .line 38
    iput-boolean v0, p0, Lg2/a;->n:Z

    .line 39
    .line 40
    iput-boolean v1, p0, Lg2/a;->o:Z

    .line 41
    .line 42
    const-string v2, ""

    .line 43
    .line 44
    iput-object v2, p0, Lg2/a;->p:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v2, p0, Lg2/a;->q:Ljava/lang/String;

    .line 47
    .line 48
    iput-boolean v0, p0, Lg2/a;->r:Z

    .line 49
    .line 50
    iput-boolean v0, p0, Lg2/a;->s:Z

    .line 51
    .line 52
    iput-boolean v0, p0, Lg2/a;->t:Z

    .line 53
    .line 54
    const/16 v2, 0x3e8

    .line 55
    .line 56
    iput v2, p0, Lg2/a;->u:I

    .line 57
    .line 58
    iput-boolean v0, p0, Lg2/a;->v:Z

    .line 59
    .line 60
    iput-boolean v1, p0, Lg2/a;->x:Z

    .line 61
    .line 62
    const/4 v0, 0x0

    .line 63
    iput-object v0, p0, Lg2/a;->y:Ljava/util/List;

    .line 64
    .line 65
    const/4 v0, -0x1

    .line 66
    iput v0, p0, Lg2/a;->z:I

    .line 67
    .line 68
    return-void
.end method

.method public static J()Lg2/a;
    .locals 1

    .line 1
    sget-object v0, Lg2/a;->y0:Lg2/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lg2/a;

    .line 6
    .line 7
    invoke-direct {v0}, Lg2/a;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lg2/a;->y0:Lg2/a;

    .line 11
    .line 12
    invoke-virtual {v0}, Lg2/a;->A()V

    .line 13
    .line 14
    .line 15
    :cond_0
    sget-object v0, Lg2/a;->y0:Lg2/a;

    .line 16
    .line 17
    return-object v0
.end method

.method public static synthetic c(Lg2/a;Ls2/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lg2/a;->g(Ls2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lg2/a;Ls2/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lg2/a;->i(Ls2/a;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A()V
    .locals 5

    .line 1
    invoke-static {}, Ls2/b;->e()Ls2/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ls2/b;->c()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ls2/a;->w()Ls2/a;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "alipay_cashier_dynamic_config"

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-static {v1, v0, v2, v3}, Lu2/j;->b(Ls2/a;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {}, Ls2/a;->w()Ls2/a;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "utdid_factor"

    .line 25
    .line 26
    const-string v4, "-1"

    .line 27
    .line 28
    invoke-static {v2, v0, v3, v4}, Lu2/j;->b(Ls2/a;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p0, Lg2/a;->z:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    :catch_0
    invoke-virtual {p0, v1}, Lg2/a;->e(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public B()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->s:Z

    .line 2
    .line 3
    return v0
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->v:Z

    .line 2
    .line 3
    return v0
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->r:Z

    .line 2
    .line 3
    return v0
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->x:Z

    .line 2
    .line 3
    return v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public G()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public H()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->n:Z

    .line 2
    .line 3
    return v0
.end method

.method public final I()I
    .locals 1

    .line 1
    iget v0, p0, Lg2/a;->u:I

    .line 2
    .line 3
    return v0
.end method

.method public final a()Lorg/json/JSONObject;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lg2/a;->s()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-string v2, "timeout"

    .line 11
    .line 12
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lg2/a;->F()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const-string v2, "h5_port_degrade"

    .line 20
    .line 21
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lg2/a;->y()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-string v2, "tbreturl"

    .line 29
    .line 30
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lg2/a;->n()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    const-string v2, "configQueryInterval"

    .line 38
    .line 39
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lg2/a;->t()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Lg2/a$b;->c(Ljava/util/List;)Lorg/json/JSONArray;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-string v2, "launchAppSwitch"

    .line 51
    .line 52
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lg2/a;->q()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    const-string v2, "intercept_batch"

    .line 60
    .line 61
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lg2/a;->o()Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const-string v2, "deg_log_mcgw"

    .line 69
    .line 70
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Lg2/a;->p()Z

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    const-string v2, "deg_start_srv_first"

    .line 78
    .line 79
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0}, Lg2/a;->u()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    const-string v2, "prev_jump_dual"

    .line 87
    .line 88
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lg2/a;->l()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    const-string v2, "bind_use_imp"

    .line 96
    .line 97
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lg2/a;->v()Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    const-string v2, "retry_bnd_once"

    .line 105
    .line 106
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p0}, Lg2/a;->x()Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    const-string v2, "skip_trans"

    .line 114
    .line 115
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Lg2/a;->H()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    const-string v2, "start_trans"

    .line 123
    .line 124
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 125
    .line 126
    .line 127
    invoke-virtual {p0}, Lg2/a;->z()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    const-string v2, "up_before_pay"

    .line 132
    .line 133
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, Lg2/a;->w()Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    const-string v2, "use_sc_lck_a"

    .line 141
    .line 142
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Lg2/a;->r()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    const-string v2, "lck_k"

    .line 150
    .line 151
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Lg2/a;->m()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    const-string v2, "bind_with_startActivity"

    .line 159
    .line 160
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0}, Lg2/a;->I()I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    const-string v2, "cfg_max_time"

    .line 168
    .line 169
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, Lg2/a;->E()Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    const-string v2, "get_oa_id"

    .line 177
    .line 178
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Lg2/a;->C()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    const-string v2, "notifyFailApp"

    .line 186
    .line 187
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0}, Lg2/a;->D()Z

    .line 191
    .line 192
    .line 193
    move-result v1

    .line 194
    const-string v2, "enableStartActivityFallback"

    .line 195
    .line 196
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0}, Lg2/a;->B()Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    const-string v2, "enableBindExFallback"

    .line 204
    .line 205
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0}, Lg2/a;->G()Z

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    const-string v2, "startactivity_in_ui_thread"

    .line 213
    .line 214
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, Lg2/a;->b()Lorg/json/JSONObject;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    const-string v2, "ap_args"

    .line 222
    .line 223
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 224
    .line 225
    .line 226
    return-object v0
.end method

.method public b()Lorg/json/JSONObject;
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/a;->w:Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lg2/a;->f(Lorg/json/JSONObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    invoke-static {p1}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public final f(Lorg/json/JSONObject;)V
    .locals 4

    .line 1
    const-string v0, "timeout"

    .line 2
    .line 3
    const/16 v1, 0x2710

    .line 4
    .line 5
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, Lg2/a;->a:I

    .line 10
    .line 11
    const-string v0, "h5_port_degrade"

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iput-boolean v0, p0, Lg2/a;->b:Z

    .line 19
    .line 20
    const-string v0, "tbreturl"

    .line 21
    .line 22
    const-string v2, "https://h5.m.taobao.com/mlapp/olist.html"

    .line 23
    .line 24
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lg2/a;->c:Ljava/lang/String;

    .line 33
    .line 34
    const-string v0, "configQueryInterval"

    .line 35
    .line 36
    const/16 v2, 0xa

    .line 37
    .line 38
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iput v0, p0, Lg2/a;->d:I

    .line 43
    .line 44
    const-string v0, "launchAppSwitch"

    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {v0}, Lg2/a$b;->b(Lorg/json/JSONArray;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iput-object v0, p0, Lg2/a;->y:Ljava/util/List;

    .line 55
    .line 56
    const-string v0, "intercept_batch"

    .line 57
    .line 58
    const/4 v2, 0x1

    .line 59
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iput-boolean v0, p0, Lg2/a;->e:Z

    .line 64
    .line 65
    const-string v0, "deg_log_mcgw"

    .line 66
    .line 67
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iput-boolean v0, p0, Lg2/a;->h:Z

    .line 72
    .line 73
    const-string v0, "deg_start_srv_first"

    .line 74
    .line 75
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iput-boolean v0, p0, Lg2/a;->i:Z

    .line 80
    .line 81
    const-string v0, "prev_jump_dual"

    .line 82
    .line 83
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iput-boolean v0, p0, Lg2/a;->j:Z

    .line 88
    .line 89
    const-string v0, "bind_use_imp"

    .line 90
    .line 91
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iput-boolean v0, p0, Lg2/a;->k:Z

    .line 96
    .line 97
    const-string v0, "retry_bnd_once"

    .line 98
    .line 99
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iput-boolean v0, p0, Lg2/a;->l:Z

    .line 104
    .line 105
    const-string v0, "skip_trans"

    .line 106
    .line 107
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    iput-boolean v0, p0, Lg2/a;->m:Z

    .line 112
    .line 113
    const-string v0, "start_trans"

    .line 114
    .line 115
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    iput-boolean v0, p0, Lg2/a;->n:Z

    .line 120
    .line 121
    const-string v0, "up_before_pay"

    .line 122
    .line 123
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    iput-boolean v0, p0, Lg2/a;->o:Z

    .line 128
    .line 129
    const-string v0, "lck_k"

    .line 130
    .line 131
    const-string v3, ""

    .line 132
    .line 133
    invoke-virtual {p1, v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    iput-object v0, p0, Lg2/a;->p:Ljava/lang/String;

    .line 138
    .line 139
    const-string v0, "use_sc_lck_a"

    .line 140
    .line 141
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    iput-boolean v0, p0, Lg2/a;->t:Z

    .line 146
    .line 147
    const-string v0, "notifyFailApp"

    .line 148
    .line 149
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    iput-boolean v0, p0, Lg2/a;->v:Z

    .line 154
    .line 155
    const-string v0, "bind_with_startActivity"

    .line 156
    .line 157
    invoke-virtual {p1, v0, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iput-object v0, p0, Lg2/a;->q:Ljava/lang/String;

    .line 162
    .line 163
    const-string v0, "cfg_max_time"

    .line 164
    .line 165
    const/16 v3, 0x3e8

    .line 166
    .line 167
    invoke-virtual {p1, v0, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    iput v0, p0, Lg2/a;->u:I

    .line 172
    .line 173
    const-string v0, "get_oa_id"

    .line 174
    .line 175
    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    iput-boolean v0, p0, Lg2/a;->x:Z

    .line 180
    .line 181
    const-string v0, "enableStartActivityFallback"

    .line 182
    .line 183
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    iput-boolean v0, p0, Lg2/a;->r:Z

    .line 188
    .line 189
    const-string v0, "enableBindExFallback"

    .line 190
    .line 191
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    iput-boolean v0, p0, Lg2/a;->s:Z

    .line 196
    .line 197
    const-string v0, "startactivity_in_ui_thread"

    .line 198
    .line 199
    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    iput-boolean v0, p0, Lg2/a;->f:Z

    .line 204
    .line 205
    const-string v0, "ap_args"

    .line 206
    .line 207
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    iput-object p1, p0, Lg2/a;->w:Lorg/json/JSONObject;

    .line 212
    .line 213
    return-void
.end method

.method public final g(Ls2/a;)V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lg2/a;->a()Lorg/json/JSONObject;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Ls2/b;->e()Ls2/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ls2/b;->c()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    const-string v2, "alipay_cashier_dynamic_config"

    .line 14
    .line 15
    :try_start_1
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, v1, v2, v0}, Lu2/j;->e(Ls2/a;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    invoke-static {p1}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public h(Ls2/a;Landroid/content/Context;ZI)V
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "oncfg|"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v1, "|"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-string v1, "biz"

    .line 27
    .line 28
    invoke-static {p1, v1, v0}, Lc2/a;->c(Ls2/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v0, Lg2/a$a;

    .line 32
    .line 33
    move-object v2, v0

    .line 34
    move-object v3, p0

    .line 35
    move-object v4, p1

    .line 36
    move-object v5, p2

    .line 37
    move v6, p3

    .line 38
    move v7, p4

    .line 39
    invoke-direct/range {v2 .. v7}, Lg2/a$a;-><init>(Lg2/a;Ls2/a;Landroid/content/Context;ZI)V

    .line 40
    .line 41
    .line 42
    if-eqz p3, :cond_0

    .line 43
    .line 44
    invoke-static {}, Lu2/n;->d0()Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_0

    .line 49
    .line 50
    invoke-virtual {p0}, Lg2/a;->I()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    int-to-long p3, p2

    .line 55
    const-string v2, "AlipayDCPBlok"

    .line 56
    .line 57
    invoke-static {p3, p4, v0, v2}, Lu2/n;->v(JLjava/lang/Runnable;Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    if-nez p3, :cond_1

    .line 62
    .line 63
    new-instance p3, Ljava/lang/StringBuilder;

    .line 64
    .line 65
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 66
    .line 67
    .line 68
    const-string p4, ""

    .line 69
    .line 70
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    const-string p3, "LogAppFetchConfigTimeout"

    .line 81
    .line 82
    invoke-static {p1, v1, p3, p2}, Lc2/a;->i(Ls2/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    new-instance p1, Ljava/lang/Thread;

    .line 87
    .line 88
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 89
    .line 90
    .line 91
    const-string p2, "AlipayDCP"

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Ljava/lang/Thread;->setName(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 97
    .line 98
    .line 99
    :cond_1
    :goto_0
    return-void
.end method

.method public final i(Ls2/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-direct {v0, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string p2, "st_sdk_config"

    .line 14
    .line 15
    invoke-virtual {v0, p2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p1, v0}, Lu2/a;->c(Ls2/a;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, p2, v0}, Lu2/a;->e(Ls2/a;Lorg/json/JSONObject;Lorg/json/JSONObject;)V

    .line 24
    .line 25
    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lg2/a;->f(Lorg/json/JSONObject;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string p1, "DynCon"

    .line 35
    .line 36
    const-string p2, "empty config"

    .line 37
    .line 38
    invoke-static {p1, p2}, Lu2/e;->j(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :goto_0
    invoke-static {p1}, Lu2/e;->e(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    :goto_1
    return-void
.end method

.method public j(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lg2/a;->g:Z

    .line 2
    .line 3
    return-void
.end method

.method public k(Landroid/content/Context;I)Z
    .locals 3

    .line 1
    iget v0, p0, Lg2/a;->z:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lu2/n;->a()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iput v0, p0, Lg2/a;->z:I

    .line 11
    .line 12
    invoke-static {}, Ls2/a;->w()Ls2/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget v1, p0, Lg2/a;->z:I

    .line 17
    .line 18
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "utdid_factor"

    .line 23
    .line 24
    invoke-static {v0, p1, v2, v1}, Lu2/j;->e(Ls2/a;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    iget p1, p0, Lg2/a;->z:I

    .line 28
    .line 29
    if-ge p1, p2, :cond_1

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    :goto_0
    return p1
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->k:Z

    .line 2
    .line 3
    return v0
.end method

.method public m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/a;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, Lg2/a;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->e:Z

    .line 2
    .line 3
    return v0
.end method

.method public r()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/a;->p:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()I
    .locals 3

    .line 1
    iget v0, p0, Lg2/a;->a:I

    .line 2
    .line 3
    const/16 v1, 0x3e8

    .line 4
    .line 5
    const-string v2, "DynCon"

    .line 6
    .line 7
    if-lt v0, v1, :cond_1

    .line 8
    .line 9
    const/16 v1, 0x4e20

    .line 10
    .line 11
    if-le v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v1, "time = "

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget v1, p0, Lg2/a;->a:I

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v2, v0}, Lu2/e;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    iget v0, p0, Lg2/a;->a:I

    .line 37
    .line 38
    return v0

    .line 39
    :cond_1
    :goto_0
    const-string v0, "time(def) = 10000"

    .line 40
    .line 41
    invoke-static {v2, v0}, Lu2/e;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/16 v0, 0x2710

    .line 45
    .line 46
    return v0
.end method

.method public t()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lg2/a$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg2/a;->y:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public v()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public w()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->t:Z

    .line 2
    .line 3
    return v0
.end method

.method public x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->m:Z

    .line 2
    .line 3
    return v0
.end method

.method public y()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lg2/a;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lg2/a;->o:Z

    .line 2
    .line 3
    return v0
.end method
