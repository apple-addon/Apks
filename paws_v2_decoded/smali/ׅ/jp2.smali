.class public final Lׅ/jp2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/jp2;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static В(Lcom/google/android/gms/common/internal/GetServiceRequest;Landroid/os/Parcel;I)V
    .locals 4

    .line 1
    const/16 v0, 0x4f45

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->K(ILandroid/os/Parcel;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->B:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x4

    .line 11
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 15
    .line 16
    .line 17
    iget v1, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->A:I

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget v1, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->X:I

    .line 27
    .line 28
    const/4 v2, 0x3

    .line 29
    invoke-static {p1, v2, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 33
    .line 34
    .line 35
    iget-object v1, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->x:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {p1, v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->X(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x5

    .line 41
    iget-object v2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->y:Landroid/os/IBinder;

    .line 42
    .line 43
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->А(Landroid/os/Parcel;ILandroid/os/IBinder;)V

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x6

    .line 47
    iget-object v2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->K:[Lcom/google/android/gms/common/api/Scope;

    .line 48
    .line 49
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->y(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 50
    .line 51
    .line 52
    const/4 v1, 0x7

    .line 53
    iget-object v2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->H:Landroid/os/Bundle;

    .line 54
    .line 55
    invoke-static {p1, v1, v2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->B(Landroid/os/Parcel;ILandroid/os/Bundle;)V

    .line 56
    .line 57
    .line 58
    const/16 v1, 0x8

    .line 59
    .line 60
    iget-object v2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->Р:Landroid/accounts/Account;

    .line 61
    .line 62
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable;I)V

    .line 63
    .line 64
    .line 65
    const/16 v1, 0xa

    .line 66
    .line 67
    iget-object v2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->P:[Lcom/google/android/gms/common/Feature;

    .line 68
    .line 69
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->y(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 70
    .line 71
    .line 72
    const/16 v1, 0xb

    .line 73
    .line 74
    iget-object v2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->р:[Lcom/google/android/gms/common/Feature;

    .line 75
    .line 76
    invoke-static {p1, v1, v2, p2}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->y(Landroid/os/Parcel;I[Landroid/os/Parcelable;I)V

    .line 77
    .line 78
    .line 79
    iget-boolean p2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->p:Z

    .line 80
    .line 81
    const/16 v1, 0xc

    .line 82
    .line 83
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 87
    .line 88
    .line 89
    iget p2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->О:I

    .line 90
    .line 91
    const/16 v1, 0xd

    .line 92
    .line 93
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 97
    .line 98
    .line 99
    iget-boolean p2, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->O:Z

    .line 100
    .line 101
    const/16 v1, 0xe

    .line 102
    .line 103
    invoke-static {p1, v1, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->К(Landroid/os/Parcel;II)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 107
    .line 108
    .line 109
    const/16 p2, 0xf

    .line 110
    .line 111
    iget-object p0, p0, Lcom/google/android/gms/common/internal/GetServiceRequest;->о:Ljava/lang/String;

    .line 112
    .line 113
    invoke-static {p1, p2, p0}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->X(Landroid/os/Parcel;ILjava/lang/String;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v0, p1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelWriter;->Н(ILandroid/os/Parcel;)V

    .line 117
    .line 118
    .line 119
    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 43

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lׅ/jp2;->В:I

    .line 6
    .line 7
    packed-switch v2, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    const-wide/16 v5, 0x0

    .line 17
    .line 18
    move-object v8, v4

    .line 19
    move-object v9, v8

    .line 20
    move-object v12, v9

    .line 21
    move-object/from16 v40, v12

    .line 22
    .line 23
    move-wide v10, v5

    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    const/4 v15, 0x0

    .line 27
    const/16 v16, 0x0

    .line 28
    .line 29
    const/16 v17, 0x0

    .line 30
    .line 31
    const/16 v18, 0x0

    .line 32
    .line 33
    const/16 v19, 0x0

    .line 34
    .line 35
    const/16 v20, 0x0

    .line 36
    .line 37
    const/16 v21, 0x0

    .line 38
    .line 39
    const/16 v22, 0x0

    .line 40
    .line 41
    const/16 v23, 0x0

    .line 42
    .line 43
    const/16 v24, 0x0

    .line 44
    .line 45
    const/16 v25, 0x0

    .line 46
    .line 47
    const/16 v26, 0x0

    .line 48
    .line 49
    const/16 v27, 0x0

    .line 50
    .line 51
    const/16 v28, 0x0

    .line 52
    .line 53
    const/16 v29, 0x0

    .line 54
    .line 55
    const/16 v30, 0x0

    .line 56
    .line 57
    const/16 v31, 0x0

    .line 58
    .line 59
    const/16 v32, 0x0

    .line 60
    .line 61
    const/16 v33, 0x0

    .line 62
    .line 63
    const/16 v34, 0x0

    .line 64
    .line 65
    const/16 v35, 0x0

    .line 66
    .line 67
    const/16 v36, 0x0

    .line 68
    .line 69
    const/16 v37, 0x0

    .line 70
    .line 71
    const/16 v38, 0x0

    .line 72
    .line 73
    const/16 v39, 0x0

    .line 74
    .line 75
    const/16 v41, 0x0

    .line 76
    .line 77
    const/16 v42, 0x0

    .line 78
    .line 79
    :goto_0
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-ge v3, v2, :cond_0

    .line 84
    .line 85
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    int-to-char v4, v3

    .line 90
    packed-switch v4, :pswitch_data_1

    .line 91
    .line 92
    .line 93
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 94
    .line 95
    .line 96
    goto :goto_0

    .line 97
    :pswitch_0
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    move/from16 v42, v3

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :pswitch_1
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    move/from16 v41, v3

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :pswitch_2
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    move-object/from16 v40, v3

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :pswitch_3
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    move/from16 v39, v3

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :pswitch_4
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    move/from16 v38, v3

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :pswitch_5
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    move/from16 v37, v3

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :pswitch_6
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    move/from16 v36, v3

    .line 144
    .line 145
    goto :goto_0

    .line 146
    :pswitch_7
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 147
    .line 148
    .line 149
    move-result v3

    .line 150
    move/from16 v35, v3

    .line 151
    .line 152
    goto :goto_0

    .line 153
    :pswitch_8
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    move/from16 v34, v3

    .line 158
    .line 159
    goto :goto_0

    .line 160
    :pswitch_9
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    move/from16 v33, v3

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :pswitch_a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 168
    .line 169
    .line 170
    move-result v3

    .line 171
    move/from16 v32, v3

    .line 172
    .line 173
    goto :goto_0

    .line 174
    :pswitch_b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    move/from16 v31, v3

    .line 179
    .line 180
    goto :goto_0

    .line 181
    :pswitch_c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    move/from16 v30, v3

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :pswitch_d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    move/from16 v29, v3

    .line 193
    .line 194
    goto :goto_0

    .line 195
    :pswitch_e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    move/from16 v28, v3

    .line 200
    .line 201
    goto :goto_0

    .line 202
    :pswitch_f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    move/from16 v27, v3

    .line 207
    .line 208
    goto/16 :goto_0

    .line 209
    .line 210
    :pswitch_10
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 211
    .line 212
    .line 213
    move-result v3

    .line 214
    move/from16 v26, v3

    .line 215
    .line 216
    goto/16 :goto_0

    .line 217
    .line 218
    :pswitch_11
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 219
    .line 220
    .line 221
    move-result v3

    .line 222
    move/from16 v25, v3

    .line 223
    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :pswitch_12
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    move/from16 v24, v3

    .line 231
    .line 232
    goto/16 :goto_0

    .line 233
    .line 234
    :pswitch_13
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 235
    .line 236
    .line 237
    move-result v3

    .line 238
    move/from16 v23, v3

    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :pswitch_14
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 243
    .line 244
    .line 245
    move-result v3

    .line 246
    move/from16 v22, v3

    .line 247
    .line 248
    goto/16 :goto_0

    .line 249
    .line 250
    :pswitch_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 251
    .line 252
    .line 253
    move-result v3

    .line 254
    move/from16 v21, v3

    .line 255
    .line 256
    goto/16 :goto_0

    .line 257
    .line 258
    :pswitch_16
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    move/from16 v20, v3

    .line 263
    .line 264
    goto/16 :goto_0

    .line 265
    .line 266
    :pswitch_17
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 267
    .line 268
    .line 269
    move-result v3

    .line 270
    move/from16 v19, v3

    .line 271
    .line 272
    goto/16 :goto_0

    .line 273
    .line 274
    :pswitch_18
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 275
    .line 276
    .line 277
    move-result v3

    .line 278
    move/from16 v18, v3

    .line 279
    .line 280
    goto/16 :goto_0

    .line 281
    .line 282
    :pswitch_19
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 283
    .line 284
    .line 285
    move-result v3

    .line 286
    move/from16 v17, v3

    .line 287
    .line 288
    goto/16 :goto_0

    .line 289
    .line 290
    :pswitch_1a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 291
    .line 292
    .line 293
    move-result v3

    .line 294
    move/from16 v16, v3

    .line 295
    .line 296
    goto/16 :goto_0

    .line 297
    .line 298
    :pswitch_1b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 299
    .line 300
    .line 301
    move-result v3

    .line 302
    move v15, v3

    .line 303
    goto/16 :goto_0

    .line 304
    .line 305
    :pswitch_1c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 306
    .line 307
    .line 308
    move-result v3

    .line 309
    move v14, v3

    .line 310
    goto/16 :goto_0

    .line 311
    .line 312
    :pswitch_1d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    move v13, v3

    .line 317
    goto/16 :goto_0

    .line 318
    .line 319
    :pswitch_1e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    move-object v12, v3

    .line 324
    goto/16 :goto_0

    .line 325
    .line 326
    :pswitch_1f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 327
    .line 328
    .line 329
    move-result-wide v3

    .line 330
    move-wide v10, v3

    .line 331
    goto/16 :goto_0

    .line 332
    .line 333
    :pswitch_20
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->A(ILandroid/os/Parcel;)[I

    .line 334
    .line 335
    .line 336
    move-result-object v3

    .line 337
    move-object v9, v3

    .line 338
    goto/16 :goto_0

    .line 339
    .line 340
    :pswitch_21
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    move-object v8, v3

    .line 345
    goto/16 :goto_0

    .line 346
    .line 347
    :cond_0
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 348
    .line 349
    .line 350
    new-instance v7, Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 351
    .line 352
    invoke-direct/range {v7 .. v42}, Lcom/google/android/gms/cast/framework/media/NotificationOptions;-><init>(Ljava/util/List;[IJLjava/lang/String;IIIIIIIIIIIIIIIIIIIIIIIIIIILandroid/os/IBinder;ZZ)V

    .line 353
    .line 354
    .line 355
    return-object v7

    .line 356
    :pswitch_22
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    const/4 v3, 0x0

    .line 361
    const/4 v4, 0x0

    .line 362
    move-object v5, v4

    .line 363
    move-object v6, v5

    .line 364
    const/4 v4, 0x0

    .line 365
    :goto_1
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 366
    .line 367
    .line 368
    move-result v7

    .line 369
    if-ge v7, v2, :cond_5

    .line 370
    .line 371
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 372
    .line 373
    .line 374
    move-result v7

    .line 375
    int-to-char v8, v7

    .line 376
    const/4 v9, 0x1

    .line 377
    if-eq v8, v9, :cond_4

    .line 378
    .line 379
    const/4 v9, 0x2

    .line 380
    if-eq v8, v9, :cond_3

    .line 381
    .line 382
    const/4 v9, 0x3

    .line 383
    if-eq v8, v9, :cond_2

    .line 384
    .line 385
    const/4 v9, 0x4

    .line 386
    if-eq v8, v9, :cond_1

    .line 387
    .line 388
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 389
    .line 390
    .line 391
    goto :goto_1

    .line 392
    :cond_1
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 393
    .line 394
    .line 395
    move-result v4

    .line 396
    goto :goto_1

    .line 397
    :cond_2
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    goto :goto_1

    .line 402
    :cond_3
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 403
    .line 404
    .line 405
    move-result-object v6

    .line 406
    goto :goto_1

    .line 407
    :cond_4
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v5

    .line 411
    goto :goto_1

    .line 412
    :cond_5
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 413
    .line 414
    .line 415
    new-instance v1, Lcom/google/android/gms/common/zzt;

    .line 416
    .line 417
    invoke-direct {v1, v5, v6, v3, v4}, Lcom/google/android/gms/common/zzt;-><init>(Ljava/lang/String;Landroid/os/IBinder;ZZ)V

    .line 418
    .line 419
    .line 420
    return-object v1

    .line 421
    :pswitch_23
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 422
    .line 423
    .line 424
    move-result v2

    .line 425
    const/4 v3, 0x1

    .line 426
    const-wide/16 v4, 0x32

    .line 427
    .line 428
    const/4 v6, 0x0

    .line 429
    const-wide v7, 0x7fffffffffffffffL

    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    const v9, 0x7fffffff

    .line 435
    .line 436
    .line 437
    move-wide v12, v4

    .line 438
    move-wide v15, v7

    .line 439
    const/4 v11, 0x1

    .line 440
    const/4 v14, 0x0

    .line 441
    const v17, 0x7fffffff

    .line 442
    .line 443
    .line 444
    :goto_2
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 445
    .line 446
    .line 447
    move-result v4

    .line 448
    if-ge v4, v2, :cond_b

    .line 449
    .line 450
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 451
    .line 452
    .line 453
    move-result v4

    .line 454
    int-to-char v5, v4

    .line 455
    if-eq v5, v3, :cond_a

    .line 456
    .line 457
    const/4 v6, 0x2

    .line 458
    if-eq v5, v6, :cond_9

    .line 459
    .line 460
    const/4 v6, 0x3

    .line 461
    if-eq v5, v6, :cond_8

    .line 462
    .line 463
    const/4 v6, 0x4

    .line 464
    if-eq v5, v6, :cond_7

    .line 465
    .line 466
    const/4 v6, 0x5

    .line 467
    if-eq v5, v6, :cond_6

    .line 468
    .line 469
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 470
    .line 471
    .line 472
    goto :goto_2

    .line 473
    :cond_6
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 474
    .line 475
    .line 476
    move-result v4

    .line 477
    move/from16 v17, v4

    .line 478
    .line 479
    goto :goto_2

    .line 480
    :cond_7
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 481
    .line 482
    .line 483
    move-result-wide v4

    .line 484
    move-wide v15, v4

    .line 485
    goto :goto_2

    .line 486
    :cond_8
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->P(ILandroid/os/Parcel;)F

    .line 487
    .line 488
    .line 489
    move-result v4

    .line 490
    move v14, v4

    .line 491
    goto :goto_2

    .line 492
    :cond_9
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 493
    .line 494
    .line 495
    move-result-wide v4

    .line 496
    move-wide v12, v4

    .line 497
    goto :goto_2

    .line 498
    :cond_a
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 499
    .line 500
    .line 501
    move-result v11

    .line 502
    goto :goto_2

    .line 503
    :cond_b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 504
    .line 505
    .line 506
    new-instance v10, Lcom/google/android/gms/location/zzs;

    .line 507
    .line 508
    invoke-direct/range {v10 .. v17}, Lcom/google/android/gms/location/zzs;-><init>(ZJFJI)V

    .line 509
    .line 510
    .line 511
    return-object v10

    .line 512
    :pswitch_24
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 513
    .line 514
    .line 515
    move-result v2

    .line 516
    const/4 v3, 0x0

    .line 517
    const/4 v4, 0x0

    .line 518
    move-object v4, v3

    .line 519
    const/4 v5, 0x0

    .line 520
    :goto_3
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 521
    .line 522
    .line 523
    move-result v6

    .line 524
    if-ge v6, v2, :cond_f

    .line 525
    .line 526
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 527
    .line 528
    .line 529
    move-result v6

    .line 530
    int-to-char v7, v6

    .line 531
    const/4 v8, 0x2

    .line 532
    if-eq v7, v8, :cond_e

    .line 533
    .line 534
    const/4 v8, 0x3

    .line 535
    if-eq v7, v8, :cond_d

    .line 536
    .line 537
    const/4 v8, 0x4

    .line 538
    if-eq v7, v8, :cond_c

    .line 539
    .line 540
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 541
    .line 542
    .line 543
    goto :goto_3

    .line 544
    :cond_c
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v4

    .line 548
    goto :goto_3

    .line 549
    :cond_d
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 550
    .line 551
    .line 552
    move-result v5

    .line 553
    goto :goto_3

    .line 554
    :cond_e
    invoke-static {v6, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 555
    .line 556
    .line 557
    move-result-object v3

    .line 558
    goto :goto_3

    .line 559
    :cond_f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 560
    .line 561
    .line 562
    new-instance v1, Lcom/google/android/gms/cast/framework/media/NotificationAction;

    .line 563
    .line 564
    invoke-direct {v1, v5, v3, v4}, Lcom/google/android/gms/cast/framework/media/NotificationAction;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    return-object v1

    .line 568
    :pswitch_25
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 569
    .line 570
    .line 571
    move-result v2

    .line 572
    const/4 v3, 0x0

    .line 573
    const/4 v4, 0x0

    .line 574
    const/4 v5, -0x1

    .line 575
    move-object v7, v3

    .line 576
    move-object v8, v7

    .line 577
    move-object v9, v8

    .line 578
    move-object v10, v9

    .line 579
    move-object v11, v10

    .line 580
    move-object v13, v11

    .line 581
    move-object/from16 v16, v13

    .line 582
    .line 583
    move-object/from16 v17, v16

    .line 584
    .line 585
    move-object/from16 v19, v17

    .line 586
    .line 587
    move-object/from16 v20, v19

    .line 588
    .line 589
    move-object/from16 v21, v20

    .line 590
    .line 591
    move-object/from16 v23, v21

    .line 592
    .line 593
    move-object/from16 v24, v23

    .line 594
    .line 595
    move-object/from16 v25, v24

    .line 596
    .line 597
    const/4 v12, 0x0

    .line 598
    const/4 v14, 0x0

    .line 599
    const/4 v15, -0x1

    .line 600
    const/16 v18, 0x0

    .line 601
    .line 602
    const/16 v22, 0x0

    .line 603
    .line 604
    :goto_4
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 605
    .line 606
    .line 607
    move-result v4

    .line 608
    if-ge v4, v2, :cond_11

    .line 609
    .line 610
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 611
    .line 612
    .line 613
    move-result v4

    .line 614
    int-to-char v5, v4

    .line 615
    packed-switch v5, :pswitch_data_2

    .line 616
    .line 617
    .line 618
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 619
    .line 620
    .line 621
    goto :goto_4

    .line 622
    :pswitch_26
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->H(ILandroid/os/Parcel;)Ljava/lang/Boolean;

    .line 623
    .line 624
    .line 625
    move-result-object v25

    .line 626
    goto :goto_4

    .line 627
    :pswitch_27
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->O(ILandroid/os/Parcel;)I

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    if-nez v4, :cond_10

    .line 632
    .line 633
    move-object/from16 v24, v3

    .line 634
    .line 635
    goto :goto_4

    .line 636
    :cond_10
    const/4 v5, 0x4

    .line 637
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->С(Landroid/os/Parcel;II)V

    .line 638
    .line 639
    .line 640
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 641
    .line 642
    .line 643
    move-result v4

    .line 644
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 645
    .line 646
    .line 647
    move-result-object v4

    .line 648
    move-object/from16 v24, v4

    .line 649
    .line 650
    goto :goto_4

    .line 651
    :pswitch_28
    sget-object v5, Lcom/google/android/gms/cast/internal/zzaa;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 652
    .line 653
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 654
    .line 655
    .line 656
    move-result-object v4

    .line 657
    move-object/from16 v23, v4

    .line 658
    .line 659
    check-cast v23, Lcom/google/android/gms/cast/internal/zzaa;

    .line 660
    .line 661
    goto :goto_4

    .line 662
    :pswitch_29
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 663
    .line 664
    .line 665
    move-result v22

    .line 666
    goto :goto_4

    .line 667
    :pswitch_2a
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v21

    .line 671
    goto :goto_4

    .line 672
    :pswitch_2b
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->А(ILandroid/os/Parcel;)[B

    .line 673
    .line 674
    .line 675
    move-result-object v20

    .line 676
    goto :goto_4

    .line 677
    :pswitch_2c
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v19

    .line 681
    goto :goto_4

    .line 682
    :pswitch_2d
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 683
    .line 684
    .line 685
    move-result v18

    .line 686
    goto :goto_4

    .line 687
    :pswitch_2e
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 688
    .line 689
    .line 690
    move-result-object v17

    .line 691
    goto :goto_4

    .line 692
    :pswitch_2f
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v16

    .line 696
    goto :goto_4

    .line 697
    :pswitch_30
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 698
    .line 699
    .line 700
    move-result v15

    .line 701
    goto :goto_4

    .line 702
    :pswitch_31
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 703
    .line 704
    .line 705
    move-result v14

    .line 706
    goto :goto_4

    .line 707
    :pswitch_32
    sget-object v5, Lcom/google/android/gms/common/images/WebImage;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 708
    .line 709
    invoke-static {v1, v4, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 710
    .line 711
    .line 712
    move-result-object v13

    .line 713
    goto :goto_4

    .line 714
    :pswitch_33
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 715
    .line 716
    .line 717
    move-result v12

    .line 718
    goto :goto_4

    .line 719
    :pswitch_34
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v11

    .line 723
    goto :goto_4

    .line 724
    :pswitch_35
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v10

    .line 728
    goto :goto_4

    .line 729
    :pswitch_36
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 730
    .line 731
    .line 732
    move-result-object v9

    .line 733
    goto/16 :goto_4

    .line 734
    .line 735
    :pswitch_37
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v8

    .line 739
    goto/16 :goto_4

    .line 740
    .line 741
    :pswitch_38
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v7

    .line 745
    goto/16 :goto_4

    .line 746
    .line 747
    :cond_11
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 748
    .line 749
    .line 750
    new-instance v6, Lcom/google/android/gms/cast/CastDevice;

    .line 751
    .line 752
    invoke-direct/range {v6 .. v25}, Lcom/google/android/gms/cast/CastDevice;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/ArrayList;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;[BLjava/lang/String;ZLcom/google/android/gms/cast/internal/zzaa;Ljava/lang/Integer;Ljava/lang/Boolean;)V

    .line 753
    .line 754
    .line 755
    return-object v6

    .line 756
    :pswitch_39
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 757
    .line 758
    .line 759
    move-result v2

    .line 760
    const-wide/16 v3, -0x1

    .line 761
    .line 762
    const/4 v5, 0x0

    .line 763
    const/4 v6, 0x0

    .line 764
    move-wide v12, v3

    .line 765
    move-object v9, v6

    .line 766
    const/4 v8, 0x0

    .line 767
    const/4 v10, 0x0

    .line 768
    const/4 v11, 0x0

    .line 769
    :goto_5
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 770
    .line 771
    .line 772
    move-result v3

    .line 773
    if-ge v3, v2, :cond_17

    .line 774
    .line 775
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 776
    .line 777
    .line 778
    move-result v3

    .line 779
    int-to-char v4, v3

    .line 780
    const/4 v5, 0x1

    .line 781
    if-eq v4, v5, :cond_16

    .line 782
    .line 783
    const/4 v5, 0x2

    .line 784
    if-eq v4, v5, :cond_15

    .line 785
    .line 786
    const/4 v5, 0x3

    .line 787
    if-eq v4, v5, :cond_14

    .line 788
    .line 789
    const/4 v5, 0x4

    .line 790
    if-eq v4, v5, :cond_13

    .line 791
    .line 792
    const/4 v5, 0x5

    .line 793
    if-eq v4, v5, :cond_12

    .line 794
    .line 795
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 796
    .line 797
    .line 798
    goto :goto_5

    .line 799
    :cond_12
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 800
    .line 801
    .line 802
    move-result-wide v3

    .line 803
    move-wide v12, v3

    .line 804
    goto :goto_5

    .line 805
    :cond_13
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 806
    .line 807
    .line 808
    move-result v3

    .line 809
    move v11, v3

    .line 810
    goto :goto_5

    .line 811
    :cond_14
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 812
    .line 813
    .line 814
    move-result v3

    .line 815
    move v10, v3

    .line 816
    goto :goto_5

    .line 817
    :cond_15
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 818
    .line 819
    .line 820
    move-result-object v3

    .line 821
    move-object v9, v3

    .line 822
    goto :goto_5

    .line 823
    :cond_16
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 824
    .line 825
    .line 826
    move-result v3

    .line 827
    move v8, v3

    .line 828
    goto :goto_5

    .line 829
    :cond_17
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 830
    .line 831
    .line 832
    new-instance v7, Lcom/google/android/gms/common/zzr;

    .line 833
    .line 834
    invoke-direct/range {v7 .. v13}, Lcom/google/android/gms/common/zzr;-><init>(ZLjava/lang/String;IIJ)V

    .line 835
    .line 836
    .line 837
    return-object v7

    .line 838
    :pswitch_3a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 839
    .line 840
    .line 841
    move-result v2

    .line 842
    const/4 v3, 0x0

    .line 843
    const/4 v4, 0x0

    .line 844
    :goto_6
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 845
    .line 846
    .line 847
    move-result v5

    .line 848
    if-ge v5, v2, :cond_1a

    .line 849
    .line 850
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 851
    .line 852
    .line 853
    move-result v5

    .line 854
    int-to-char v6, v5

    .line 855
    const/4 v7, 0x1

    .line 856
    if-eq v6, v7, :cond_19

    .line 857
    .line 858
    const/4 v7, 0x2

    .line 859
    if-eq v6, v7, :cond_18

    .line 860
    .line 861
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 862
    .line 863
    .line 864
    goto :goto_6

    .line 865
    :cond_18
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 866
    .line 867
    .line 868
    move-result v4

    .line 869
    goto :goto_6

    .line 870
    :cond_19
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 871
    .line 872
    .line 873
    move-result v3

    .line 874
    goto :goto_6

    .line 875
    :cond_1a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 876
    .line 877
    .line 878
    new-instance v1, Lcom/google/android/gms/location/DetectedActivity;

    .line 879
    .line 880
    invoke-direct {v1}, Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;-><init>()V

    .line 881
    .line 882
    .line 883
    iput v3, v1, Lcom/google/android/gms/location/DetectedActivity;->B:I

    .line 884
    .line 885
    iput v4, v1, Lcom/google/android/gms/location/DetectedActivity;->A:I

    .line 886
    .line 887
    return-object v1

    .line 888
    :pswitch_3b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 889
    .line 890
    .line 891
    move-result v2

    .line 892
    const/4 v3, 0x0

    .line 893
    const/4 v4, 0x0

    .line 894
    move-object v6, v4

    .line 895
    move-object v9, v6

    .line 896
    const/4 v7, 0x0

    .line 897
    const/4 v8, 0x0

    .line 898
    const/4 v10, 0x0

    .line 899
    const/4 v11, 0x0

    .line 900
    const/4 v12, 0x0

    .line 901
    :goto_7
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 902
    .line 903
    .line 904
    move-result v3

    .line 905
    if-ge v3, v2, :cond_1b

    .line 906
    .line 907
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 908
    .line 909
    .line 910
    move-result v3

    .line 911
    int-to-char v4, v3

    .line 912
    packed-switch v4, :pswitch_data_3

    .line 913
    .line 914
    .line 915
    :pswitch_3c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 916
    .line 917
    .line 918
    goto :goto_7

    .line 919
    :pswitch_3d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 920
    .line 921
    .line 922
    move-result v12

    .line 923
    goto :goto_7

    .line 924
    :pswitch_3e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 925
    .line 926
    .line 927
    move-result v11

    .line 928
    goto :goto_7

    .line 929
    :pswitch_3f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 930
    .line 931
    .line 932
    move-result v10

    .line 933
    goto :goto_7

    .line 934
    :pswitch_40
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 935
    .line 936
    .line 937
    move-result-object v9

    .line 938
    goto :goto_7

    .line 939
    :pswitch_41
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 940
    .line 941
    .line 942
    move-result v8

    .line 943
    goto :goto_7

    .line 944
    :pswitch_42
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 945
    .line 946
    .line 947
    move-result v7

    .line 948
    goto :goto_7

    .line 949
    :pswitch_43
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 950
    .line 951
    .line 952
    move-result-object v6

    .line 953
    goto :goto_7

    .line 954
    :cond_1b
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 955
    .line 956
    .line 957
    new-instance v5, Lcom/google/android/gms/common/zzp;

    .line 958
    .line 959
    invoke-direct/range {v5 .. v12}, Lcom/google/android/gms/common/zzp;-><init>(Ljava/lang/String;ZZLandroid/os/IBinder;ZZZ)V

    .line 960
    .line 961
    .line 962
    return-object v5

    .line 963
    :pswitch_44
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 964
    .line 965
    .line 966
    move-result v2

    .line 967
    const/4 v3, 0x0

    .line 968
    move-object v4, v3

    .line 969
    :goto_8
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 970
    .line 971
    .line 972
    move-result v5

    .line 973
    if-ge v5, v2, :cond_1e

    .line 974
    .line 975
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 976
    .line 977
    .line 978
    move-result v5

    .line 979
    int-to-char v6, v5

    .line 980
    const/4 v7, 0x1

    .line 981
    if-eq v6, v7, :cond_1d

    .line 982
    .line 983
    const/4 v7, 0x2

    .line 984
    if-eq v6, v7, :cond_1c

    .line 985
    .line 986
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 987
    .line 988
    .line 989
    goto :goto_8

    .line 990
    :cond_1c
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 991
    .line 992
    .line 993
    move-result-object v4

    .line 994
    goto :goto_8

    .line 995
    :cond_1d
    sget-object v3, Lcom/google/android/gms/location/ActivityTransitionEvent;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 996
    .line 997
    invoke-static {v1, v5, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 998
    .line 999
    .line 1000
    move-result-object v3

    .line 1001
    goto :goto_8

    .line 1002
    :cond_1e
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1003
    .line 1004
    .line 1005
    new-instance v1, Lcom/google/android/gms/location/ActivityTransitionResult;

    .line 1006
    .line 1007
    invoke-direct {v1, v4, v3}, Lcom/google/android/gms/location/ActivityTransitionResult;-><init>(Landroid/os/Bundle;Ljava/util/ArrayList;)V

    .line 1008
    .line 1009
    .line 1010
    return-object v1

    .line 1011
    :pswitch_45
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1012
    .line 1013
    .line 1014
    move-result v2

    .line 1015
    const/4 v3, 0x0

    .line 1016
    move-object v4, v3

    .line 1017
    move-object v5, v4

    .line 1018
    move-object v6, v5

    .line 1019
    :goto_9
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1020
    .line 1021
    .line 1022
    move-result v7

    .line 1023
    if-ge v7, v2, :cond_23

    .line 1024
    .line 1025
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1026
    .line 1027
    .line 1028
    move-result v7

    .line 1029
    int-to-char v8, v7

    .line 1030
    const/4 v9, 0x1

    .line 1031
    if-eq v8, v9, :cond_22

    .line 1032
    .line 1033
    const/4 v9, 0x2

    .line 1034
    if-eq v8, v9, :cond_21

    .line 1035
    .line 1036
    const/4 v9, 0x3

    .line 1037
    if-eq v8, v9, :cond_20

    .line 1038
    .line 1039
    const/4 v9, 0x4

    .line 1040
    if-eq v8, v9, :cond_1f

    .line 1041
    .line 1042
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1043
    .line 1044
    .line 1045
    goto :goto_9

    .line 1046
    :cond_1f
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1047
    .line 1048
    .line 1049
    move-result-object v6

    .line 1050
    goto :goto_9

    .line 1051
    :cond_20
    sget-object v5, Lcom/google/android/gms/common/internal/ClientIdentity;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1052
    .line 1053
    invoke-static {v1, v7, v5}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1054
    .line 1055
    .line 1056
    move-result-object v5

    .line 1057
    goto :goto_9

    .line 1058
    :cond_21
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v4

    .line 1062
    goto :goto_9

    .line 1063
    :cond_22
    sget-object v3, Lcom/google/android/gms/location/ActivityTransition;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1064
    .line 1065
    invoke-static {v1, v7, v3}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->К(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 1066
    .line 1067
    .line 1068
    move-result-object v3

    .line 1069
    goto :goto_9

    .line 1070
    :cond_23
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1071
    .line 1072
    .line 1073
    new-instance v1, Lcom/google/android/gms/location/ActivityTransitionRequest;

    .line 1074
    .line 1075
    invoke-direct {v1, v3, v4, v5, v6}, Lcom/google/android/gms/location/ActivityTransitionRequest;-><init>(Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 1076
    .line 1077
    .line 1078
    return-object v1

    .line 1079
    :pswitch_46
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1080
    .line 1081
    .line 1082
    move-result v2

    .line 1083
    const/4 v3, 0x0

    .line 1084
    const/4 v4, 0x0

    .line 1085
    const-wide/16 v5, 0x0

    .line 1086
    .line 1087
    move-object v8, v4

    .line 1088
    move-object v9, v8

    .line 1089
    move-object v11, v9

    .line 1090
    move-object v13, v11

    .line 1091
    move-object/from16 v20, v13

    .line 1092
    .line 1093
    move-object/from16 v23, v20

    .line 1094
    .line 1095
    move-object/from16 v24, v23

    .line 1096
    .line 1097
    move-wide v15, v5

    .line 1098
    const/4 v10, 0x0

    .line 1099
    const/4 v12, 0x0

    .line 1100
    const/4 v14, 0x0

    .line 1101
    const/16 v17, 0x0

    .line 1102
    .line 1103
    const/16 v18, 0x0

    .line 1104
    .line 1105
    const/16 v19, 0x0

    .line 1106
    .line 1107
    const/16 v21, 0x0

    .line 1108
    .line 1109
    const/16 v22, 0x0

    .line 1110
    .line 1111
    const/16 v25, 0x0

    .line 1112
    .line 1113
    const/16 v26, 0x0

    .line 1114
    .line 1115
    :goto_a
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1116
    .line 1117
    .line 1118
    move-result v3

    .line 1119
    if-ge v3, v2, :cond_24

    .line 1120
    .line 1121
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1122
    .line 1123
    .line 1124
    move-result v3

    .line 1125
    int-to-char v4, v3

    .line 1126
    packed-switch v4, :pswitch_data_4

    .line 1127
    .line 1128
    .line 1129
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1130
    .line 1131
    .line 1132
    goto :goto_a

    .line 1133
    :pswitch_47
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1134
    .line 1135
    .line 1136
    move-result v3

    .line 1137
    move/from16 v26, v3

    .line 1138
    .line 1139
    goto :goto_a

    .line 1140
    :pswitch_48
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1141
    .line 1142
    .line 1143
    move-result v3

    .line 1144
    move/from16 v25, v3

    .line 1145
    .line 1146
    goto :goto_a

    .line 1147
    :pswitch_49
    sget-object v4, Lcom/google/android/gms/cast/framework/zzl;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1148
    .line 1149
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1150
    .line 1151
    .line 1152
    move-result-object v3

    .line 1153
    check-cast v3, Lcom/google/android/gms/cast/framework/zzl;

    .line 1154
    .line 1155
    move-object/from16 v24, v3

    .line 1156
    .line 1157
    goto :goto_a

    .line 1158
    :pswitch_4a
    sget-object v4, Lcom/google/android/gms/cast/framework/zzj;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1159
    .line 1160
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v3

    .line 1164
    check-cast v3, Lcom/google/android/gms/cast/framework/zzj;

    .line 1165
    .line 1166
    move-object/from16 v23, v3

    .line 1167
    .line 1168
    goto :goto_a

    .line 1169
    :pswitch_4b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1170
    .line 1171
    .line 1172
    move-result v3

    .line 1173
    move/from16 v22, v3

    .line 1174
    .line 1175
    goto :goto_a

    .line 1176
    :pswitch_4c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1177
    .line 1178
    .line 1179
    goto :goto_a

    .line 1180
    :pswitch_4d
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1181
    .line 1182
    .line 1183
    move-result v3

    .line 1184
    move/from16 v21, v3

    .line 1185
    .line 1186
    goto :goto_a

    .line 1187
    :pswitch_4e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v3

    .line 1191
    move-object/from16 v20, v3

    .line 1192
    .line 1193
    goto :goto_a

    .line 1194
    :pswitch_4f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1195
    .line 1196
    .line 1197
    move-result v3

    .line 1198
    move/from16 v19, v3

    .line 1199
    .line 1200
    goto :goto_a

    .line 1201
    :pswitch_50
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1202
    .line 1203
    .line 1204
    move-result v3

    .line 1205
    move/from16 v18, v3

    .line 1206
    .line 1207
    goto :goto_a

    .line 1208
    :pswitch_51
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1209
    .line 1210
    .line 1211
    move-result v3

    .line 1212
    move/from16 v17, v3

    .line 1213
    .line 1214
    goto :goto_a

    .line 1215
    :pswitch_52
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Р(ILandroid/os/Parcel;)D

    .line 1216
    .line 1217
    .line 1218
    move-result-wide v3

    .line 1219
    move-wide v15, v3

    .line 1220
    goto :goto_a

    .line 1221
    :pswitch_53
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1222
    .line 1223
    .line 1224
    move-result v3

    .line 1225
    move v14, v3

    .line 1226
    goto :goto_a

    .line 1227
    :pswitch_54
    sget-object v4, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1228
    .line 1229
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1230
    .line 1231
    .line 1232
    move-result-object v3

    .line 1233
    check-cast v3, Lcom/google/android/gms/cast/framework/media/CastMediaOptions;

    .line 1234
    .line 1235
    move-object v13, v3

    .line 1236
    goto :goto_a

    .line 1237
    :pswitch_55
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1238
    .line 1239
    .line 1240
    move-result v3

    .line 1241
    move v12, v3

    .line 1242
    goto :goto_a

    .line 1243
    :pswitch_56
    sget-object v4, Lcom/google/android/gms/cast/LaunchOptions;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1244
    .line 1245
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v3

    .line 1249
    check-cast v3, Lcom/google/android/gms/cast/LaunchOptions;

    .line 1250
    .line 1251
    move-object v11, v3

    .line 1252
    goto/16 :goto_a

    .line 1253
    .line 1254
    :pswitch_57
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1255
    .line 1256
    .line 1257
    move-result v3

    .line 1258
    move v10, v3

    .line 1259
    goto/16 :goto_a

    .line 1260
    .line 1261
    :pswitch_58
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->y(ILandroid/os/Parcel;)Ljava/util/ArrayList;

    .line 1262
    .line 1263
    .line 1264
    move-result-object v3

    .line 1265
    move-object v9, v3

    .line 1266
    goto/16 :goto_a

    .line 1267
    .line 1268
    :pswitch_59
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1269
    .line 1270
    .line 1271
    move-result-object v3

    .line 1272
    move-object v8, v3

    .line 1273
    goto/16 :goto_a

    .line 1274
    .line 1275
    :cond_24
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1276
    .line 1277
    .line 1278
    new-instance v7, Lcom/google/android/gms/cast/framework/CastOptions;

    .line 1279
    .line 1280
    invoke-direct/range {v7 .. v26}, Lcom/google/android/gms/cast/framework/CastOptions;-><init>(Ljava/lang/String;Ljava/util/ArrayList;ZLcom/google/android/gms/cast/LaunchOptions;ZLcom/google/android/gms/cast/framework/media/CastMediaOptions;ZDZZZLjava/util/ArrayList;ZZLcom/google/android/gms/cast/framework/zzj;Lcom/google/android/gms/cast/framework/zzl;ZZ)V

    .line 1281
    .line 1282
    .line 1283
    return-object v7

    .line 1284
    :pswitch_5a
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1285
    .line 1286
    .line 1287
    move-result v2

    .line 1288
    const/4 v3, 0x0

    .line 1289
    :goto_b
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1290
    .line 1291
    .line 1292
    move-result v4

    .line 1293
    if-ge v4, v2, :cond_26

    .line 1294
    .line 1295
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1296
    .line 1297
    .line 1298
    move-result v4

    .line 1299
    int-to-char v5, v4

    .line 1300
    const/4 v6, 0x2

    .line 1301
    if-eq v5, v6, :cond_25

    .line 1302
    .line 1303
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1304
    .line 1305
    .line 1306
    goto :goto_b

    .line 1307
    :cond_25
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1308
    .line 1309
    .line 1310
    move-result v3

    .line 1311
    goto :goto_b

    .line 1312
    :cond_26
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1313
    .line 1314
    .line 1315
    new-instance v1, Lcom/google/android/gms/cast/framework/zzl;

    .line 1316
    .line 1317
    invoke-direct {v1, v3}, Lcom/google/android/gms/cast/framework/zzl;-><init>(I)V

    .line 1318
    .line 1319
    .line 1320
    return-object v1

    .line 1321
    :pswitch_5b
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1322
    .line 1323
    .line 1324
    move-result v2

    .line 1325
    const/4 v3, 0x0

    .line 1326
    const-wide/16 v4, 0x0

    .line 1327
    .line 1328
    move-wide v5, v4

    .line 1329
    const/4 v4, 0x0

    .line 1330
    :goto_c
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1331
    .line 1332
    .line 1333
    move-result v7

    .line 1334
    if-ge v7, v2, :cond_2a

    .line 1335
    .line 1336
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1337
    .line 1338
    .line 1339
    move-result v7

    .line 1340
    int-to-char v8, v7

    .line 1341
    const/4 v9, 0x1

    .line 1342
    if-eq v8, v9, :cond_29

    .line 1343
    .line 1344
    const/4 v9, 0x2

    .line 1345
    if-eq v8, v9, :cond_28

    .line 1346
    .line 1347
    const/4 v9, 0x3

    .line 1348
    if-eq v8, v9, :cond_27

    .line 1349
    .line 1350
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1351
    .line 1352
    .line 1353
    goto :goto_c

    .line 1354
    :cond_27
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->О(ILandroid/os/Parcel;)J

    .line 1355
    .line 1356
    .line 1357
    move-result-wide v5

    .line 1358
    goto :goto_c

    .line 1359
    :cond_28
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1360
    .line 1361
    .line 1362
    move-result v4

    .line 1363
    goto :goto_c

    .line 1364
    :cond_29
    invoke-static {v7, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1365
    .line 1366
    .line 1367
    move-result v3

    .line 1368
    goto :goto_c

    .line 1369
    :cond_2a
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1370
    .line 1371
    .line 1372
    new-instance v1, Lcom/google/android/gms/location/ActivityTransitionEvent;

    .line 1373
    .line 1374
    invoke-direct {v1, v3, v5, v6, v4}, Lcom/google/android/gms/location/ActivityTransitionEvent;-><init>(IJI)V

    .line 1375
    .line 1376
    .line 1377
    return-object v1

    .line 1378
    :pswitch_5c
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1379
    .line 1380
    .line 1381
    move-result v2

    .line 1382
    const/4 v3, 0x1

    .line 1383
    const/4 v4, 0x0

    .line 1384
    move-object v5, v4

    .line 1385
    move-object v6, v5

    .line 1386
    const/4 v7, 0x1

    .line 1387
    :goto_d
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1388
    .line 1389
    .line 1390
    move-result v8

    .line 1391
    if-ge v8, v2, :cond_2f

    .line 1392
    .line 1393
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1394
    .line 1395
    .line 1396
    move-result v8

    .line 1397
    int-to-char v9, v8

    .line 1398
    if-eq v9, v3, :cond_2e

    .line 1399
    .line 1400
    const/4 v10, 0x2

    .line 1401
    if-eq v9, v10, :cond_2d

    .line 1402
    .line 1403
    const/4 v10, 0x3

    .line 1404
    if-eq v9, v10, :cond_2c

    .line 1405
    .line 1406
    const/4 v10, 0x4

    .line 1407
    if-eq v9, v10, :cond_2b

    .line 1408
    .line 1409
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1410
    .line 1411
    .line 1412
    goto :goto_d

    .line 1413
    :cond_2b
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1414
    .line 1415
    .line 1416
    move-result-object v6

    .line 1417
    goto :goto_d

    .line 1418
    :cond_2c
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1419
    .line 1420
    .line 1421
    move-result-object v5

    .line 1422
    goto :goto_d

    .line 1423
    :cond_2d
    sget-object v4, Lcom/google/android/gms/internal/location/zzj;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1424
    .line 1425
    invoke-static {v1, v8, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1426
    .line 1427
    .line 1428
    move-result-object v4

    .line 1429
    check-cast v4, Lcom/google/android/gms/internal/location/zzj;

    .line 1430
    .line 1431
    goto :goto_d

    .line 1432
    :cond_2e
    invoke-static {v8, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1433
    .line 1434
    .line 1435
    move-result v7

    .line 1436
    goto :goto_d

    .line 1437
    :cond_2f
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1438
    .line 1439
    .line 1440
    new-instance v1, Lcom/google/android/gms/internal/location/zzl;

    .line 1441
    .line 1442
    invoke-direct {v1, v7, v4, v5, v6}, Lcom/google/android/gms/internal/location/zzl;-><init>(ILcom/google/android/gms/internal/location/zzj;Landroid/os/IBinder;Landroid/os/IBinder;)V

    .line 1443
    .line 1444
    .line 1445
    return-object v1

    .line 1446
    :pswitch_5d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1447
    .line 1448
    .line 1449
    move-result v2

    .line 1450
    new-instance v3, Landroid/os/Bundle;

    .line 1451
    .line 1452
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 1453
    .line 1454
    .line 1455
    sget-object v4, Lcom/google/android/gms/common/internal/GetServiceRequest;->o:[Lcom/google/android/gms/common/api/Scope;

    .line 1456
    .line 1457
    const/4 v5, 0x0

    .line 1458
    const/4 v6, 0x0

    .line 1459
    sget-object v7, Lcom/google/android/gms/common/internal/GetServiceRequest;->C:[Lcom/google/android/gms/common/Feature;

    .line 1460
    .line 1461
    move-object v15, v3

    .line 1462
    move-object v14, v4

    .line 1463
    move-object v12, v5

    .line 1464
    move-object v13, v12

    .line 1465
    move-object/from16 v16, v13

    .line 1466
    .line 1467
    move-object/from16 v22, v16

    .line 1468
    .line 1469
    move-object/from16 v17, v7

    .line 1470
    .line 1471
    move-object/from16 v18, v17

    .line 1472
    .line 1473
    const/4 v9, 0x0

    .line 1474
    const/4 v10, 0x0

    .line 1475
    const/4 v11, 0x0

    .line 1476
    const/16 v19, 0x0

    .line 1477
    .line 1478
    const/16 v20, 0x0

    .line 1479
    .line 1480
    const/16 v21, 0x0

    .line 1481
    .line 1482
    :goto_e
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1483
    .line 1484
    .line 1485
    move-result v3

    .line 1486
    if-ge v3, v2, :cond_30

    .line 1487
    .line 1488
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1489
    .line 1490
    .line 1491
    move-result v3

    .line 1492
    int-to-char v4, v3

    .line 1493
    packed-switch v4, :pswitch_data_5

    .line 1494
    .line 1495
    .line 1496
    :pswitch_5e
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1497
    .line 1498
    .line 1499
    goto :goto_e

    .line 1500
    :pswitch_5f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v22

    .line 1504
    goto :goto_e

    .line 1505
    :pswitch_60
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1506
    .line 1507
    .line 1508
    move-result v21

    .line 1509
    goto :goto_e

    .line 1510
    :pswitch_61
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1511
    .line 1512
    .line 1513
    move-result v20

    .line 1514
    goto :goto_e

    .line 1515
    :pswitch_62
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1516
    .line 1517
    .line 1518
    move-result v19

    .line 1519
    goto :goto_e

    .line 1520
    :pswitch_63
    sget-object v4, Lcom/google/android/gms/common/Feature;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1521
    .line 1522
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1523
    .line 1524
    .line 1525
    move-result-object v3

    .line 1526
    move-object/from16 v18, v3

    .line 1527
    .line 1528
    check-cast v18, [Lcom/google/android/gms/common/Feature;

    .line 1529
    .line 1530
    goto :goto_e

    .line 1531
    :pswitch_64
    sget-object v4, Lcom/google/android/gms/common/Feature;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1532
    .line 1533
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1534
    .line 1535
    .line 1536
    move-result-object v3

    .line 1537
    move-object/from16 v17, v3

    .line 1538
    .line 1539
    check-cast v17, [Lcom/google/android/gms/common/Feature;

    .line 1540
    .line 1541
    goto :goto_e

    .line 1542
    :pswitch_65
    sget-object v4, Landroid/accounts/Account;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1543
    .line 1544
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1545
    .line 1546
    .line 1547
    move-result-object v3

    .line 1548
    move-object/from16 v16, v3

    .line 1549
    .line 1550
    check-cast v16, Landroid/accounts/Account;

    .line 1551
    .line 1552
    goto :goto_e

    .line 1553
    :pswitch_66
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->B(ILandroid/os/Parcel;)Landroid/os/Bundle;

    .line 1554
    .line 1555
    .line 1556
    move-result-object v15

    .line 1557
    goto :goto_e

    .line 1558
    :pswitch_67
    sget-object v4, Lcom/google/android/gms/common/api/Scope;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1559
    .line 1560
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->у(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)[Ljava/lang/Object;

    .line 1561
    .line 1562
    .line 1563
    move-result-object v3

    .line 1564
    move-object v14, v3

    .line 1565
    check-cast v14, [Lcom/google/android/gms/common/api/Scope;

    .line 1566
    .line 1567
    goto :goto_e

    .line 1568
    :pswitch_68
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->р(ILandroid/os/Parcel;)Landroid/os/IBinder;

    .line 1569
    .line 1570
    .line 1571
    move-result-object v13

    .line 1572
    goto :goto_e

    .line 1573
    :pswitch_69
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->X(ILandroid/os/Parcel;)Ljava/lang/String;

    .line 1574
    .line 1575
    .line 1576
    move-result-object v12

    .line 1577
    goto :goto_e

    .line 1578
    :pswitch_6a
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1579
    .line 1580
    .line 1581
    move-result v11

    .line 1582
    goto :goto_e

    .line 1583
    :pswitch_6b
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1584
    .line 1585
    .line 1586
    move-result v10

    .line 1587
    goto :goto_e

    .line 1588
    :pswitch_6c
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1589
    .line 1590
    .line 1591
    move-result v9

    .line 1592
    goto :goto_e

    .line 1593
    :cond_30
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1594
    .line 1595
    .line 1596
    new-instance v8, Lcom/google/android/gms/common/internal/GetServiceRequest;

    .line 1597
    .line 1598
    invoke-direct/range {v8 .. v22}, Lcom/google/android/gms/common/internal/GetServiceRequest;-><init>(IIILjava/lang/String;Landroid/os/IBinder;[Lcom/google/android/gms/common/api/Scope;Landroid/os/Bundle;Landroid/accounts/Account;[Lcom/google/android/gms/common/Feature;[Lcom/google/android/gms/common/Feature;ZIZLjava/lang/String;)V

    .line 1599
    .line 1600
    .line 1601
    return-object v8

    .line 1602
    :pswitch_6d
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1603
    .line 1604
    .line 1605
    move-result v2

    .line 1606
    const/4 v3, 0x0

    .line 1607
    const/4 v4, 0x0

    .line 1608
    :goto_f
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1609
    .line 1610
    .line 1611
    move-result v5

    .line 1612
    if-ge v5, v2, :cond_33

    .line 1613
    .line 1614
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1615
    .line 1616
    .line 1617
    move-result v5

    .line 1618
    int-to-char v6, v5

    .line 1619
    const/4 v7, 0x1

    .line 1620
    if-eq v6, v7, :cond_32

    .line 1621
    .line 1622
    const/4 v7, 0x2

    .line 1623
    if-eq v6, v7, :cond_31

    .line 1624
    .line 1625
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1626
    .line 1627
    .line 1628
    goto :goto_f

    .line 1629
    :cond_31
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1630
    .line 1631
    .line 1632
    move-result v4

    .line 1633
    goto :goto_f

    .line 1634
    :cond_32
    invoke-static {v5, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1635
    .line 1636
    .line 1637
    move-result v3

    .line 1638
    goto :goto_f

    .line 1639
    :cond_33
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1640
    .line 1641
    .line 1642
    new-instance v1, Lcom/google/android/gms/location/ActivityTransition;

    .line 1643
    .line 1644
    invoke-direct {v1, v3, v4}, Lcom/google/android/gms/location/ActivityTransition;-><init>(II)V

    .line 1645
    .line 1646
    .line 1647
    return-object v1

    .line 1648
    :pswitch_6e
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1649
    .line 1650
    .line 1651
    move-result v2

    .line 1652
    const/4 v3, 0x0

    .line 1653
    const/4 v4, 0x0

    .line 1654
    move-object v6, v3

    .line 1655
    move-object v9, v6

    .line 1656
    move-object v11, v9

    .line 1657
    const/4 v7, 0x0

    .line 1658
    const/4 v8, 0x0

    .line 1659
    const/4 v10, 0x0

    .line 1660
    :goto_10
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1661
    .line 1662
    .line 1663
    move-result v3

    .line 1664
    if-ge v3, v2, :cond_34

    .line 1665
    .line 1666
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1667
    .line 1668
    .line 1669
    move-result v3

    .line 1670
    int-to-char v4, v3

    .line 1671
    packed-switch v4, :pswitch_data_6

    .line 1672
    .line 1673
    .line 1674
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1675
    .line 1676
    .line 1677
    goto :goto_10

    .line 1678
    :pswitch_6f
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->A(ILandroid/os/Parcel;)[I

    .line 1679
    .line 1680
    .line 1681
    move-result-object v11

    .line 1682
    goto :goto_10

    .line 1683
    :pswitch_70
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->p(ILandroid/os/Parcel;)I

    .line 1684
    .line 1685
    .line 1686
    move-result v10

    .line 1687
    goto :goto_10

    .line 1688
    :pswitch_71
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->A(ILandroid/os/Parcel;)[I

    .line 1689
    .line 1690
    .line 1691
    move-result-object v9

    .line 1692
    goto :goto_10

    .line 1693
    :pswitch_72
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1694
    .line 1695
    .line 1696
    move-result v8

    .line 1697
    goto :goto_10

    .line 1698
    :pswitch_73
    invoke-static {v3, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1699
    .line 1700
    .line 1701
    move-result v7

    .line 1702
    goto :goto_10

    .line 1703
    :pswitch_74
    sget-object v4, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 1704
    .line 1705
    invoke-static {v1, v3, v4}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Х(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v3

    .line 1709
    move-object v6, v3

    .line 1710
    check-cast v6, Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;

    .line 1711
    .line 1712
    goto :goto_10

    .line 1713
    :cond_34
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1714
    .line 1715
    .line 1716
    new-instance v5, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 1717
    .line 1718
    invoke-direct/range {v5 .. v11}, Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;-><init>(Lcom/google/android/gms/common/internal/RootTelemetryConfiguration;ZZ[II[I)V

    .line 1719
    .line 1720
    .line 1721
    return-object v5

    .line 1722
    :pswitch_75
    invoke-static {v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->o(Landroid/os/Parcel;)I

    .line 1723
    .line 1724
    .line 1725
    move-result v2

    .line 1726
    const/4 v3, 0x0

    .line 1727
    :goto_11
    invoke-virtual {v1}, Landroid/os/Parcel;->dataPosition()I

    .line 1728
    .line 1729
    .line 1730
    move-result v4

    .line 1731
    if-ge v4, v2, :cond_36

    .line 1732
    .line 1733
    invoke-virtual {v1}, Landroid/os/Parcel;->readInt()I

    .line 1734
    .line 1735
    .line 1736
    move-result v4

    .line 1737
    int-to-char v5, v4

    .line 1738
    const/4 v6, 0x2

    .line 1739
    if-eq v5, v6, :cond_35

    .line 1740
    .line 1741
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->о(ILandroid/os/Parcel;)V

    .line 1742
    .line 1743
    .line 1744
    goto :goto_11

    .line 1745
    :cond_35
    invoke-static {v4, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->Н(ILandroid/os/Parcel;)Z

    .line 1746
    .line 1747
    .line 1748
    move-result v3

    .line 1749
    goto :goto_11

    .line 1750
    :cond_36
    invoke-static {v2, v1}, Lcom/google/android/gms/common/internal/safeparcel/SafeParcelReader;->K(ILandroid/os/Parcel;)V

    .line 1751
    .line 1752
    .line 1753
    new-instance v1, Lcom/google/android/gms/cast/framework/zzj;

    .line 1754
    .line 1755
    invoke-direct {v1, v3}, Lcom/google/android/gms/cast/framework/zzj;-><init>(Z)V

    .line 1756
    .line 1757
    .line 1758
    return-object v1

    .line 1759
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_75
        :pswitch_6e
        :pswitch_6d
        :pswitch_5d
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
    .end packed-switch

    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    :pswitch_data_1
    .packed-switch 0x2
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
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
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    :pswitch_data_2
    .packed-switch 0x2
        :pswitch_38
        :pswitch_37
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
    .end packed-switch

    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    :pswitch_data_3
    .packed-switch 0x1
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3c
        :pswitch_3d
    .end packed-switch

    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    :pswitch_data_4
    .packed-switch 0x2
        :pswitch_59
        :pswitch_58
        :pswitch_57
        :pswitch_56
        :pswitch_55
        :pswitch_54
        :pswitch_53
        :pswitch_52
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
    .end packed-switch

    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    :pswitch_data_5
    .packed-switch 0x1
        :pswitch_6c
        :pswitch_6b
        :pswitch_6a
        :pswitch_69
        :pswitch_68
        :pswitch_67
        :pswitch_66
        :pswitch_65
        :pswitch_5e
        :pswitch_64
        :pswitch_63
        :pswitch_62
        :pswitch_61
        :pswitch_60
        :pswitch_5f
    .end packed-switch

    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    :pswitch_data_6
    .packed-switch 0x1
        :pswitch_74
        :pswitch_73
        :pswitch_72
        :pswitch_71
        :pswitch_70
        :pswitch_6f
    .end packed-switch
.end method

.method public final synthetic newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/jp2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/media/NotificationOptions;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lcom/google/android/gms/common/zzt;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lcom/google/android/gms/location/zzs;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/media/NotificationAction;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lcom/google/android/gms/cast/CastDevice;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lcom/google/android/gms/common/zzr;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lcom/google/android/gms/location/DetectedActivity;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lcom/google/android/gms/common/zzp;

    .line 28
    .line 29
    return-object p1

    .line 30
    :pswitch_7
    new-array p1, p1, [Lcom/google/android/gms/location/ActivityTransitionResult;

    .line 31
    .line 32
    return-object p1

    .line 33
    :pswitch_8
    new-array p1, p1, [Lcom/google/android/gms/location/ActivityTransitionRequest;

    .line 34
    .line 35
    return-object p1

    .line 36
    :pswitch_9
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/CastOptions;

    .line 37
    .line 38
    return-object p1

    .line 39
    :pswitch_a
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/zzl;

    .line 40
    .line 41
    return-object p1

    .line 42
    :pswitch_b
    new-array p1, p1, [Lcom/google/android/gms/location/ActivityTransitionEvent;

    .line 43
    .line 44
    return-object p1

    .line 45
    :pswitch_c
    new-array p1, p1, [Lcom/google/android/gms/internal/location/zzl;

    .line 46
    .line 47
    return-object p1

    .line 48
    :pswitch_d
    new-array p1, p1, [Lcom/google/android/gms/common/internal/GetServiceRequest;

    .line 49
    .line 50
    return-object p1

    .line 51
    :pswitch_e
    new-array p1, p1, [Lcom/google/android/gms/location/ActivityTransition;

    .line 52
    .line 53
    return-object p1

    .line 54
    :pswitch_f
    new-array p1, p1, [Lcom/google/android/gms/common/internal/ConnectionTelemetryConfiguration;

    .line 55
    .line 56
    return-object p1

    .line 57
    :pswitch_10
    new-array p1, p1, [Lcom/google/android/gms/cast/framework/zzj;

    .line 58
    .line 59
    return-object p1

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
