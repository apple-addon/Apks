package Sb;

import S.C2062f1;
import S.InterfaceC2050b1;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2293u1 {

    /* JADX INFO: renamed from: Sb.u1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Integer f20492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f20493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p140g8.a f20494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f20495d;

        public a(Integer num, long j10, p140g8.a aVar, String str) {
            this.f20492a = num;
            this.f20493b = j10;
            this.f20494c = aVar;
            this.f20495d = str;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2050b1 Button = interfaceC2050b1;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(775478015);
                Integer num2 = this.f20492a;
                if (num2 != null) {
                    p446w0.R1.c(p411u1.f.b(num2.intValue(), interfaceC6988n2, 6), null, null, this.f20493b, interfaceC6988n2, 48, 4);
                }
                interfaceC6988n2.J();
                O0.i iVarJ = S.O0.j(O0.i.a.f14365a, C2300v1.f20510b, 0.0f, 0.0f, 0.0f, 14);
                p507z1.X xD = this.f20494c.d(interfaceC6988n2);
                p446w0.S5.b(this.f20495d, iVarJ, 0L, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 48, 0, 130044);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:106:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x0154  */
    /* JADX WARN: Code duplicated, block: B:111:0x0163  */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:118:0x020c  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:86:0x0107  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123 A[PHI: r2 r5 r6 r8 r11
      0x0123: PHI (r2v26 int) = (r2v17 int), (r2v29 int), (r2v30 int) binds: [B:110:0x0161, B:96:0x011f, B:97:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r5v9 java.lang.Integer) = (r5v3 java.lang.Integer), (r5v2 java.lang.Integer), (r5v2 java.lang.Integer) binds: [B:110:0x0161, B:96:0x011f, B:97:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r6v10 long) = (r6v7 long), (r6v6 long), (r6v6 long) binds: [B:110:0x0161, B:96:0x011f, B:97:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r8v11 long) = (r8v4 long), (r8v3 long), (r8v3 long) binds: [B:110:0x0161, B:96:0x011f, B:97:0x0121] A[DONT_GENERATE, DONT_INLINE]
      0x0123: PHI (r11v11 g8.a) = (r11v4 g8.a), (r11v3 g8.a), (r11v3 g8.a) binds: [B:110:0x0161, B:96:0x011f, B:97:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:99:0x012c A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x00f5, please report this as an issue */
    public static final void a(final String text, final p308oi.a<Unit> onClick, final O0.i iVar, Integer num, long j10, long j11, p140g8.a aVar, boolean z10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        Integer num2;
        long j12;
        long j13;
        p140g8.a aVar2;
        int i13;
        boolean z11;
        int i14;
        int i15;
        Integer num3;
        long j14;
        long j15;
        p140g8.a aVar3;
        boolean z12;
        C6994q c6994q;
        final boolean z13;
        final long j16;
        final long j17;
        final Integer num4;
        final p140g8.a aVar4;
        p506z0.S0 s0A0;
        int i16;
        int i17;
        kotlin.jvm.internal.l.g(text, "text");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1584878226);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onClick) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        int i18 = i11 & 8;
        if (i18 == 0) {
            if ((i10 & 3072) == 0) {
                num2 = num;
                i12 |= c6994qI.O(num2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    j12 = j10;
                    if (c6994qI.f(j12)) {
                        i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i12 |= i17;
                } else {
                    j12 = j10;
                }
                i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                i12 |= i17;
            } else {
                j12 = j10;
            }
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    j13 = j11;
                    if (c6994qI.f(j13)) {
                        i16 = 131072;
                    }
                    i12 |= i16;
                } else {
                    j13 = j11;
                }
                i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i12 |= i16;
            } else {
                j13 = j11;
            }
            if ((1572864 & i10) == 0) {
                if ((i11 & 64) == 0) {
                    aVar2 = aVar;
                    int i19 = c6994qI.C(aVar2) ? 1048576 : 524288;
                    i12 |= i19;
                } else {
                    aVar2 = aVar;
                }
                i12 |= i19;
            } else {
                aVar2 = aVar;
            }
            i13 = i11 & 128;
            if (i13 != 0) {
                i12 |= 12582912;
                z11 = z10;
            } else {
                z11 = z10;
                if ((i10 & 12582912) == 0) {
                    if (c6994qI.c(z11)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i12 |= i14;
                }
            }
            if ((i12 & 4793491) == 4793490 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if (i18 != 0) {
                        num2 = null;
                    }
                    if ((i11 & 16) != 0) {
                        j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                        aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        num3 = num2;
                        j14 = j12;
                        j15 = j13;
                        aVar3 = aVar2;
                        z12 = true;
                    }
                    c6994qI.Z();
                    O0.i iVarH = C2062f1.h(iVar, C2300v1.f20509a, 0.0f, 2);
                    c6994qI.P(-666942618);
                    K.M mB = z12 ? Bd.c.b(((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35629P, E1.M.f(c6994qI, R.dimen.widget_border_stroke_width)) : null;
                    c6994qI.Y(false);
                    Integer num5 = num3;
                    p140g8.a aVar5 = aVar3;
                    long j18 = j14;
                    p446w0.L.a(onClick, iVarH, false, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k, p446w0.C.a(j15, j14, 0L, 0L, c6994qI, 12), null, mB, S.O0.a(E1.M.f(c6994qI, R.dimen.smaller_margin_8), 2), null, H0.i.c(-1239145310, true, new a(num5, j18, aVar5, text), c6994qI), c6994qI, ((i15 >> 3) & 14) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, BR.minHeightCollapsingToolbar);
                    c6994q = c6994qI;
                    z13 = z12;
                    j16 = j15;
                    j17 = j18;
                    num4 = num5;
                    aVar4 = aVar5;
                } else {
                    c6994qI.I();
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                    }
                }
                i15 = i12;
                z12 = z11;
                num3 = num2;
                j14 = j12;
                j15 = j13;
                aVar3 = aVar2;
                c6994qI.Z();
                O0.i iVarH2 = C2062f1.h(iVar, C2300v1.f20509a, 0.0f, 2);
                c6994qI.P(-666942618);
                if (z12) {
                }
                c6994qI.Y(false);
                Integer num6 = num3;
                p140g8.a aVar6 = aVar3;
                long j19 = j14;
                p446w0.L.a(onClick, iVarH2, false, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k, p446w0.C.a(j15, j14, 0L, 0L, c6994qI, 12), null, mB, S.O0.a(E1.M.f(c6994qI, R.dimen.smaller_margin_8), 2), null, H0.i.c(-1239145310, true, new a(num6, j19, aVar6, text), c6994qI), c6994qI, ((i15 >> 3) & 14) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, BR.minHeightCollapsingToolbar);
                c6994q = c6994qI;
                z13 = z12;
                j16 = j15;
                j17 = j19;
                num4 = num6;
                aVar4 = aVar6;
            } else {
                c6994qI.I();
                num4 = num2;
                j17 = j12;
                j16 = j13;
                aVar4 = aVar2;
                c6994q = c6994qI;
                z13 = z11;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.t1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        boolean z14 = z13;
                        C2293u1.a(text, onClick, iVar, num4, j17, j16, aVar4, z14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        num2 = num;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                j12 = j10;
                if (c6994qI.f(j12)) {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i12 |= i17;
            } else {
                j12 = j10;
            }
            i17 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            i12 |= i17;
        } else {
            j12 = j10;
        }
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                j13 = j11;
                if (c6994qI.f(j13)) {
                    i16 = 131072;
                }
                i12 |= i16;
            } else {
                j13 = j11;
            }
            i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i12 |= i16;
        } else {
            j13 = j11;
        }
        if ((1572864 & i10) == 0) {
            if ((i11 & 64) == 0) {
                aVar2 = aVar;
                if (c6994qI.C(aVar2)) {
                }
                i12 |= i19;
            } else {
                aVar2 = aVar;
            }
            i12 |= i19;
        } else {
            aVar2 = aVar;
        }
        i13 = i11 & 128;
        if (i13 != 0) {
            i12 |= 12582912;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i10 & 12582912) == 0) {
                if (c6994qI.c(z11)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i12 |= i14;
            }
        }
        if ((i12 & 4793491) == 4793490) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    num2 = null;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
                if (i13 != 0) {
                    i15 = i12;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                    z12 = true;
                } else {
                    i15 = i12;
                    z12 = z11;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                }
            } else {
                if (i18 != 0) {
                    num2 = null;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
                if (i13 != 0) {
                    i15 = i12;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                    z12 = true;
                } else {
                    i15 = i12;
                    z12 = z11;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                }
            }
            c6994qI.Z();
            O0.i iVarH3 = C2062f1.h(iVar, C2300v1.f20509a, 0.0f, 2);
            c6994qI.P(-666942618);
            if (z12) {
            }
            c6994qI.Y(false);
            Integer num7 = num3;
            p140g8.a aVar7 = aVar3;
            long j110 = j14;
            p446w0.L.a(onClick, iVarH3, false, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k, p446w0.C.a(j15, j14, 0L, 0L, c6994qI, 12), null, mB, S.O0.a(E1.M.f(c6994qI, R.dimen.smaller_margin_8), 2), null, H0.i.c(-1239145310, true, new a(num7, j110, aVar7, text), c6994qI), c6994qI, ((i15 >> 3) & 14) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, BR.minHeightCollapsingToolbar);
            c6994q = c6994qI;
            z13 = z12;
            j16 = j15;
            j17 = j110;
            num4 = num7;
            aVar4 = aVar7;
        } else {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    num2 = null;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
                if (i13 != 0) {
                    i15 = i12;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                    z12 = true;
                } else {
                    i15 = i12;
                    z12 = z11;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                }
            } else {
                if (i18 != 0) {
                    num2 = null;
                }
                if ((i11 & 16) != 0) {
                    j12 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z;
                    i12 &= -57345;
                }
                if ((i11 & 32) != 0) {
                    j13 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35665x;
                    i12 &= -458753;
                }
                if ((i11 & 64) != 0) {
                    i12 &= -3670017;
                    aVar2 = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35717u;
                }
                if (i13 != 0) {
                    i15 = i12;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                    z12 = true;
                } else {
                    i15 = i12;
                    z12 = z11;
                    num3 = num2;
                    j14 = j12;
                    j15 = j13;
                    aVar3 = aVar2;
                }
            }
            c6994qI.Z();
            O0.i iVarH4 = C2062f1.h(iVar, C2300v1.f20509a, 0.0f, 2);
            c6994qI.P(-666942618);
            if (z12) {
            }
            c6994qI.Y(false);
            Integer num8 = num3;
            p140g8.a aVar8 = aVar3;
            long j111 = j14;
            p446w0.L.a(onClick, iVarH4, false, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35686k, p446w0.C.a(j15, j14, 0L, 0L, c6994qI, 12), null, mB, S.O0.a(E1.M.f(c6994qI, R.dimen.smaller_margin_8), 2), null, H0.i.c(-1239145310, true, new a(num8, j111, aVar8, text), c6994qI), c6994qI, ((i15 >> 3) & 14) | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, BR.minHeightCollapsingToolbar);
            c6994q = c6994qI;
            z13 = z12;
            j16 = j15;
            j17 = j111;
            num4 = num8;
            aVar4 = aVar8;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.t1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    boolean z14 = z13;
                    C2293u1.a(text, onClick, iVar, num4, j17, j16, aVar4, z14, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
