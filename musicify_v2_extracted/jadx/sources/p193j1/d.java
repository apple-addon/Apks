package p193j1;

import com.apple.android.music.library3.librarypin.p;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.C4609h0;
import p020ai.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f59987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f59988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p193j1.a[] f59990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f59992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f59993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f59994h;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59995a;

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
            f59995a = iArr;
        }
    }

    public d(boolean z10, a aVar) {
        this.f59987a = z10;
        this.f59988b = aVar;
        if (z10 && aVar.equals(a.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i10 = b.f59995a[aVar.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new n();
            }
            i11 = 3;
        }
        this.f59989c = i11;
        this.f59990d = new p193j1.a[20];
        this.f59992f = new float[20];
        this.f59993g = new float[20];
        this.f59994h = new float[3];
    }

    public final void a(long j10, float f10) {
        int i10 = (this.f59991e + 1) % 20;
        this.f59991e = i10;
        p193j1.a[] aVarArr = this.f59990d;
        p193j1.a aVar = aVarArr[i10];
        if (aVar != null) {
            aVar.f59980a = j10;
            aVar.f59981b = f10;
        } else {
            p193j1.a aVar2 = new p193j1.a();
            aVar2.f59980a = j10;
            aVar2.f59981b = f10;
            aVarArr[i10] = aVar2;
        }
    }

    public final float b(float f10) {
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
            p234l1.a.b("maximumVelocity should be a positive value. You specified=" + f10);
        }
        int i11 = this.f59991e;
        p193j1.a[] aVarArr = this.f59990d;
        p193j1.a aVar2 = aVarArr[i11];
        if (aVar2 == null) {
            f12 = 0.0f;
            f11 = 0.0f;
        } else {
            int i12 = 0;
            p193j1.a aVar3 = aVar2;
            while (true) {
                p193j1.a aVar4 = aVarArr[i11];
                boolean z11 = this.f59987a;
                aVar = this.f59988b;
                fArr = this.f59992f;
                fArr2 = this.f59993g;
                if (aVar4 == null) {
                    f11 = f13;
                    z10 = z11;
                    i10 = 1;
                    break;
                }
                long j10 = aVar2.f59980a;
                f11 = f13;
                int i13 = i11;
                long j11 = aVar4.f59980a;
                float f14 = j10 - j11;
                z10 = z11;
                i10 = 1;
                float fAbs = Math.abs(j11 - aVar3.f59980a);
                aVar3 = (aVar == a.Lsq2 || z10) ? aVar4 : aVar2;
                if (f14 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i12] = aVar4.f59981b;
                fArr2[i12] = -f14;
                i11 = (i13 == 0 ? 20 : i13) - 1;
                i12++;
                if (i12 >= 20) {
                    break;
                }
                f13 = f11;
            }
            if (i12 >= this.f59989c) {
                int i14 = b.f59995a[aVar.ordinal()];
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
                        throw new n();
                    }
                    try {
                        float[] fArr3 = this.f59994h;
                        p.m(fArr2, fArr, i12, fArr3);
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

    public d() {
        this(true, a.Impulse);
    }
}
