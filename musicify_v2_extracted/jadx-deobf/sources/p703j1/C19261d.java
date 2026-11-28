package p703j1;

import ai.C8537n;
import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;
import p741l1.C20115a;

/* JADX INFO: renamed from: j1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19261d {

    /* JADX INFO: renamed from: a */
    public final boolean f61557a;

    /* JADX INFO: renamed from: b */
    public final a f61558b;

    /* JADX INFO: renamed from: c */
    public final int f61559c;

    /* JADX INFO: renamed from: d */
    public final C19258a[] f61560d;

    /* JADX INFO: renamed from: e */
    public int f61561e;

    /* JADX INFO: renamed from: f */
    public final float[] f61562f;

    /* JADX INFO: renamed from: g */
    public final float[] f61563g;

    /* JADX INFO: renamed from: h */
    public final float[] f61564h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: j1.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Impulse;
        public static final a Lsq2;

        static {
            a aVar = new a("Lsq2", 0);
            Lsq2 = aVar;
            a aVar2 = new a("Impulse", 1);
            Impulse = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: j1.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61565a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f61565a = iArr;
        }
    }

    public C19261d(boolean z10, a aVar) {
        this.f61557a = z10;
        this.f61558b = aVar;
        if (z10 && aVar.equals(a.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i10 = b.f61565a[aVar.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new C8537n();
            }
            i11 = 3;
        }
        this.f61559c = i11;
        this.f61560d = new C19258a[20];
        this.f61562f = new float[20];
        this.f61563g = new float[20];
        this.f61564h = new float[3];
    }

    /* JADX INFO: renamed from: a */
    public final void m25616a(long j10, float f10) {
        int i10 = (this.f61561e + 1) % 20;
        this.f61561e = i10;
        C19258a[] c19258aArr = this.f61560d;
        C19258a c19258a = c19258aArr[i10];
        if (c19258a != null) {
            c19258a.f61550a = j10;
            c19258a.f61551b = f10;
        } else {
            C19258a c19258a2 = new C19258a();
            c19258a2.f61550a = j10;
            c19258a2.f61551b = f10;
            c19258aArr[i10] = c19258a2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m25617b(float f10) {
        a aVar;
        float[] fArr;
        float[] fArr2;
        float f11;
        boolean z10;
        int i10;
        float f12;
        float fSignum;
        float f13 = 0.0f;
        if (f10 <= 0.0f) {
            C20115a.m26657b("maximumVelocity should be a positive value. You specified=" + f10);
        }
        int i11 = this.f61561e;
        C19258a[] c19258aArr = this.f61560d;
        C19258a c19258a = c19258aArr[i11];
        if (c19258a == null) {
            f12 = 0.0f;
            f11 = 0.0f;
        } else {
            int i12 = 0;
            C19258a c19258a2 = c19258a;
            while (true) {
                C19258a c19258a3 = c19258aArr[i11];
                boolean z11 = this.f61557a;
                aVar = this.f61558b;
                fArr = this.f61562f;
                fArr2 = this.f61563g;
                if (c19258a3 == null) {
                    f11 = f13;
                    z10 = z11;
                    i10 = 1;
                    break;
                }
                long j10 = c19258a.f61550a;
                f11 = f13;
                int i13 = i11;
                long j11 = c19258a3.f61550a;
                float f14 = j10 - j11;
                z10 = z11;
                i10 = 1;
                float fAbs = Math.abs(j11 - c19258a2.f61550a);
                c19258a2 = (aVar == a.Lsq2 || z10) ? c19258a3 : c19258a;
                if (f14 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i12] = c19258a3.f61551b;
                fArr2[i12] = -f14;
                i11 = (i13 == 0 ? 20 : i13) - 1;
                i12++;
                if (i12 >= 20) {
                    break;
                }
                f13 = f11;
            }
            if (i12 >= this.f61559c) {
                int i14 = b.f61565a[aVar.ordinal()];
                if (i14 == i10) {
                    int i15 = i12 - i10;
                    float f15 = fArr2[i15];
                    int i16 = i15;
                    float fAbs2 = f11;
                    while (i16 > 0) {
                        int i17 = i16 - 1;
                        float f16 = fArr2[i17];
                        if (f15 != f16) {
                            float f17 = (z10 ? -fArr[i17] : fArr[i16] - fArr[i17]) / (f15 - f16);
                            fAbs2 += Math.abs(f17) * (f17 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i16 == i15) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i16--;
                        f15 = f16;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                } else {
                    if (i14 != 2) {
                        throw new C8537n();
                    }
                    try {
                        float[] fArr3 = this.f61564h;
                        C13018p.m16750m(fArr2, fArr, i12, fArr3);
                        fSignum = fArr3[i10];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f11;
                    }
                }
                f12 = fSignum * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
            } else {
                f12 = f11;
            }
        }
        if (f12 == f11 || Float.isNaN(f12)) {
            return f11;
        }
        if (f12 <= f11) {
            float f18 = -f10;
            if (f12 < f18) {
                return f18;
            }
        } else if (f12 > f10) {
            f12 = f10;
        }
        return f12;
    }

    public C19261d() {
        this(true, a.Impulse);
    }
}
