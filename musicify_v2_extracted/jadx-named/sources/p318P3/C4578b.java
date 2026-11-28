package p318P3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.AbstractC9198a;
import androidx.media3.exoplayer.C9200c;
import androidx.media3.exoplayer.InterfaceC9235k;
import com.google.android.exoplayer2.C16311C;
import de.AbstractC18125f;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import p046C2.C0475a;
import p047C3.C0519d0;
import p047C3.C0549w;
import p112F3.C1255m;
import p174I3.C2193M;
import p174I3.C2209b0;
import p360R3.InterfaceC4999v;
import p686i4.C19090a;
import p987z3.C25739r;
import p987z3.C25746y;
import p987z3.C25747z;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: P3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4578b extends AbstractC9198a implements Handler.Callback {

    /* JADX INFO: renamed from: U */
    public final InterfaceC4577a.a f15474U;

    /* JADX INFO: renamed from: V */
    public final C9200c.b f15475V;

    /* JADX INFO: renamed from: W */
    public final Handler f15476W;

    /* JADX INFO: renamed from: X */
    public final C19090a f15477X;

    /* JADX INFO: renamed from: Y */
    public AbstractC18125f f15478Y;

    /* JADX INFO: renamed from: Z */
    public boolean f15479Z;

    /* JADX INFO: renamed from: a0 */
    public boolean f15480a0;

    /* JADX INFO: renamed from: b0 */
    public long f15481b0;

    /* JADX INFO: renamed from: c0 */
    public C25747z f15482c0;

    /* JADX INFO: renamed from: d0 */
    public long f15483d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4578b(C9200c.b bVar, Looper looper) {
        Handler handler;
        super(5);
        InterfaceC4577a.a aVar = InterfaceC4577a.f15473a;
        this.f15475V = bVar;
        if (looper == null) {
            handler = null;
        } else {
            int i10 = C0519d0.f1713a;
            handler = new Handler(looper, this);
        }
        this.f15476W = handler;
        this.f15474U = aVar;
        this.f15477X = new C19090a(1);
        this.f15483d0 = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    public final long m6887A(long j10) {
        C1255m.m2211y(j10 != C16311C.TIME_UNSET);
        C1255m.m2211y(this.f15483d0 != C16311C.TIME_UNSET);
        return j10 - this.f15483d0;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9235k
    /* JADX INFO: renamed from: a */
    public final int mo5814a(C25739r c25739r) {
        if (this.f15474U.m6886b(c25739r)) {
            return InterfaceC9235k.m13040e(c25739r.f88825P == 0 ? 4 : 2, 0, 0, 0);
        }
        return InterfaceC9235k.m13040e(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j, androidx.media3.exoplayer.InterfaceC9235k
    public final String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        C25747z c25747z = (C25747z) message.obj;
        C9200c.b bVar = this.f15475V;
        C9200c c9200c = C9200c.this;
        C25746y.a aVarM32171a = c9200c.f32205n0.m32171a();
        int i10 = 0;
        while (true) {
            C25747z.a[] aVarArr = c25747z.f89172a;
            if (i10 >= aVarArr.length) {
                break;
            }
            aVarArr[i10].mo26666a(aVarM32171a);
            i10++;
        }
        c9200c.f32205n0 = new C25746y(aVarM32171a);
        C25746y c25746yM12867q0 = c9200c.m12867q0();
        boolean zEquals = c25746yM12867q0.equals(c9200c.f32170R);
        C0549w<InterfaceC25705F.c> c0549w = c9200c.f32202m;
        if (!zEquals) {
            c9200c.f32170R = c25746yM12867q0;
            c0549w.m1052c(14, new C2193M(bVar));
        }
        c0549w.m1052c(28, new C0475a(c25747z, 3));
        c0549w.m1051b();
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a, androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isEnded() {
        return this.f15480a0;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: p */
    public final void mo4999p() {
        this.f15482c0 = null;
        this.f15478Y = null;
        this.f15483d0 = C16311C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: r */
    public final void mo5001r(long j10, boolean z10, boolean z11) {
        this.f15482c0 = null;
        this.f15479Z = false;
        this.f15480a0 = false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC9234j
    public final void render(long j10, long j11) {
        boolean z10 = true;
        while (z10) {
            int i10 = 0;
            if (!this.f15479Z && this.f15482c0 == null) {
                C19090a c19090a = this.f15477X;
                c19090a.mo3180g();
                C2209b0 c2209b0 = this.f32117c;
                c2209b0.m3573a();
                int iM12837y = m12837y(c2209b0, c19090a, 0);
                if (iM12837y == -4) {
                    if (c19090a.m3177e(4)) {
                        this.f15479Z = true;
                    } else if (c19090a.f6120f >= this.f32126x) {
                        c19090a.f61123j = this.f15481b0;
                        c19090a.m3183p();
                        AbstractC18125f abstractC18125f = this.f15478Y;
                        int i11 = C0519d0.f1713a;
                        C25747z c25747zM24104J0 = abstractC18125f.m24104J0(c19090a);
                        if (c25747zM24104J0 != null) {
                            ArrayList arrayList = new ArrayList(c25747zM24104J0.f89172a.length);
                            m6888z(c25747zM24104J0, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.f15482c0 = new C25747z(m6887A(c19090a.f6120f), (C25747z.a[]) arrayList.toArray(new C25747z.a[0]));
                            }
                        }
                    }
                } else if (iM12837y == -5) {
                    C25739r c25739r = (C25739r) c2209b0.f7086b;
                    c25739r.getClass();
                    this.f15481b0 = c25739r.f88852t;
                }
            }
            C25747z c25747z = this.f15482c0;
            if (c25747z == null || c25747z.f89173b > m6887A(j10)) {
                z10 = false;
            } else {
                C25747z c25747z2 = this.f15482c0;
                Handler handler = this.f15476W;
                if (handler != null) {
                    handler.obtainMessage(1, c25747z2).sendToTarget();
                } else {
                    C9200c.b bVar = this.f15475V;
                    C9200c c9200c = C9200c.this;
                    C25746y.a aVarM32171a = c9200c.f32205n0.m32171a();
                    while (true) {
                        C25747z.a[] aVarArr = c25747z2.f89172a;
                        if (i10 >= aVarArr.length) {
                            break;
                        }
                        aVarArr[i10].mo26666a(aVarM32171a);
                        i10++;
                    }
                    c9200c.f32205n0 = new C25746y(aVarM32171a);
                    C25746y c25746yM12867q0 = c9200c.m12867q0();
                    boolean zEquals = c25746yM12867q0.equals(c9200c.f32170R);
                    C0549w<InterfaceC25705F.c> c0549w = c9200c.f32202m;
                    if (!zEquals) {
                        c9200c.f32170R = c25746yM12867q0;
                        c0549w.m1052c(14, new C2193M(bVar));
                    }
                    c0549w.m1052c(28, new C0475a(c25747z2, 3));
                    c0549w.m1051b();
                }
                this.f15482c0 = null;
                z10 = true;
            }
            if (this.f15479Z && this.f15482c0 == null) {
                this.f15480a0 = true;
            }
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC9198a
    /* JADX INFO: renamed from: w */
    public final void mo5815w(C25739r[] c25739rArr, long j10, long j11, InterfaceC4999v.b bVar) {
        this.f15478Y = this.f15474U.m6885a(c25739rArr[0]);
        C25747z c25747z = this.f15482c0;
        if (c25747z != null) {
            long j12 = this.f15483d0;
            long j13 = c25747z.f89173b;
            long j14 = (j12 + j13) - j11;
            if (j13 != j14) {
                c25747z = new C25747z(j14, c25747z.f89172a);
            }
            this.f15482c0 = c25747z;
        }
        this.f15483d0 = j11;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX INFO: renamed from: z */
    public final void m6888z(C25747z c25747z, ArrayList arrayList) {
        int i10 = 0;
        while (true) {
            C25747z.a[] aVarArr = c25747z.f89172a;
            if (i10 >= aVarArr.length) {
                return;
            }
            C25739r wrappedMetadataFormat = aVarArr[i10].getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null) {
                InterfaceC4577a.a aVar = this.f15474U;
                if (aVar.m6886b(wrappedMetadataFormat)) {
                    AbstractC18125f abstractC18125fM6885a = aVar.m6885a(wrappedMetadataFormat);
                    byte[] wrappedMetadataBytes = aVarArr[i10].getWrappedMetadataBytes();
                    wrappedMetadataBytes.getClass();
                    C19090a c19090a = this.f15477X;
                    c19090a.mo3180g();
                    c19090a.m3182o(wrappedMetadataBytes.length);
                    ByteBuffer byteBuffer = c19090a.f6118d;
                    int i11 = C0519d0.f1713a;
                    byteBuffer.put(wrappedMetadataBytes);
                    c19090a.m3183p();
                    C25747z c25747zM24104J0 = abstractC18125fM6885a.m24104J0(c19090a);
                    if (c25747zM24104J0 != null) {
                        m6888z(c25747zM24104J0, arrayList);
                    }
                } else {
                    arrayList.add(aVarArr[i10]);
                }
            } else {
                arrayList.add(aVarArr[i10]);
            }
            i10++;
        }
    }
}
