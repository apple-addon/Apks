package p322pc;

import Nj.G;
import O1.f;
import X2.C2699a;
import X2.C2703e;
import X2.D;
import X2.E;
import X2.InterfaceC2702d;
import X2.j;
import X2.s;
import Z2.H;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.t;
import p150gi.e;
import p150gi.i;
import p254m3.d;
import p263mc.F;
import p263mc.InterfaceC5482a;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.widget.composables.ImageViewKt$ImageView$2$1", f = "ImageView.kt", l = {141, BR.frequencyTxt}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC7000t0 f68364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f68365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f68366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Context f68367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f68368e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f68369f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f68370g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Bitmap> f68371h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Context context, float f10, float f11, int i10, InterfaceC7000t0<Bitmap> interfaceC7000t0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f68366c = str;
            this.f68367d = context;
            this.f68368e = f10;
            this.f68369f = f11;
            this.f68370g = i10;
            this.f68371h = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f68366c, this.f68367d, this.f68368e, this.f68369f, this.f68370g, this.f68371h, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005c  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
        
            if (r13 == r0) goto L24;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f68365b
                r2 = 2
                r3 = 1
                z0.t0<android.graphics.Bitmap> r4 = r12.f68371h
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                z0.t0 r4 = r12.f68364a
                p020ai.r.b(r13)
                goto L73
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1c:
                z0.t0 r1 = r12.f68364a
                p020ai.r.b(r13)
                r10 = r12
                goto L4f
            L23:
                p020ai.r.b(r13)
                r13 = 0
                r4.setValue(r13)
                java.lang.String r13 = r12.f68366c
                if (r13 == 0) goto L34
                int r13 = r13.length()
                if (r13 != 0) goto L36
            L34:
                r10 = r12
                goto L54
            L36:
                mc.O r5 = p263mc.O.f65263a
                r12.f68364a = r4
                r12.f68365b = r3
                float r9 = r12.f68369f
                r11 = 16
                android.content.Context r6 = r12.f68367d
                float r7 = r12.f68368e
                java.lang.String r8 = r12.f68366c
                r10 = r12
                java.lang.Object r13 = p263mc.O.n(r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L4e
                goto L72
            L4e:
                r1 = r4
            L4f:
                android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
                r1.setValue(r13)
            L54:
                java.lang.Object r12 = r4.getValue()
                android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
                if (r12 != 0) goto L78
                mc.O r5 = p263mc.O.f65263a
                r10.f68364a = r4
                r10.f68365b = r2
                int r8 = r10.f68370g
                float r9 = r10.f68369f
                android.content.Context r6 = r10.f68367d
                float r7 = r10.f68368e
                r11 = r10
                r10 = 0
                java.lang.Object r13 = r5.o(r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L73
            L72:
                return r0
            L73:
                android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
                r4.setValue(r13)
            L78:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: pc.I.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f68372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f68373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f68374c;

        public b(float f10, E e10, String str) {
            this.f68372a = f10;
            this.f68373b = e10;
            this.f68374c = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                D.a(this.f68373b, this.f68374c, H.a(B.a(B.c(s.a.f25535a)), this.f68372a), 0, null, interfaceC6988n2, 0, 16);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f68375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E f68376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f68377c;

        public c(float f10, E e10, String str) {
            this.f68375a = f10;
            this.f68376b = e10;
            this.f68377c = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                D.a(this.f68376b, this.f68377c, B.e(s.a.f25535a, this.f68375a), 0, null, interfaceC6988n2, 0, 24);
            }
            return Unit.f62964a;
        }
    }

    public static final void a(float f10, final InterfaceC5482a entity, InterfaceC6988n interfaceC6988n, final int i10) {
        f fVar;
        final float f11;
        l.g(entity, "entity");
        C6994q c6994qI = interfaceC6988n.i(-1089004097);
        int i11 = (c6994qI.d(f10) ? 4 : 2) | i10 | (c6994qI.O(entity) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            f11 = f10;
        } else {
            if ((entity instanceof F) && ((F) entity).f65217d.getContentType() == 6) {
                float f12 = 2;
                fVar = new f((f10 - ((Build.VERSION.SDK_INT > 30 ? p302oc.b.f67306B : 0) * f12)) / f12);
            } else {
                fVar = null;
            }
            f11 = f10;
            b(null, f11, entity.getArtworkUrl(), d(entity), fVar, null, c6994qI, (i11 << 3) & 112, 33);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(f11, entity, i10) { // from class: pc.H

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f68362a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC5482a f68363b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    I.a(this.f68362a, this.f68363b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x0116  */
    /* JADX WARN: Code duplicated, block: B:84:0x012c  */
    /* JADX WARN: Code duplicated, block: B:85:0x012e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0136 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0141  */
    /* JADX WARN: Code duplicated, block: B:94:0x016a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0170  */
    /* JADX WARN: Code duplicated, block: B:97:0x0177  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b4  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(s sVar, final float f10, final String str, int i10, final f fVar, String str2, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        s sVar2;
        int i13;
        String str3;
        s sVar3;
        Context context;
        boolean z10;
        float f11;
        float f12;
        float fA;
        float f13;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        InterfaceC7000t0 interfaceC7000t0;
        float f14;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objA2;
        float f15;
        float f16;
        InterfaceC7000t0 interfaceC7000t1;
        final int i14;
        Bitmap bitmap;
        E c2699a;
        C6994q c6994q;
        final s sVar4;
        final String str4;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(326803023);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
            sVar2 = sVar;
        } else if ((i11 & 6) == 0) {
            sVar2 = sVar;
            i13 = (c6994qI.O(sVar2) ? 4 : 2) | i11;
        } else {
            sVar2 = sVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.d(f10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c6994qI.O(fVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        int i16 = i12 & 32;
        if (i16 == 0) {
            if ((196608 & i11) == 0) {
                str3 = str2;
                i13 |= c6994qI.O(str3) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((74899 & i13) == 74898 || !c6994qI.j()) {
                if (i15 != 0) {
                    sVar3 = s.a.f25535a;
                } else {
                    sVar3 = sVar2;
                }
                if (i16 != 0) {
                    str3 = null;
                }
                context = (Context) c6994qI.y(j.f25517b);
                if (Build.VERSION.SDK_INT > 30) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    f11 = p302oc.b.f67306B;
                } else {
                    f11 = 0;
                }
                f12 = f10 - (2 * f11);
                if (fVar != null) {
                    fA = fVar.f14397a;
                } else {
                    fA = p302oc.b.a(f10);
                }
                f13 = fA + f11;
                c6994qI.P(-1427012447);
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C4.f.h(null);
                    c6994qI.t(objA);
                }
                interfaceC7000t0 = (InterfaceC7000t0) objA;
                c6994qI.Y(false);
                f14 = f11;
                Object[] objArr = {str, Integer.valueOf(i10), new f(f12), new f(fA)};
                c6994qI.P(-1427008203);
                if ((i13 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean zC = z11 | c6994qI.C(context) | c6994qI.d(f12) | c6994qI.d(fA);
                if ((i13 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | zC;
                objA2 = c6994qI.A();
                if (!z13 || objA2 == c0912a) {
                    f15 = fA;
                    f16 = f13;
                    interfaceC7000t1 = interfaceC7000t0;
                    a aVar = new a(str, context, f12, f15, i10, interfaceC7000t1, null);
                    i14 = i10;
                    c6994qI.t(aVar);
                    objA2 = aVar;
                } else {
                    f15 = fA;
                    f16 = f13;
                    interfaceC7000t1 = interfaceC7000t0;
                    i14 = i10;
                }
                c6994qI.Y(false);
                V.h(objArr, (p) objA2, c6994qI);
                bitmap = (Bitmap) interfaceC7000t1.getValue();
                if (bitmap != null) {
                    c2699a = new C2703e(bitmap);
                } else {
                    c2699a = new C2699a(i14);
                }
                if (z10) {
                    c6994qI.P(-1286982876);
                    c6994q = c6994qI;
                    p135g3.f.a(t.b(H.a(B.e(sVar3, f10), f16).d(new InterfaceC2702d.a(new d(R.color.appwidget_image_outline_color))), f14), null, H0.i.c(367962806, true, new b(f15, c2699a, str3), c6994qI), c6994q, BR.showDescription, 2);
                    c6994q.Y(false);
                } else {
                    c6994q = c6994qI;
                    c6994q.P(-1286408477);
                    p135g3.f.a(B.h(sVar3), null, H0.i.c(-1041027955, true, new c(f10, c2699a, str3), c6994q), c6994q, BR.showDescription, 2);
                    c6994q.Y(false);
                }
                sVar4 = sVar3;
            } else {
                c6994qI.I();
                sVar4 = sVar2;
                i14 = i10;
                c6994q = c6994qI;
            }
            str4 = str3;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: pc.G
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        String str5 = str4;
                        I.b(sVar4, f10, str, i14, fVar, str5, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 196608;
        str3 = str2;
        if ((74899 & i13) == 74898) {
            if (i15 != 0) {
                sVar3 = s.a.f25535a;
            } else {
                sVar3 = sVar2;
            }
            if (i16 != 0) {
                str3 = null;
            }
            context = (Context) c6994qI.y(j.f25517b);
            if (Build.VERSION.SDK_INT > 30) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f11 = p302oc.b.f67306B;
            } else {
                f11 = 0;
            }
            f12 = f10 - (2 * f11);
            if (fVar != null) {
                fA = fVar.f14397a;
            } else {
                fA = p302oc.b.a(f10);
            }
            f13 = fA + f11;
            c6994qI.P(-1427012447);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(null);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            f14 = f11;
            Object[] objArr2 = {str, Integer.valueOf(i10), new f(f12), new f(fA)};
            c6994qI.P(-1427008203);
            if ((i13 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean zC2 = z11 | c6994qI.C(context) | c6994qI.d(f12) | c6994qI.d(fA);
            if ((i13 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | zC2;
            objA2 = c6994qI.A();
            if (z13) {
                f15 = fA;
                f16 = f13;
                interfaceC7000t1 = interfaceC7000t0;
                a aVar2 = new a(str, context, f12, f15, i10, interfaceC7000t1, null);
                i14 = i10;
                c6994qI.t(aVar2);
                objA2 = aVar2;
            } else {
                f15 = fA;
                f16 = f13;
                interfaceC7000t1 = interfaceC7000t0;
                a aVar3 = new a(str, context, f12, f15, i10, interfaceC7000t1, null);
                i14 = i10;
                c6994qI.t(aVar3);
                objA2 = aVar3;
            }
            c6994qI.Y(false);
            V.h(objArr2, (p) objA2, c6994qI);
            bitmap = (Bitmap) interfaceC7000t1.getValue();
            if (bitmap != null) {
                c2699a = new C2703e(bitmap);
            } else {
                c2699a = new C2699a(i14);
            }
            if (z10) {
                c6994qI.P(-1286982876);
                c6994q = c6994qI;
                p135g3.f.a(t.b(H.a(B.e(sVar3, f10), f16).d(new InterfaceC2702d.a(new d(R.color.appwidget_image_outline_color))), f14), null, H0.i.c(367962806, true, new b(f15, c2699a, str3), c6994qI), c6994q, BR.showDescription, 2);
                c6994q.Y(false);
            } else {
                c6994q = c6994qI;
                c6994q.P(-1286408477);
                p135g3.f.a(B.h(sVar3), null, H0.i.c(-1041027955, true, new c(f10, c2699a, str3), c6994q), c6994q, BR.showDescription, 2);
                c6994q.Y(false);
            }
            sVar4 = sVar3;
        } else {
            if (i15 != 0) {
                sVar3 = s.a.f25535a;
            } else {
                sVar3 = sVar2;
            }
            if (i16 != 0) {
                str3 = null;
            }
            context = (Context) c6994qI.y(j.f25517b);
            if (Build.VERSION.SDK_INT > 30) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                f11 = p302oc.b.f67306B;
            } else {
                f11 = 0;
            }
            f12 = f10 - (2 * f11);
            if (fVar != null) {
                fA = fVar.f14397a;
            } else {
                fA = p302oc.b.a(f10);
            }
            f13 = fA + f11;
            c6994qI.P(-1427012447);
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(null);
                c6994qI.t(objA);
            }
            interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            f14 = f11;
            Object[] objArr3 = {str, Integer.valueOf(i10), new f(f12), new f(fA)};
            c6994qI.P(-1427008203);
            if ((i13 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean zC3 = z11 | c6994qI.C(context) | c6994qI.d(f12) | c6994qI.d(fA);
            if ((i13 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | zC3;
            objA2 = c6994qI.A();
            if (z13) {
                f15 = fA;
                f16 = f13;
                interfaceC7000t1 = interfaceC7000t0;
                a aVar4 = new a(str, context, f12, f15, i10, interfaceC7000t1, null);
                i14 = i10;
                c6994qI.t(aVar4);
                objA2 = aVar4;
            } else {
                f15 = fA;
                f16 = f13;
                interfaceC7000t1 = interfaceC7000t0;
                a aVar5 = new a(str, context, f12, f15, i10, interfaceC7000t1, null);
                i14 = i10;
                c6994qI.t(aVar5);
                objA2 = aVar5;
            }
            c6994qI.Y(false);
            V.h(objArr3, (p) objA2, c6994qI);
            bitmap = (Bitmap) interfaceC7000t1.getValue();
            if (bitmap != null) {
                c2699a = new C2703e(bitmap);
            } else {
                c2699a = new C2699a(i14);
            }
            if (z10) {
                c6994qI.P(-1286982876);
                c6994q = c6994qI;
                p135g3.f.a(t.b(H.a(B.e(sVar3, f10), f16).d(new InterfaceC2702d.a(new d(R.color.appwidget_image_outline_color))), f14), null, H0.i.c(367962806, true, new b(f15, c2699a, str3), c6994qI), c6994q, BR.showDescription, 2);
                c6994q.Y(false);
            } else {
                c6994q = c6994qI;
                c6994q.P(-1286408477);
                p135g3.f.a(B.h(sVar3), null, H0.i.c(-1041027955, true, new c(f10, c2699a, str3), c6994q), c6994q, BR.showDescription, 2);
                c6994q.Y(false);
            }
            sVar4 = sVar3;
        }
        str4 = str3;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: pc.G
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    String str5 = str4;
                    I.b(sVar4, f10, str, i14, fVar, str5, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final int c(MediaEntity mediaEntity) {
        l.g(mediaEntity, "mediaEntity");
        int contentType = mediaEntity.getContentType();
        if (contentType == 4 && (mediaEntity instanceof Playlist) && mediaEntity.isSmart()) {
            return R.drawable.placeholder_smartplaylist;
        }
        if (contentType == 4) {
            return R.drawable.placeholder_emptyplaylist;
        }
        if (contentType == 6) {
            return R.drawable.placeholder_artist;
        }
        return (contentType == 2 || contentType == 30) ? R.drawable.placeholder_video : R.drawable.placeholder_music_default_artwork;
    }

    public static final int d(InterfaceC5482a entity) {
        l.g(entity, "entity");
        return c(entity.a());
    }
}
